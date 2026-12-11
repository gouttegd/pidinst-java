/*
 * PIDInst-Java - PIDInst library for Java
 * Copyright © 2026 Damien Goutte-Gattat
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions
 * are met:
 *
 *   (1) Redistributions of source code must retain the above copyright
 *   notice, this list of conditions and the following disclaimer.
 *
 *   (2) Redistributions in binary form must reproduce the above
 *   copyright notice, this list of conditions and the following
 *   disclaimer in the documentation and/or other materials provided
 *   with the distribution.
 *
 *   (3) Neither the name of the copyright holder nor the names its
 *   contributors may be used to endorse or promote products derived
 *   from this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDER AND CONTRIBUTORS
 * "AS IS" AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT
 * LIMITED TO, THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR
 * A PARTICULAR PURPOSE ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT
 * HOLDER OR CONTRIBUTORS BE LIABLE FOR ANY DIRECT, INDIRECT,
 * INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING,
 * BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; LOSS
 * OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED
 * AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT
 * LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY
 * WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
 * POSSIBILITY OF SUCH DAMAGE.
 */

package org.incenp.pidinst.types;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import org.incenp.linkml.core.annotations.Converter;
import org.incenp.linkml.core.annotations.TypeURI;

/**
 * This represents the “date-or-date-interval” concept used in PIDInst.
 * <p>
 * The PIDInst specification essentially considers that a date and a date
 * <em>interval</em> are the same thing, or at least can be treated as if they
 * were the same thing. We therefore needs a specialised type of object that is
 * able to represent, either a date, or a date interval.
 * <p>
 * (Using a string object, and letting client code deal with whatever the string
 * may contain, is <em>not</em> considered an acceptable option by this
 * developer.)
 */
@TypeURI("https://schema.pidinst.org/v1/linkml#PIDInstDateOrDateRange")
@Converter(DateRangeConverter.class)
public class DateRange {

    private LocalDate startDate;
    private LocalDate endDate;
    private boolean isRange;

    /**
     * Creates a new instance representing a date interval, from the specified start
     * and end date.
     * <p>
     * Either the start date or the end date may be <code>null</code>, but not both.
     * 
     * @param start The start of the date interval. May be <code>null</code> for an
     *              interval open-ended on the start side.
     * @param end   The end of the date interval. May be <code>null</code> for an
     *              interval open-ended on the end side.
     */
    public DateRange(LocalDate start, LocalDate end) {
        set(start, end);
    }

    /**
     * Creates a new instance representing a date.
     * 
     * @param date The date to represent. Must not be <code>null</code>.
     */
    public DateRange(LocalDate date) {
        set(date);
    }

    /**
     * Creates a new instance representing either a date or a date interval, parsed
     * from a string.
     * 
     * @param date The string containing the date or date interval to parse.
     * @throws IllegalArgumentException If the string represents either an empty
     *                                  date, or a date interval open-ended on both
     *                                  sides.
     * @throws DateTimeParseException   If the string does not contain a valid
     *                                  ISO-8601 representation of a date or a date
     *                                  interval.
     */
    public DateRange(String date) throws IllegalArgumentException, DateTimeParseException {
        set(date);
    }

    /**
     * Gets the opening date of the date interval represented by this object, or the
     * single date if this object does not represent a date interval.
     * 
     * @return The start date, or the point date. May be <em>null</em> if the object
     *         represents a date interval open-ended at the start side.
     */
    public LocalDate getStartDate() {
        return startDate;
    }

    /**
     * Gets the closing date of the date interval represented by this object.
     * 
     * @return The end date. May be <em>null</em> if either (1) this object does not
     *         represent a date interval, or (2) this object represents a date
     *         interval open-ended at the end side.
     */
    public LocalDate getEndDate() {
        return isRange ? endDate : null;
    }

    /**
     * Indicates whether this object represents a date interval or a point date.
     * 
     * @return <code>true</code> if this object represents a date interval,
     *         otherwise <code>false</code>.
     */
    public boolean isRange() {
        return isRange;
    }

    /**
     * Sets the date represented by this object.
     * 
     * @param date The date to represent. Must not be <code>null</code>.
     */
    public void set(LocalDate date) {
        if ( date == null ) {
            throw new IllegalArgumentException("The date cannot be null");
        }
        startDate = date;
        endDate = null;
        isRange = false;
    }

    /**
     * Sets the date interval represented by this object.
     * <p>
     * Either the start date or the end date may be <code>null</code>, but not both.
     * 
     * @param start The start of the date interval. May be <code>null</code> for an
     *              interval open-ended on the start side.
     * @param end   The end of the date interval. May be <code>null</code> for an
     *              interval open-ended on the end side.
     */
    public void set(LocalDate start, LocalDate end) {
        if ( start == null && end == null ) {
            throw new IllegalArgumentException("Both start and end cannot be null");
        }
        startDate = start;
        endDate = end;
        isRange = true;
    }

    /**
     * Sets the date or the date interval represented by this object, parsed from a
     * string.
     * 
     * @param date The string containing the date or date interval to parse.
     * @throws IllegalArgumentException If the string represents either an empty
     *                                  date, or a date interval open-ended on both
     *                                  sides.
     * @throws DateTimeParseException   If the string does not contain a valid
     *                                  ISO-8601 representation of a date or a date
     *                                  interval.
     */
    public void set(String date) throws IllegalArgumentException, DateTimeParseException {
        String[] items = date.split("/", 2);
        if ( items.length == 2 ) {
            if ( items[0].length() > 0 ) {
                startDate = LocalDate.parse(items[0], DateTimeFormatter.ISO_DATE);
            } else {
                startDate = null;
            }
            if ( items[1].length() > 0 ) {
                endDate = LocalDate.parse(items[1], DateTimeFormatter.ISO_DATE);
            } else {
                endDate = null;
            }
            if ( startDate == null && endDate == null ) {
                throw new IllegalArgumentException("Empty range not allowed");
            }
            isRange = true;
        } else {
            startDate = LocalDate.parse(date, DateTimeFormatter.ISO_DATE);
            endDate = null;
            isRange = false;
        }
    }

    @Override
    public String toString() {
        if ( isRange ) {
            StringBuilder sb = new StringBuilder();
            if ( startDate != null ) {
                sb.append(startDate.format(DateTimeFormatter.ISO_DATE));
            }
            sb.append('/');
            if ( endDate != null ) {
                sb.append(endDate.format(DateTimeFormatter.ISO_DATE));
            }
            return sb.toString();
        } else {
            return startDate.format(DateTimeFormatter.ISO_DATE);
        }
    }

    @Override
    public boolean equals(final Object o) {
        if ( o == this ) {
            return true;
        }
        if ( !(o instanceof DateRange) ) {
            return false;
        }
        final DateRange other = (DateRange) o;
        if ( startDate != null && !startDate.equals(other.startDate) ) {
            return false;
        }
        if ( endDate != null && !endDate.equals(other.endDate) ) {
            return false;
        }
        if ( isRange != other.isRange ) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * PRIME + (startDate == null ? 43 : startDate.hashCode());
        result = result * PRIME + (endDate == null ? 43 : endDate.hashCode());
        result = result * PRIME + Boolean.hashCode(isRange);
        return result;
    }
}

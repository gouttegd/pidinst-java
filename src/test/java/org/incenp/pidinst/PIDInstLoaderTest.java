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

package org.incenp.pidinst;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;

import org.incenp.linkml.core.LinkMLRuntimeException;
import org.incenp.linkml.ext.DataFormat;
import org.incenp.linkml.ext.ObjectLoader;
import org.incenp.pidinst.model.PIDInstInstrument;
import org.incenp.pidinst.model.PIDInstRelatedIdentifier;
import org.incenp.pidinst.model.PIDInstRelatedIdentifierType;
import org.incenp.pidinst.model.PIDInstRelationType;
import org.incenp.pidinst.model.PIDInstVersion;
import org.incenp.pidinst.types.DateRange;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PIDInstLoaderTest {

    ObjectLoader loader = new ObjectLoader();

    @Test
    void loadHZBNanocluster() throws IOException, LinkMLRuntimeException {
        PIDInstInstrument ins = loader.loadObject(new File("src/test/resources/hzb-nanocluster.json"),
                PIDInstInstrument.class, DataFormat.JSON);

        Assertions.assertEquals("1234.1848", ins.getIdentifier());
        Assertions.assertEquals("Handle", ins.getIdentifierType());
        Assertions.assertEquals(PIDInstVersion.VERSION_1_1, ins.getSchemaVersion());
        Assertions.assertEquals("NanoclusterTrap", ins.getName());

        Assertions.assertEquals(1, ins.getOwners().size());
        Assertions.assertEquals("02aj13c28", ins.getOwners().get(0).getIdentifier());

        Assertions.assertEquals(1, ins.getManufacturers().size());
        Assertions.assertEquals("02aj13c28", ins.getManufacturers().get(0).getIdentifier());

        Assertions.assertEquals(1, ins.getTypes().size());
        Assertions.assertEquals("Synchrotron experimental station", ins.getTypes().get(0).getName());

        Assertions.assertEquals(1, ins.getRelatedIdentifiers().size());
        PIDInstRelatedIdentifier relid = ins.getRelatedIdentifiers().get(0);
        Assertions.assertEquals("10.17815/jlsrf-3-143", relid.getIdentifier());
        Assertions.assertEquals(PIDInstRelatedIdentifierType.DOI, relid.getType());
        Assertions.assertEquals(PIDInstRelationType.IS_DESCRIBED_BY, relid.getRelation());
    }

    @Test
    void loadDates() throws IOException, LinkMLRuntimeException {
        PIDInstInstrument ins = loader.loadObject(new File("src/test/resources/dates.json"), PIDInstInstrument.class,
                DataFormat.JSON);

        DateRange dr = ins.getDates().get(0).getDate();
        Assertions.assertFalse(dr.isRange());
        Assertions.assertEquals(LocalDate.of(2026, 11, 1), dr.getStartDate());
        Assertions.assertNull(dr.getEndDate());

        dr = ins.getDates().get(1).getDate();
        Assertions.assertTrue(dr.isRange());
        Assertions.assertEquals(LocalDate.of(2026, 11, 2), dr.getStartDate());
        Assertions.assertEquals(LocalDate.of(2026, 11, 10), dr.getEndDate());

        dr = ins.getDates().get(2).getDate();
        Assertions.assertTrue(dr.isRange());
        Assertions.assertEquals(LocalDate.of(2026, 11, 1), dr.getStartDate());
        Assertions.assertNull(dr.getEndDate());

        dr = ins.getDates().get(3).getDate();
        Assertions.assertTrue(dr.isRange());
        Assertions.assertNull(dr.getStartDate());
        Assertions.assertEquals(LocalDate.of(2026, 11, 1), dr.getEndDate());
    }
}

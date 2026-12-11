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

 package org.incenp.pidinst.model;

import java.util.Map;
import java.util.HashMap;
import java.util.Collections;

import org.incenp.linkml.core.annotations.LinkURI;

@LinkURI("https://schema.pidinst.org/v1/linkml#PIDInstRelatedIdentifierType")
public enum PIDInstRelatedIdentifierType {

    ARK("ARK"),

    ARXIV("arXiv"),

    BIBCODE("bibcode"),

    DOI("DOI"),

    EAN13("EAN13"),

    EISSN("EISSN"),

    HANDLE("Handle"),

    IGSN("IGSN"),

    ISBN("ISBN"),

    ISSN("ISSN"),

    ISTC("ISTC"),

    LISSN("LISSN"),

    PMID("PMID"),

    PURL("PURL"),

    RAID("RAiD"),

    RRID("RRID"),

    SWHID("SWHID"),

    UPC("UPC"),

    URL("URL"),

    URN("URN"),

    W3ID("w3id");

    private final static Map<String, PIDInstRelatedIdentifierType> MAP;

    static {
        Map<String, PIDInstRelatedIdentifierType> map = new HashMap<String, PIDInstRelatedIdentifierType>();
        for ( PIDInstRelatedIdentifierType value : PIDInstRelatedIdentifierType.values() ) {
            map.put(value.toString(), value);
        }

        MAP = Collections.unmodifiableMap(map);
    }

    private final String repr;

    PIDInstRelatedIdentifierType(String repr) {
        this.repr = repr;
    }

    @Override
    public String toString() {
        return repr;
    }

    public static PIDInstRelatedIdentifierType fromString(String v) {
        return MAP.get(v);
    }
}
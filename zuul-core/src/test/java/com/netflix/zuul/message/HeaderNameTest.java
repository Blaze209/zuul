/*
 * Copyright 2024 Netflix, Inc.
 *
 *      Licensed under the Apache License, Version 2.0 (the "License");
 *      you may not use this file except in compliance with the License.
 *      You may obtain a copy of the License at
 *
 *          http://www.apache.org/licenses/LICENSE-2.0
 *
 *      Unless required by applicable law or agreed to in writing, software
 *      distributed under the License is distributed on an "AS IS" BASIS,
 *      WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *      See the License for the specific language governing permissions and
 *      limitations under the License.
 */

package com.netflix.zuul.message;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class HeaderNameTest {

    @Test
    void normalizesName() {
        HeaderName hn = new HeaderName("X-Test-Name");
        assertEquals("X-Test-Name", hn.getName());
        assertEquals("x-test-name", hn.getNormalised());
    }

    @Test
    void equality() {
        HeaderName hn1 = new HeaderName("X-Test");
        HeaderName hn2 = new HeaderName("x-test");
        assertEquals(hn1, hn2);
        assertEquals(hn1.hashCode(), hn2.hashCode());
    }

    @Test
    void inequality() {
        HeaderName hn1 = new HeaderName("X-Test");
        HeaderName hn2 = new HeaderName("X-Other");
        assertNotEquals(hn1, hn2);
    }

    @Test
    void nullNameThrows() {
        assertThrows(NullPointerException.class, () -> new HeaderName(null));
    }
}

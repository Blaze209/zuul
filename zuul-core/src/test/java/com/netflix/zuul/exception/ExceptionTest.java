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

package com.netflix.zuul.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.netflix.zuul.filters.ZuulFilter;
import com.netflix.zuul.niws.RequestAttempts;
import org.junit.jupiter.api.Test;

class ExceptionTest {

    @Test
    void zuulException() {
        ZuulException ze = new ZuulException("error", "code", true);
        assertEquals("error", ze.getMessage());
        assertEquals("code", ze.getErrorCause());
        assertTrue(ze.shouldLogAsError());
    }

    @Test
    void outboundException() {
        RequestAttempts attempts = new RequestAttempts();
        OutboundException oe = new OutboundException(OutboundErrorType.CONNECT_ERROR, attempts);
        assertEquals(OutboundErrorType.CONNECT_ERROR, oe.getOutboundErrorType());
        assertTrue(oe.getMessage().contains("CONNECT_ERROR"));
    }

    @Test
    void zuulFilterConcurrencyExceededException() {
        ZuulFilter filter = mock(ZuulFilter.class);
        when(filter.filterName()).thenReturn("testFilter");
        ZuulFilterConcurrencyExceededException e = new ZuulFilterConcurrencyExceededException(filter, 10);
        assertTrue(e.getMessage().contains("testFilter"));
        assertTrue(e.getMessage().contains("10"));
    }
}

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

package com.netflix.zuul.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.netflix.zuul.message.Headers;
import com.netflix.zuul.message.http.HttpHeaderNames;
import com.netflix.zuul.message.http.HttpRequestMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProxyUtilsTest {

    private Headers headers;
    private HttpRequestMessage request;

    @BeforeEach
    void setUp() {
        headers = new Headers();
        request = mock(HttpRequestMessage.class);
        when(request.getHeaders()).thenReturn(headers);
    }

    @Test
    void addXForwardedHeader_new() {
        ProxyUtils.addXForwardedHeader(headers, HttpHeaderNames.X_FORWARDED_FOR, "1.2.3.4");
        assertEquals("1.2.3.4", headers.getFirst(HttpHeaderNames.X_FORWARDED_FOR));
    }

    @Test
    void addXForwardedHeader_existing() {
        headers.set(HttpHeaderNames.X_FORWARDED_FOR, "existing");
        ProxyUtils.addXForwardedHeader(headers, HttpHeaderNames.X_FORWARDED_FOR, "1.2.3.4");
        assertEquals("existing", headers.getFirst(HttpHeaderNames.X_FORWARDED_FOR));
    }

    @Test
    void addXForwardedHeader_nullValue() {
        ProxyUtils.addXForwardedHeader(headers, HttpHeaderNames.X_FORWARDED_FOR, null);
        assertNull(headers.getFirst(HttpHeaderNames.X_FORWARDED_FOR));
    }

    @Test
    void addXForwardedHeaders() {
        when(request.getOriginalHost()).thenReturn("example.com");
        when(request.getPort()).thenReturn(443);
        when(request.getScheme()).thenReturn("https");
        when(request.getClientIp()).thenReturn("1.2.3.4");

        ProxyUtils.addXForwardedHeaders(request);

        assertEquals("example.com", headers.getFirst(HttpHeaderNames.X_FORWARDED_HOST));
        assertEquals("443", headers.getFirst(HttpHeaderNames.X_FORWARDED_PORT));
        assertEquals("https", headers.getFirst(HttpHeaderNames.X_FORWARDED_PROTO));
        assertEquals("1.2.3.4", headers.getFirst(HttpHeaderNames.X_FORWARDED_FOR));
    }
}

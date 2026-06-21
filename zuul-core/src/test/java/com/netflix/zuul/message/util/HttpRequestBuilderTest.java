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

package com.netflix.zuul.message.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.netflix.zuul.context.SessionContext;
import com.netflix.zuul.message.Headers;
import com.netflix.zuul.message.http.HttpQueryParams;
import com.netflix.zuul.message.http.HttpRequestMessage;
import io.netty.handler.codec.http.HttpMethod;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class HttpRequestBuilderTest {

    private SessionContext context;

    @BeforeEach
    void setUp() {
        context = new SessionContext();
    }

    @Test
    void buildWithDefaults() {
        HttpRequestMessage request = new HttpRequestBuilder(context).withDefaults();
        assertNotNull(request);
        assertEquals("get", request.getMethod());
        assertEquals("/", request.getPath());
        assertEquals("https", request.getScheme());
        assertEquals(443, request.getPort());
    }

    @Test
    void buildWithOverrides() {
        Headers headers = new Headers();
        headers.add("X-Test", "Value");
        HttpQueryParams queryParams = new HttpQueryParams();
        queryParams.add("q", "v");

        HttpRequestMessage request = new HttpRequestBuilder(context)
                .withMethod(HttpMethod.POST)
                .withUri("/test")
                .withHeaders(headers)
                .withQueryParams(queryParams)
                .withHost("example.com")
                .withPort(8080)
                .build();

        assertEquals("POST", request.getMethod());
        assertEquals("/test", request.getPath());
        assertEquals("Value", request.getHeaders().getFirst("X-Test"));
        assertEquals("v", request.getQueryParams().getFirst("q"));
        assertEquals("example.com", request.getServerName());
        assertEquals(8080, request.getPort());
    }

    @Test
    void buildTwiceThrows() {
        HttpRequestBuilder builder = new HttpRequestBuilder(context);
        builder.build();
        assertThrows(IllegalStateException.class, builder::build);
    }
}

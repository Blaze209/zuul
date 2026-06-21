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

package com.netflix.zuul.filters.common;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.netflix.config.ConfigurationManager;
import com.netflix.zuul.constants.ZuulConstants;
import com.netflix.zuul.context.SessionContext;
import com.netflix.zuul.message.http.HttpRequestMessage;
import com.netflix.zuul.message.util.HttpRequestBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SurgicalDebugFilterTest {

    private SurgicalDebugFilter filter;
    private HttpRequestMessage request;
    private SessionContext context;

    @BeforeEach
    void setUp() {
        context = new SessionContext();
        request = new HttpRequestBuilder(context).withDefaults();
        filter = new SurgicalDebugFilter() {
            @Override
            protected boolean patternMatches(HttpRequestMessage request) {
                return request.getPath().equals("/debug");
            }
        };
        ConfigurationManager.getConfigInstance().clearProperty(ZuulConstants.ZUUL_DEBUGFILTERS_DISABLED);
        ConfigurationManager.getConfigInstance().clearProperty(ZuulConstants.ZUUL_DEBUG_VIP);
        ConfigurationManager.getConfigInstance().clearProperty(ZuulConstants.ZUUL_DEBUG_HOST);
    }

    @Test
    void shouldFilter_matches() {
        request = new HttpRequestBuilder(context).withUri("/debug").build();
        assertTrue(filter.shouldFilter(request));
    }

    @Test
    void shouldFilter_noMatch() {
        request = new HttpRequestBuilder(context).withUri("/other").build();
        assertFalse(filter.shouldFilter(request));
    }

    @Test
    void shouldFilter_shutoff() {
        ConfigurationManager.getConfigInstance().setProperty(ZuulConstants.ZUUL_DEBUGFILTERS_DISABLED, "true");
        request = new HttpRequestBuilder(context).withUri("/debug").build();
        assertFalse(filter.shouldFilter(request));
    }

    @Test
    void apply_withVip() {
        ConfigurationManager.getConfigInstance().setProperty(ZuulConstants.ZUUL_DEBUG_VIP, "debug-vip");
        filter.apply(request);
        assertEquals("debug-vip", context.get("routeVIP"));
        assertTrue(context.debugRequest());
        assertEquals("true", request.getQueryParams().getFirst("debugRequest"));
    }

    @Test
    void apply_withHost() {
        ConfigurationManager.getConfigInstance().setProperty(ZuulConstants.ZUUL_DEBUG_HOST, "debug-host");
        filter.apply(request);
        assertEquals("debug-host", context.get("routeHost"));
        assertTrue(context.debugRequest());
    }
}

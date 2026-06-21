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

package com.netflix.zuul.netty;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.netflix.spectator.api.Counter;
import com.netflix.spectator.api.Timer;
import org.junit.jupiter.api.Test;

class SpectatorUtilsTest {

    @Test
    void newCounter() {
        Counter counter = SpectatorUtils.newCounter("test_counter", "some_id");
        assertNotNull(counter);
    }

    @Test
    void newCounterWithTags() {
        Counter counter = SpectatorUtils.newCounter("test_counter", "some_id", "tag1", "val1");
        assertNotNull(counter);
    }

    @Test
    void newTimer() {
        Timer timer = SpectatorUtils.newTimer("test_timer", "some_id");
        assertNotNull(timer);
    }

    @Test
    void newGauge() {
        Double gauge = SpectatorUtils.newGauge("test_gauge", "some_id", 1.0);
        assertNotNull(gauge);
    }
}

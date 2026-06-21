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

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.http.DefaultHttpContent;
import java.io.ByteArrayInputStream;
import java.util.zip.GZIPInputStream;
import org.junit.jupiter.api.Test;

class GzipperTest {

    @Test
    void gzipAndUnzip() throws Exception {
        Gzipper gzipper = new Gzipper();
        String data = "some test data to be gzipped and then checked";
        ByteBuf content = Unpooled.copiedBuffer(data.getBytes());
        gzipper.write(new DefaultHttpContent(content));
        gzipper.finish();

        ByteBuf gzipped = gzipper.getByteBuf();
        assertNotNull(gzipped);
        assertTrue(gzipped.readableBytes() > 0);

        byte[] bytes = new byte[gzipped.readableBytes()];
        gzipped.readBytes(bytes);

        GZIPInputStream gzis = new GZIPInputStream(new ByteArrayInputStream(bytes));
        byte[] unzipped = gzis.readAllBytes();
        assertEquals(data, new String(unzipped));
    }
}

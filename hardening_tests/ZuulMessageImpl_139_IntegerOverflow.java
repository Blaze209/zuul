package com.netflix.zuul.message;

import com.netflix.zuul.context.SessionContext;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.http.DefaultHttpContent;
import io.netty.handler.codec.http.HttpContent;
import io.netty.buffer.ByteBuf;

public class ZuulMessageImpl_139_IntegerOverflow {
    public static void main(String[] args) {
        ZuulMessageImpl message = new ZuulMessageImpl(new SessionContext());

        ByteBuf largeBuf = Unpooled.unreleasableBuffer(Unpooled.EMPTY_BUFFER).asReadOnly();
        // We want to simulate a buffer that reports a very large writerIndex
        // Since we can't easily set it on EMPTY_BUFFER, we can mock it more carefully.

        HttpContent mockLargeChunk = new DefaultHttpContent(largeBuf) {
            @Override
            public ByteBuf content() {
                return new io.netty.buffer.DuplicatedByteBuf(largeBuf) {
                    @Override
                    public int writerIndex() {
                        return Integer.MAX_VALUE;
                    }
                };
            }
        };

        message.bufferBodyContents(mockLargeChunk);
        message.bufferBodyContents(mockLargeChunk); // This will cause overflow

        try {
            System.out.println("Calculating body length...");
            int length = message.getBodyLength();
            System.out.println("Body length: " + length);
        } catch (IllegalStateException e) {
            System.out.println("Caught expected IllegalStateException: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Caught unexpected exception: " + e);
            e.printStackTrace();
        }
    }
}

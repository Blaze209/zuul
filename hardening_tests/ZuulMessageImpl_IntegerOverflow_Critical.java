package hardening_tests;

import com.netflix.zuul.context.SessionContext;
import com.netflix.zuul.message.ZuulMessageImpl;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.http.DefaultHttpContent;
import io.netty.handler.codec.http.HttpContent;

public class ZuulMessageImpl_IntegerOverflow_Critical {
    public static void main(String[] args) {
        ZuulMessageImpl msg = new ZuulMessageImpl(new SessionContext());

        int chunkSize = 1073741824;
        ByteBuf buf = Unpooled.unreleasableBuffer(Unpooled.directBuffer(chunkSize).writerIndex(chunkSize));
        HttpContent chunk = new DefaultHttpContent(buf);

        System.out.println("Adding first 1GB chunk...");
        msg.bufferBodyContents(chunk);
        System.out.println("Current length: " + msg.getBodyLength());

        System.out.println("Adding second 1GB chunk...");
        msg.bufferBodyContents(chunk);

        int totalLength = msg.getBodyLength();
        System.out.println("Total length after overflow: " + totalLength);

        if (totalLength == -1) {
            System.out.println("SUCCESS: Integer overflow detected by getBodyLength() returning -1!");
            try {
                System.out.println("Attempting to call getBody()...");
                msg.getBody();
            } catch (RuntimeException e) {
                if (e.getMessage().contains("too large")) {
                    System.out.println("SUCCESS: Caught expected RuntimeException: " + e.getMessage());
                } else {
                    System.out.println("Caught unexpected RuntimeException: " + e);
                }
            } catch (Throwable t) {
                System.out.println("Caught unexpected exception: " + t);
            }
        } else {
            System.out.println("FAILURE: Integer overflow NOT handled.");
        }
    }
}

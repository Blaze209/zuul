package com.netflix.zuul.message.http;

import com.netflix.zuul.context.SessionContext;
import com.netflix.zuul.message.Headers;
import com.netflix.zuul.message.http.HttpQueryParams;
import java.net.InetSocketAddress;

public class HttpRequestMessageImpl_367_NonNumericPort {
    public static void main(String[] args) {
        try {
            SessionContext context = new SessionContext();
            Headers headers = new Headers();
            headers.add("X-Forwarded-Port", "abc");

            HttpRequestMessageImpl request = new HttpRequestMessageImpl(
                    context,
                    "HTTP/1.1",
                    "GET",
                    "/test",
                    new HttpQueryParams(),
                    headers,
                    "127.0.0.1",
                    "http",
                    80,
                    "localhost"
            );

            System.out.println("Original Port: " + request.getOriginalPort());
        } catch (NumberFormatException e) {
            System.err.println("Caught expected exception: " + e);
            e.printStackTrace();
            System.exit(1);
        } catch (Exception e) {
            System.err.println("Caught unexpected exception: " + e);
            e.printStackTrace();
            System.exit(1);
        }
    }
}

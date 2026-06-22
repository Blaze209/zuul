package com.netflix.zuul.message.http;

public class HttpQueryParams_61_MalformedEncoding {
    public static void main(String[] args) {
        String malformed = "key=%G1";
        HttpQueryParams params = HttpQueryParams.parse(malformed);
        System.out.println("Parsed value for key: '" + params.getFirst("key") + "'");
        if ("%G1".equals(params.getFirst("key"))) {
            System.out.println("Vulnerability confirmed: Malformed encoding swallowed, returned raw value.");
        } else {
            System.out.println("Behavior: " + params.getFirst("key"));
        }
    }
}

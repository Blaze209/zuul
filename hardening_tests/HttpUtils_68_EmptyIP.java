package com.netflix.zuul.util;

public class HttpUtils_68_EmptyIP {
    public static void main(String[] args) {
        String xff = ",";
        String ip = HttpUtils.extractClientIpFromXForwardedFor(xff);
        System.out.println("Extracted IP: '" + ip + "'");
        if ("".equals(ip)) {
            System.out.println("Vulnerability confirmed: Returns empty string for comma-only XFF.");
        }
    }
}

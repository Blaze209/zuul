package com.netflix.zuul.message;

public class Headers_643_LargeHeader {
    public static void main(String[] args) {
        Headers headers = new Headers();
        String largeValue = "a".repeat(100 * 1024 * 1024); // 100MB
        System.out.println("Adding 100MB header via addAndValidate...");
        try {
            headers.addAndValidate("Large-Header", largeValue);
            System.out.println("Header added successfully. Size of value: " + headers.getFirst("Large-Header").length());
        } catch (Exception e) {
            System.out.println("Caught expected exception from addAndValidate: " + e.getMessage());
        }
    }
}

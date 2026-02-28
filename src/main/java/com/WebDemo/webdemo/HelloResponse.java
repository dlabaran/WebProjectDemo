package com.WebDemo.webdemo;

public class HelloResponse {

    private String message;

    public HelloResponse(String s){

        this.message = s;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String s) {
        this.message = s;
    }


}

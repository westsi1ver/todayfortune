package com.example.todayfortune.model;

public record FortuneResult(
        String text,
        String timestamp
) {

    public String getText(){
        return text;
    }

    public String getTimestamp() {
        return timestamp;
    }
}

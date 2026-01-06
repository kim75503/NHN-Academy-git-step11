package com.nhnacademy;

public enum Category {
    WORK("일과"),
    STUDY("공부"),
    PERSONAL("관계"),
    HEALTH("건강"),
    OTHER("기타");

     private final String displayName;

     Category(String displayName) {
        this.displayName = displayName;
    }

    public static Category fromCategory(int selEnum){
        if( selEnum < 1 || selEnum > values().length){
            throw new IllegalArgumentException("잘못된 구분 번호: " + selEnum);

        }
        return values()[selEnum-1];
    }

    public String getDisplayName() {
        return displayName;
    }

}
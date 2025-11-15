package com.example.myapplication;

import java.util.List;

public class ParentModel {

    private String title;
    private int imageRes;
    private List<String> childList;

    public ParentModel(String title, int imageRes, List<String> childList) {
        this.title = title;
        this.imageRes = imageRes;
        this.childList = childList;
    }

    public String getTitle() {
        return title;
    }

    public int getImageRes() {
        return imageRes;
    }

    public List<String> getChildList() {
        return childList;
    }
}

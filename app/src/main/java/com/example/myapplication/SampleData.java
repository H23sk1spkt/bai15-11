package com.example.myapplication;

import com.example.myapplication.R;

import java.util.Arrays;
import java.util.List;

public class SampleData {

    public static List<ParentModel> getSampleData() {

        List<String> child = Arrays.asList("A", "B", "C", "D");

        return Arrays.asList(
                new ParentModel("Item 1", R.drawable.img1, child),
                new ParentModel("Item 2", R.drawable.img2, child),
                new ParentModel("Item 3", R.drawable.img3, child),
                new ParentModel("Item 4", R.drawable.img4, child)
        );
    }
}

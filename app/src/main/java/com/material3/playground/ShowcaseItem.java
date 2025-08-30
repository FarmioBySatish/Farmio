package com.material3.playground;

import android.app.Activity;

/**
 * A simple data model class to represent an item in the main showcase list.
 */
public class ShowcaseItem {
    private final String title;
    private final Class<? extends Activity> activityClass;

    public ShowcaseItem(String title, Class<? extends Activity> activityClass) {
        this.title = title;
        this.activityClass = activityClass;
    }

    public String getTitle() {
        return title;
    }

    public Class<? extends Activity> getActivityClass() {
        return activityClass;
    }
}

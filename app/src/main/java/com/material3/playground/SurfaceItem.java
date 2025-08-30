package com.material3.playground;

/**
 * A simple data model for items in the List and Grid showcases.
 */
public class SurfaceItem {
    private final String title;
    private final String subtitle;
    private final int imageResId;

    public SurfaceItem(String title, String subtitle, int imageResId) {
        this.title = title;
        this.subtitle = subtitle;
        this.imageResId = imageResId;
    }

    public String getTitle() {
        return title;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public int getImageResId() {
        return imageResId;
    }
}

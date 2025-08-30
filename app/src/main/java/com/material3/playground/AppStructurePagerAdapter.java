package com.material3.playground;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

/**
 * A FragmentStateAdapter to manage the fragments in the AppStructureActivity's ViewPager2.
 */
public class AppStructurePagerAdapter extends FragmentStateAdapter {

    private static final int NUM_TABS = 3;

    public AppStructurePagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new AppBarShowcaseFragment();
            case 1:
                return new NavigationShowcaseFragment();
            case 2:
                return new TabsShowcaseFragment();
            default:
                throw new IllegalStateException("Invalid position: " + position);
        }
    }

    @Override
    public int getItemCount() {
        return NUM_TABS;
    }
}

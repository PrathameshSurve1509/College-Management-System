package com.example.vesp;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.example.vesp.slideshow.ce;
import com.example.vesp.slideshow.co;

public class fragment_adapter extends FragmentPagerAdapter {
    public fragment_adapter(@NonNull FragmentManager fm) {
        super(fm);
    }

    @NonNull
    @Override
    public Fragment getItem(int position) {
        switch (position){
            case 0: return new co();
            case 1: return new ce();
            default: return new co();
        }
    }

    @Override
    public int getCount() {
        return 2;
    }
}

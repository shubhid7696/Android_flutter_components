package com.love.astrology.solution.Fragments;


import android.os.Bundle;
import android.os.Handler;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.love.astrology.solution.Adapters.Image_Slider_Adapter;
import com.love.astrology.solution.R;

import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

/**
 * A simple {@link Fragment} subclass.
 */
public class HomeFragment extends Fragment {

    private ViewPager viewPager;
    private ArrayList<Integer> images;
    private static int currentPage = 0;
    private static int num_pages ;
    public HomeFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        images = new ArrayList<Integer>();
        images.add(R.drawable.splash_icon);
        images.add(R.drawable.splash_icon);
        images.add(R.drawable.splash_icon);
        images.add(R.drawable.splash_icon);
        images.add(R.drawable.splash_icon);

        viewPager = view.findViewById(R.id.image_slider_pager);
        viewPager.setAdapter(new Image_Slider_Adapter(getContext(),images));

//#########this listener is to handle the current page count ##########
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                currentPage = viewPager.getCurrentItem();
            }
            @Override
            public void onPageSelected(int position) {
            }
            @Override
            public void onPageScrollStateChanged(int state) {
            }
        });
        
        final Handler handler = new Handler();
        final Runnable update = new Runnable() {
            @Override
            public void run() {
                UpdateImage();
            }
        };
        Timer swipeTimer = new Timer();
        swipeTimer.schedule(new TimerTask() {
            @Override
            public void run() {
                handler.post(update);
            }
        },2000,2000);
        return view;
    }

    private void UpdateImage() {
        if(currentPage == images.size()-1){
            currentPage = 0;
        }
        viewPager.setCurrentItem(currentPage++,true);
    }

}

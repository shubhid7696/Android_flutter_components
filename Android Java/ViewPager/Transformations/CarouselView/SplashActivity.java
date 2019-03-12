package com.bag2bag.bag2bag;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.bag2bag.bag2bag.utils.CarouselTransformer;
import com.bag2bag.bag2bag.utils.VerticalFlipTransformation;

import java.security.AccessControlContext;

import static java.security.AccessController.getContext;

public class SplashActivity extends AppCompatActivity {

    private ViewPager introSliderVp;
    private int position=0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        introSliderVp = findViewById(R.id.intro_sliding_view_pager);
        introSliderVp.setAdapter(new MySliderAdapter());
        introSliderVp.setClipToPadding(false);
        introSliderVp.setPageMargin(30);
        introSliderVp.setOffscreenPageLimit(3);
        introSliderVp.setPageTransformer(false,new CarouselTransformer(this));

        introSliderVp.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }
            @Override
            public void onPageSelected(int position) {
            }
            @Override
            public void onPageScrollStateChanged(int state) {
            }
        });
    }

    public class MySliderAdapter extends PagerAdapter{
        int[] layouts;
        LayoutInflater layoutInflater;

        public MySliderAdapter() {
            layouts = new int[]{
                    R.layout.intro_slide_1,
                    R.layout.intro_slide_2,
                    R.layout.intro_slide_3,
                    R.layout.intro_slide_4,
                    R.layout.intro_slide_5
            };
        }

        @NonNull
        @Override
        public Object instantiateItem(@NonNull ViewGroup container, int position) {
            layoutInflater = (LayoutInflater) getSystemService(getApplicationContext().LAYOUT_INFLATER_SERVICE);

            View view = layoutInflater.inflate(layouts[position], container, false);
            container.addView(view);

            return view;
            //return super.instantiateItem(container, position);
        }

        @Override
        public int getCount() {
            return layouts.length;
        }

        @Override
        public boolean isViewFromObject(@NonNull View view, @NonNull Object object) {
            return view==object;
        }

        @Override
        public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
            View view = (View) object;
            container.removeView(view);
            //super.destroyItem(container, position, object);
        }
    }
}

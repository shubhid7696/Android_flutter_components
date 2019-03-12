package com.example.sklandroid.happn.Adapters;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v4.view.PagerAdapter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.example.sklandroid.happn.R;

public class Intro_Slider_Adapter extends PagerAdapter {

    Context context;
    int[] img;

    public Intro_Slider_Adapter(Context context,int[] img) {
        this.context = context;
        this.img = img;
    }

    @NonNull
    @Override
    public Object instantiateItem(@NonNull ViewGroup container, int position) {
        //return super.instantiateItem(container, position);
        View view = LayoutInflater.from(context).inflate(R.layout.layout_intro_slider,container,false);
        ImageView imageView = view.findViewById(R.id.intro_imageView);
        imageView.setImageResource(img[position]);

        container.addView(view);
        return view;
    }

    @Override
    public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
        //super.destroyItem(container, position, object);
        container.removeView((View) object);
    }

    @Override
    public int getCount() {
        return img.length;
    }

    @Override
    public boolean isViewFromObject(@NonNull View view, @NonNull Object o) {
        return view.equals(o);
    }
}

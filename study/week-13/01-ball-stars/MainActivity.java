package com.example.a20211201;

import androidx.appcompat.app.AppCompatActivity;

import android.media.Image;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<ImageView> cl = new ArrayList<ImageView>();   //cl = [instance, ...]

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);



    }

    public void btclick(View v){
        FrameLayout fl1 = (FrameLayout)findViewById(R.id.fl1);
        TextView tv1 = (TextView)findViewById(R.id.tv1);

        //Animation for translate
        Animation ani = new TranslateAnimation(0,0,0,2000);
        ani.setDuration(2000);
        ani.setFillAfter(true);

        //Animation for alpha
        Animation alpha = new AlphaAnimation(1.0f,0.0f);
        alpha.setDuration(2000);
        alpha.setFillAfter(true);

        //Animation for rotate
        Animation rot = new RotateAnimation(0f,360f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f);
        rot.setDuration(500);
        rot.setRepeatCount(-1);
        LinearInterpolator linear = new LinearInterpolator();   //등속운동을 한다.
        rot.setInterpolator(linear);

        // translate + alpha
        AnimationSet aniset = new AnimationSet(true);
        aniset.addAnimation(ani);
        aniset.addAnimation(alpha);
        aniset.setFillAfter(true);

        //Interpolator
        AccelerateInterpolator ai = new AccelerateInterpolator();
        aniset.setInterpolator(ai);

        switch (v.getId()){
            case R.id.bt1:
                cl.add(new ImageView(this));
                cl.get(cl.size()-1).setImageResource(R.drawable.circle);
                fl1.addView(cl.get(cl.size()-1),60,60);
                cl.get(cl.size()-1).setX((float)(Math.random()*fl1.getWidth()));
                cl.get(cl.size()-1).startAnimation(aniset);

//                ImageView iv = new ImageView(this);
//                iv.setImageResource(R.drawable.circle);
//                fl1.addView(iv, 60,60);
//                iv.setX((float)(Math.random()*fl1.getWidth()));
//                iv.startAnimation(aniset);
                break;

            case R.id.bt2:
                FrameLayout small_fl = new FrameLayout(this);

                ImageView iv1 = new ImageView(this);
                iv1.setImageResource(R.drawable.star);
                iv1.startAnimation(rot);

                small_fl.addView(iv1,60,60);

                fl1.addView(small_fl, 60,60);

                small_fl.setX((float)(Math.random()*fl1.getWidth()));
                small_fl.startAnimation(aniset);
                break;
        }

        // 버튼을 누를 때마다 원의 y좌표가  2000에 있으면 지울 것
        for(int i=0; i<cl.size();i++){
            if(cl.get(i).getY() > 1990f) {
                cl.remove(i);
            }
        }
    }
}

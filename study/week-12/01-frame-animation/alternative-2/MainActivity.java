package com.example.a20211124;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.drawable.AnimationDrawable;
import android.media.Image;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {

    boolean which = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //XML에서 imageview를 가져온다
        ImageView iv1 = (ImageView) findViewById(R.id.iv1);
        //setImageResource가 아닌 setBackgroundResource를 써서 xml을 삽입시킨다
        iv1.setBackgroundResource(R.drawable.bulmung);

        //AnimationDrawble 클래스를 사용하여 xml에 있는 이미지들을 애니메이션화시킨다
        AnimationDrawable anii = (AnimationDrawable) iv1.getBackground();

        //iv1을 클릭하였을 경우 불멍시작
        iv1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //animation을 시작
                if(which) {
                    anii.start();
                    which = false;
                } else {
                    anii.stop();
                    which = true;
                }
            }
        });

    }
}

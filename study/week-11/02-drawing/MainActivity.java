package com.example.a20211117_2;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private int alpha_t = 0, red_t = 0, green_t = 0, blue_t = 0;
    private float width1_t = 0;
    private float x_new = 0, y_new = 0, x_old = 0, y_old = 0;

    //ArrayList
    ArrayList<LinearLayout> colorcode = new ArrayList<LinearLayout>();  //colorcode = [instance, instance...]


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //XML에서 linearlayout을 가져온다
        colorcode.add((LinearLayout) findViewById(R.id.alpha)); //colorcode = [alpha]
        colorcode.add((LinearLayout) findViewById(R.id.red));
        colorcode.add((LinearLayout) findViewById(R.id.blue));
        colorcode.add((LinearLayout) findViewById(R.id.green));
        colorcode.add((LinearLayout) findViewById(R.id.width1));
//        LinearLayout alpha = (LinearLayout) findViewById(R.id.alpha);
//        LinearLayout red = (LinearLayout) findViewById(R.id.red);
//        LinearLayout green = (LinearLayout) findViewById(R.id.green);
//        LinearLayout blue = (LinearLayout) findViewById(R.id.blue);
//        LinearLayout width1 = (LinearLayout) findViewById(R.id.width1);

        // touch event class 에 대한 instance
        lineartouch lt = new lineartouch();

        //touch event에 대한 리스너
        for(int i=0; i<colorcode.size(); i++) {
            colorcode.get(i).setOnTouchListener(lt);
        }

//        alpha.setOnTouchListener(lt);
//        red.setOnTouchListener(lt);
//        green.setOnTouchListener(lt);
//        blue.setOnTouchListener(lt);
//        width1.setOnTouchListener(lt);

        //XML에서 framelayout을 가져온다
        FrameLayout fl1 = (FrameLayout) findViewById(R.id.fl1);
        frametouch ft = new frametouch(this);
        fl1.setOnTouchListener(ft);

    }

    public void btclick(View v){ //지우는법
        switch(v.getId()) {
            case R.id.bt1:	//모두지우기
                FrameLayout fl1 = (FrameLayout) findViewById(R.id.fl1);
                LinearLayout.LayoutParams size = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
                LinearLayout ll1 = new LinearLayout(this);
                ll1.setBackgroundColor(Color.argb(255,0,0,0));
                fl1.addView(ll1, size);
            case R.id.bt2:  //지우개
                alpha_t = 255;
                red_t = 0;
                green_t = 0;
                blue_t = 0;
                break;
        }
    }

    class frametouch implements View.OnTouchListener{
        Context this00;
        frametouch(Context this0){
            this00 = this0;
        }
        @Override
        public boolean onTouch(View v, MotionEvent ev){

            if(ev.getAction() == 0){
                x_new = ev.getX();
                y_new = ev.getY();
            }
            if(ev.getAction() == 2) {   //눌렀을 때마다 framelayout에 하나의 view들을 추가한다
                x_old = x_new;
                y_old = y_new;
                x_new = ev.getX();
                y_new = ev.getY();
                FrameLayout fl1 = (FrameLayout) findViewById(R.id.fl1);
                makeview mv = new makeview(this00);
                fl1.addView(mv);
;            }

            return true;
        }
    }

    class makeview extends View {
        makeview(Context this1) {
            super(this1);
        }

        public void onDraw(Canvas cv) {

            //Paint
            Paint pt = new Paint();
            pt.setColor(Color.argb(alpha_t, red_t, green_t, blue_t));
            pt.setStrokeWidth(width1_t);
            pt.setStrokeCap(Paint.Cap.ROUND);

            //point
            //cv.drawPoint(x_new,y_new,pt);
            cv.drawLine(x_old,y_old,x_new,y_new, pt);
        }
    }

    class lineartouch implements View.OnTouchListener{
        @Override
        public boolean onTouch(View v, MotionEvent ev){

            switch(v.getId()){
                case R.id.alpha:
                    TextView alpha_text = (TextView) findViewById(R.id.alpha_text);
                    alpha_t = (int)(255.0f / v.getWidth() * ev.getX());    //v.getWidth()는 linearlayout의 폭을 뜻함
                    if(alpha_t < 0){
                        alpha_t=0;
                    }
                    if(alpha_t > 255){
                        alpha_t=255;
                    }
                    alpha_text.setText(alpha_t+"");
                    break;

                case R.id.red:
                    TextView red_text = (TextView) findViewById(R.id.red_text);
                    red_t = (int)(255.0f / v.getWidth() * ev.getX());    //v.getWidth()는 linearlayout의 폭을 뜻함
                    if(red_t < 0){
                        red_t=0;
                    }
                    if(red_t > 255){
                        red_t=255;
                    }
                    red_text.setText(red_t+"");
                    break;

                case R.id.green:
                    TextView green_text = (TextView) findViewById(R.id.green_text);
                    green_t = (int)(255.0f / v.getWidth() * ev.getX());    //v.getWidth()는 linearlayout의 폭을 뜻함
                    if(green_t < 0){
                        green_t=0;
                    }
                    if(green_t > 255){
                        green_t=255;
                    }
                    green_text.setText(green_t+"");
                    break;

                case R.id.blue:
                    TextView blue_text = (TextView) findViewById(R.id.blue_text);
                    blue_t = (int)(255.0f / v.getWidth() * ev.getX());    //v.getWidth()는 linearlayout의 폭을 뜻함
                    if(blue_t < 0){
                        blue_t=0;
                    }
                    if(blue_t > 255){
                        blue_t=255;
                    }
                    blue_text.setText(blue_t+"");
                    break;

                case R.id.width1:
                    TextView width1_text = (TextView) findViewById(R.id.width1_text);
                    width1_t = 50.0f / v.getWidth() * ev.getX();    //v.getWidth()는 linearlayout의 폭을 뜻함
                    if(width1_t < 0){
                        width1_t=0;
                    }
                    if(width1_t > 50){
                        width1_t=50;
                    }
                    width1_text.setText(width1_t+"");
                    break;

            }

            //colorbox의 배경색을 변경시킨다
            LinearLayout colorbox = (LinearLayout) findViewById(R.id.colorbox);
            colorbox.setBackgroundColor(Color.argb(alpha_t, red_t, green_t, blue_t));
            return true;
        }
    }
}

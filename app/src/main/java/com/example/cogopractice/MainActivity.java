package com.example.cogopractice;

import android.app.Activity;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

//        //XML으로부터 Framelayout을 가져온다.
//        FrameLayout fl1 = (FrameLayout) findViewById(R.id.fl1);
//        //새롭게 만든 View를 instance
//        makedraw mp = new makedraw(this);
//        // FrameLayout에 mp를 add 싴다
//        fl1.addView(mp);
    }

    //button을 클릭하였을 경우 실행되는 이벤트
    public void buttonclick(View v){    //여기서 v는 어떤 버튼을 클릭하였는가에 따라 다른 값을 갖는다.
        FrameLayout fl1 = (FrameLayout) findViewById(R.id.fl1);
        fl1.removeAllViews(); // 버튼 하나에 도형 하나
        if (v.getId() == R.id.bt1) {
            makepoint mp = new makepoint(this);
                fl1.addView(mp);
        } else if (v.getId() == R.id.bt2) {
            makeline ml = new makeline(this);
                fl1.addView(ml);
        } else if (v.getId() == R.id.bt3) {
            makesq mq = new makesq(this);
                fl1.addView(mq);
        } else if (v.getId() == R.id.bt4) {
            makecircle mc = new makecircle(this);
                fl1.addView(mc);
        }
    }

    //view를 만든다
    class makepoint extends View {
        public makepoint(Context this3){
            //부모의 생성자를 실행한다. 이때 this3이라는 activity의 환경설정값을 보낸다
            super(this3);
        }
        // 새로 만드는 View에 onDraw를 통하여 그림을 그린다
        public void onDraw(Canvas cv) {
            //연필을 설정한다
            Paint pt = new Paint();
            pt.setColor(Color.YELLOW);
            pt.setStrokeWidth(10f);
            pt.setStrokeCap(Paint.Cap.ROUND);
            pt.setStyle(Paint.Style.STROKE);

            //설정한 연필을 이용하여 점을 그린다
            cv.drawPoint(100f,100f,pt);
        }
    }
    class makeline extends View {
        public makeline(Context this3){
            //부모의 생성자를 실행한다. 이때 this3이라는 activity의 환경설정값을 보낸다
            super(this3);
        }

        // 새로 만드는 View에 onDraw를 통하여 그림을 그린다
        public void onDraw(Canvas cv) {
            //연필을 설정한다
            Paint pt = new Paint();
            pt.setColor(Color.YELLOW);
            pt.setStrokeWidth(10f);
            pt.setStrokeCap(Paint.Cap.ROUND);
            pt.setStyle(Paint.Style.STROKE);

            //선을 그린다
            cv.drawLine(getWidth()*.15f, getHeight()*.18f, getWidth()*.82f, getHeight()*.65f, pt);
        }
    }
    class makesq extends View {
        public makesq(Context this3){
            //부모의 생성자를 실행한다. 이때 this3이라는 activity의 환경설정값을 보낸다
            super(this3);
        }

        // 새로 만드는 View에 onDraw를 통하여 그림을 그린다
        public void onDraw(Canvas cv) {
            //연필을 설정한다
            Paint pt = new Paint();
            pt.setColor(Color.YELLOW);
            pt.setStrokeWidth(10f);
            pt.setStrokeCap(Paint.Cap.ROUND);
            pt.setStyle(Paint.Style.STROKE);

            //사각형을 그린다
            cv.drawRect(getWidth()*.2f, getHeight()*.2f, getWidth()*.8f, getHeight()*.7f, pt);
        }
    }
    class makecircle extends View {
        public makecircle(Context this3){
            //부모의 생성자를 실행한다. 이때 this3이라는 activity의 환경설정값을 보낸다
            super(this3);
        }

        // 새로 만드는 View에 onDraw를 통하여 그림을 그린다
        public void onDraw(Canvas cv) {
            //연필을 설정한다
            Paint pt = new Paint();
            pt.setColor(Color.YELLOW);
            pt.setStrokeWidth(10f);
            pt.setStrokeCap(Paint.Cap.ROUND);
            pt.setStyle(Paint.Style.STROKE);

            // 원을 그린다
            cv.drawCircle(getWidth()*.5f, getHeight()*.4f, Math.min(getWidth(),getHeight())*.2f, pt);
        }
    }
}

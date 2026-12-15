package com.example.a20211110_2;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;

public class MainActivity extends AppCompatActivity {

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

        int sw=1;
        switch(v.getId()) {
            case R.id.bt1:
                sw=1;
                break;
            case R.id.bt2:
                sw=2;
                break;
            case R.id.bt3:
                sw=3;
                break;
            case R.id.bt4:
                sw=4;
                break;
        }
        makedraw mp = new makedraw(this,sw);
        fl1.addView(mp);
    }

    //view를 만든다
    class makedraw extends View {
        private int selection;

        public makedraw(Context this3, int aa){
            //부모의 생성자를 실행한다. 이때 this3이라는 activity의 환경설정값을 보낸다
            super(this3);
            selection = aa;
        }
        // 새로 만드는 View에 onDraw를 통하여 그림을 그린다
        public void onDraw(Canvas cv) {
            //연필을 설정한다
            Paint pt = new Paint();
            pt.setColor(Color.YELLOW);
            pt.setStrokeWidth(10f);
            pt.setStrokeCap(Paint.Cap.ROUND);
            pt.setStyle(Paint.Style.STROKE);

            switch(selection){
                case 1:
                    //설정한 연필을 이용하여 점을 그린다
                    cv.drawPoint(100f,100f,pt);
                    break;
                case 2:
                    //선을 그린다
                    cv.drawLine(200f,100f,1000f,500f, pt);
                    break;
                case 3:
                    //사각형을 그린다
                    cv.drawRect(100,1000,500,1500,pt);
                    break;
                case 4:
                    // 원을 그린다
                    cv.drawCircle(400,1000,300,pt);
                    break;
            }
        }
    }
}

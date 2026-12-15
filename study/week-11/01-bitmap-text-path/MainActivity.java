package com.example.a20211117;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //XML로부터 FrameLayout을 가져온다
        FrameLayout fl1 = (FrameLayout) findViewById(R.id.fl1);
        makeview mv = new makeview(this);
        fl1.addView(mv);
    }

    //View 만들기
    class makeview extends View {
        //생성자
        makeview(Context this1){
            super(this1);
        }
        //View 그리기
        public void onDraw(Canvas cv){
            //paint 설정
            Paint pt = new Paint();
            pt.setColor(Color.BLUE);
            pt.setStrokeWidth(10f);
            pt.setTextSize(400f);
            pt.setStyle(Paint.Style.FILL);

            //Bitmap 그림을 가져온다
            Resources res = getResources(); //리소스에 접근할 수 있는 권한을 가져온다
            BitmapDrawable bd = (BitmapDrawable) res.getDrawable(R.drawable.cap, null);
            Bitmap bit = bd.getBitmap();    //그림을 비트맵 형식으로 변환

            cv.drawBitmap(bit, 100f,100f,pt);

            //Text
            String testtext = "testtext";
            cv.drawText(testtext, 500, 500, pt);

            //Path
            //Path라는 클래스를 instance 한다
            Path path = new Path();
            pt.setStyle(Paint.Style.STROKE);
            path.moveTo(100,100);   //처음위치
            path.lineTo(200,200);
            path.lineTo(1000,500);
            path.addCircle(1000, 500, 300, Path.Direction.CW);
            cv.drawPath(path, pt);
        }


    }
}

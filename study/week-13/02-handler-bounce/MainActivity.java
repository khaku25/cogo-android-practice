package com.example.a20211201_2;

import androidx.appcompat.app.AppCompatActivity;

import android.media.Image;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import org.w3c.dom.Text;

import java.util.concurrent.ThreadPoolExecutor;

public class MainActivity extends AppCompatActivity {

//    int counter = 0;

    //handler 생성
    Handler handle = new Handler(Looper.myLooper());

    float ball_x = 0f;
    float ball_y = 0f;
    float x_inc = 0f;
    float y_inc = 0f;
    float frame_height, frame_width;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //job thread를 발생시킨다
        Thread thr = new Thread("dwed"){
            public void run(){
                //job thread가 해야할 일들을 코딩한다
                for(;;){

                    ImageView iv = (ImageView)findViewById(R.id.iv1);

                    //밑벽에 충돌하였을 경우
                    if(iv.getY()+100 > frame_height || iv.getY()<0) {
                        y_inc = y_inc * -1;
                    }
                    //오른쪽 벽에 충돌하였을 경우
                    if(iv.getX()+100 > frame_width || iv.getX()<0) {
                        x_inc = x_inc * -1;
                    }
                    //위쪽 벽에 충돌하였을 경우
//                    if(iv.getY() < 0){
//                        y_inc = y_inc * -1;
//                    }
//                    if(iv.getX()<0) {
//                        x_inc = x_inc * -1;
//                    }
                    ball_x = iv.getX()+x_inc;
                    ball_y = iv.getY()+y_inc;

//                    counter ++;

                    //main thread에게 명령어를 보낸다
                    handle.post(new Runnable() {
                        @Override
                        public void run() {
                            ImageView iv1 = (ImageView) findViewById(R.id.iv1);
                            iv1.setX(ball_x);
                            iv1.setY(ball_y);

//                            TextView tv1 = (TextView) findViewById(R.id.tv1);
//                            tv1.setText(counter+"");
                        }
                    });

                    try{
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        };
        thr.start();

    }

    public void btclick(View v) {
        switch (v.getId()){
            case R.id.bt1 :
                x_inc = 3f;
                y_inc = 7f;

                FrameLayout fl = (FrameLayout) findViewById(R.id.fl1);
                frame_height = fl.getHeight();
                frame_width = fl.getWidth();
                break;

            case R.id.bt2:
                if(x_inc<0){
                    x_inc -= 5f;
                }
                if(x_inc>0){
                    x_inc += 5f;
                }
                if(y_inc<0){
                    y_inc -= 5f;
                }
                if(y_inc>0){
                    y_inc += 5f;
                }
                break;

        }


//        TextView tv1 = (TextView) findViewById(R.id.tv1);
//        tv1.setText(counter+"");
    }

//    class threadexam extends Thread {
//        @Override
//        public void run(){
//            //job thread가 해야할 일들을 코딩한다
//            for(;;){
//
//                counter ++;
//                try{
//                    Thread.sleep(1000);
//                } catch (InterruptedException e) {
//                    e.printStackTrace();
//                }
//            }
//        }
//    }
}

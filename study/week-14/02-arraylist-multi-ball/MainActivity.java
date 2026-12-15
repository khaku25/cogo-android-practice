package com.example.a211214;

import androidx.appcompat.app.AppCompatActivity;

import android.media.Image;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import org.w3c.dom.Text;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    Handler handle = new Handler(Looper.myLooper());

    float frame_width = 0, frame_height = 0;
    float distance = 0;

//    float ball_x=0, ball_y=0;
//    float ball_inc_x=0, ball_inc_y=0;

//    ImageView iv;

    ArrayList<ImageView> ivv = new ArrayList<ImageView>();  //ivv = [] <- imageview에 대한 instance만 들어갈 수 있음
    ArrayList<Float> ball_inc_x1 = new ArrayList<Float>();  //ball_inc_x1 = [] <- 실수형만 들어갈 수 있다.
    ArrayList<Float> ball_inc_y1 = new ArrayList<Float>();
    ArrayList<Float> ball_x1 = new ArrayList<Float>();
    ArrayList<Float> ball_y1 = new ArrayList<Float>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Thread thr = new Thread("tr"){  //job thread를 생성
            @Override
            public void run() { //job thread가 해야할 일들

                for(;;) {


                    if(ivv.size()>0){
                        for(int i=0; i<ivv.size(); i++) {   //모든 ball에 대해서

                            //오른쪽 벽 또는 왼쪽 벽에 충돌했을 경우
                            if(ivv.get(i).getX() + 100 > frame_width || ivv.get(i).getX() < 0) {
                                ball_inc_x1.set(i, ball_inc_x1.get(i) * -1 );   //x의 이동값 부호 변경
                            }
                            //아래쪽 벽 또는 위쪽 벽에 충돌했을 경우
                            if(ivv.get(i).getY() + 100 > frame_height || ivv.get(i).getY() < 0) {
                                ball_inc_y1.set(i, ball_inc_y1.get(i) * -1 );   //x의 이동값 부호 변경
                            }

                            ball_x1.set(i, ivv.get(i).getX() + ball_inc_x1.get(i));
                            ball_y1.set(i, ivv.get(i).getY() + ball_inc_y1.get(i));
                        }
                        //공이 2개 이상일 때
                        if(ivv.size() > 1){
                            distance = (float)Math.pow(Math.pow(ivv.get(1).getX() - ivv.get(0).getX(),2)+Math.pow(ivv.get(1).getY() - ivv.get(0).getY(),2),0.5);
                        }
                    }


//                    if(iv!=null) {
//                        ball_x = iv.getX()+ball_inc_x;
//                        ball_y = iv.getY()+ball_inc_y;
//                    }

                    //job thread가 계산을 하고 결과나 명령어들을 main thred로 보낸다
                    handle.post(new Runnable() {
                        @Override
                        public void run()  {    //main thread가 실행해야 할 명령어들

                            if(ivv.size()>0){
                                for(int i=0; i<ivv.size(); i++) {
                                    ivv.get(i).setX(ball_x1.get(i));
                                    ivv.get(i).setY(ball_y1.get(i));
                                }

                                TextView tv1 = (TextView) findViewById(R.id.tv1);
                                tv1.setText(distance+"");

                                if(distance < 400 && distance > 10){
                                    ivv.get(0).setVisibility(View.GONE);
                                    ivv.get(1).setVisibility(View.GONE);
                                }
                            }
//                            if(iv!=null) {
//                                iv.setX(ball_x);
//                                iv.setY(ball_y);
//                            }
                        }
                    });

                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException ie) {
                        ie.printStackTrace();
                    }
                }
            }
        };
        thr.start();    //thread를 시작
    }

    public void btclick(View v){

        //xml로부터 framelayout을 가져온다.
        FrameLayout fl = (FrameLayout) findViewById(R.id.fl1);

        //framelayout의 폭과 높이를 저장
        frame_width = fl.getWidth();
        frame_height = fl.getHeight();

        //ImageView를 새로 생성
        ivv.add(new ImageView(this));   //ivv=[instance, ...]
        ivv.get(ivv.size()-1).setImageResource(R.drawable.ball);
        fl.addView(ivv.get(ivv.size()-1), 100, 100);

//        iv = new ImageView(this);
//        iv.setImageResource(R.drawable.ball);
//        fl.addView(iv,100,100);

        //생성된 image의 랜덤한 x좌표
        float rand_x = (float)(Math.random()*fl.getWidth()); //0~1까지의 랜덤한 값 * framelayout의 폭
        float rand_y = (float)(Math.random()*fl.getHeight());

        if(rand_x > fl.getWidth()-100) {
            rand_x = rand_x-200;
        }
        if(rand_y > fl.getHeight()-100) {
            rand_y = rand_y-200;
        }

        ivv.get(ivv.size()-1).setX(rand_x);
        ivv.get(ivv.size()-1).setY(rand_y);

//        iv.setX(rand_x);
//        iv.setY(rand_y);

        ball_inc_x1.add((float)Math.random()*4.0f);
        ball_inc_y1.add((float)Math.random()*4.0f);
//        ball_inc_x = (float)Math.random();
//        ball_inc_y = (float)Math.random();

        ball_x1.add(0.0f);
        ball_y1.add(0.0f);

//        // 화면 밑에 메시지를 나타낸다
//        Toast.makeText(this, Math.random()+"", Toast.LENGTH_LONG).show();

    }
}

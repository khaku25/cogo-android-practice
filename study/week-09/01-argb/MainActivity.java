package com.example.a20211103;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<LinearLayout> colorlist = new ArrayList<LinearLayout>();      //colorlist = [instance, instance, ...]

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

//        //XML에서 ViewGroup을 가져온다.
//        LinearLayout linear = (LinearLayout) findViewById(R.id.LL1);
//
//        lineartouch lt = new lineartouch(); //instance
//
//        //linear라는 instance는 매순간 터치가 발생되는지 리스닝을 하고 있다.
//        //만약에 linear에 터치가 발생되면 괄호안에 있는 클래스를 실행시킨다.
//        linear.setOnTouchListener(lt);

        //alpha bar를 터치하였을 경우 이벤트
        smalltouch st = new smalltouch();
        colorlist.add((LinearLayout) findViewById(R.id.sll));   //colorlist = [instance for sll]
        colorlist.add((LinearLayout) findViewById(R.id.redline));   //colorlist = [instance for sll, instance for redline]
        colorlist.add((LinearLayout) findViewById(R.id.greenline));
        colorlist.add((LinearLayout) findViewById(R.id.blueline));
        for(int i=0; i< colorlist.size(); i++) {
            colorlist.get(i).setOnTouchListener(st);    //반복작업 for문
        }

        //LinearLayout sl = (LinearLayout) findViewById(R.id.sll);
        //LinearLayout redline = (LinearLayout) findViewById(R.id.redline);
        //LinearLayout greenline = (LinearLayout) findViewById(R.id.greenline);
        //LinearLayout blueline = (LinearLayout) findViewById(R.id.blueline);

//        //sl.setOnTouchListener(st);
//        colorlist.get(0).setOnTouchListener(st);
//        //redline.setOnTouchListener(st);
//        colorlist.get(1).setOnTouchListener(st);
//        //greenline.setOnTouchListener(st);
//        colorlist.get(2).setOnTouchListener(st);
//        //blueline.setOnTouchListener(st);
//        colorlist.get(3).setOnTouchListener(st);

    }

    int alpha = 0;
    int red = 0;
    int green = 0;
    int blue = 0;

    class smalltouch implements View.OnTouchListener {
        @Override
        public boolean onTouch(View v, MotionEvent ev){ //v==sll==sl
            // v.getId()는 현재 리스닝하고 있는 class(객체)의 id를 뜻한다.
            switch(v.getId()) {
                case R.id.sll : //R.id.sll은 정수로 표현되는 id를 갖는다.
                    //v.getWidth() 는 리스너를 하고 있는 linearlayout의 폭을 나타낸다.
                    alpha = (int) (ev.getX() * 255 / v.getWidth());
                    if (alpha < 0) {
                        alpha = 0;
                    }
                    if (alpha > 255) {
                        alpha = 255;
                    }
                    TextView tv = (TextView) findViewById(R.id.alphatext);
                    tv.setText(alpha+" ");
                    break;
                case R.id.redline : //R.id.redline은 정수로 표현되는 id를 갖는다.
                    red = (int) (ev.getX() * 255 / v.getWidth());
                    if (red < 0) {
                        red = 0;
                    }
                    if (red > 255) {
                        red = 255;
                    }
                    TextView tv1 = (TextView) findViewById(R.id.redtext);
                    tv1.setText(red+" ");
                    break;
                case R.id.greenline: //R.id.redline은 정수로 표현되는 id를 갖는다.
                    green = (int) (ev.getX() * 255 / v.getWidth());
                    if (green < 0) {
                        green = 0;
                    }
                    if (green > 255) {
                        green = 255;
                    }
                    TextView tv2 = (TextView) findViewById(R.id.greentext);
                    tv2.setText(green+" ");
                    break;
                case R.id.blueline: //R.id.redline은 정수로 표현되는 id를 갖는다.
                    blue = (int) (ev.getX() * 255 / v.getWidth());
                    if (blue < 0) {
                        blue = 0;
                    }
                    if (blue > 255) {
                        blue = 255;
                    }
                    TextView tv3 = (TextView) findViewById(R.id.bluetext);
                    tv3.setText(blue+" ");
                    break;
            }
            //XML에 있는 바탕 layout LL1을 가져온다.
            LinearLayout ll1 = (LinearLayout) findViewById(R.id.LL1);
            //ll1의 배경화면을 ARGB를 통하여 실시간으로 변경시킨다.
            ll1.setBackgroundColor(Color.argb(alpha, red, green, blue));

            return true;
        }
    }

    //터치가 발생되었을 시 실행되는 클래스(밑에 있는 폼은 절대 변경시키지 말 것)
    class lineartouch implements View.OnTouchListener {
        @Override
        public boolean onTouch(View v, MotionEvent ev) {  //View는 touch가 발생되었을 때의 대상.
                                                          //MotionEvent는 event의 정보들을 포함하고 있다. (눌렀는지, 긁었는지, 손가락 위치 X,Y좌표)
            //XML에 있는 textView를 가져온다.
            TextView tv1 = (TextView)findViewById(R.id.tv1);

            //XML에 있는 imageview를 가져온다.
            ImageView iv1 = (ImageView)findViewById(R.id.iv1);

            //터치가 발생되었을 때 실행되는 코딩문장
            //ev,getAction은 모션 값을 나타낸다. 모션값 0 : 눌렀을 때, 모션값 1 : 올렸을 때, 모션값 2 : 움직였을 때
            //ev.getX(), ev.getY()는 터치되는 지점의 x,y 좌표 
            tv1.setText(ev.getAction()+" / "+ev.getX()+" / "+ev.getY());

//            if(ev.getAction()==0){
//                iv1.setImageResource(R.drawable.gmail);
//            } else if(ev.getAction()==1){
//                iv1.setImageResource(R.drawable.youtube);
//            } else {
//                iv1.setImageResource(R.drawable.map);
//            }

            switch (ev.getAction()) {
                case 0 :
                    iv1.setImageResource(R.drawable.gmail);
                    break;
                case 1:
                    iv1.setImageResource(R.drawable.youtube);
                    break;
                case 2:
                    iv1.setImageResource(R.drawable.map);
                    break;
            }

            return true;
        }
    }
}

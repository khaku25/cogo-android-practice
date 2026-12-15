package com.example.a20211110;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import org.w3c.dom.Text;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // XML에서 bt1을 가져와서 instance 시킨다
        Button bt1 = (Button) findViewById(R.id.bt1);
        // bttouch를 instance 시킨다
        bttouch btt = new bttouch();
        // bt1에 event를 연결한다
        bt1.setOnTouchListener(btt);

        //XML에서 bt2를 가져와서 instance 시킨다
        Button bt2 = (Button) findViewById(R.id.bt2);
        //btclick을 instance 시킨다
        btclick btc = new btclick();
        //bt2에 event를 연결
        bt2.setOnClickListener(btc);

        //XML에서 bt4를 가져와서 instance 시킨다
        Button bt4 = (Button) findViewById(R.id.bt4);
        longclick lc = new longclick();
        bt4.setOnLongClickListener(lc);

        //XML에서 bt5를 가져와서 instance 시킨다
        Button bt5 = (Button) findViewById(R.id.bt5);
        // class 만들 필요 없이 바로 instance화 하여  onClick을 실행시킨다 => 문장을 줄일 수 있지만 button 하나만 담당할 시에만 사용 가능
        bt5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                TextView tv = (TextView) findViewById(R.id.tv1);
                tv.setText("simple 클릭하였다");
            }
        }) ;

    }

    class longclick implements View.OnLongClickListener{
        @Override
        public boolean onLongClick(View v) {
            //xml에서 있는 textview를 가져온다.
            TextView tv = (TextView) findViewById(R.id.tv1);
            tv.setText("long 클릭하였다");
            return true;
        }
    }

    //xml에서 bt3를 클릭하였을 경우
    // 본 함수는 MainActivity 클래스 안에서 선언되어야 한다.
    public void xmlclick(View v){
        //xml에서 있는 textview를 가져온다.
        TextView tv = (TextView) findViewById(R.id.tv1);
        tv.setText("xml클릭하였다");
    }


    //click 했을 때의 class
    class btclick implements View.OnClickListener {
        @Override
        public void onClick(View v) {
            //xml에서 있는 textview를 가져온다.
            TextView tv = (TextView) findViewById(R.id.tv1);
            tv.setText("클릭하였다");
        }
    }

    //touch 했을 때의 class
    class bttouch implements View.OnTouchListener {
        @Override
        public boolean onTouch(View v, MotionEvent ev){

            // XML에 있는 textview를 가져온다.
            TextView tv = (TextView) findViewById(R.id.tv1);
            switch(ev.getAction()){
                case 0 :
                    tv.setText("눌렀다");
                    break;
                case 1 :
                    tv.setText("올렸다");
                    break;
                case 2 :
                    tv.setText("움직였다");
                    break;
            }
            return true;    //true로 설정하였을 경우 이벤트가 여러번 진행이 가능, false 일 경우 1번만 가능
        }
    }
}

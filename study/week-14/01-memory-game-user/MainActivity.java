package com.example.memorygame;
import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.View;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.ArrayList;
public class MainActivity extends AppCompatActivity {
    ArrayList<TextView> tvarray = new ArrayList<TextView>();
    Handler handle = new Handler(Looper.myLooper());
    String result = "정답: ";
    TextView tv1;
    TextView tv2;
    int tvcount = 0;
    int id = 0;
    float time = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        if (getSupportActionBar() != null) getSupportActionBar().hide();
        getWindow().getInsetsController().hide(android.view.WindowInsets.Type.statusBars());
        TableLayout tl1 = (TableLayout) findViewById(R.id.tl1);
        TextView tv1 = (TextView) findViewById(R.id.tv1);
        TextView tv2 = (TextView) findViewById(R.id.tv2);
        //여기서 TableRow가 들어가야함
        //TableLayout 작성하기
        //이건 5칸에서 보는 것
        ArrayList<Integer> randomarray = randmber();
        ArrayList<TextView> aTextView = new ArrayList<TextView>();
        for(int k=0; k<10;k++) {
            id = randomarray.get(k);
            aTextView.add(new TextView(this));
            aTextView.get(k).setText(id + "");
            aTextView.get(k).setTextSize(50f);
            aTextView.get(k).setBackgroundColor(Color.BLACK);
            aTextView.get(k).setTextColor(Color.WHITE);
            aTextView.get(k).setGravity(Gravity.CENTER);
            aTextView.get(k).setId(id);
            aTextView.get(k).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(tvcount==v.getId()){
                        v.setVisibility(View.INVISIBLE);
                        result = result + v.getId() + " ";
                        tv1.setText(result);
                        tvcount++;
                    }
                }
            });
        }
        //빈칸 작성법
        for(int j=0; j<10;j++) {
            TableRow row1 = new TableRow(this);
            int randi = (int)(Math.random()*5);
            for (int i = 0; i < 5; i++) {
                if (i == randi) {
                    row1.addView(aTextView.get(j), 200, 200);
                }
                else {
                    TextView dummy = new TextView(this);
                    //여러개 뿌리려면 이렇게 지역변수로 해야함.
                    dummy.setText("");
                    row1.addView(dummy, 200, 200);
                }
            }
            tl1.addView(row1);
        }
//10초 있다가 검은색으로 바꿔야함.
        Thread thread = new Thread("BALL") {
            @Override
            //thread하기전에 핸들러 선언해야함
            //THREAD 앞에 이름 필요함
            public void run() {
                //1차 run 안에는 포문이 있음.
                ///1. FOR문
                for (; ; ) {
                    try {
                        Thread.sleep(100);
                    } catch (Exception e) {
                        e.getMessage();
                    }
                    ///2.핸들포스트
                    handle.post(new Runnable() {
                        @Override
                        public void run() {
                            time = time + 0.1f;
                            tv2.setText(time + "");
                            if(time>=10){
                                for(int k=0; k<10;k++) {
                                    aTextView.get(k).setTextColor(Color.BLACK);
                                }
                            }
                        }
                    });//post끝(순서는 },),;) 순서
                }//for문 끝
            }//1차 RUN 끝
        }; //thread끝
        thread.start();
        //thread 끝
    }
    ArrayList<Integer> randmber() {
        ArrayList<Integer> randint = new ArrayList<Integer>();
        boolean flag = false;
        for (; ; ) {
            int num = (int) (Math.random() * 10);
            for (int j = 0; j < randint.size(); j++) {
                if (num == randint.get(j)) {
                    flag = true;
                    break;
                }
            }
            if (flag) {
                flag = false;
                continue;
            }
            randint.add(num);
            if (randint.size() == 10) {
                break;
            }
        }
        return randint;
    }
    /**
     * A native method that is implemented by the 'memorygame' native library,
     * which is packaged with this application.
     */
}

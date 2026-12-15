package com.example.a20211208_2;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        LinearLayout ll1 = (LinearLayout) findViewById(R.id.ll1);

        //Layoutinflater : xml을 view화 시킨다
        LayoutInflater inf = LayoutInflater.from(this);
        View vv = inf.inflate(R.layout.sample, null);
        TextView tt = (TextView) vv.findViewById(R.id.tv1);
        tt.setText("CCC");
        ll1.addView(vv);

        //scrollview 에  view들을 add시킨다
        for(int i=0;i<100;i++){
            Button bt1 = new Button(this);
            bt1.setText(i+"");
            ll1.addView(bt1);
        }
    }
}

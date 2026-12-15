package com.example.a20211208;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main22);

        TextView tv2 = (TextView) findViewById(R.id.tv2);

        Intent intent = getIntent();
        String recieve_text = intent.getStringExtra("text1");

        tv2.setText(recieve_text);

    }
}

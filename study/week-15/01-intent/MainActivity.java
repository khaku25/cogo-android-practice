package com.example.a20211208;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

    }

    // 명시적 intent(새롭게 생성한 activity의 주소를 알고 있을 때 실행)
    public void btclick(View v){

//        //방법 1
//        //intent 클래스를 instance
//        Intent intent = new Intent();
//
//        //상대편 주소를 저장할 instance
//        //ComponentName(패키지, full 주소)
//        ComponentName com1 = new ComponentName("com.example.a20211208", "com.example.a20211208.MainActivity1");
//

//        intent.setComponent(com1);
//
//        //다른 activity를 실행한다
//        startActivity(intent);

        //방법 2
        startActivity(new Intent(this, MainActivity1.class));
    }

    // 암시적 intent(기존에 설치되어 있는 패키지를 실행할 때)
    public void bt2click(View v){
        Intent intent = new Intent();
        intent.setAction(Intent.ACTION_MAIN);
        intent.addCategory(Intent.CATEGORY_APP_MAPS);
        startActivity(intent);

    }

    // 암시적 intent2(새롭게 생성한 activity를 실행할 때)
    public void bt3click(View v){
        Intent intent = new Intent();
        intent.setAction("android.intent.action.MAIN2");
        intent.putExtra("text1", "abcdef");
        startActivity(intent);
    }
}

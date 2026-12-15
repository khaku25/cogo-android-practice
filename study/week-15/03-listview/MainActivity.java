package com.example.a20211208_3;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import java.lang.reflect.Array;
import java.util.ArrayList;

class student{
    String name;
    String number;
}

public class MainActivity extends AppCompatActivity {

    base_ap ba;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ArrayList<student> st = new ArrayList<student>();   // st = [instance, ...]

        for(int i = 0; i<100; i++) {
            st.add(new student());  //st = [intance]
            st.get(i).name = "kim"+i;
            st.get(i).number = i+1+"";
        }

        //base_ap에 st라는 데이터 (100개)를 보낸다
        ba = new base_ap(this, st);

        //ListView를 가져온다
        ListView lv = (ListView) findViewById(R.id.lv1);
        lv.setAdapter(ba);

        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Toast.makeText(MainActivity.this, st.get(i).name+" "+i+" "+l+" ", Toast.LENGTH_SHORT).show();
            }
        });



//        st.add(new student());  //st = [intance]
//        st.get(0).name = "kang";
//        st.get(0).number = "123412";
//
//        st.add(new student());
//        st.get(1).name = "kim";
//        st.get(1).number = "34234";

//        base_ap ba = new base_ap();
//        ba.getCount();
    }

    //add 버튼을 눌렀을경우
    public void btclick(View v){
        ba.add();
    }

}

class base_ap extends BaseAdapter {

    ArrayList<student> data;
    Context this2;

    base_ap(Context this1, ArrayList<student> st1) {
        data = st1;
        this2=this1;
    }

    public void add() { //데이터를 추가한다
        data.add(new student());
        data.get(data.size()-1).name = "last";
        data.get(data.size()-1).number = "00000";
        notifyDataSetChanged(); //데이터를 업데이트
    }


    @Override
    //data의 총 줄수(크기)
    public int getCount() {
        return data.size();
    }

    @Override
    //i번째의 내용을 return
    public student getItem(int i) {
        return data.get(i);
    }

    @Override
    //i번째의 위치를 return
    public long getItemId(int i) {
        return i;
    }

    @Override
    //각 줄을 어떤 형식의 디자인으로 값을 넣어줄 것인지 정의한다
    // adapter를 통하여 data들이 화면에 나타나는데 한줄씩 화면에 나타난다
    // 이때 각 줄은 int i로 보면 될 것이고, View view는 각 줄의 내용이라고 보면 된다
    public View getView(int i, View view, ViewGroup viewGroup) {

        LayoutInflater inflater = LayoutInflater.from(this2);

        View vv = view; //과거에 한번이라도 화면에 나타났을 경우에

//        View repeat_view = view;
        if(vv == null) {   //row가 한번도 화면에 나타나지 않았을 경우
            vv = inflater.inflate(R.layout.row_design, null);
        }


        //디자인을 inflate
        TextView tv1 = (TextView) vv.findViewById(R.id.tv1);
        TextView tv2 = (TextView) vv.findViewById(R.id.tv2);

        tv1.setText(data.get(i).name);
        tv2.setText(data.get(i).number);

        return vv;
    }
}

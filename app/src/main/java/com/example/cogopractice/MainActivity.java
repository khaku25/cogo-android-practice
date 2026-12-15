package com.example.cogopractice;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.Random;

public class MainActivity extends Activity {
    private TableLayout board;
    private TextView status;
    private NumberOrder order;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        board = findViewById(R.id.tlBoard);
        status = findViewById(R.id.tvStatus);
        findViewById(R.id.btnReset).setOnClickListener(v -> newBoard());
        newBoard();
    }

    private void newBoard() {
        order = new NumberOrder(new Random());
        board.removeAllViews();
        int size = Math.round(54 * getResources().getDisplayMetrics().density);
        for (int i = 0; i < 3; i++) {
            TableRow row = new TableRow(this);
            row.setGravity(Gravity.CENTER_HORIZONTAL);
            for (int j = 0; j < 4; j++) {
                int number = order.at(4 * i + j); // 칸 번호와 표시값은 별개
                TextView cell = new TextView(this);
                cell.setGravity(Gravity.CENTER);
                cell.setBackgroundColor(Color.BLACK);
                cell.setTextColor(Color.WHITE);
                cell.setTextSize(22);
                cell.setText(String.valueOf(number)); // setText(int)는 문자열 리소스 ID
                cell.setOnClickListener(v -> {
                    if (order.accept(number)) {
                        v.setVisibility(View.INVISIBLE); // 칸 자리 유지
                        showStatus();
                    }
                });
                TableRow.LayoutParams params = new TableRow.LayoutParams(size, size);
                params.setMargins(2, 2, 2, 2);
                row.addView(cell, params);
            }
            board.addView(row);
        }
        showStatus();
    }

    private void showStatus() {
        status.setText(order.done() ? "완료" : "다음 숫자: " + order.next());
    }
}

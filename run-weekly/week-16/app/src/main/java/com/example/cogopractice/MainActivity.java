package com.example.cogopractice;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public class MainActivity extends Activity {
    TextView status;
    Drawing drawing;
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        status = findViewById(R.id.coordinates);
        FrameLayout surface = findViewById(R.id.surface);
        drawing = new Drawing(this);
        surface.addView(drawing, new FrameLayout.LayoutParams(-1, -1));
        findViewById(R.id.reset).setOnClickListener(v -> {
            drawing.selected = false;
            status.setText("그림판을 눌러 좌표를 확인하세요.");
            drawing.invalidate();
        });
    }
    class Drawing extends View {
        float x, y;
        boolean selected;
        final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        Drawing(Context context) { super(context); paint.setColor(Color.YELLOW); }
        @Override public boolean onTouchEvent(MotionEvent e) {
            if (e.getAction() == MotionEvent.ACTION_DOWN || e.getAction() == MotionEvent.ACTION_MOVE) {
                x = e.getX(); y = e.getY(); selected = true;
                status.setText("x: " + (int)x + " / y: " + (int)y);
                invalidate();
            }
            if (e.getAction() == MotionEvent.ACTION_UP) performClick();
            return true;
        }
        @Override public boolean performClick() { super.performClick(); return true; }
        @Override protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            if (selected) canvas.drawCircle(x, y, 24 * getResources().getDisplayMetrics().density, paint);
        }
    }
}

package com.bgmi;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import java.util.Random;

public class MatrixRainView extends View {
    
    private Paint paint = new Paint();
    private Random random = new Random();
    private int[] drops;
    private char[] chars = "01アイウエオカキクケコサシスセソタチツテトナニヌネノ01".toCharArray();
    private int fontSize = 16;
    private int columns;
    
    public MatrixRainView(Context context, AttributeSet attrs) {
        super(context, attrs);
        paint.setColor(Color.parseColor("#2979FF"));
        paint.setTextSize(fontSize);
        paint.setAntiAlias(true);
    }
    
    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        columns = w / fontSize;
        drops = new int[columns];
        for (int i = 0; i < columns; i++) {
            drops[i] = random.nextInt(h / fontSize);
        }
    }
    
    @Override
    protected void onDraw(Canvas canvas) {
        canvas.drawColor(Color.parseColor("#0A0E27"));
        
        for (int i = 0; i < drops.length; i++) {
            int x = i * fontSize;
            int y = drops[i] * fontSize;
            
            // Bright head
            paint.setColor(Color.parseColor("#2979FF"));
            paint.setAlpha(255);
            canvas.drawText(String.valueOf(chars[random.nextInt(chars.length)]), x, y, paint);
            
            // Fading trail
            paint.setAlpha(80);
            canvas.drawText(String.valueOf(chars[random.nextInt(chars.length)]), x, y - fontSize, paint);
            paint.setAlpha(30);
            canvas.drawText(String.valueOf(chars[random.nextInt(chars.length)]), x, y - fontSize * 2, paint);
            
            if (y > getHeight() && random.nextInt(100) > 97) {
                drops[i] = 0;
            }
            drops[i]++;
        }
        
        postInvalidateDelayed(50);
    }
}
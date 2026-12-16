package com.dkzyt.external;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.graphics.Color;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
public class MainActivity extends Activity {
    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout page = new LinearLayout(this); page.setOrientation(1); page.setPadding(dp(24),dp(32),dp(24),dp(24)); page.setBackgroundColor(Color.rgb(12,10,14));
        TextView title = new TextView(this); title.setText("DKZYT / NATIVE PRO"); title.setTextColor(Color.WHITE); title.setTextSize(24); page.addView(title);
        TextView status = new TextView(this); status.setText(NativeBridge.status()); status.setTextColor(Color.rgb(255,70,95)); status.setPadding(0,dp(20),0,dp(20)); page.addView(status);
        Button start = new Button(this); start.setText("ATIVAR MENU FLUTUANTE"); start.setOnClickListener(v -> { if (!Settings.canDrawOverlays(this)) { startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:"+getPackageName()))); return; } startService(new Intent(this,OverlayService.class)); finish(); }); page.addView(start);
        Button config = new Button(this); config.setText("CONFIGURAÇÕES"); config.setOnClickListener(v -> startActivity(new Intent(this,ConfigActivity.class))); page.addView(config);
        TextView note = new TextView(this); note.setText("
Demonstração gráfica com dados fictícios. Não lê nem altera memória de jogos ou processos de terceiros."); note.setTextColor(Color.GRAY); page.addView(note); setContentView(page);
    }
}

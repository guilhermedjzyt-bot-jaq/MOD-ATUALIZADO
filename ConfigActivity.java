package com.dkzyt.external;
import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.graphics.Color;
import android.widget.*;
public class ConfigActivity extends Activity {
    private int dp(float v) { return (int)(v*getResources().getDisplayMetrics().density+0.5f); }
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state); SharedPreferences prefs=getSharedPreferences("dkzyt_config",MODE_PRIVATE);
        LinearLayout root=new LinearLayout(this); root.setOrientation(1); root.setPadding(dp(22),dp(28),dp(22),dp(20)); root.setBackgroundColor(Color.rgb(15,12,17));
        TextView title=new TextView(this); title.setText("DKZYT • CONFIGURAÇÕES"); title.setTextColor(Color.WHITE); title.setTextSize(21); root.addView(title);
        TextView label=new TextView(this); label.setText("Cor principal em HEX (ex.: #FF1744)"); label.setTextColor(Color.LTGRAY); label.setPadding(0,dp(20),0,dp(8)); root.addView(label);
        EditText color=new EditText(this); color.setSingleLine(true); color.setTextColor(Color.WHITE); color.setText(prefs.getString("accent","#FF1744")); root.addView(color);
        Button save=new Button(this); save.setText("SALVAR"); save.setOnClickListener(v->{ try { Color.parseColor(color.getText().toString().trim()); prefs.edit().putString("accent",color.getText().toString().trim()).apply(); Toast.makeText(this,"Salvo",Toast.LENGTH_SHORT).show(); } catch(IllegalArgumentException e){ Toast.makeText(this,"HEX inválido",Toast.LENGTH_SHORT).show(); } }); root.addView(save); setContentView(root);
    }
}

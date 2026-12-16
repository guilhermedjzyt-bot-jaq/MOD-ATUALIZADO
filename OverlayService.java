package com.dkzyt.external;
import android.app.Service;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.IBinder;
import android.view.*;
import android.widget.*;
public class OverlayService extends Service {
    private WindowManager wm; private View root; private LinearLayout menu; private boolean opened=false;
    private int dp(float v){return (int)(v*getResources().getDisplayMetrics().density+0.5f);}
    private GradientDrawable bg(int c){GradientDrawable d=new GradientDrawable();d.setColor(c);d.setCornerRadius(dp(14));d.setStroke(dp(1),Color.rgb(210,30,65));return d;}
    @Override public void onCreate(){super.onCreate();wm=(WindowManager)getSystemService(WINDOW_SERVICE);createOverlay();}
    private void createOverlay(){
        LinearLayout panel=new LinearLayout(this);panel.setOrientation(1);panel.setPadding(dp(8),dp(8),dp(8),dp(8));panel.setBackground(bg(Color.rgb(19,14,22)));
        Button toggle=new Button(this);toggle.setText("DK");toggle.setTextColor(Color.WHITE);toggle.setBackground(bg(Color.rgb(205,20,55)));panel.addView(toggle,new LinearLayout.LayoutParams(dp(64),dp(52)));
        menu=new LinearLayout(this);menu.setOrientation(1);menu.setVisibility(View.GONE);
        TextView heading=new TextView(this);heading.setText("DKZYT EXTERNAL • DEMO");heading.setTextColor(Color.WHITE);heading.setGravity(Gravity.CENTER);menu.addView(heading);
        Button demo=new Button(this);demo.setText("Abrir ESP fictício");demo.setOnClickListener(v->{Intent i=new Intent(this,DemoOverlayActivity.class);i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);startActivity(i);});menu.addView(demo);
        Button cfg=new Button(this);cfg.setText("Configurações");cfg.setOnClickListener(v->{Intent i=new Intent(this,ConfigActivity.class);i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);startActivity(i);});menu.addView(cfg);
        Button stop=new Button(this);stop.setText("Encerrar overlay");stop.setOnClickListener(v->stopSelf());menu.addView(stop);panel.addView(menu);
        toggle.setOnClickListener(v->{opened=!opened;menu.setVisibility(opened?View.VISIBLE:View.GONE);});root=panel;
        int type=Build.VERSION.SDK_INT>=26?WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY:WindowManager.LayoutParams.TYPE_PHONE;
        WindowManager.LayoutParams p=new WindowManager.LayoutParams(dp(220),WindowManager.LayoutParams.WRAP_CONTENT,type,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE|WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,PixelFormat.TRANSLUCENT);p.gravity=Gravity.TOP|Gravity.START;p.x=dp(16);p.y=dp(100);
        try{wm.addView(root,p);}catch(Exception e){stopSelf();}
    }
    @Override public int onStartCommand(Intent i,int f,int id){return START_NOT_STICKY;}
    @Override public void onDestroy(){try{if(wm!=null&&root!=null)wm.removeView(root);}catch(Exception ignored){}root=null;super.onDestroy();}
    @Override public IBinder onBind(Intent i){return null;}
}

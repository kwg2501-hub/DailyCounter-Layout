package com.dailycounter.app;
import android.app.*;import android.appwidget.*;import android.content.*;import android.os.*;import android.widget.*;import android.graphics.*;import java.time.*;
public class CounterWidget extends AppWidgetProvider {
 static void refresh(Context c){AppWidgetManager m=AppWidgetManager.getInstance(c);for(int id:m.getAppWidgetIds(new ComponentName(c,CounterWidget.class)))render(c,m,id);}
 static Bitmap number(Context c,String value,int w,int h){
  float density=c.getResources().getDisplayMetrics().density;
  float scale=Math.min(density,Math.min(640f/w,640f/h));
  int width=Math.max(1,Math.round(w*scale)),height=Math.max(1,Math.round(h*scale));
  Bitmap bitmap=Bitmap.createBitmap(width,height,Bitmap.Config.ARGB_8888);
  Canvas canvas=new Canvas(bitmap);Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
  paint.setColor(Color.WHITE);paint.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));
  paint.setTextSize(Math.min(height*.62f,width*.65f));
  Rect bounds=new Rect();paint.getTextBounds(value,0,value.length(),bounds);
  float factor=Math.min(1f,Math.min(width*.84f/Math.max(1,bounds.width()),height*.66f/Math.max(1,bounds.height())));
  paint.setTextSize(paint.getTextSize()*factor);paint.getTextBounds(value,0,value.length(),bounds);
  canvas.drawText(value,width/2f-(bounds.left+bounds.right)/2f,height/2f-(bounds.top+bounds.bottom)/2f,paint);
  return bitmap;
 }
 static void render(Context c,AppWidgetManager m,int id){
  RemoteViews r=new RemoteViews(c.getPackageName(),R.layout.widget);String value;try(Store s=new Store(c)){value=""+s.count(LocalDate.now());}
  Bundle b=m.getAppWidgetOptions(id);int h=Math.max(1,b.getInt(AppWidgetManager.OPTION_APPWIDGET_MIN_HEIGHT,60)),w=Math.max(1,b.getInt(AppWidgetManager.OPTION_APPWIDGET_MIN_WIDTH,110));
  r.setImageViewBitmap(R.id.count,number(c,value,w,h));r.setContentDescription(R.id.count,value+"회, 누르면 1 증가");
  for(String a:new String[]{"ADD","UNDO"}){Intent i=new Intent(c,CounterWidget.class).setAction(a);PendingIntent p=PendingIntent.getBroadcast(c,a.equals("ADD")?1:2,i,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);if(a.equals("ADD")){r.setOnClickPendingIntent(R.id.root,p);r.setOnClickPendingIntent(R.id.count,p);}else r.setOnClickPendingIntent(R.id.minus,p);}m.updateAppWidget(id,r);
 }
 public void onUpdate(Context c,AppWidgetManager m,int[] ids){refresh(c);schedule(c);} public void onAppWidgetOptionsChanged(Context c,AppWidgetManager m,int id,Bundle b){render(c,m,id);}
 static void schedule(Context c){Intent i=new Intent(c,CounterWidget.class).setAction("MIDNIGHT");PendingIntent p=PendingIntent.getBroadcast(c,3,i,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);long t=LocalDate.now().plusDays(1).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();((AlarmManager)c.getSystemService(Context.ALARM_SERVICE)).setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,t,p);}
 public void onReceive(Context c,Intent i){super.onReceive(c,i);String a=i.getAction();if("ADD".equals(a)||"UNDO".equals(a)){try(Store s=new Store(c)){if("ADD".equals(a))s.add();else s.undo();}}refresh(c);schedule(c);}
}

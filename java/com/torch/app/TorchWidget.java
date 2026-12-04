/*
 * Copyright (c) 2026 Abdelrahman A. Saeed. All rights reserved.
 * Ownership marker: ABDO-OWN-torch-flashlight-2026
 * Copying, modification or redistribution without the owner's personal
 * permission, marked with the ownership marker above, is not permitted.
 */
package com.torch.app;
import android.app.PendingIntent;
import android.appwidget.*;
import android.content.*;
import android.graphics.*;
import android.os.Bundle;
import android.widget.RemoteViews;
public class TorchWidget extends AppWidgetProvider {

    /** Ownership marker: ABDO-OWN-torch-flashlight-2026 */
    public static final String OWNER_MARK = "ABDO-OWN-torch-flashlight-2026";

  public static final String ACTION = "com.torch.app.TOGGLE";
  static void render(Context c, AppWidgetManager m, int id) {
    SharedPreferences p = Torch.prefs(c);
    boolean on = p.getBoolean("on", false);
    int shape = p.getInt("shape", 0);
    float d = c.getResources().getDisplayMetrics().density;
    Bundle o = m.getAppWidgetOptions(id);
    int w = o.getInt(AppWidgetManager.OPTION_APPWIDGET_MIN_WIDTH, 60);
    int h = o.getInt(AppWidgetManager.OPTION_APPWIDGET_MIN_HEIGHT, 60);
    int px = Math.round(Math.min(w, h) * d);
    px = Math.max(96, Math.min(px, 360));
    Bitmap b = Bitmap.createBitmap(px, px, Bitmap.Config.ARGB_8888);
    Canvas cv = new Canvas(b);
    float r = px / 2f;
    Shapes.draw(cv, shape, r, r, r, on ? 0xFFFFB300 : 0xFF252B36, on ? 0xFFFFE082 : 0xFF3A4150, px * 0.02f, 1, on ? 0xFF1A1405 : 0xFF9AA3B2, 0, 0);
    RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.widget);
    v.setImageViewBitmap(R.id.btn, b);
    Intent i = new Intent(c, TorchWidget.class).setAction(ACTION);
    v.setOnClickPendingIntent(R.id.btn, PendingIntent.getBroadcast(c, 0, i, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE));
    m.updateAppWidget(id, v);
  }
  public static void updateAll(Context c) {
    AppWidgetManager m = AppWidgetManager.getInstance(c);
    for (int id : m.getAppWidgetIds(new ComponentName(c, TorchWidget.class))) render(c, m, id);
  }
  @Override public void onUpdate(Context c, AppWidgetManager m, int[] ids) { for (int id : ids) render(c, m, id); }
  @Override public void onAppWidgetOptionsChanged(Context c, AppWidgetManager m, int id, Bundle o) { render(c, m, id); }
  @Override public void onReceive(Context c, Intent i) {
    if (ACTION.equals(i.getAction())) {
      boolean on = Torch.prefs(c).getBoolean("on", false);
      Torch.set(c, !on);
      updateAll(c);
    } else super.onReceive(c, i);
  }
}

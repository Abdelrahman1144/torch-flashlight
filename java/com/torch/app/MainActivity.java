/*
 * Copyright (c) 2026 Abdelrahman A. Saeed. All rights reserved.
 * Ownership marker: ABDO-OWN-torch-flashlight-2026
 * Copying, modification or redistribution without the owner's personal
 * permission, marked with the ownership marker above, is not permitted.
 */
package com.torch.app;
import android.app.Activity;
import android.content.*;
import android.content.pm.PackageManager;
import android.graphics.*;
import android.hardware.camera2.CameraManager;
import android.os.*;
import android.view.*;
import android.widget.*;
public class MainActivity extends Activity {

    /** Ownership marker: ABDO-OWN-torch-flashlight-2026 */
    public static final String OWNER_MARK = "ABDO-OWN-torch-flashlight-2026";

  boolean on;
  Btn big; TextView state; LinearLayout root;
  Chip[] shapeChips = new Chip[6], iconChips = new Chip[6];
  CameraManager cm; CameraManager.TorchCallback cb; Handler h = new Handler();
  int dp(float v) { return Math.round(v * getResources().getDisplayMetrics().density); }

  class Btn extends View {
    Btn(Context c) { super(c); setLayerType(LAYER_TYPE_SOFTWARE, null); }
    @Override protected void onDraw(Canvas c) {
      float r = Math.min(getWidth(), getHeight()) / 2f;
      int s = Torch.prefs(getContext()).getInt("shape", 0);
      Shapes.draw(c, s, getWidth()/2f, getHeight()/2f, r, on ? 0xFFFFB300 : 0xFF252B36, on ? 0xFFFFE082 : 0xFF3A4150, dp(2), 1, on ? 0xFF1A1405 : 0xFF9AA3B2, on ? dp(26) : 0, 0xFFFFB300);
    }
  }
  class Chip extends View {
    int shape; boolean icon, sel;
    Chip(Context c, int s, boolean icon) { super(c); shape = s; this.icon = icon; }
    @Override protected void onDraw(Canvas c) {
      float r = Math.min(getWidth(), getHeight()) / 2f - dp(2);
      Shapes.draw(c, shape, getWidth()/2f, getHeight()/2f, r, icon ? 0xFF181C24 : 0xFF252B36, sel ? 0xFFFFB300 : 0xFF3A4150, sel ? dp(3) : dp(1.5f), icon ? 2 : 1, icon ? 0xFFFFB300 : 0xFF9AA3B2, 0, 0);
    }
  }
  TextView label(String t, int color, float size) {
    TextView v = new TextView(this); v.setText(t); v.setTextColor(color); v.setTextSize(size); v.setGravity(Gravity.CENTER); return v;
  }
  LinearLayout row(Chip[] arr, boolean icon) {
    LinearLayout r = new LinearLayout(this); r.setOrientation(LinearLayout.HORIZONTAL);
    for (int i = 0; i < 6; i++) {
      final int idx = i;
      Chip c = new Chip(this, i, icon); arr[i] = c;
      LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, dp(48), 1); lp.setMargins(dp(3), 0, dp(3), 0);
      r.addView(c, lp);
      c.setContentDescription(Shapes.NAMES[i]);
      c.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { choose(idx, icon0(v)); } });
    }
    return r;
  }
  boolean icon0(View v) { return ((Chip) v).icon; }
  void choose(int idx, boolean icon) {
    SharedPreferences p = Torch.prefs(this);
    if (icon) {
      p.edit().putInt("icon", idx).commit();
      applyIcon(idx);
      Toast.makeText(this, "App icon: " + Shapes.NAMES[idx] + " (launcher may take a moment)", Toast.LENGTH_SHORT).show();
    } else {
      p.edit().putInt("shape", idx).commit();
      TorchWidget.updateAll(this);
    }
    ui();
  }
  void applyIcon(int idx) {
    PackageManager pm = getPackageManager();
    for (int i = 0; i < 6; i++) if (i == idx) pm.setComponentEnabledSetting(new ComponentName(this, "com.torch.app.Alias" + i), PackageManager.COMPONENT_ENABLED_STATE_ENABLED, PackageManager.DONT_KILL_APP);
    for (int i = 0; i < 6; i++) if (i != idx) pm.setComponentEnabledSetting(new ComponentName(this, "com.torch.app.Alias" + i), PackageManager.COMPONENT_ENABLED_STATE_DISABLED, PackageManager.DONT_KILL_APP);
  }
  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    cm = (CameraManager) getSystemService(CAMERA_SERVICE);
    ScrollView sv = new ScrollView(this); sv.setFillViewport(true);
    root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setGravity(Gravity.CENTER_HORIZONTAL);
    root.setPadding(dp(20), dp(40), dp(20), dp(28));
    TextView title = label("TORCH", 0xFFE5E7EB, 20); title.setLetterSpacing(0.3f); root.addView(title);
    big = new Btn(this);
    LinearLayout.LayoutParams bl = new LinearLayout.LayoutParams(dp(220), dp(220)); bl.setMargins(0, dp(40), 0, dp(20));
    root.addView(big, bl);
    big.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { toggle(); } });
    state = label("OFF", 0xFF6B7280, 18); state.setLetterSpacing(0.2f); root.addView(state);
    LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1, 0, 1); root.addView(new View(this), sp);
    TextView t1 = label("BUTTON & WIDGET SHAPE", 0xFF9AA3B2, 12); t1.setPadding(0, dp(24), 0, dp(10)); root.addView(t1);
    root.addView(row(shapeChips, false));
    TextView t2 = label("APP ICON SHAPE", 0xFF9AA3B2, 12); t2.setPadding(0, dp(22), 0, dp(10)); root.addView(t2);
    root.addView(row(iconChips, true));
    sv.addView(root, new FrameLayout.LayoutParams(-1, -1));
    setContentView(sv);
    getWindow().setStatusBarColor(0xFF0E1116); getWindow().setNavigationBarColor(0xFF0E1116);
    cb = new CameraManager.TorchCallback() {
      @Override public void onTorchModeChanged(String id, boolean enabled) {
        if (id.equals(Torch.camId(MainActivity.this))) { on = enabled; Torch.prefs(MainActivity.this).edit().putBoolean("on", enabled).commit(); ui(); TorchWidget.updateAll(MainActivity.this); }
      }
    };
    ui();
  }
  void toggle() {
    if (!Torch.set(this, !on)) { state.setText("FLASH UNAVAILABLE"); return; }
    on = !on; ui(); TorchWidget.updateAll(this);
  }
  void ui() {
    int bg = on ? 0xFF3B2A00 : 0xFF0E1116;
    root.setBackgroundColor(bg);
    ((View) root.getParent()).setBackgroundColor(bg);
    getWindow().setStatusBarColor(bg); getWindow().setNavigationBarColor(bg);
    state.setText(on ? "ON" : "OFF"); state.setTextColor(on ? 0xFFFFF3C4 : 0xFF6B7280);
    SharedPreferences p = Torch.prefs(this);
    int s = p.getInt("shape", 0), ic = p.getInt("icon", 1);
    for (int i = 0; i < 6; i++) { shapeChips[i].sel = i == s; iconChips[i].sel = i == ic; shapeChips[i].invalidate(); iconChips[i].invalidate(); }
    big.invalidate();
  }
  @Override protected void onStart() { super.onStart(); cm.registerTorchCallback(cb, h); }
  @Override protected void onStop() { super.onStop(); cm.unregisterTorchCallback(cb); }
}

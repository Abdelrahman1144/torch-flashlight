/*
 * Copyright (c) 2026 Abdelrahman A. Saeed. All rights reserved.
 * Ownership marker: ABDO-OWN-torch-flashlight-2026
 * Copying, modification or redistribution without the owner's personal
 * permission, marked with the ownership marker above, is not permitted.
 */
package com.torch.app;
import android.graphics.*;
public class Shapes {

    /** Ownership marker: ABDO-OWN-torch-flashlight-2026 */
    public static final String OWNER_MARK = "ABDO-OWN-torch-flashlight-2026";

  public static final String[] NAMES = {"Circle","Squircle","Square","Hexagon","Flower","Rounded diamond"};
  static float[] unit(int s, double t) {
    double c = Math.cos(t), sn = Math.sin(t);
    switch (s) {
      case 0: return new float[]{(float)c,(float)sn};
      case 1: return se(c,sn,4);
      case 2: return se(c,sn,9);
      case 3: {
        double m = ((t % (Math.PI/3)) + Math.PI/3) % (Math.PI/3);
        double r = Math.cos(Math.PI/6)/Math.cos(m - Math.PI/6);
        return new float[]{(float)(r*c),(float)(r*sn)};
      }
      case 4: { double r = (1+0.11*Math.cos(8*t))/1.11; return new float[]{(float)(r*c),(float)(r*sn)}; }
      default: return se(c, sn, 1.25); // rounded diamond (superellipse, n=1.25)
    }
  }
  static float[] se(double c, double s, double n) {
    double x = Math.signum(c)*Math.pow(Math.abs(c), 2/n), y = Math.signum(s)*Math.pow(Math.abs(s), 2/n);
    return new float[]{(float)x,(float)y};
  }
  public static Path path(int s, float cx, float cy, float r) {
    Path p = new Path();
    int N = 180;
    for (int i = 0; i < N; i++) {
      double t = 2*Math.PI*i/N;
      float[] u = unit(s, t);
      float x = cx + r*u[0], y = cy + r*u[1];
      if (i == 0) p.moveTo(x,y); else p.lineTo(x,y);
    }
    p.close();
    return p;
  }
  /** glyph: 0 none, 1 power, 2 flashlight */
  public static void draw(Canvas c, int s, float cx, float cy, float r, int fill, int stroke, float sw, int glyph, int gcolor, float glow, int glowColor) {
    Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
    Path path = path(s, cx, cy, r - sw/2 - glow);
    p.setStyle(Paint.Style.FILL); p.setColor(fill);
    if (glow > 0) p.setShadowLayer(glow, 0, 0, glowColor);
    c.drawPath(path, p);
    p.clearShadowLayer();
    if (sw > 0) { p.setStyle(Paint.Style.STROKE); p.setStrokeWidth(sw); p.setColor(stroke); c.drawPath(path, p); }
    float g = r * 0.42f;
    p.setColor(gcolor);
    if (glyph == 1) {
      p.setStyle(Paint.Style.STROKE); p.setStrokeWidth(Math.max(2f, g*0.2f)); p.setStrokeCap(Paint.Cap.ROUND);
      RectF o = new RectF(cx-g, cy-g, cx+g, cy+g);
      c.drawArc(o, -60, 300, false, p);
      c.drawLine(cx, cy-g*1.05f, cx, cy-g*0.05f, p);
    } else if (glyph == 2) {
      p.setStyle(Paint.Style.FILL);
      Path f = new Path();
      f.moveTo(cx-g*0.55f, cy-g*0.9f); f.lineTo(cx+g*0.55f, cy-g*0.9f); f.lineTo(cx+g*0.32f, cy-g*0.35f); f.lineTo(cx-g*0.32f, cy-g*0.35f); f.close();
      f.moveTo(cx-g*0.32f, cy-g*0.28f); f.lineTo(cx+g*0.32f, cy-g*0.28f); f.lineTo(cx+g*0.32f, cy+g*0.9f); f.lineTo(cx-g*0.32f, cy+g*0.9f); f.close();
      c.drawPath(f, p);
      p.setColor(fill);
      c.drawRect(cx-g*0.1f, cy-g*0.05f, cx+g*0.1f, cy+g*0.3f, p);
    }
  }
}

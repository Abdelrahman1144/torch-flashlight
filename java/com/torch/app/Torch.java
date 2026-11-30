package com.torch.app;
import android.content.*;
import android.hardware.camera2.*;
public class Torch {
  public static SharedPreferences prefs(Context c) { return c.getSharedPreferences("torch", 0); }
  public static String camId(Context c) {
    try {
      CameraManager m = (CameraManager) c.getSystemService(Context.CAMERA_SERVICE);
      for (String id : m.getCameraIdList()) {
        CameraCharacteristics ch = m.getCameraCharacteristics(id);
        Boolean f = ch.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        Integer l = ch.get(CameraCharacteristics.LENS_FACING);
        if (f != null && f && l != null && l == CameraCharacteristics.LENS_FACING_BACK) return id;
      }
    } catch (Exception e) {}
    return null;
  }
  public static boolean set(Context c, boolean on) {
    try {
      String id = camId(c);
      if (id == null) return false;
      ((CameraManager) c.getSystemService(Context.CAMERA_SERVICE)).setTorchMode(id, on);
      prefs(c).edit().putBoolean("on", on).commit();
      return true;
    } catch (Exception e) { return false; }
  }
}

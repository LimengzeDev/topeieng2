package com.tpln.player.ali.constants;

public class Config {
   public static final boolean DLAN_DEBUG = true;
   public static String DLNA_URL;
   public static final long REQUEST_GET_INFO_INTERVAL = 2000L;
   private static Config mInstance;
   private boolean hasRelTimePosCallback;

   public static Config getInstance() {
      return null;
   }

   public boolean getHasRelTimePosCallback() {
      return false;
   }

   public void setHasRelTimePosCallback(boolean var1) {
   }
}

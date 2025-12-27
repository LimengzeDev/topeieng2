package com.tpln.player.ali.view.interfaces;

import com.tpln.player.ali.utils.AliyunScreenMode;

public interface ViewAction {
   void hide(ViewAction.HideType var1);

   void reset();

   void setScreenModeStatus(AliyunScreenMode var1);

   void show();

   public static enum HideType {
      End,
      Normal;
      private static final ViewAction.HideType[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         ViewAction.HideType var0 = new ViewAction.HideType();
         Normal = var0;
         ViewAction.HideType var1 = new ViewAction.HideType();
         End = var1;
         $VALUES = new ViewAction.HideType[]{var0, var1};
      }
   }
}

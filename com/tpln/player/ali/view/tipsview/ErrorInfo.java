package com.tpln.player.ali.view.tipsview;

public enum ErrorInfo {
   Normal,
   ServerRequestError,
   ServerResponseError,
   UnConnectInternet;
   private static final ErrorInfo[] $VALUES;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      ErrorInfo var3 = new ErrorInfo();
      Normal = var3;
      ErrorInfo var1 = new ErrorInfo();
      UnConnectInternet = var1;
      ErrorInfo var0 = new ErrorInfo();
      ServerResponseError = var0;
      ErrorInfo var2 = new ErrorInfo();
      ServerRequestError = var2;
      $VALUES = new ErrorInfo[]{var3, var1, var0, var2};
   }
}

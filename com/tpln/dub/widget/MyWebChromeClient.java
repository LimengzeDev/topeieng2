package com.tpln.dub.widget;

import android.content.Context;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

public class MyWebChromeClient extends WebChromeClient {
   private final String TAG;
   private Context context;

   public MyWebChromeClient() {
   }

   public MyWebChromeClient(Context var1) {
   }

   public void onConsoleMessage(String var1, int var2, String var3) {
   }

   public boolean onJsAlert(WebView var1, String var2, String var3, JsResult var4) {
      return false;
   }

   public void onProgressChanged(WebView var1, int var2) {
   }
}

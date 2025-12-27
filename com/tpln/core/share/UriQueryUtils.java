package com.tpln.core.share

import android.content.Context
import android.net.Uri
import java.util.ArrayList
import kotlin.jvm.internal.Intrinsics

object UriQueryUtils private constructor() {
   @JvmStatic
   public UriQueryUtils INSTANCE = new UriQueryUtils();

   private final val TPLN_URI_LIST: MutableList<String>

   @JvmStatic
   fun {
      var var0: ArrayList = new ArrayList();
      var0.add("com.tpln.clauncher");
      var0.add("com.ReadApp.client");
      var0.add("com.tpln.ichinese");
      var0.add("com.tpln.textwins");
      var0.add("com.tpln.french");
      TPLN_URI_LIST = var0;
   }


   public fun getSelfUri(context: Context): Uri {
      Intrinsics.g(var1, "context");
      var var2: StringBuilder = new StringBuilder();
      var2.append("content://");
      var2.append(var1.getPackageName());
      var2.append(".provider/tpln_shared_data");
      var var3: Uri = Uri.parse(var2.toString());
      Intrinsics.f(var3, "parse(\"content://${conte…ovider/tpln_shared_data\")");
      return var3;
   }

   public fun getUsefulUri(pos: Int): Uri {
      var var2: StringBuilder = new StringBuilder();
      var2.append("content://");
      var2.append(TPLN_URI_LIST.get(var1));
      var2.append(".provider/tpln_shared_data");
      var var3: Uri = Uri.parse(var2.toString());
      Intrinsics.f(var3, "parse(uri)");
      return var3;
   }
}

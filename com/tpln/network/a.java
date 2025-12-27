package com.tpln.network;

import com.alibaba.sdk.android.httpdns.CacheTtlChanger;
import com.alibaba.sdk.android.httpdns.RequestIpType;

// $VF: synthetic class
public final class a implements CacheTtlChanger {
   public static final a a = new a();

   public final int changeCacheTtl(String var1, RequestIpType var2, int var3) {
      return AliyunDnsResolver.a(var1, var2, var3);
   }
}

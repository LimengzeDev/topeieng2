package com.tpln.core.utils.net

import android.annotation.SuppressLint
import android.app.Application
import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.NetworkInfo
import android.net.NetworkInfo.State
import android.net.wifi.WifiManager
import android.os.Build.VERSION
import android.text.TextUtils
import android.text.format.Formatter
import androidx.annotation.RequiresPermission
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import java.net.InetAddress
import java.net.InterfaceAddress
import java.net.NetworkInterface
import java.net.SocketException
import java.net.UnknownHostException
import java.util.Enumeration
import java.util.LinkedList
import java.util.Locale
import java.util.Objects
import kotlin.jvm.internal.Intrinsics

public fun getBroadcastIpAddress(): String? {
   var var10000: SocketException;
   label63: {
      var var2: Enumeration;
      try {
         var2 = NetworkInterface.getNetworkInterfaces();
      } catch (SocketException var9) {
         var10000 = var9;
         break label63;
      }

      label62:
      while (true) {
         var var3: NetworkInterface;
         try {
            do {
               if (!var2.hasMoreElements()) {
                  return "";
               }

               var3 = var2.nextElement() as NetworkInterface;
            } while (!var3.isUp() || var3.isLoopback());
         } catch (SocketException var10) {
            var10000 = var10;
            break;
         }

         try {
            var12 = var3.getInterfaceAddresses();
         } catch (SocketException var8) {
            var10000 = var8;
            break;
         }

         var var0: Int = 0;

         var var1: Int;
         try {
            var1 = var12.size();
         } catch (SocketException var7) {
            var10000 = var7;
            break;
         }

         while (var0 < var1) {
            var var4: InetAddress;
            try {
               var4 = (var12.get(var0) as InterfaceAddress).getBroadcast();
            } catch (SocketException var6) {
               var10000 = var6;
               break label62;
            }

            if (var4 != null) {
               try {
                  return var4.getHostAddress();
               } catch (SocketException var5) {
                  var10000 = var5;
                  break label62;
               }
            }

            var0++;
         }
      }
   }

   var10000.printStackTrace();
   return "";
}

@RequiresPermission("android.permission.INTERNET")
public fun getDomainAddress(domain: String?): String? {
   try {
      var var3: InetAddress = InetAddress.getByName(var0);
      Intrinsics.f(var3, "getByName(domain)");
      var0 = var3.getHostAddress();
   } catch (UnknownHostException var1) {
      var1.printStackTrace();
      var0 = "";
   }

   return var0;
}

@RequiresPermission("android.permission.ACCESS_WIFI_STATE")
public fun getGatewayByWifi(): String? {
   var var0: Application = AppManagerKt.getApplication();
   var var1: Any;
   if (var0 != null) {
      var1 = var0.getSystemService("wifi");
   } else {
      var1 = null;
   }

   return if (var1 as WifiManager == null) "" else Formatter.formatIpAddress((var1 as WifiManager).getDhcpInfo().gateway);
}

@RequiresPermission("android.permission.INTERNET")
public fun getIPAddress(useIPv4: Boolean): String {
   var var10000: SocketException;
   label107: {
      var var2: LinkedList;
      var var3: Enumeration;
      try {
         var3 = NetworkInterface.getNetworkInterfaces();
         var2 = new LinkedList();
      } catch (SocketException var12) {
         var10000 = var12;
         break label107;
      }

      label106:
      while (true) {
         label103:
         while (true) {
            var var4: NetworkInterface;
            try {
               do {
                  if (!var3.hasMoreElements()) {
                     break label103;
                  }

                  var4 = var3.nextElement() as NetworkInterface;
               } while (!var4.isUp() || var4.isLoopback());
            } catch (SocketException var14) {
               var10000 = var14;
               break label106;
            }

            try {
               var24 = var4.getInetAddresses();
            } catch (SocketException var11) {
               var10000 = var11;
               break label106;
            }

            while (true) {
               try {
                  if (!var24.hasMoreElements()) {
                     break;
                  }

                  var2.addFirst(var24.nextElement());
               } catch (SocketException var13) {
                  var10000 = var13;
                  break label106;
               }
            }
         }

         try {
            var16 = var2.iterator();
         } catch (SocketException var9) {
            var10000 = var9;
            break;
         }

         while (true) {
            var var1: Boolean;
            label78: {
               label77: {
                  try {
                     while (true) {
                        if (!var16.hasNext()) {
                           return "";
                        }

                        var var21: InetAddress = var16.next() as InetAddress;
                        if (!var21.isLoopbackAddress()) {
                           var22 = var21.getHostAddress();
                           Intrinsics.f(var22, "hostAddress");
                           if (StringsKt.b0(var22, ':', 0, false, 6, null) < 0) {
                              break label77;
                           }
                           break;
                        }
                     }
                  } catch (SocketException var10) {
                     var10000 = var10;
                     break label106;
                  }

                  var1 = 0;
                  break label78;
               }

               var1 = 1;
            }

            if (var0) {
               if (var1) {
                  return var22;
               }
            } else if (!var1) {
               try {
                  var1 = StringsKt.b0(var22, '%', 0, false, 6, null);
               } catch (SocketException var8) {
                  var10000 = var8;
                  break label106;
               }

               var var18: java.lang.String;
               if (var1 < 0) {
                  try {
                     var var17: Locale = Locale.ROOT;
                     Intrinsics.f(Locale.ROOT, "ROOT");
                     var18 = var22.toUpperCase(var17);
                     Intrinsics.f(var18, "this as java.lang.String).toUpperCase(locale)");
                  } catch (SocketException var7) {
                     var10000 = var7;
                     break label106;
                  }
               } else {
                  try {
                     var var19: java.lang.String = var22.substring(0, var1);
                     Intrinsics.f(var19, "this as java.lang.String…ing(startIndex, endIndex)");
                     var var23: Locale = Locale.ROOT;
                     Intrinsics.f(Locale.ROOT, "ROOT");
                     var18 = var19.toUpperCase(var23);
                     Intrinsics.f(var18, "this as java.lang.String).toUpperCase(locale)");
                  } catch (SocketException var6) {
                     var10000 = var6;
                     break label106;
                  }
               }

               try {
                  return var18;
               } catch (SocketException var5) {
                  var10000 = var5;
                  break label106;
               }
            }
         }
      }
   }

   var10000.printStackTrace();
   return "";
}

@RequiresPermission("android.permission.ACCESS_WIFI_STATE")
public fun getIpAddressByWifi(): String? {
   var var0: Application = AppManagerKt.getApplication();
   var var1: Any;
   if (var0 != null) {
      var1 = var0.getSystemService("wifi");
   } else {
      var1 = null;
   }

   return if (var1 as WifiManager == null) "" else Formatter.formatIpAddress((var1 as WifiManager).getDhcpInfo().ipAddress);
}

@RequiresPermission("android.permission.ACCESS_WIFI_STATE")
public fun getNetMaskByWifi(): String? {
   var var0: Application = AppManagerKt.getApplication();
   var var1: Any;
   if (var0 != null) {
      var1 = var0.getSystemService("wifi");
   } else {
      var1 = null;
   }

   return if (var1 as WifiManager == null) "" else Formatter.formatIpAddress((var1 as WifiManager).getDhcpInfo().netmask);
}

@SuppressLint(["MissingPermission"])
private fun getNetworkInfo(context: Context): NetworkInfo? {
   var var3: NetworkInfo = (NetworkInfo)var0.getSystemService("connectivity");
   Objects.requireNonNull(var3, "null cannot be cast to non-null type android.net.ConnectivityManager");
   var var2: ConnectivityManager = var3 as ConnectivityManager;
   if (VERSION.SDK_INT >= 23) {
      var var4: NetworkCapabilities = var2.getNetworkCapabilities(var2.getActiveNetwork());
      if (var4 != null) {
         var var1: Byte = 1;
         if (!var4.hasTransport(1)) {
            if (var4.hasTransport(0)) {
               var1 = 0;
            } else {
               var1 = -1;
            }
         }

         var3 = var2.getNetworkInfo(var1);
      } else {
         var3 = null;
      }
   } else {
      var3 = var2.getActiveNetworkInfo();
   }

   return var3;
}

@RequiresPermission("android.permission.ACCESS_WIFI_STATE")
public fun getServerAddressByWifi(): String? {
   var var0: Application = AppManagerKt.getApplication();
   var var1: Any;
   if (var0 != null) {
      var1 = var0.getSystemService("wifi");
   } else {
      var1 = null;
   }

   return if (var1 as WifiManager == null) "" else Formatter.formatIpAddress((var1 as WifiManager).getDhcpInfo().serverAddress);
}

public fun is4GWithUs(): Boolean {
   return TextUtils.equals(TPSKV.INSTANCE.get4GState(), "0");
}

public fun isConnectedBy4G(): Boolean {
   var var1: NetworkInfo;
   var var4: ConnectivityManager;
   label24: {
      var var2: Application = AppManagerKt.getApplication();
      var1 = null;
      if (var2 != null) {
         var var3: Context = var2.getApplicationContext();
         if (var3 != null) {
            var var5: Any = var3.getSystemService("connectivity");
            Objects.requireNonNull(var5, "null cannot be cast to non-null type android.net.ConnectivityManager");
            var4 = var5 as ConnectivityManager;
            break label24;
         }
      }

      var4 = null;
   }

   var var0: Boolean = false;
   if (var4 != null) {
      var1 = var4.getNetworkInfo(0);
   }

   var var6: State = State.UNKNOWN;
   if (var1 != null) {
      var6 = var1.getState();
      Intrinsics.f(var6, "mobileNetworkInfo.state");
   }

   if (State.CONNECTED === var6) {
      var0 = true;
   }

   return var0;
}

public fun isNetConnected(): Boolean {
   var var3: Application = AppManagerKt.getApplication();
   var var0: Boolean = false;
   if (var3 != null) {
      var var5: Context = var3.getApplicationContext();
      var0 = false;
      if (var5 != null) {
         if (VERSION.SDK_INT < 23) {
            var var9: NetworkInfo = getNetworkInfo(var5);
            var0 = false;
            if (var9 != null) {
               var0 = false;
               if (var9.isConnected()) {
                  var0 = true;
               }
            }

            return var0;
         }

         var var6: Any = var5.getSystemService("connectivity");
         Objects.requireNonNull(var6, "null cannot be cast to non-null type android.net.ConnectivityManager");
         var6 = (var6 as ConnectivityManager).getNetworkCapabilities((var6 as ConnectivityManager).getActiveNetwork());
         var0 = false;
         if (var6 != null) {
            var0 = false;
            if (var6.hasCapability(12)) {
               var0 = true;
            }
         }
      }
   }

   return var0;
}

public fun isWifi(): Boolean {
   var var1: Application = AppManagerKt.getApplication();
   var var2: Any;
   if (var1 != null) {
      var2 = (ConnectivityManager)var1.getSystemService("connectivity");
   } else {
      var2 = null;
   }

   var2 = var2;
   if (var2 != null) {
      var var4: NetworkInfo = var2.getActiveNetworkInfo();
      if (var4 != null && var4.getType() == 1) {
         return true;
      }
   }

   return false;
}

public fun openWifiSettings() {
   var var0: Intent = new Intent("android.settings.WIFI_SETTINGS");
   var0.addFlags(268435456);
   var var1: Application = AppManagerKt.getApplication();
   if (var1 != null) {
      var1.startActivity(var0);
   }
}

public fun openWirelessSettings() {
   var var0: Intent = new Intent("android.settings.WIRELESS_SETTINGS");
   var0.setFlags(268435456);
   var var1: Application = AppManagerKt.getApplication();
   if (var1 != null) {
      var1.startActivity(var0);
   }
}

@RequiresPermission("android.permission.CHANGE_WIFI_STATE")
public fun setWifiEnabled(enabled: Boolean) {
   var var3: Application = AppManagerKt.getApplication();
   var var4: WifiManager = null;
   var var5: Any;
   if (var3 != null) {
      var5 = var3.getSystemService("wifi");
   } else {
      var5 = null;
   }

   if (var5 is WifiManager) {
      var4 = var5 as WifiManager;
   }

   var var1: Boolean = false;
   if (var4 != null) {
      var1 = false;
      if (var4.isWifiEnabled() == var0) {
         var1 = true;
      }
   }

   if (!var1) {
      if (var4 != null) {
         var4.setWifiEnabled(var0);
      }
   }
}


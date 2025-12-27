package com.tpln.core.utils

import android.app.Application
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageInfo
import android.content.pm.ResolveInfo
import com.tpln.core.broadcast.TPPackageReceiver
import java.util.HashMap
import kotlin.jvm.internal.Intrinsics

private final val installMap: HashMap<String, Boolean> = new HashMap()
private final var tpPackageReceiver: TPPackageReceiver?

public fun getAppVersionByPackageName(packageName: String?): Int {
   if (var0 == null) {
      return 0;
   } else {
      var var3: Application;
      try {
         var3 = AppManagerKt.getApplication();
      } catch (Exception var7) {
         return 0;
      }

      if (var3 == null) {
         return 0;
      } else {
         try {
            var9 = var3.getPackageManager();
         } catch (Exception var6) {
            return 0;
         }

         if (var9 == null) {
            return 0;
         } else {
            try {
               var8 = var9.getPackageInfo(var0, 0);
            } catch (Exception var5) {
               return 0;
            }

            if (var8 == null) {
               return 0;
            } else {
               try {
                  return var8.versionCode;
               } catch (Exception var4) {
                  return 0;
               }
            }
         }
      }
   }
}

@Deprecated(message = "替换方法 -> isInstallApkByName()")
public fun havePackageNameAPK(packageName: String?): Boolean {
   var var1: Boolean = false;
   if (var0 == null) {
      return false;
   } else {
      label51: {
         var var2: Application;
         try {
            var2 = AppManagerKt.getApplication();
         } catch (Exception var5) {
            return false;
         }

         if (var2 != null) {
            try {
               var7 = var2.getPackageManager();
            } catch (Exception var4) {
               return false;
            }

            if (var7 != null) {
               try {
                  var6 = var7.getPackageInfo(var0, 0);
                  break label51;
               } catch (Exception var3) {
                  return false;
               }
            }
         }

         var6 = null;
      }

      if (var6 != null) {
         var1 = true;
      }

      return var1;
   }
}

public fun isInstallApkByName(packageName: String?, context: Context?): Boolean {
   var var2: Boolean;
   if (installMap.isEmpty()) {
      var2 = isInstalledApkByName(var0, var1);
   } else {
      var2 = isInstallApkByNameInCache(var0);
   }

   return var2;
}

private fun isInstallApkByNameInCache(packageName: String?): Boolean {
   var var2: java.lang.Boolean = installMap.get(var0);
   var var1: Boolean;
   if (var2 != null) {
      var1 = var2;
   } else {
      var1 = false;
   }

   return var1;
}

internal fun isInstalledApkByName(packageName: String?, context: Context?): Boolean {
   synchronized (AppInstallUtilsKt::class.java){} // $VF: monitorenter 

   label58: {
      var var10000: java.lang.Throwable;
      label62: {
         try {
            if (tpPackageReceiver == null) {
               registerTPPackageReceiver();
            }
         } catch (java.lang.Throwable var8) {
            var10000 = var8;
            break label62;
         }

         var var3: Boolean = false;
         if (var0 == null) {
            break label58;
         }

         var var2: Boolean;
         label52: {
            label51: {
               try {
                  if (var0.length() == 0) {
                     break label51;
                  }
               } catch (java.lang.Throwable var7) {
                  var10000 = var7;
                  break label62;
               }

               var2 = false;
               break label52;
            }

            var2 = true;
         }

         if (var2 || var1 == null) {
            break label58;
         }

         label38: {
            label37: {
               var var4: Boolean;
               try {
                  if (isInstallApkByNameInCache(var0)) {
                     break label37;
                  }

                  var4 = refreshInstalledApkName(var0, var1);
               } catch (java.lang.Throwable var6) {
                  var10000 = var6;
                  break label62;
               }

               if (!var4) {
                  break label38;
               }
            }

            var3 = true;
         }

         // $VF: monitorexit
         return var3;
      }

      // $VF: monitorexit
      throw var10000;
   }

   // $VF: monitorexit
   return false;
}

@JvmOverloads
fun openPackageNameAPK(var0: java.lang.String?): Boolean {
   return openPackageNameAPK$default(var0, false, 2, null);
}

@JvmOverloads
public fun openPackageNameAPK(packageName: String?, isJump: Boolean): Boolean {
   if (var0 == null) {
      return false;
   } else {
      var var4: Application;
      try {
         var4 = AppManagerKt.getApplication();
      } catch (Exception var16) {
         return false;
      }

      label93: {
         if (var4 != null) {
            try {
               var23 = var4.getPackageManager();
            } catch (Exception var15) {
               return false;
            }

            if (var23 != null) {
               try {
                  var17 = var23.getPackageInfo(var0, 0);
                  break label93;
               } catch (Exception var14) {
                  return false;
               }
            }
         }

         var17 = null;
      }

      if (var17 == null) {
         return false;
      } else {
         try {
            var24 = new Intent("android.intent.action.MAIN", null);
            var24.addCategory("android.intent.category.LAUNCHER");
            var24.setPackage(var17.packageName);
            var18 = AppManagerKt.getApplication();
         } catch (Exception var13) {
            return false;
         }

         label79: {
            if (var18 != null) {
               try {
                  var19 = var18.getPackageManager();
               } catch (Exception var12) {
                  return false;
               }

               if (var19 != null) {
                  try {
                     var25 = var19.queryIntentActivities(var24, 0);
                     break label79;
                  } catch (Exception var11) {
                     return false;
                  }
               }
            }

            var25 = null;
         }

         var var20: ResolveInfo = null;
         if (var25 != null) {
            try {
               var26 = var25.iterator();
            } catch (Exception var10) {
               return false;
            }

            var20 = null;
            if (var26 != null) {
               try {
                  var20 = var26.next() as ResolveInfo;
               } catch (Exception var9) {
                  return false;
               }
            }
         }

         if (var20 == null) {
            return false;
         } else {
            if (var1) {
               var var30: Intent;
               try {
                  var0 = var20.activityInfo.packageName;
                  var var28: java.lang.String = var20.activityInfo.name;
                  var var29: StringBuilder = new StringBuilder();
                  var29.append("packageName:");
                  var29.append(var0);
                  var29.append("\nclassName:");
                  var29.append(var28);
                  L.e(var29.toString());
                  var30 = new Intent("android.intent.action.MAIN");
                  var30.addCategory("android.intent.category.LAUNCHER");
                  var30.setComponent(new ComponentName(var0, var28));
                  var30.addFlags(268435456);
                  var22 = AppManagerKt.getApplication();
               } catch (Exception var8) {
                  return false;
               }

               if (var22 != null) {
                  try {
                     var22.startActivity(var30);
                  } catch (Exception var7) {
                     return false;
                  }
               }
            }

            return true;
         }
      }
   }
}

@JvmSynthetic
fun `openPackageNameAPK$default`(var0: java.lang.String, var1: Boolean, var2: Int, var3: Any): Boolean {
   if ((var2 and 2) != 0) {
      var1 = true;
   }

   return openPackageNameAPK(var0, var1);
}

public fun readSDCardPercent(): Int {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.RuntimeException: parsing failure!
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
   //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
   //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
   //
   // Bytecode:
   // 000: ldc "mounted"
   // 002: invokestatic android/os/Environment.getExternalStorageState ()Ljava/lang/String;
   // 005: invokestatic kotlin/jvm/internal/Intrinsics.b (Ljava/lang/Object;Ljava/lang/Object;)Z
   // 008: ifeq 0f8
   // 00b: invokestatic android/os/Environment.getExternalStorageDirectory ()Ljava/io/File;
   // 00e: astore 17
   // 010: new android/os/StatFs
   // 013: astore 18
   // 015: aload 18
   // 017: aload 17
   // 019: invokevirtual java/io/File.getPath ()Ljava/lang/String;
   // 01c: invokespecial android/os/StatFs.<init> (Ljava/lang/String;)V
   // 01f: aload 18
   // 021: invokevirtual android/os/StatFs.getBlockSize ()I
   // 024: i2l
   // 025: lstore 9
   // 027: aload 18
   // 029: invokevirtual android/os/StatFs.getBlockCount ()I
   // 02c: i2l
   // 02d: lstore 1
   // 02e: aload 18
   // 030: invokevirtual android/os/StatFs.getAvailableBlocks ()I
   // 033: i2l
   // 034: lstore 11
   // 036: lload 9
   // 038: lload 1
   // 039: lmul
   // 03a: lstore 3
   // 03b: sipush 1024
   // 03e: i2l
   // 03f: lstore 15
   // 041: lload 3
   // 042: lload 15
   // 044: ldiv
   // 045: lstore 5
   // 047: lload 9
   // 049: lload 11
   // 04b: lmul
   // 04c: lstore 7
   // 04e: lload 7
   // 050: lload 15
   // 052: ldiv
   // 053: lstore 13
   // 055: new java/lang/StringBuilder
   // 058: astore 17
   // 05a: aload 17
   // 05c: invokespecial java/lang/StringBuilder.<init> ()V
   // 05f: aload 17
   // 061: ldc "block大小:"
   // 063: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 066: pop
   // 067: aload 17
   // 069: lload 9
   // 06b: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
   // 06e: pop
   // 06f: aload 17
   // 071: ldc ",block数目:"
   // 073: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 076: pop
   // 077: aload 17
   // 079: lload 1
   // 07a: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
   // 07d: pop
   // 07e: aload 17
   // 080: ldc_w ",总大小:"
   // 083: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 086: pop
   // 087: aload 17
   // 089: lload 3
   // 08a: lload 15
   // 08c: ldiv
   // 08d: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
   // 090: pop
   // 091: aload 17
   // 093: ldc_w "KB"
   // 096: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 099: pop
   // 09a: ldc_w "space"
   // 09d: aload 17
   // 09f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 0a2: invokestatic com/tpln/core/utils/L.dl (Ljava/lang/String;Ljava/lang/String;)V
   // 0a5: new java/lang/StringBuilder
   // 0a8: astore 17
   // 0aa: aload 17
   // 0ac: invokespecial java/lang/StringBuilder.<init> ()V
   // 0af: aload 17
   // 0b1: ldc_w "可用的block数目：:"
   // 0b4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 0b7: pop
   // 0b8: aload 17
   // 0ba: lload 11
   // 0bc: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
   // 0bf: pop
   // 0c0: aload 17
   // 0c2: ldc_w ",剩余空间:"
   // 0c5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 0c8: pop
   // 0c9: aload 17
   // 0cb: lload 7
   // 0cd: lload 15
   // 0cf: ldiv
   // 0d0: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
   // 0d3: pop
   // 0d4: aload 17
   // 0d6: ldc_w "KB"
   // 0d9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
   // 0dc: pop
   // 0dd: ldc_w "space"
   // 0e0: aload 17
   // 0e2: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
   // 0e5: invokestatic com/tpln/core/utils/L.dl (Ljava/lang/String;Ljava/lang/String;)V
   // 0e8: lload 13
   // 0ea: l2d
   // 0eb: lload 5
   // 0ed: l2d
   // 0ee: ddiv
   // 0ef: bipush 100
   // 0f1: i2d
   // 0f2: dmul
   // 0f3: d2i
   // 0f4: istore 0
   // 0f5: goto 0fb
   // 0f8: bipush 30
   // 0fa: istore 0
   // 0fb: iload 0
   // 0fc: ireturn
   // 0fd: astore 17
   // 0ff: goto 109
   // 102: astore 17
   // 104: aload 17
   // 106: invokevirtual java/lang/Exception.printStackTrace ()V
   // 109: bipush 30
   // 10b: ireturn
}

internal fun refreshInstalledApkName(packageName: String?, context: Context?): Boolean {
   var var6: java.lang.Boolean = java.lang.Boolean.FALSE;
   var var5: java.lang.Boolean = null;
   var var4: Boolean = false;
   if (var0 != null) {
      var5 = java.lang.Boolean.FALSE;
      if (var1 != null) {
         var var9: java.util.List = var1.getPackageManager().getInstalledPackages(0);
         Intrinsics.f(var9, "manager.getInstalledPackages(0)");
         if (var9.size() != 0) {
            var var3: Int = var9.size();

            for (int var2 = 0; var2 < var3; var2++) {
               if (!Intrinsics.b(var0, (var9.get(var2) as PackageInfo).packageName)) {
                  var var11: java.lang.String = (var9.get(var2) as PackageInfo).packageName;
                  Intrinsics.f(var11, "list[i].packageName");
                  if (!StringsKt.K(var11, "com.tpln.", false, 2, null)) {
                     var var12: java.lang.String = (var9.get(var2) as PackageInfo).packageName;
                     Intrinsics.f(var12, "list[i].packageName");
                     if (!StringsKt.K(var12, "com.ReadApp.", false, 2, null)) {
                        var var13: java.lang.String = (var9.get(var2) as PackageInfo).packageName;
                        Intrinsics.f(var13, "list[i].packageName");
                        if (!StringsKt.K(var13, "com.ReadAppTest.", false, 2, null)) {
                           var var14: java.lang.String = (var9.get(var2) as PackageInfo).packageName;
                           Intrinsics.f(var14, "list[i].packageName");
                           if (!StringsKt.K(var14, "com.tp.", false, 2, null)) {
                              var var15: java.lang.String = (var9.get(var2) as PackageInfo).packageName;
                              Intrinsics.f(var15, "list[i].packageName");
                              if (!StringsKt.K(var15, "com.reading.", false, 2, null)) {
                                 var var16: java.lang.String = (var9.get(var2) as PackageInfo).packageName;
                                 Intrinsics.f(var16, "list[i].packageName");
                                 if (!StringsKt.K(var16, "com.mtk.", false, 2, null)) {
                                    var var17: java.lang.String = (var9.get(var2) as PackageInfo).packageName;
                                    Intrinsics.f(var17, "list[i].packageName");
                                    if (!StringsKt.K(var17, "com.wapi.", false, 2, null)) {
                                       var var18: java.lang.String = (var9.get(var2) as PackageInfo).packageName;
                                       Intrinsics.f(var18, "list[i].packageName");
                                       if (!StringsKt.K(var18, "com.tcl.", false, 2, null)) {
                                          var var19: java.lang.String = (var9.get(var2) as PackageInfo).packageName;
                                          Intrinsics.f(var19, "list[i].packageName");
                                          if (!StringsKt.K(var19, "com.gd.", false, 2, null)) {
                                             var var20: java.lang.String = (var9.get(var2) as PackageInfo).packageName;
                                             Intrinsics.f(var20, "list[i].packageName");
                                             if (!StringsKt.K(var20, "com.sohu.", false, 2, null)) {
                                                var var21: java.lang.String = (var9.get(var2) as PackageInfo).packageName;
                                                Intrinsics.f(var21, "list[i].packageName");
                                                if (!StringsKt.K(var21, "com.ienglish.", false, 2, null)) {
                                                   continue;
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               var var22: HashMap = installMap;
               var var7: java.lang.String = (var9.get(var2) as PackageInfo).packageName;
               Intrinsics.f(var7, "list[i].packageName");
               var22.put(var7, java.lang.Boolean.TRUE);
            }
         }

         var var10: java.lang.Boolean = installMap.get(var0);
         var var8: java.lang.Boolean = var10;
         if (var10 == null) {
            var8 = var6;
         }

         if (var8 == null) {
            var5 = var6;
         } else {
            var5 = var8;
         }
      }
   }

   if (var5 != null) {
      var4 = var5;
   }

   return var4;
}

public fun registerTPPackageReceiver() {
   var var0: Application = AppManagerKt.getApplication();
   if (var0 != null) {
      var var10000: Exception;
      label32: {
         var var1: TPPackageReceiver;
         try {
            var1 = tpPackageReceiver;
         } catch (Exception var4) {
            var10000 = var4;
            break label32;
         }

         if (var1 != null) {
            try {
               var0.unregisterReceiver(var1);
            } catch (Exception var3) {
               var10000 = var3;
               break label32;
            }
         }

         try {
            tpPackageReceiver = new TPPackageReceiver();
            var var8: IntentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
            var8.addAction("android.intent.action.PACKAGE_REMOVED");
            var8.addAction("android.intent.action.PACKAGE_REPLACED");
            var8.addDataScheme("package");
            var0.registerReceiver(tpPackageReceiver, var8);
            return;
         } catch (Exception var2) {
            var10000 = var2;
         }
      }

      var10000.printStackTrace();
   }
}

public fun removeInstallMap(packageName: String?) {
   if (var0 != null) {
      var var1: java.lang.Boolean = installMap.remove(StringsKt.E(var0, "package:", "", false, 4, null));
   }
}

public fun unRegisterTPPackageReceiver() {
   var var1: Application = AppManagerKt.getApplication();
   if (var1 != null) {
      var var10000: Exception;
      label27: {
         var var0: TPPackageReceiver;
         try {
            var0 = tpPackageReceiver;
         } catch (Exception var3) {
            var10000 = var3;
            break label27;
         }

         if (var0 == null) {
            return;
         }

         try {
            var1.unregisterReceiver(var0);
            return;
         } catch (Exception var2) {
            var10000 = var2;
         }
      }

      var10000.printStackTrace();
   }
}


package com.tpln.core.share

import android.app.Application
import android.content.ContentResolver
import android.content.ContentUris
import android.content.ContentValues
import android.database.Cursor
import android.net.Uri
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.L
import com.tpln.core.utils.gson.JsonUtil
import java.util.ArrayList
import kotlin.jvm.internal.Intrinsics

object TplnShareUtils private constructor() {
   @JvmStatic
   public TplnShareUtils INSTANCE = new TplnShareUtils();

   private final lateinit var CONTENT_URI: Uri


   private fun checkJson(appInfoJson: String): Boolean {
      var var2: Boolean;
      if (!Intrinsics.b(var1, "") && !JsonUtil.INSTANCE.isJson(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private fun checkUri(): Boolean {
      var var1: Boolean;
      if (CONTENT_URI != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public fun deleteAllData(isSelf: Boolean): Int {
      if (!this.checkUri()) {
         return -1;
      } else {
         var var3: Application = AppManagerKt.getApplication();
         if (var3 != null) {
            var var2: Uri;
            if (var1) {
               var2 = UriQueryUtils.INSTANCE.getSelfUri(var3);
            } else {
               var2 = CONTENT_URI;
               if (CONTENT_URI == null) {
                  Intrinsics.x("CONTENT_URI");
                  throw null;
               }
            }

            return var3.getContentResolver().delete(var2, null, null);
         } else {
            return -1;
         }
      }
   }

   public fun deleteData(id: Long, isSelf: Boolean): Int {
      if (!this.checkUri()) {
         return -1;
      } else {
         var var5: Application = AppManagerKt.getApplication();
         if (var5 != null) {
            var var4: Uri;
            if (var3) {
               var4 = UriQueryUtils.INSTANCE.getSelfUri(var5);
            } else {
               var4 = CONTENT_URI;
               if (CONTENT_URI == null) {
                  Intrinsics.x("CONTENT_URI");
                  throw null;
               }
            }

            var4 = ContentUris.withAppendedId(var4, var1);
            Intrinsics.f(var4, "withAppendedId(commonUri, id)");
            return var5.getContentResolver().delete(var4, null, null);
         } else {
            return -1;
         }
      }
   }

   public fun initUri() {
      var var1: Int = 0;
      var var3: Cursor = null;
      var var2: Uri = null;

      while (var3 == null && var1 < 4) {
         var var4: Uri;
         label30: {
            var4 = UriQueryUtils.INSTANCE.getUsefulUri(var1);
            var var5: Application = AppManagerKt.getApplication();
            if (var5 != null) {
               var var6: ContentResolver = var5.getContentResolver();
               if (var6 != null) {
                  var7 = var6.query(var4, null, null, null, null);
                  break label30;
               }
            }

            var7 = null;
         }

         var var8: StringBuilder = new StringBuilder();
         var8.append("ShareData,轮询，当前 pos=");
         var8.append(var1);
         var8.append(",uri=");
         var8.append(var4);
         L.d(var8.toString());
         var1++;
         var3 = var7;
         var2 = var4;
      }

      if (var3 != null) {
         var3.close();
      }

      if (var3 != null && var2 != null) {
         CONTENT_URI = var2;
         var var9: StringBuilder = new StringBuilder();
         var9.append("ShareData,赋值，当前 pos=");
         var9.append(var1);
         var9.append(",uri=");
         var9.append(var2);
         L.d(var9.toString());
      }
   }

   public fun insertData(
      loginInfo: String?,
      appInfo: AppInfo?,
      applicationItem: String?,
      pwd: String?,
      loginName: String?,
      token: String?,
      extraJson: String?,
      isSelf: Boolean
   ): Uri? {
      if (!this.checkUri()) {
         return null;
      } else {
         var var11: Application = AppManagerKt.getApplication();
         if (var11 != null) {
            var var10: TplnShareUtils = INSTANCE;
            INSTANCE.deleteAllData(var8);
            var var9: Uri;
            if (var8) {
               var9 = UriQueryUtils.INSTANCE.getSelfUri(var11);
            } else {
               var9 = CONTENT_URI;
               if (CONTENT_URI == null) {
                  Intrinsics.x("CONTENT_URI");
                  throw null;
               }
            }

            var var12: ContentValues = new ContentValues();
            if (var1 != null) {
               var12.put("login_info", var1);
            }

            if (var2 != null) {
               var12.put("APP_INFO", JsonUtil.INSTANCE.toJson(var2));
            }

            if (var3 != null) {
               if (!var10.checkJson(var3)) {
                  L.e("applicationItem must be json");
               } else {
                  var12.put("APPLICATION_ITEM", var3);
               }
            }

            if (var4 != null) {
               var12.put("data_pwd", var4);
            }

            if (var5 != null) {
               var12.put("login_name", var5);
            }

            if (var6 != null) {
               var12.put("data_token", var6);
            }

            if (var7 != null) {
               var12.put("extra_json", var7);
            }

            var12.put("data_imei", TPSKV.INSTANCE.getImei());
            var12.put("pad_type", AppManagerKt.getDeviceType().name());
            return var11.getContentResolver().insert(var9, var12);
         } else {
            return null;
         }
      }
   }

   public fun queryAllData(isSelf: Boolean): MutableList<ShareBean> {
      var var5: ArrayList = new ArrayList();
      if (!this.checkUri()) {
         return var5;
      } else {
         var var6: Application = AppManagerKt.getApplication();
         if (var6 != null) {
            var var4: Uri;
            if (var1) {
               var4 = UriQueryUtils.INSTANCE.getSelfUri(var6);
            } else {
               var4 = CONTENT_URI;
               if (CONTENT_URI == null) {
                  Intrinsics.x("CONTENT_URI");
                  throw null;
               }
            }

            var var17: Cursor = var6.getContentResolver().query(var4, null, null, null, null);
            if (var17 != null) {
               while (var17.moveToNext()) {
                  var var2: Long = var17.getLong(var17.getColumnIndex("_id"));
                  var var12: java.lang.String = var17.getString(var17.getColumnIndex("login_info"));
                  var var15: java.lang.String = var17.getString(var17.getColumnIndex("APP_INFO"));
                  var var7: java.lang.String = var17.getString(var17.getColumnIndex("APPLICATION_ITEM"));
                  var var13: java.lang.String = var17.getString(var17.getColumnIndex("data_pwd"));
                  var var11: java.lang.String = var17.getString(var17.getColumnIndex("login_name"));
                  var var8: java.lang.String = var17.getString(var17.getColumnIndex("data_token"));
                  var var9: java.lang.String = var17.getString(var17.getColumnIndex("data_imei"));
                  var var14: java.lang.String = var17.getString(var17.getColumnIndex("extra_json"));
                  var var10: java.lang.String = var17.getString(var17.getColumnIndex("pad_type"));
                  var var16: AppInfo;
                  if (var15 != null) {
                     Intrinsics.f(var15, "appInfoJson");
                     var16 = JsonUtil.INSTANCE.fromJson(var15, AppInfo.class);
                  } else {
                     var16 = null;
                  }

                  var5.add(new ShareBean(var2, var12, var16, var7, var13, var11, var8, var9, var14, var10));
               }

               var17.close();
            }
         }

         return var5;
      }
   }

   public fun queryData(isSelf: Boolean): ShareBean? {
      if (!this.checkUri()) {
         return null;
      } else {
         var var9: Application = AppManagerKt.getApplication();
         if (var9 != null) {
            var var5: Uri;
            if (var1) {
               var5 = UriQueryUtils.INSTANCE.getSelfUri(var9);
            } else {
               var5 = CONTENT_URI;
               if (CONTENT_URI == null) {
                  Intrinsics.x("CONTENT_URI");
                  throw null;
               }
            }

            var var21: Cursor = var9.getContentResolver().query(var5, null, null, null, null);
            var var17: ShareBean = null;
            if (var21 != null) {
               var17 = null;
               if (var21.moveToLast()) {
                  var var3: Long = var21.getLong(var21.getColumnIndex("_id"));
                  var var12: java.lang.String = var21.getString(var21.getColumnIndex("login_info"));
                  var var16: java.lang.String = var21.getString(var21.getColumnIndex("APP_INFO"));
                  var var19: java.lang.String = var21.getString(var21.getColumnIndex("APPLICATION_ITEM"));
                  var var13: java.lang.String = var21.getString(var21.getColumnIndex("data_pwd"));
                  var var20: java.lang.String = var21.getString(var21.getColumnIndex("login_name"));
                  var var10: java.lang.String = var21.getString(var21.getColumnIndex("data_token"));
                  var var15: java.lang.String = var21.getString(var21.getColumnIndex("data_imei"));
                  var var14: java.lang.String = var21.getString(var21.getColumnIndex("extra_json"));
                  var var11: java.lang.String = var21.getString(var21.getColumnIndex("pad_type"));
                  var var18: AppInfo = null;
                  if (var16 != null) {
                     Intrinsics.f(var16, "appInfoJson");
                     var18 = JsonUtil.INSTANCE.fromJson(var16, AppInfo.class);
                  }

                  var17 = new ShareBean(var3, var12, var18, var19, var13, var20, var10, var15, var14, var11);
               }

               var21.close();
            }

            return var17;
         } else {
            return null;
         }
      }
   }

   public fun updateData(
      loginInfo: String?,
      appInfo: AppInfo?,
      applicationItem: String?,
      pwd: String?,
      loginName: String?,
      token: String?,
      imei: String?,
      extraJson: String?,
      isSelf: Boolean
   ): Int {
      if (!this.checkUri()) {
         return -1;
      } else {
         var var12: Application = AppManagerKt.getApplication();
         if (var12 != null) {
            var var11: Uri;
            if (var9) {
               var11 = UriQueryUtils.INSTANCE.getSelfUri(var12);
            } else {
               var11 = CONTENT_URI;
               if (CONTENT_URI == null) {
                  Intrinsics.x("CONTENT_URI");
                  throw null;
               }
            }

            var var13: ContentValues = new ContentValues();
            if (var1 != null) {
               var13.put("login_info", var1);
            }

            var var15: Unit;
            if (var2 != null) {
               var13.put("APP_INFO", JsonUtil.INSTANCE.toJson(var2));
               var15 = Unit.a;
            } else {
               var15 = null;
            }

            if (var15 == null) {
               var13.put("APP_INFO", "");
            }

            if (var3 != null) {
               if (!INSTANCE.checkJson(var3)) {
                  L.e("applicationItem must be json");
               } else {
                  var13.put("APPLICATION_ITEM", var3);
               }
            }

            if (var4 != null) {
               var13.put("data_pwd", var4);
            }

            if (var5 != null) {
               var13.put("login_name", var5);
            }

            if (var6 != null) {
               var13.put("data_token", var6);
            }

            if (var8 != null) {
               var13.put("extra_json", var8);
            }

            if (var7 != null) {
               var13.put("data_imei", var7);
            }

            try {
               return var12.getContentResolver().update(var11, var13, null, null);
            } catch (Exception var14) {
               return -1;
            }
         } else {
            return -1;
         }
      }
   }
}

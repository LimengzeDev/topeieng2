package com.tpln.core.share

import android.content.ContentProvider
import android.content.ContentResolver
import android.content.ContentUris
import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.net.Uri
import kotlin.jvm.internal.Intrinsics
import s.h.e.l.l.C

class TplnShareProvider : ContentProvider {
   private final lateinit var dbHelper: TplnShareDBHelper

   @JvmStatic
   fun {
      C.i(67108921);
   }


   public open fun delete(uri: Uri, selection: String?, selectionArgs: Array<String>?): Int {
      Intrinsics.g(var1, "uri");
      if (this.dbHelper != null) {
         var var4: Int = this.dbHelper.getWritableDatabase().delete("tpln_shared_data", var2, var3);
         var var6: Context = this.getContext();
         if (var6 != null) {
            var var7: ContentResolver = var6.getContentResolver();
            if (var7 != null) {
               var7.notifyChange(var1, null);
            }
         }

         return var4;
      } else {
         Intrinsics.x("dbHelper");
         throw null;
      }
   }

   public open fun getType(uri: Uri): String? {
      Intrinsics.g(var1, "uri");
      return null;
   }

   public open fun insert(uri: Uri, values: ContentValues?): Uri? {
      Intrinsics.g(var1, "uri");
      if (this.dbHelper != null) {
         var1 = ContentUris.withAppendedId(var1, this.dbHelper.getWritableDatabase().insert("tpln_shared_data", null, var2));
         Intrinsics.f(var1, "withAppendedId(uri, id)");
         var var5: Context = this.getContext();
         if (var5 != null) {
            var var6: ContentResolver = var5.getContentResolver();
            if (var6 != null) {
               var6.notifyChange(var1, null);
            }
         }

         return var1;
      } else {
         Intrinsics.x("dbHelper");
         throw null;
      }
   }

   public open fun onCreate(): Boolean {
   }

   public open fun query(uri: Uri, projection: Array<String>?, selection: String?, selectionArgs: Array<String>?, sortOrder: String?): Cursor? {
      Intrinsics.g(var1, "uri");
      if (this.dbHelper != null) {
         return this.dbHelper.getReadableDatabase().query("tpln_shared_data", var2, var3, var4, null, null, var5);
      } else {
         Intrinsics.x("dbHelper");
         throw null;
      }
   }

   public open fun update(uri: Uri, values: ContentValues?, selection: String?, selectionArgs: Array<String>?): Int {
      Intrinsics.g(var1, "uri");
      if (this.dbHelper != null) {
         var var5: Int = this.dbHelper.getReadableDatabase().update("tpln_shared_data", var2, var3, var4);
         var var7: Context = this.getContext();
         if (var7 != null) {
            var var8: ContentResolver = var7.getContentResolver();
            if (var8 != null) {
               var8.notifyChange(var1, null);
            }
         }

         return var5;
      } else {
         Intrinsics.x("dbHelper");
         throw null;
      }
   }
}

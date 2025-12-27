package com.tpln.core.share

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import kotlin.jvm.internal.Intrinsics

class TplnShareDBHelper(context: Context?) : SQLiteOpenHelper(var1, "tpln_share.db", null, 1) {
   public open fun onCreate(db: SQLiteDatabase) {
      Intrinsics.g(var1, "db");
      var1.execSQL(
         "CREATE TABLE tpln_shared_data (_id INTEGER PRIMARY KEY AUTOINCREMENT, login_info TEXT, APP_INFO TEXT, APPLICATION_ITEM TEXT, login_name TEXT, data_pwd TEXT, data_token TEXT, data_imei TEXT, pad_type TEXT, extra_json TEXT)"
      );
   }

   public open fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
      Intrinsics.g(var1, "db");
      var1.execSQL("DROP TABLE IF EXISTS tpln_shared_data;");
      this.onCreate(var1);
   }
}

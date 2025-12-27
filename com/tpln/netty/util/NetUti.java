package com.tpln.netty.util

import android.util.Log
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.DateUtil
import com.tpln.core.utils.LDBus
import java.io.ByteArrayOutputStream
import java.nio.ByteBuffer
import kotlin.jvm.internal.Intrinsics
import okio.ByteString
import okio.ByteString.Companion

object NetUti private constructor() {
   @JvmStatic
   public NetUti INSTANCE = new NetUti();

   private final val connectHead: ByteArray = new byte[]{1, 9, 1, 1, 1}
   private final val connectMsg: ByteArray = new byte[]{3, 9, 1, 1, 3}
   private final val connectPing: ByteArray = new byte[]{5, 9, 1, 1, 3}
   public final var needSendLogByLDbus: Boolean
      internal set


   public fun byteBit(b: Byte) {
      System.out.println(var1 shr 7 and 1);
      var var3: StringBuffer = new StringBuffer();

      for (int var2 = 0; var2 < 8; var2++) {
         var3.append(var1 shr var2 and 1);
      }

      System.out.println(var3.reverse());
   }

   public fun getAppId(): String {
      var var1: Int = AppManagerKt.getMetaDataByInt("APP_ID");
      var var2: java.lang.String;
      if (var1 == 0) {
         var2 = "2";
      } else {
         var2 = StringsKt.Z0(java.lang.String.valueOf(var1)).toString();
      }

      return var2;
   }

   public fun nettLog(msg: String) {
      Intrinsics.g(var1, "msg");
      Log.e("netty", var1);
      if (needSendLogByLDbus) {
         var var2: LDBus = LDBus.INSTANCE;
         var var3: StringBuilder = new StringBuilder();
         var3.append(DateUtil.INSTANCE.format24Time(System.currentTimeMillis()));
         var3.append(' ');
         var3.append(var1);
         var2.sendSpecial("netty-log", var3.toString());
      }
   }

   public fun packMsg(msg: ByteArray, type: MsgType, messageSource: Int, messageDest: Int): ByteArray {
      Intrinsics.g(var1, "msg");
      Intrinsics.g(var2, "type");
      var var15: TPSKV = TPSKV.INSTANCE;
      var var13: java.lang.String = TPSKV.INSTANCE.getImei();
      var var20: Boolean;
      if (var13.length() == 0) {
         var20 = 1;
      } else {
         var20 = 0;
      }

      var var14: java.lang.String = "-1";
      if (var20) {
         var13 = "-1";
      }

      var var27: java.lang.String = var15.getStudentId();
      var20 = (boolean)0;
      if (var27.length() == 0) {
         var20 = (boolean)1;
      }

      if (!var20) {
         var14 = var27;
      }

      var var23: java.lang.Long = StringsKt.m(var13);
      var var9: Long = -1L;
      var var7: Long;
      if (var23 != null) {
         var7 = var23;
      } else {
         var7 = -1L;
      }

      var var24: java.lang.Long = StringsKt.m(var14);
      if (var24 != null) {
         var9 = var24;
      }

      var20 = NetUti.WhenMappings.$EnumSwitchMapping$0[var2.ordinal()];
      var var19: ByteArray;
      if (var20 != 1) {
         if (var20 != 2) {
            if (var20 != 3) {
               throw new NoWhenBranchMatchedException();
            }

            var19 = connectMsg;
         } else {
            var19 = connectPing;
         }
      } else {
         var19 = connectHead;
      }

      var19[1] = (byte)var3;
      var19[2] = (byte)var4;
      var var11: Long = System.currentTimeMillis();
      var var16: ByteArray = ByteBuffer.allocate(4).putInt(var1.length + 29).array();
      var var17: ByteArray = ByteBuffer.allocate(8).putLong(var11).array();
      var var28: ByteArray = ByteBuffer.allocate(8).putLong(var7).array();
      var var26: ByteArray = ByteBuffer.allocate(8).putLong(var9).array();
      var var25: ByteArrayOutputStream = new ByteArrayOutputStream();
      var25.write(var16);
      var25.write(var19);
      var25.write(var17);
      var25.write(var28);
      var25.write(var26);
      var25.write(var1);
      var1 = var25.toByteArray();
      var25.close();
      Intrinsics.f(var1, "res");
      return var1;
   }

   public fun unPackHeaders(headArr: ByteArray) {
      Intrinsics.g(var1, "headArr");
      if (var1.length == 33) {
         var var2: ByteBuffer = ByteBuffer.wrap(var1);
         var2.getInt();
         var2.get();
         var2.get();
         var2.get();
         var2.get();
         var2.get();
         var2.getLong();
         var2.getLong();
         var2.getLong();
      }
   }

   public fun unPackMsg(resp: ByteArray) {
      Intrinsics.g(var1, "resp");
      var var3: ByteBuffer = ByteBuffer.wrap(var1);
      var3.getInt();
      var3.get();
      var3.get();
      var3.get();
      var3.get();
      var3.get();
      var3.getLong();
      var3.getLong();
      var3.getLong();
      var var2: Companion = ByteString.Companion;
      Intrinsics.f(var3, "buffer");
      var2.of(var3).utf8();
   }
}

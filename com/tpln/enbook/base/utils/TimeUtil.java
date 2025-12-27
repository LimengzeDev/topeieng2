package com.tpln.enbook.base.utils;

import android.text.TextUtils;
import com.tpln.core.storage.TPSKV;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public class TimeUtil {
   public static String covertSimpleTime(String var0) {
      SimpleDateFormat var2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

      try {
         TPSKV var1 = TPSKV.INSTANCE;
         var2.setTimeZone(TimeZone.getTimeZone(var1.getTimeZone()));
         Date var4 = var2.parse(var0);
         var2 = new SimpleDateFormat("yyyy-MM-dd");
         var2.setTimeZone(TimeZone.getTimeZone(var1.getTimeZone()));
         return var2.format(var4);
      } catch (ParseException var3) {
         var3.printStackTrace();
         return null;
      }
   }

   public static int[] covertTimeDetail(String var0) {
      return covertTimeDetail(var0, "yyyy-MM-dd HH:mm:ss");
   }

   public static int[] covertTimeDetail(String var0, String var1) {
      SimpleDateFormat var5 = new SimpleDateFormat(var1);

      int var2;
      int var3;
      int var4;
      try {
         TPSKV var8 = TPSKV.INSTANCE;
         var5.setTimeZone(TimeZone.getTimeZone(var8.getTimeZone()));
         Date var7 = var5.parse(var0);
         Calendar var9 = Calendar.getInstance();
         var9.setTime(var7);
         var9.setTimeZone(TimeZone.getTimeZone(var8.getTimeZone()));
         var3 = var9.get(1);
         var2 = var9.get(2);
         var4 = var9.get(5);
      } catch (ParseException var6) {
         var6.printStackTrace();
         return null;
      }

      return new int[]{var3, var2 + 1, var4};
   }

   public static int[] covertTimeDetail2(String var0) {
      return covertTimeDetail(var0, "yyyy-MM-dd");
   }

   public static String[] covertTimeHour(String var0) {
      return covertTimeHourMinute(var0, "yyyy-MM-dd HH:mm:ss");
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String[] covertTimeHourMinute(String var0, String var1) {
      SimpleDateFormat var4 = new SimpleDateFormat(var1);

      ParseException var10000;
      label27: {
         int var2;
         int var3;
         try {
            TPSKV var12 = TPSKV.INSTANCE;
            var4.setTimeZone(TimeZone.getTimeZone(var12.getTimeZone()));
            Date var8 = var4.parse(var0);
            Calendar var13 = Calendar.getInstance();
            var13.setTime(var8);
            var13.setTimeZone(TimeZone.getTimeZone(var12.getTimeZone()));
            var3 = var13.get(11);
            var2 = var13.get(12);
         } catch (ParseException var7) {
            var10000 = var7;
            boolean var10001 = false;
            break label27;
         }

         if (var2 > 9) {
            try {
               var0 = String.valueOf(var2);
               return new String[]{String.valueOf(var3), var0};
            } catch (ParseException var5) {
               var10000 = var5;
               boolean var14 = false;
            }
         } else {
            try {
               StringBuilder var11 = new StringBuilder();
               var11.append("0");
               var11.append(var2);
               var0 = var11.toString();
               return new String[]{String.valueOf(var3), var0};
            } catch (ParseException var6) {
               var10000 = var6;
               boolean var15 = false;
            }
         }
      }

      ParseException var10 = var10000;
      var10.printStackTrace();
      return null;
   }

   public static long dateToStamp(String var0) {
      SimpleDateFormat var1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

      try {
         var3 = var1.parse(var0);
      } catch (ParseException var2) {
         var2.printStackTrace();
         var3 = null;
      }

      return var3.getTime();
   }

   public static String formatLongToTimeStr(long var0) {
      long var2 = var0 / 1000L;
      var0 = var2 / 60L;
      StringBuilder var5 = new StringBuilder();
      StringBuilder var4;
      if (String.valueOf(var0).length() == 2) {
         var4 = new StringBuilder();
         var4.append(var0);
         var4.append("");
      } else {
         var4 = new StringBuilder();
         var4.append("0");
         var4.append(var0);
      }

      var5.append(var4.toString());
      var5.append(":");
      String var8 = var5.toString();
      var0 = var2 % 60L;
      var5 = new StringBuilder();
      var5.append(var8);
      if (String.valueOf(var0).length() == 2) {
         var4 = new StringBuilder();
         var4.append(var0);
         var4.append("");
      } else {
         var4 = new StringBuilder();
         var4.append("0");
         var4.append(var0);
      }

      var5.append(var4.toString());
      return var5.toString();
   }

   public static int getCurrentUserAge() {
      TPSKV var9 = TPSKV.INSTANCE;
      String var10 = var9.getBirthday();
      boolean var8 = TextUtils.isEmpty(var10);
      byte var1 = 0;
      if (var8) {
         return 0;
      } else {
         SimpleDateFormat var11 = new SimpleDateFormat("yyyy-MM-dd");

         int var0;
         label49: {
            int var3;
            int var4;
            int var5;
            int var6;
            int var7;
            try {
               var11.setTimeZone(TimeZone.getTimeZone(var9.getTimeZone()));
               Date var15 = var11.parse(var10);
               Calendar var14 = Calendar.getInstance();
               var14.setTimeZone(TimeZone.getTimeZone(var9.getTimeZone()));
               if (var14.before(var15)) {
                  return 0;
               }

               var0 = var14.get(1);
               var3 = var14.get(2) + 1;
               var6 = var14.get(5);
               var14.setTime(var15);
               var7 = var14.get(1);
               var5 = var14.get(2) + 1;
               var4 = var14.get(5);
            } catch (ParseException var12) {
               var12.printStackTrace();
               var0 = 0;
               break label49;
            }

            int var2 = var0 - var7;
            if (var0 == var7 && var3 == var5 && var6 == var4) {
               return 0;
            }

            var0 = var2;
            label34:
            if (var3 <= var5) {
               if (var3 == var5) {
                  var0 = var2;
                  if (var6 >= var4) {
                     break label34;
                  }
               }

               var0 = var2 - 1;
            }
         }

         if (var0 < 0) {
            var0 = var1;
         }

         return var0;
      }
   }

   public static String parseHourMillis(long var0) {
      SimpleDateFormat var2 = new SimpleDateFormat("HH:mm");
      var2.setTimeZone(TimeZone.getTimeZone("GMT+00:00"));
      return var2.format(Long.valueOf(var0));
   }

   public static String parseMillis(long var0) {
      SimpleDateFormat var2;
      if (var0 > 3600000L) {
         var2 = new SimpleDateFormat("HH:mm:ss");
      } else {
         var2 = new SimpleDateFormat("mm:ss");
      }

      var2.setTimeZone(TimeZone.getTimeZone("GMT+00:00"));
      return var2.format(Long.valueOf(var0));
   }

   public static String timeGetSimpleCurrent() {
      return timeLongToStr(EnBookFileUtilsKt.getSystemTime(), "yyyy-MM-dd HH:mm:ss");
   }

   public static String timeLongToSimple(long var0) {
      return timeLongToStr(var0, "yyyy-MM-dd");
   }

   public static String timeLongToStr(long var0, String var2) {
      SimpleDateFormat var3 = new SimpleDateFormat(var2);
      var3.setTimeZone(TimeZone.getTimeZone(TPSKV.INSTANCE.getTimeZone()));
      return var3.format(new Date(var0));
   }

   public static long videoTime2Long(String var0) {
      String[] var3 = var0.split(",");
      long var1 = Long.parseLong(var3[1]);
      String[] var4 = var3[0].split(":");
      return (
            var1
               + (long)Integer.parseInt(var4[0]) * 3600L * 1000L
               + (long)Integer.parseInt(var4[1]) * 60L * 1000L
               + (long)Integer.parseInt(var4[2]) * 1L * 1000L
         )
         * 1000L;
   }
}

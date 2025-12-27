package com.tpln.core.utils

import android.annotation.SuppressLint
import android.text.TextUtils
import android.text.format.DateFormat
import com.tpln.core.R
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.multilanguage.LanguageType
import com.tpln.core.utils.multilanguage.LanguageUtilKt
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.GregorianCalendar
import java.util.Locale
import java.util.TimeZone
import kotlin.jvm.internal.Intrinsics

object DateUtil private constructor() {
   @JvmStatic
   public DateUtil INSTANCE = new DateUtil();

   public const val AM: String = "AM"
   public const val DATE_FORMAT_HM: String = "HH:mm"
   public const val DATE_FORMAT_HMS: String = "HH:mm:ss"
   public const val DATE_FORMAT_MD: String = "MM/dd"
   public const val DATE_FORMAT_YM: String = "yyyy-MM"
   public const val DATE_FORMAT_YMD: String = "yyyy-MM-dd"
   public const val DATE_FORMAT_YMDHM: String = "yyyy-MM-dd HH:mm"
   public const val DATE_FORMAT_YMDHMS: String = "yyyy-MM-dd HH:mm:ss"
   public const val PM: String = "PM"
   private const val TIME_TYPE1: String = "yyyy-MM-dd"
   private const val TIME_TYPE2: String = "yyyy-MM-dd HH:mm:ss"
   private const val TIME_TYPE3: String = "yyyy-MM"
   private const val TIME_TYPE_TRANSFORMATION1: String = "dd-MM-yyyy"
   private const val TIME_TYPE_TRANSFORMATION2: String = "dd-MM-yyyy HH:mm:ss"
   private const val TIME_TYPE_TRANSFORMATION3: String = "MM-yyyy"
   public const val TYPE_YM: Int = 3
   public const val TYPE_YMD: Int = 1
   public const val TYPE_YMD_HMS: Int = 2
   private const val date_unit: Int = 86400
   private const val hour_unit: Int = 3600
   private const val minute_unit: Int = 60
   private const val month_unit: Int = 2592000
   public final var simpleDateFormat: SimpleDateFormat?
      internal set
   public final var timeStamp: Long = 0L
      internal set
   private const val year_unit: Int = 31104000


   private fun days(year: Int, month: Int): Int {
      var var3: Byte;
      if (var2 != 2) {
         switch (var2) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
               var3 = 31;
               break;
            case 2:
            default:
               var3 = 0;
               break;
            case 4:
            case 6:
            case 9:
            case 11:
               var3 = 30;
         }
      } else if ((var1 % 4 != 0 || var1 % 100 == 0) && var1 % 400 != 0) {
         var3 = 28;
      } else {
         var3 = 29;
      }

      return var3;
   }

   @JvmStatic
   public fun getCurrentTime(): Long {
      return Calendar.getInstance().getTimeInMillis();
   }

   private fun getDayOfWeek(format: String, calendarField: Int): String {
      var var5: GregorianCalendar = new GregorianCalendar();
      var var6: SimpleDateFormat = this.getSimpleDateFormat(var1);
      var var3: Int = var5.get(7);
      if (var3 == var2) {
         var1 = var6.format(var5.getTime());
         Intrinsics.f(var1, "{\n            mSimpleDat….format(c.time)\n        }");
      } else {
         var var4: Int = var2 - var3;
         var3 = var2 - var3;
         if (var2 == 1) {
            var3 = 7 - Math.abs(var4);
         }

         var5.add(5, var3);
         var1 = var6.format(var5.getTime());
         Intrinsics.f(var1, "{\n            var interv….format(c.time)\n        }");
      }

      return var1;
   }

   @JvmStatic
   public fun getStringByFormat(date: Date, format: String): String {
      Intrinsics.g(var0, "date");
      Intrinsics.g(var1, "format");

      try {
         var var3: java.lang.String = INSTANCE.getSimpleDateFormat(var1).format(var0);
         Intrinsics.f(var3, "getSimpleDateFormat(format).format(date)");
         return var3;
      } catch (Exception var2) {
         var2.printStackTrace();
         return "";
      }
   }

   @JvmStatic
   public fun parseTime(dateString: String): String {
      Intrinsics.g(var0, "dateString");
      var var5: Date = new SimpleDateFormat("EEE MMM dd yyyy HH:mm:ss z", Locale.ENGLISH)
         .parse(new Regex("\\(.*\\)").replace(StringsKt.E(var0, "GMT", "", false, 4, null), ""));
      var var3: Date = var5;
      if (var5 == null) {
         var3 = new Date();
      }

      var0 = INSTANCE.getSimpleDateFormat("yyyy-MM-dd").format(var3);
      Intrinsics.f(var0, "getSimpleDateFormat(DATE_FORMAT_YMD).format(date)");
      return StringsKt.E(var0, "-", "/", false, 4, null);
   }

   public fun covertTimeDetail(time: String?): IntArray? {
      return this.covertTimeDetail(var1, "yyyy-MM-dd");
   }

   @SuppressLint(["SimpleDateFormat"])
   public fun covertTimeDetail(time: String?, pattern: String?): IntArray? {
      var var10: SimpleDateFormat = new SimpleDateFormat(var2);
      if (var1 == null) {
         return null;
      } else {
         var var10000: ParseException;
         label30: {
            try {
               var8 = var10.parse(var1);
            } catch (ParseException var7) {
               var10000 = var7;
               break label30;
            }

            if (var8 == null) {
               return null;
            }

            var var3: Int;
            var var4: Int;
            var var5: Int;
            try {
               var var11: Calendar = Calendar.getInstance();
               var11.setTime(var8);
               var5 = var11.get(1);
               var3 = var11.get(2);
               var4 = var11.get(5);
            } catch (ParseException var6) {
               var10000 = var6;
               break label30;
            }

            return new int[]{var5, var3 + 1, var4};
         }

         var10000.printStackTrace();
         return null;
      }
   }

   public fun dateToChineseString(datetime: Date): String {
      Intrinsics.g(var1, "datetime");
      var var10: Long = (new Date().getTime() - var1.getTime()) / (long)1000;
      var var2: Long = var10 / (long)31104000;
      var var6: Long = var10 / (long)2592000;
      var var4: Long = var10 / (long)86400;
      var var17: Long = (var10 - (long)86400 * (var10 / (long)86400)) / (long)3600;
      var var19: Long = (var10 - (long)86400 * (var10 / (long)86400) - (long)3600 * ((var10 - (long)86400 * (var10 / (long)86400)) / (long)3600)) / (long)60;
      var var21: Long = var10
         - (long)86400 * (var10 / (long)86400)
         - (long)3600 * ((var10 - (long)86400 * (var10 / (long)86400)) / (long)3600)
         - (long)60 * ((var10 - (long)86400 * (var10 / (long)86400) - (long)3600 * ((var10 - (long)86400 * (var10 / (long)86400)) / (long)3600)) / (long)60);
      if (var2 > 0L) {
         return this.plus(var2, "年前");
      } else if (var6 > 0L) {
         return this.plus(var6, "月前");
      } else if (var4 > 0L) {
         return this.plus(var4, "天前");
      } else if (var17 > 0L) {
         return this.plus(var17, "小时前");
      } else if (var19 > 0L) {
         return this.plus(var19, "分钟前");
      } else {
         var var16: java.lang.String;
         if (var21 > 0L) {
            var16 = this.plus(var21, "秒前");
         } else {
            var16 = "未知时间";
         }

         return var16;
      }
   }

   public fun format(time: Long, pattern: String): String {
      Intrinsics.g(var3, "pattern");
      var3 = this.getSimpleDateFormat(var3).format(new Date(var1));
      Intrinsics.f(var3, "getSimpleDateFormat(pattern).format(Date(time))");
      return var3;
   }

   public fun format12Time(time: Long): String {
      return this.format(var1, "yyyy-MM-dd HH:mm:ss");
   }

   public fun format24Time(time: Long): String {
      return this.format(var1, "yyyy-MM-dd HH:mm:ss");
   }

   public fun formatDate(source: String?): Date? {
      var var3: SimpleDateFormat = this.getSimpleDateFormat("yyyy-MM-dd");
      var var5: Date;
      if (var1 == null) {
         var5 = null;
      } else {
         try {
            var5 = var3.parse(var1);
         } catch (Exception var4) {
            var5 = null;
         }
      }

      return var5;
   }

   public fun getAge(selectDate: Date?): Int {
      var var2: Int = 0;
      if (var1 != null) {
         var var10: Calendar = Calendar.getInstance();
         var2 = var10.get(1);
         var var6: Int = var10.get(2) + 1;
         var var5: Int = var10.get(5);
         var10 = Calendar.getInstance();
         var10.setTime(var1);
         var var9: Int = var10.get(1);
         var var8: Int = var10.get(2) + 1;
         var var7: Int = var10.get(5);
         var var4: Int = var2 - var9;
         if (var2 == var9 && var6 == var8 && var5 == var7) {
            return 0;
         }

         var2 = var4;
         label24:
         if (var6 <= var8) {
            if (var6 == var8) {
               var2 = var4;
               if (var5 >= var7) {
                  break label24;
               }
            }

            var2 = var4 - 1;
         }

         if (var2 < 0) {
            var2 = 0;
         }
      }

      return var2;
   }

   public fun getCompare(source1: String?, source2: String?): Long {
      return if (var1 != null && var2 != null)
         this.getCompare(this.getSimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(var1), this.getSimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(var2))
         else
         -1L;
   }

   public fun getCompare(date1: Date?, date2: Date?): Long {
      return if (var1 != null && var2 != null) var1.getTime() - var2.getTime() else -1L;
   }

   public fun getCurrentDate(format: String): String {
      Intrinsics.g(var1, "format");
      var1 = this.getSimpleDateFormat(var1).format(new GregorianCalendar().getTime());
      Intrinsics.f(var1, "getSimpleDateFormat(form…GregorianCalendar().time)");
      return var1;
   }

   public fun getDateAddDays(date: Date?, days: Int): Date {
      var var3: Calendar = Calendar.getInstance();
      if (var1 != null) {
         var3.setTime(var1);
      }

      var3.add(5, var2);
      var1 = var3.getTime();
      Intrinsics.f(var1, "calendar.time");
      return var1;
   }

   public fun getDateByFormat(strDate: String, format: String): Date {
      Intrinsics.g(var1, "strDate");
      Intrinsics.g(var2, "format");

      var var10000: ParseException;
      label27: {
         try {
            var7 = this.getSimpleDateFormat(var2).parse(var1);
         } catch (ParseException var4) {
            var10000 = var4;
            break label27;
         }

         if (var7 != null) {
            return var7;
         }

         try {
            return new Date();
         } catch (ParseException var3) {
            var10000 = var3;
         }
      }

      var10000.printStackTrace();
      return new Date();
   }

   public fun getDateIntValue(date: Date?): Int {
      var var2: Int = 0;
      if (var1 != null) {
         try {
            var var5: Int = Integer.valueOf(this.getSimpleDateFormat("yyyyMMdd").format(var1));
            Intrinsics.f(var5, "valueOf(getSimpleDateFor…\"yyyyMMdd\").format(date))");
            var2 = var5.intValue();
         } catch (Exception var4) {
            var2 = 0;
         }
      }

      return var2;
   }

   public fun getDayOfMonth(format: String, off: Boolean): String {
      Intrinsics.g(var1, "format");

      var var10000: Exception;
      label31: {
         var var3: GregorianCalendar;
         try {
            var3 = new GregorianCalendar();
            var3.set(5, 1);
         } catch (Exception var6) {
            var10000 = var6;
            break label31;
         }

         if (!var2) {
            try {
               var3.roll(5, -1);
            } catch (Exception var5) {
               var10000 = var5;
               break label31;
            }
         }

         try {
            var1 = this.getSimpleDateFormat(var1).format(var3.getTime());
            Intrinsics.f(var1, "getSimpleDateFormat(format).format(c.time)");
            return var1;
         } catch (Exception var4) {
            var10000 = var4;
         }
      }

      var10000.printStackTrace();
      return "";
   }

   public fun getDaysByMonth(source: String): Int {
      Intrinsics.g(var1, "source");
      var var2: Int = 0;
      if (StringsKt.P(var1, "-", false, 2, null)) {
         var var3: Array<Any> = StringsKt.D0(var1, new java.lang.String[]{"-"}, false, 0, 6, null).toArray(new java.lang.String[0]);
         Intrinsics.e(var3, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         var2 = this.days(Integer.parseInt((var3 as java.lang.String[])[0]), Integer.parseInt((var3 as java.lang.String[])[1]));
      }

      return var2;
   }

   public fun getFirstTimeOfDay(): Long {
      var var1: StringBuilder = new StringBuilder();
      var1.append(this.getCurrentDate("yyyy-MM-dd"));
      var1.append(" 00:00:00");
      return this.getDateByFormat(var1.toString(), "yyyy-MM-dd HH:mm:ss").getTime();
   }

   public fun getIntervalDay(milliseconds1: Long, milliseconds2: Long): Int {
      var var7: Calendar = Calendar.getInstance();
      var7.setTimeInMillis(RangesKt.e(var1, var3));
      var var6: Calendar = Calendar.getInstance();
      var6.setTimeInMillis(RangesKt.c(var1, var3));
      var var5: Int;
      if (var6.get(1) == var7.get(1)) {
         var5 = var6.get(6) - var7.get(6);
      } else {
         var5 = var7.getActualMaximum(6) - var7.get(6);
         var7.add(1, 1);

         while (var7.get(1) < var6.get(1)) {
            var5 += var7.getActualMaximum(6);
            var7.add(1, 1);
         }

         var5 = var6.get(6) + var5;
      }

      return var5;
   }

   public fun getLastTimeOfDay(): Long {
      var var1: StringBuilder = new StringBuilder();
      var1.append(this.getCurrentDate("yyyy-MM-dd"));
      var1.append(" 24:00:00");
      return this.getDateByFormat(var1.toString(), "yyyy-MM-dd HH:mm:ss").getTime();
   }

   public fun getSecondsToHours(second: Long): String {
      if (var1 > 3600L) {
         var1 = var1 / (long)3600;
      } else {
         var1 = 0L;
      }

      var var3: StringBuilder = new StringBuilder();
      var3.append(var1);
      var3.append("");
      return var3.toString();
   }

   public fun getSecondsToMinutes(second: Long): String {
      if (var1 > 60L) {
         var1 = var1 / (long)60;
      } else {
         var1 = 0L;
      }

      return java.lang.String.valueOf(var1);
   }

   @SuppressLint(["SimpleDateFormat"])
   public fun getSimpleDateFormat(format: String): SimpleDateFormat {
      Intrinsics.g(var1, "format");
      var var2: SimpleDateFormat = new SimpleDateFormat(var1);
      var2.setTimeZone(TimeZone.getTimeZone(TPSKV.INSTANCE.getTimeZone()));
      return var2;
   }

   public fun getStringByFormat(milliseconds: Long, format: String): String {
      Intrinsics.g(var3, "format");
      var3 = this.getSimpleDateFormat(var3).format(java.lang.Long.valueOf(var1));
      Intrinsics.f(var3, "getSimpleDateFormat(format).format(milliseconds)");
      return var3;
   }

   public fun getThatDayDate(): String? {
      return this.getSimpleDateFormat("yyyy-MM-dd").format(new Date());
   }

   public fun getTimeByCalendar(): String {
      var var3: Calendar = Calendar.getInstance();
      var var2: Int = var3.get(2);
      var var1: Int = var3.get(5);
      var var4: StringBuilder = new StringBuilder();
      var4.append(this.plus(var2 + 1, "月"));
      var4.append(var1);
      var4.append('日');
      return var4.toString();
   }

   public fun getWeekNumber(): String {
      var var2: GregorianCalendar = new GregorianCalendar();
      var var1: Date = this.getSimpleDateFormat("yyyy-MM-dd").parse(this.getCurrentDate("yyyy-MM-dd"));
      if (var1 != null) {
         var2.setTime(var1);
      }

      return this.getWeekNumberFromInt(var2.get(7) - 1);
   }

   public fun getWeekNumber(strDate: String, inFormat: String): String {
      Intrinsics.g(var1, "strDate");
      Intrinsics.g(var2, "inFormat");
      var var3: GregorianCalendar = new GregorianCalendar();
      var var6: Date = this.getSimpleDateFormat(var2).parse(var1);
      var var4: Date = var6;
      if (var6 == null) {
         var4 = new Date();
      }

      var3.setTime(var4);
      switch (var3.get(7) - 1) {
         case 1:
            var1 = "星期一";
            break;
         case 2:
            var1 = "星期二";
            break;
         case 3:
            var1 = "星期三";
            break;
         case 4:
            var1 = "星期四";
            break;
         case 5:
            var1 = "星期五";
            break;
         case 6:
            var1 = "星期六";
            break;
         default:
            var1 = "星期日";
      }

      return var1;
   }

   public fun getWeekNumberFromInt(week: Int): String {
      var var2: java.lang.String = "周日";
      switch (var1) {
         case 0:
            break;
         case 1:
            var2 = "周一";
            break;
         case 2:
            var2 = "周二";
            break;
         case 3:
            var2 = "周三";
            break;
         case 4:
            var2 = "周四";
            break;
         case 5:
            var2 = "周五";
            break;
         case 6:
            var2 = "周六";
            break;
         default:
            var2 = "周日";
      }

      return var2;
   }

   public fun getWeekNumberFromString(date: String): Int {
      Intrinsics.g(var1, "date");
      switch (var1.hashCode()) {
         case 689816:
            if (var1.equals("周一")) {
               return 1;
            }
            break;
         case 689825:
            if (var1.equals("周三")) {
               return 3;
            }
            break;
         case 689956:
            if (var1.equals("周二")) {
               return 2;
            }
            break;
         case 689964:
            if (var1.equals("周五")) {
               return 5;
            }
            break;
         case 690693:
            if (var1.equals("周六")) {
               return 6;
            }
            break;
         case 692083:
            if (var1.equals("周四")) {
               return 4;
            }
         default:
      }

      return 7;
   }

   public fun isLeapYear(year: Int): Boolean {
      var var2: Boolean;
      if ((var1 % 4 != 0 || var1 % 400 == 0) && var1 % 400 != 0) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   @SuppressLint(["SimpleDateFormat"])
   public fun isPastDate(time: String?): Boolean {
      var var2: Boolean = false;
      if (var1 != null) {
         label27: {
            try {
               var7 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(var1);
            } catch (ParseException var6) {
               break label27;
            }

            if (var7 == null) {
               return false;
            }

            try {
               return var7.before(new Date());
            } catch (ParseException var5) {
            }
         }

         var2 = true;
      }

      return var2;
   }

   public fun isSameDay(key: String): Boolean {
      Intrinsics.g(var1, "key");
      var var3: Calendar = Calendar.getInstance();
      var var4: StringBuilder = new StringBuilder();
      var var2: Boolean = true;
      var4.append(var3.get(1));
      var4.append(var3.get(2));
      var4.append(var3.get(5));
      var var5: java.lang.String = var4.toString();
      var var6: TPSKV = TPSKV.INSTANCE;
      if (!TextUtils.equals(TPSKV.INSTANCE.getLastDayTime(var1), var5)) {
         var6.setLastDayTime(var1, var5);
         var2 = false;
      }

      return var2;
   }

   public fun isToday(time: Long?): Boolean {
      var var2: Boolean = false;
      if (var1 == null) {
         return false;
      } else {
         var var4: Date = new Date(this.systemCurrentTime());
         var var3: Calendar = Calendar.getInstance();
         var3.setTime(var4);
         var var7: TPSKV = TPSKV.INSTANCE;
         var3.setTimeZone(TimeZone.getTimeZone(TPSKV.INSTANCE.getTimeZone()));
         var var5: Date = new Date(var1);
         var var6: Calendar = Calendar.getInstance();
         var6.setTime(var5);
         var6.setTimeZone(TimeZone.getTimeZone(var7.getTimeZone()));
         if (var3.get(6) == var6.get(6)) {
            var2 = true;
         }

         return var2;
      }
   }

   public fun isToday(time: String?): Boolean {
      return TextUtils.equals(this.getSimpleDateFormat("yyyy-MM-dd").format(new Date()), var1);
   }

   public operator fun Int.plus(other: String): String {
      Intrinsics.g(var2, "other");
      var var3: StringBuilder = new StringBuilder();
      var3.append(var1);
      var3.append(var2);
      return var3.toString();
   }

   public operator fun Long.plus(other: String): String {
      Intrinsics.g(var3, "other");
      var var4: StringBuilder = new StringBuilder();
      var4.append(var1);
      var4.append(var3);
      return var4.toString();
   }

   public fun secToTime(time: Int): String {
      if (var1 <= 0) {
         var var5: java.lang.String = ResourceUtils.getString(R.string.minutes_seconds_0);
         var var9: java.lang.String = var5;
         if (var5 == null) {
            var9 = "";
         }

         return var9;
      } else {
         var var3: Int = var1 / 60;
         var var7: java.lang.String;
         if (var1 / 60 < 60) {
            var var4: StringBuilder = new StringBuilder();
            var4.append(var3);
            var4.append(ResourceUtils.getString(R.string.minutes));
            var4.append(var1 % 60);
            var4.append(ResourceUtils.getString(R.string.second));
            var7 = var4.toString();
         } else {
            var var2: Int = var3 / 60;
            var3 = var3 % 60;
            var var8: StringBuilder = new StringBuilder();
            var8.append(var2);
            var8.append(ResourceUtils.getString(R.string.hour));
            var8.append(var3);
            var8.append(ResourceUtils.getString(R.string.minutes));
            var8.append(var1 - var2 * 3600 - var3 * 60);
            var8.append(ResourceUtils.getString(R.string.second));
            var7 = var8.toString();
         }

         return var7;
      }
   }

   public fun secToTimeLong(time: Long): String {
      if (var1 <= 0L) {
         return "0分0秒";
      } else {
         var var3: Long = (long)60;
         var var11: Long = var1 / (long)60;
         var var20: java.lang.String;
         if (var1 / (long)60 < 60L) {
            var var15: StringBuilder = new StringBuilder();
            var15.append(var11);
            var15.append('分');
            var15.append(var1 % var3);
            var15.append('秒');
            var20 = var15.toString();
         } else {
            var var9: Long = var11 / var3;
            if (var11 / var3 > 23L) {
               var var5: Long = (long)24;
               var var7: Long = var9 / (long)24;
               var9 = var9 % (long)24;
               var var13: Long = var11 % var3;
               var11 = (long)3600;
               var var21: StringBuilder = new StringBuilder();
               var21.append(var7);
               var21.append('天');
               var21.append(var9);
               var21.append('时');
               var21.append(var13);
               var21.append('分');
               var21.append(var1 - var5 * var7 * var11 - var11 * var9 - var3 * var13);
               var21.append('秒');
               var20 = var21.toString();
            } else {
               var var16: Long = var11 % var3;
               var var17: Long = (long)3600;
               var var22: StringBuilder = new StringBuilder();
               var22.append(var9);
               var22.append('时');
               var22.append(var16);
               var22.append('分');
               var22.append(var1 - var17 * var9 - var3 * var16);
               var22.append('秒');
               var20 = var22.toString();
            }
         }

         return var20;
      }
   }

   @SuppressLint(["SimpleDateFormat"])
   public fun stampToDateAll(l: Long): String? {
      var var3: java.lang.String = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(var1));
      Intrinsics.f(var3, "simpleDateFormat.format(date)");
      return var3;
   }

   public fun systemCurrentTime(): Long {
      var var4: SimpleDateFormat = this.getSimpleDateFormat("yyyy-MM-dd HH:mm:ss");

      var var10000: ParseException;
      label29: {
         var var7: Date;
         try {
            var7 = var4.parse(DateFormat.format("yyyy-MM-dd HH:mm:ss", new Date(System.currentTimeMillis())).toString());
         } catch (ParseException var6) {
            var10000 = var6;
            break label29;
         }

         if (var7 == null) {
            return 0L;
         }

         try {
            return var7.getTime();
         } catch (ParseException var5) {
            var10000 = var5;
         }
      }

      var10000.printStackTrace();
      return System.currentTimeMillis();
   }

   public fun timeLongToSimple(time: Long): String {
      return this.timeLongToStr(var1, "yyyy-MM-dd");
   }

   @SuppressLint(["SimpleDateFormat"])
   public fun timeLongToStr(time: Long, pattern: String): String {
      Intrinsics.g(var3, "pattern");
      var3 = new SimpleDateFormat(var3).format(new Date(var1));
      Intrinsics.f(var3, "simpleDateFormat.format(date)");
      return var3;
   }

   @SuppressLint(["SimpleDateFormat"])
   public fun timeTransformation(time: String?, type: Int): String {
      var var6: java.lang.String = "yyyy-MM-dd";
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               var6 = "yyyy-MM-dd";
            } else {
               var6 = "yyyy-MM";
            }
         } else {
            var6 = "yyyy-MM-dd HH:mm:ss";
         }
      }

      label78: {
         var var10000: ParseException;
         label85: {
            var var20: SimpleDateFormat;
            try {
               var20 = new SimpleDateFormat(var6);
               simpleDateFormat = var20;
            } catch (ParseException var11) {
               var10000 = var11;
               break label85;
            }

            var6 = var1;
            if (var1 == null) {
               var6 = "0";
            }

            try {
               var12 = var20.parse(var6);
            } catch (ParseException var10) {
               var10000 = var10;
               break label85;
            }

            var var4: Long;
            if (var12 != null) {
               try {
                  var4 = var12.getTime();
               } catch (ParseException var9) {
                  var10000 = var9;
                  break label85;
               }
            } else {
               var4 = 0L;
            }

            try {
               timeStamp = var4;
               break label78;
            } catch (ParseException var8) {
               var10000 = var8;
            }
         }

         var10000.printStackTrace();
      }

      var var3: Int = LanguageUtilKt.getCurrentLanguageType();
      if (var3 == LanguageType.US.getValue() || var3 == LanguageType.TH.getValue()) {
         var1 = "dd-MM-yyyy";
         if (var2 != 1) {
            if (var2 != 2) {
               if (var2 != 3) {
                  var1 = "dd-MM-yyyy";
               } else {
                  var1 = "MM-yyyy";
               }
            } else {
               var1 = "dd-MM-yyyy HH:mm:ss";
            }
         }

         simpleDateFormat = new SimpleDateFormat(var1);
      }

      if (simpleDateFormat != null) {
         var1 = simpleDateFormat.format(java.lang.Long.valueOf(timeStamp));
      } else {
         var1 = null;
      }

      var6 = var1;
      if (var1 == null) {
         var6 = "";
      }

      return var6;
   }

   public fun transitionTime(time: Long): String {
      var var7: Long = var1 / (long)1000;
      var var3: Long = (long)60;
      var1 = var7 / (long)60 / (long)60;
      var var10: java.lang.String = java.lang.String.valueOf(var7 / (long)60 % (long)60);
      var var11: java.lang.String = java.lang.String.valueOf(var7 % var3);
      var var9: java.lang.String = var10;
      if (var10.length() < 2) {
         var var13: StringBuilder = new StringBuilder();
         var13.append('0');
         var13.append(var10);
         var9 = var13.toString();
      }

      var10 = var11;
      if (var11.length() < 2) {
         var var15: StringBuilder = new StringBuilder();
         var15.append('0');
         var15.append(var11);
         var10 = var15.toString();
      }

      var var16: StringBuilder = new StringBuilder();
      var16.append(java.lang.String.valueOf(var1 % var3));
      var16.append(':');
      var16.append(var9);
      var16.append(':');
      var16.append(var10);
      return var16.toString();
   }

   public fun unitFormat(i: Int): String {
      var var2: Boolean = false;
      if (var1 >= 0) {
         var2 = false;
         if (var1 < 10) {
            var2 = true;
         }
      }

      var var4: StringBuilder;
      if (var2) {
         var4 = new StringBuilder();
         var4.append('0');
      } else {
         var4 = new StringBuilder();
         var4.append("");
      }

      var4.append(var1);
      return var4.toString();
   }
}

package com.tpln.player.ali.utils;

import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;

public class DateUtil {
   private static final String ALTERNATIVE_ISO8601_DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:ss'Z'";
   private static final String ISO8601_DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";
   private static final String RFC822_DATE_FORMAT = "EEE, dd MMM yyyy HH:mm:ss 'GMT'";
   private static volatile long amendTimeSkewed;

   public static String currentFixedSkewedTimeInRFC822Format() {
      return null;
   }

   public static String formatAlternativeIso8601Date(Date var0) {
      return null;
   }

   public static String formatIso8601Date(Date var0) {
      return null;
   }

   public static String formatRfc822Date(Date var0) {
      return null;
   }

   private static DateFormat getAlternativeIso8601DateFormat() {
      return null;
   }

   public static long getFixedSkewedTimeMillis() {
      return 0L;
   }

   private static DateFormat getIso8601DateFormat() {
      return null;
   }

   private static DateFormat getRfc822DateFormat() {
      return null;
   }

   public static Date parseIso8601Date(String var0) throws ParseException {
      return null;
   }

   public static Date parseRfc822Date(String var0) throws ParseException {
      return null;
   }

   public static void setCurrentServerTime(long var0) {
   }
}

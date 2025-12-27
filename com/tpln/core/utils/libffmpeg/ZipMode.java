package com.tpln.core.utils.libffmpeg;

import java.io.Serializable;
import java.util.List;

public class ZipMode implements Serializable {
   private int id;
   private String isCallSrt;
   private String level;
   private String name;
   private String priority;
   private List<ZipMode.DialogListBean> sentenceList;
   private String totalTime;
   private String type;

   public int getId() {
      return 0;
   }

   public String getIsCallSrt() {
      return null;
   }

   public String getLevel() {
      return null;
   }

   public String getName() {
      return null;
   }

   public String getPriority() {
      return null;
   }

   public List<ZipMode.DialogListBean> getSentenceList() {
      return null;
   }

   public String getTotalTime() {
      return null;
   }

   public String getType() {
      return null;
   }

   public void setId(int var1) {
   }

   public void setIsCallSrt(String var1) {
   }

   public void setLevel(String var1) {
   }

   public void setName(String var1) {
   }

   public void setPriority(String var1) {
   }

   public void setSentenceList(List<ZipMode.DialogListBean> var1) {
   }

   public void setTotalTime(String var1) {
   }

   public void setType(String var1) {
   }

   public static class DialogListBean {
      private String content_cn;
      private String content_en;
      private int play_begin;
      private int play_end;
      private int time_begin;
      private int time_end;

      public String getContent_cn() {
         return null;
      }

      public String getContent_en() {
         return null;
      }

      public int getPlay_begin() {
         return 0;
      }

      public int getPlay_end() {
         return 0;
      }

      public int getTime_begin() {
         return 0;
      }

      public int getTime_end() {
         return 0;
      }

      public void setContent_cn(String var1) {
      }

      public void setContent_en(String var1) {
      }

      public void setPlay_begin(int var1) {
      }

      public void setPlay_end(int var1) {
      }

      public void setTime_begin(int var1) {
      }

      public void setTime_end(int var1) {
      }
   }
}

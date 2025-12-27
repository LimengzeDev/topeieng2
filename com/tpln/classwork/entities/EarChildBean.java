package com.tpln.classwork.entities;

import java.io.Serializable;

public class EarChildBean implements Serializable {
   private String cnName;
   private int contentSeq;
   private String filmId;
   private String filmName;
   private int seconds;
   private String studentTaskId;
   private String taskTypeName;
   private int times;
   private String videoId;
   private String videoLevel;
   private String videoSerialId;
   private String videoThemeId;

   public String getCnName() {
      return this.cnName;
   }

   public int getContentSeq() {
      return this.contentSeq;
   }

   public String getFilmId() {
      return this.filmId;
   }

   public String getFilmName() {
      return this.filmName;
   }

   public int getSeconds() {
      return this.seconds;
   }

   public String getStudentTaskId() {
      return this.studentTaskId;
   }

   public String getTaskTypeName() {
      return this.taskTypeName;
   }

   public int getTimes() {
      return this.times;
   }

   public String getVideoId() {
      return this.videoId;
   }

   public String getVideoLevel() {
      return this.videoLevel;
   }

   public String getVideoSerialId() {
      return this.videoSerialId;
   }

   public String getVideoThemeId() {
      return this.videoThemeId;
   }

   public void setCnName(String var1) {
      this.cnName = var1;
   }

   public void setContentSeq(int var1) {
      this.contentSeq = var1;
   }

   public void setFilmId(String var1) {
      this.filmId = var1;
   }

   public void setFilmName(String var1) {
      this.filmName = var1;
   }

   public void setSeconds(int var1) {
      this.seconds = var1;
   }

   public void setStudentTaskId(String var1) {
      this.studentTaskId = var1;
   }

   public void setTaskTypeName(String var1) {
      this.taskTypeName = var1;
   }

   public void setTimes(int var1) {
      this.times = var1;
   }

   public void setVideoId(String var1) {
      this.videoId = var1;
   }

   public void setVideoLevel(String var1) {
      this.videoLevel = var1;
   }

   public void setVideoSerialId(String var1) {
      this.videoSerialId = var1;
   }

   public void setVideoThemeId(String var1) {
      this.videoThemeId = var1;
   }
}

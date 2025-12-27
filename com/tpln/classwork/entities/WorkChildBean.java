package com.tpln.classwork.entities;

import java.io.Serializable;

public class WorkChildBean implements Serializable {
   private String lessonTypeName;
   private String messageContent;
   private String readTypeName;
   private String studentTaskId;
   private String taskDate;
   private String taskTypeName;
   private String teacherTaskId;
   private int teacherTaskType;
   private int times;
   private String title;

   public String getLessonTypeName() {
      return this.lessonTypeName;
   }

   public String getMessageContent() {
      return this.messageContent;
   }

   public String getReadTypeName() {
      return this.readTypeName;
   }

   public String getStudentTaskId() {
      return this.studentTaskId;
   }

   public String getTaskDate() {
      return this.taskDate;
   }

   public String getTaskTypeName() {
      return this.taskTypeName;
   }

   public String getTeacherTaskId() {
      return this.teacherTaskId;
   }

   public int getTeacherTaskType() {
      return this.teacherTaskType;
   }

   public int getTimes() {
      return this.times;
   }

   public String getTitle() {
      return this.title;
   }

   public void setLessonTypeName(String var1) {
      this.lessonTypeName = var1;
   }

   public void setMessageContent(String var1) {
      this.messageContent = var1;
   }

   public void setReadTypeName(String var1) {
      this.readTypeName = var1;
   }

   public void setStudentTaskId(String var1) {
      this.studentTaskId = var1;
   }

   public void setTaskDate(String var1) {
      this.taskDate = var1;
   }

   public void setTaskTypeName(String var1) {
      this.taskTypeName = var1;
   }

   public void setTeacherTaskId(String var1) {
      this.teacherTaskId = var1;
   }

   public void setTeacherTaskType(int var1) {
      this.teacherTaskType = var1;
   }

   public void setTimes(int var1) {
      this.times = var1;
   }

   public void setTitle(String var1) {
      this.title = var1;
   }
}

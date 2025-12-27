package com.tpln.classwork.entities;

import java.io.Serializable;
import java.util.List;

public class StuWorkBean implements Serializable {
   private List<EarChildBean> earVOList;
   private int hasNewTask;
   private String lastTeacherTaskId;
   private List<WorkChildBean> needDetailTaskList;
   private ETIChildBean taskETIVO;
   private String taskType;

   public List<EarChildBean> getEarVOList() {
      return this.earVOList;
   }

   public int getHasNewTask() {
      return this.hasNewTask;
   }

   public String getLastTeacherTaskId() {
      return this.lastTeacherTaskId;
   }

   public List<WorkChildBean> getNeedDetailTaskList() {
      return this.needDetailTaskList;
   }

   public ETIChildBean getTaskETIVO() {
      return this.taskETIVO;
   }

   public String getTaskType() {
      return this.taskType;
   }

   public void setEarVOList(List<EarChildBean> var1) {
      this.earVOList = var1;
   }

   public void setHasNewTask(int var1) {
      this.hasNewTask = var1;
   }

   public void setLastTeacherTaskId(String var1) {
      this.lastTeacherTaskId = var1;
   }

   public void setNeedDetailTaskList(List<WorkChildBean> var1) {
      this.needDetailTaskList = var1;
   }

   public void setTaskETIVO(ETIChildBean var1) {
      this.taskETIVO = var1;
   }

   public void setTaskType(String var1) {
      this.taskType = var1;
   }
}

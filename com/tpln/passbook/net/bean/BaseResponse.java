package com.tpln.passbook.net.bean;

import java.io.Serializable;

public class BaseResponse implements Serializable {
   public int code;
   private long currentTime;
   private int executeTime;
   private String httpStatus;
   public String message;
   private String path;
   private boolean success;
   private String tablestore;
   private String timestamp;
   private String timestampStr;
   private int totalRows;

   public int getCode() {
      return 0;
   }

   public long getCurrentTime() {
      return 0L;
   }

   public int getExecuteTime() {
      return 0;
   }

   public String getHttpStatus() {
      return null;
   }

   public String getMessage() {
      return null;
   }

   public String getPath() {
      return null;
   }

   public boolean getSuccess() {
      return false;
   }

   public String getTablestore() {
      return null;
   }

   public String getTimestamp() {
      return null;
   }

   public String getTimestampStr() {
      return null;
   }

   public int getTotalRows() {
      return 0;
   }

   public boolean isSuccess() {
      return false;
   }

   public void setCode(int var1) {
   }

   public void setCurrentTime(long var1) {
   }

   public void setExecuteTime(int var1) {
   }

   public void setHttpStatus(String var1) {
   }

   public void setMessage(String var1) {
   }

   public void setPath(String var1) {
   }

   public void setSuccess(boolean var1) {
   }

   public void setTablestore(String var1) {
   }

   public void setTimestamp(String var1) {
   }

   public void setTimestampStr(String var1) {
   }

   public void setTotalRows(int var1) {
   }
}

package com.tpln.classwork.entities;

import java.io.Serializable;
import java.util.List;

public class SecLevelForListBaseResponse implements Serializable {
   private String current;
   private boolean hitCount;
   private List<String> orders;
   private String pages;
   private boolean searchCount;
   private String size;
   private int total;

   public String getCurrent() {
      return null;
   }

   public List<String> getOrders() {
      return null;
   }

   public String getPages() {
      return null;
   }

   public String getSize() {
      return null;
   }

   public int getTotal() {
      return 0;
   }

   public boolean isHitCount() {
      return false;
   }

   public boolean isSearchCount() {
      return false;
   }

   public void setCurrent(String var1) {
   }

   public void setHitCount(boolean var1) {
   }

   public void setOrders(List<String> var1) {
   }

   public void setPages(String var1) {
   }

   public void setSearchCount(boolean var1) {
   }

   public void setSize(String var1) {
   }

   public void setTotal(int var1) {
   }
}

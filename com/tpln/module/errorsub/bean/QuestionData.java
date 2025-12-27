package com.tpln.module.errorsub.bean;

import java.io.Serializable;
import java.util.List;

public class QuestionData implements Serializable {
   private String createTime;
   private String id;
   private int indexSelect;
   private String questionTemplet;
   private int questionType;
   private String remarks;
   private List<SecondQuestionData> secondQuestion;
   private List<SecondQuestionExpData> secondQuestionExample;
   private int secondType;
   private int sequence;
   private String studentFeedbackFirstQuestionId;

   public String getCreateTime() {
      return null;
   }

   public String getId() {
      return null;
   }

   public int getIndexSelect() {
      return 0;
   }

   public String getQuestionTemplet() {
      return null;
   }

   public int getQuestionType() {
      return 0;
   }

   public String getRemarks() {
      return null;
   }

   public List<SecondQuestionData> getSecondQuestion() {
      return null;
   }

   public List<SecondQuestionExpData> getSecondQuestionExample() {
      return null;
   }

   public int getSecondType() {
      return 0;
   }

   public int getSequence() {
      return 0;
   }

   public String getStudentFeedbackFirstQuestionId() {
      return null;
   }

   public void setCreateTime(String var1) {
   }

   public void setId(String var1) {
   }

   public void setIndexSelect(int var1) {
   }

   public void setQuestionTemplet(String var1) {
   }

   public void setQuestionType(int var1) {
   }

   public void setRemarks(String var1) {
   }

   public void setSecondQuestion(List<SecondQuestionData> var1) {
   }

   public void setSecondQuestionExample(List<SecondQuestionExpData> var1) {
   }

   public void setSecondType(int var1) {
   }

   public void setSequence(int var1) {
   }

   public void setStudentFeedbackFirstQuestionId(String var1) {
   }
}

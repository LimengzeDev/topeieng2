package com.tpln.deepread.database

import com.tpln.deepread.model.YuSuModel
import java.util.ArrayList

class PutReadStatusJsonModel {
   public final var bookBranch: String?
      internal set
   public final var bookID: String?
      internal set
   public final var bookListType: String?
      internal set
   public final var bookSource: String?
      internal set
   public final var functionType: Int
      internal set
   public final var readSecond: Long
      internal set
   public final var readSentenceNum: Int
      internal set
   public final var readTime: String?
      internal set
   public final var sentenceIndexs: String?
      internal set
   public final var skillID: String?
      internal set
   public final var startReadSentenceIndex: Int
      internal set
   public final var studentTaskBookID: String?
      internal set
   public final var studentTaskID: String?
      internal set
   public final var taskBookType: Int
      internal set
   public final var teacherTaskID: String?
      internal set
   public final var uploadClassificationParams: ArrayList<YuSuModel>?
      internal set
   public final var uploadNumber: String?
      internal set

}

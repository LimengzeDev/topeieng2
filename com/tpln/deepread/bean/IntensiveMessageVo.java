package com.tpln.deepread.bean

class IntensiveMessageVo(bookId: String,
   videoId: String,
   bookLevel: Int,
   rightRate: Int,
   wordNum: Int,
   senNum: Int,
   bookName: String,
   downloadPath: String,
   pwd: String,
   oldBookName: String,
   coverUrl: String,
   quizRightRate: Float,
   readSecond: Int,
   studentId: Int,
   auditStatus: Int,
   lastRead: Int,
   isTitle: Boolean,
   throughStatus: Int,
   serialNumber: String,
   lockStatus: Int?
) {
   public final var auditStatus: Int
      internal set
   public final var bookId: String
      internal set
   public final var bookLevel: Int
      internal set
   public final var bookName: String
      internal set
   public final var coverUrl: String
      internal set
   public final var downloadPath: String
      internal set
   public final var isTitle: Boolean
      internal set
   public final var lastRead: Int
      internal set
   public final var lockStatus: Int?
      internal set
   public final var oldBookName: String
      internal set
   public final var pwd: String
      internal set
   public final var quizRightRate: Float
      internal set
   public final var readSecond: Int
      internal set
   public final var rightRate: Int
      internal set
   public final var senNum: Int
      internal set
   public final var serialNumber: String
      internal set
   public final var studentId: Int
      internal set
   public final var throughStatus: Int
      internal set
   public final var videoId: String
      internal set
   public final var wordNum: Int
      internal set

   fun IntensiveMessageVo() {
   }

}

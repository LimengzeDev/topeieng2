package com.tpln.core.router

class Note {
   @JvmStatic
   public Note.Companion Companion = new Note.Companion(null);
   @JvmStatic
   public java.lang.String add_note_msg = "/tpnote/add_note";
   @JvmStatic
   public java.lang.String delete_note_msg = "/tpnote/delete_note";
   @JvmStatic
   public java.lang.String modify_note_msg = "/tpnote/modify_note";
   @JvmStatic
   public java.lang.String my_note = "/tpnote/tpmynote";
   @JvmStatic
   public java.lang.String my_note_list = "/tpnote/tpmynotelist";
   @JvmStatic
   private java.lang.String note = "/tpnote/";
   @JvmStatic
   public java.lang.String note_detail = "/tpnote/notedetail";
   @JvmStatic
   public java.lang.String write_note = "/tpnote/tpwritenote";


   companion object Companion private constructor() {
      public const val add_note_msg: String
      public const val delete_note_msg: String
      public const val modify_note_msg: String
      public const val my_note: String
      public const val my_note_list: String
      private const val note: String
      public const val note_detail: String
      public const val write_note: String

   }
}

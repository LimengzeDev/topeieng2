package com.tpln.mailbox.constant

import com.tpln.core.base.constants.ConstantsKt

object LetterConstants private constructor() {
   @JvmStatic
   public LetterConstants INSTANCE = new LetterConstants();

   public const val ACTION_PERSONAL_SCOCIETY_PWD: String = "action.personal_society_pwd"
   public const val CONTACTS: String = "contacts"
   public const val CONTENT: String = "content"
   public const val DRAFT_DIARY: String = "drafit_diary"
   public const val DRAFT_LETTER: String = "drafit_letter"
   public const val FORWARD_TO_PWD_SET: Int = 13
   public const val IMAGE_PATH: String = "image_path"
   public const val KEY: String = "key"
   public const val KEY_BEAN: String = "key_bean"
   public const val KEY_CROP: String = "key_crop"
   public const val KEY_EDIT: String = "key_edit"
   public const val KEY_TITLE: String = "key_title"
   public const val KEY_TYPE: String = "key_type"
   public const val KEY_TYPE_PAGE: String = "type_page"
   public const val KEY_USERID: String = "uid"
   public final val LETTER_CACHE_IMAGE_PATH: String
   public final val LETTER_CACHE_IMAGE_PATH_EDIT: String
   public final val LETTER_CACHE_RECORD: String
   public const val OPEN_FROM_KIND_DIARY: Int = 1
   public const val PAGESIZE_DEFALUT: String = "10"
   public const val PAGE_DIARY: Int = 5012
   public const val PAGE_LETTER_BOX: Int = 5013
   public const val PAGE_NUM: String = "pageNo"
   public const val PAGE_SIZE: String = "pageSize"
   public const val PLUGIN_PROVIDER: String = "/plugin/plugin_box/provider_plugin_skip"
   public const val PLUGIN_PROVIDER_DESC: String = "插件跳转服务"
   public const val POSITION: String = "position"
   public const val REQUEST_CODE_PREVIEW: Int = 200
   public const val SYN_ACTION_RECORD_SUCCESS: Int = 110
   public const val SYN_ACTION_WRITE: Int = 100
   public const val SYN_ACTION_WRITE_FAILED: Int = 101
   public const val SYN_LETTER_WRITE: Int = 1010
   public const val VALUE: String = "value"
   private final val letterBasePath: String
   public const val letterWriter: String = "letterWriter"

   @JvmStatic
   fun {
      var var0: StringBuilder = new StringBuilder();
      var0.append(ConstantsKt.getEnvPath());
      var0.append("/readapp/letterbox");
      var var3: java.lang.String = var0.toString();
      letterBasePath = var3;
      var var1: StringBuilder = new StringBuilder();
      var1.append(var3);
      var1.append("/img");
      var var2: java.lang.String = var1.toString();
      LETTER_CACHE_IMAGE_PATH = var2;
      var1 = new StringBuilder();
      var1.append(var2);
      var1.append("/edit");
      LETTER_CACHE_IMAGE_PATH_EDIT = var1.toString();
      var1 = new StringBuilder();
      var1.append(var3);
      var1.append("/record");
      LETTER_CACHE_RECORD = var1.toString();
   }

}

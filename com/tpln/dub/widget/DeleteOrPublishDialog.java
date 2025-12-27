package com.tpln.dub.widget;

import android.app.Dialog;
import android.content.Context;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tpln.dub.book.utils.DialogInterface;

public class DeleteOrPublishDialog implements DialogInterface {
   private Context context;
   protected Dialog dialog;
   protected int height;
   protected boolean isCancelable;
   protected boolean isCanceledOnTouchOutside;
   private boolean isPlayMp3;
   private final boolean isSetLayout;
   private boolean isShow;
   protected TextView tvAccpet;
   protected TextView tvCancel;
   protected TextView tvTitle;
   protected int width;

   public DeleteOrPublishDialog create(@NonNull Context var1) {
      return null;
   }

   public DeleteOrPublishDialog dismiss() {
      return null;
   }

   public boolean isShow() {
      return false;
   }

   public boolean isShowing() {
      return false;
   }

   @Nullable
   @Override
   public DialogInterface setAccpet(@Nullable String var1, @Nullable DialogInterface.onDialogAccpetClickListener<String> var2) {
      return null;
   }

   public DeleteOrPublishDialog setCancel(String var1, DialogInterface.onDialogCancelClickListener var2) {
      return null;
   }

   public DeleteOrPublishDialog setContent(String var1) {
      return this;
   }

   public DeleteOrPublishDialog setHw(int var1, int var2) {
      return null;
   }

   public int setLayoutXml() {
      return 0;
   }

   public DeleteOrPublishDialog setMp3(String var1) {
      return null;
   }

   public DeleteOrPublishDialog setObj(Object var1) {
      return this;
   }

   public DeleteOrPublishDialog setTitle(@NonNull String var1) {
      return null;
   }

   public DeleteOrPublishDialog show() {
      return null;
   }
}

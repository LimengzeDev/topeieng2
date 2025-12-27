package com.tpln.classwork.grindears;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.DialogInterface.OnDismissListener;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout.LayoutParams;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.classword.R.id;
import com.tpln.classword.R.layout;
import com.tpln.classword.R.style;
import com.tpln.classwork.ClassWorkContsKt;
import com.tpln.classwork.DensityUtilsKt;
import com.tpln.classwork.adapter.StuWorkAdapter;
import com.tpln.classwork.adapter.StuWorkAdapter.OnETIClickListener;
import com.tpln.classwork.entities.ETIChildBean;
import com.tpln.classwork.entities.StuWorkBean;
import com.tpln.view.theme.ThemeExpandKt;
import java.util.ArrayList;
import java.util.List;

public class StuHomeworkDialog implements OnClickListener {
   private int count;
   private NestedScrollView homeScrollView;
   private RecyclerView homeworkRv;
   private ImageView ivHead;
   private ImageView ivWork;
   private LinearLayout llContent;
   private LinearLayout llInner;
   private StuHomeworkDialog.OnDialogDismissListener onDialogDismissListener;
   private StuHomeworkDialog.OnWorkDialogItemListener onWorkDialogItemListener;
   private Dialog stuHomeDialog;
   private StuWorkAdapter stuWorkAdapter;
   private ArrayList<StuWorkBean> totalList;
   private ImageView tvClose;
   private TextView tvTitleTotal;
   private View v;

   public Dialog createDialog(Context var1) {
      View var2 = LayoutInflater.from(var1).inflate(layout.dialog_homework_home, null);
      this.v = var2;
      this.tvClose = (ImageView)var2.findViewById(id.iv_close_dialog_homework);
      this.llContent = (LinearLayout)this.v.findViewById(id.ll_content);
      this.llInner = (LinearLayout)this.v.findViewById(id.ll_inner);
      this.ivHead = (ImageView)this.v.findViewById(id.iv_i_head);
      this.ivWork = (ImageView)this.v.findViewById(id.iv_work);
      this.tvClose.setOnClickListener(this);
      this.tvTitleTotal = (TextView)this.v.findViewById(id.tv_title_total);
      RecyclerView var3 = (RecyclerView)this.v.findViewById(id.rv_homework);
      this.homeworkRv = var3;
      var3.setLayoutManager(new LinearLayoutManager(var1));
      StuWorkAdapter var4 = new StuWorkAdapter(var1);
      this.stuWorkAdapter = var4;
      this.homeworkRv.setAdapter(var4);
      Dialog var5 = new Dialog(var1, style.student_classwork_dialog);
      this.stuHomeDialog = var5;
      var5.setContentView(this.v, new LayoutParams(DensityUtilsKt.dip2px(var1, 510.0F), -2));
      this.stuHomeDialog.setOnDismissListener(new OnDismissListener(this) {
         final StuHomeworkDialog this$0;

         public void onDismiss(DialogInterface var1) {
         }
      });
      this.stuWorkAdapter.setOnETIClickListener(new OnETIClickListener(this) {
         final StuHomeworkDialog this$0;

         public void onEtiItemClick(ETIChildBean var1) {
         }
      });
      this.stuHomeDialog.setCancelable(false);
      this.stuHomeDialog.setCanceledOnTouchOutside(false);
      this.stuHomeDialog.getWindow().setGravity(17);
      return this.stuHomeDialog;
   }

   public void dismiss() {
      Dialog var1 = this.stuHomeDialog;
      if (var1 != null && var1.getContext() != null && this.stuHomeDialog.isShowing()) {
         this.stuHomeDialog.dismiss();
      }
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      if (var1.getId() == id.iv_close_dialog_homework) {
         ClassWorkContsKt.setClickCloseCurrentDay(Boolean.TRUE);
         this.dismiss();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   @SuppressLint({"DefaultLocale"})
   public void setData(List<StuWorkBean> var1) {
      this.count = 0;
      ArrayList var2 = new ArrayList();
      this.totalList = var2;
      var2.addAll(var1);
      this.totalList.remove(0);
      this.stuWorkAdapter.setData(this.totalList);

      for (StuWorkBean var3 : var1) {
         if (var3.getNeedDetailTaskList() != null) {
            this.count = this.count + var3.getNeedDetailTaskList().size();
         }

         if (var3.getTaskETIVO() != null) {
            this.count++;
         }

         if (var3.getEarVOList() != null) {
            this.count++;
         }
      }

      this.tvTitleTotal.setText(String.format("你有%d个待完成作业", this.count));
   }

   public void setOnDialogDismissListener(StuHomeworkDialog.OnDialogDismissListener var1) {
      this.onDialogDismissListener = var1;
   }

   public void setOnWorkDialogItemListener(StuHomeworkDialog.OnWorkDialogItemListener var1) {
      this.onWorkDialogItemListener = var1;
   }

   public void show() {
      ThemeExpandKt.setViewThemeDrawableColor(this.llContent, "theme_work_color_dialog_stroke", "theme_work_color_dialog_stroke", 1.0F);
      ThemeExpandKt.setViewThemeHitColor(this.llInner, "theme_work_color_dialog_inner_solid", false, false);
      ThemeExpandKt.setViewThemeIcon(this.ivHead, "theme_work_icon_i_homework", false, false);
      ThemeExpandKt.setViewThemeIcon(this.ivWork, "theme_work_icon_homework", false, false);
      ThemeExpandKt.setViewThemeIcon(this.tvClose, "theme_work_icon_close_dialog_homework", true, false);
      Dialog var1 = this.stuHomeDialog;
      if (var1 != null && var1.getContext() != null) {
         this.stuHomeDialog.show();
      }
   }

   public interface OnDialogDismissListener {
      void onDialogDismiss();
   }

   public interface OnWorkDialogItemListener {
      void onETIClick(ETIChildBean var1);
   }
}

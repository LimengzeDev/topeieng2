package com.tope365.readapp.maincomponent.ui.activity;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.gson.Gson;
import com.readapp.basecommon.utils.MyUtils;
import com.readapp.basecommonnet.oldhelper.BaseResponse;
import com.readapp.basecommonnet.oldhelper.NetUrl;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.model.response.SpokenReadStatusResponse;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.PadType;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.refactor.R.drawable;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import java.util.HashMap;

@Route(
   name = "视频纠错",
   path = "/maincomponent/questionandfeedback"
)
public class QuestionAndFeedbackActivity extends BaseMvcActivity implements OnClickListener {
   private EditText mEditText;
   private int mIntFour;
   private int mIntOne = 0;
   private int mIntThree;
   private int mIntTwo = 0;
   private ImageView mIvFour;
   private ImageView mIvOne;
   private ImageView mIvQuestionInput;
   private ImageView mIvQuestionSelect;
   private ImageView mIvThree;
   private ImageView mIvTwo;
   private String mOralId;
   private int mQuestionType;
   private String mStringContent;
   private TextView mTvLength;
   private TextView mTvTitle;
   private RelativeLayout reQuestionBg;
   private TextView txt1;

   public QuestionAndFeedbackActivity() {
      this.mIntThree = 0;
      this.mIntFour = 0;
      this.mQuestionType = 0;
   }

   public boolean getBoolean(int var1) {
      boolean var2;
      if (var1 % 2 == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public int getQuestionType() {
      if (!this.getBoolean(this.mIntOne)) {
         this.mQuestionType = 1;
      } else if (!this.getBoolean(this.mIntTwo)) {
         this.mQuestionType = 2;
      } else if (!this.getBoolean(this.mIntThree)) {
         this.mQuestionType = 3;
      } else if (!this.getBoolean(this.mIntFour)) {
         this.mQuestionType = 4;
      } else {
         this.mQuestionType = 0;
      }

      return this.mQuestionType;
   }

   public void initBefore() {
      if (this.getIntent() != null) {
         Bundle var1 = this.getIntent().getExtras();
         if (var1 != null) {
            this.mOralId = var1.getString("oralID");
         }
      }
   }

   public void initView() {
      this.mTvTitle = (TextView)this.findViewById(id.tv_title);
      this.mIvOne = (ImageView)this.findViewById(id.question_and_feedback_selecter_iv_one);
      this.mIvTwo = (ImageView)this.findViewById(id.question_and_feedback_selecter_iv_two);
      this.mIvThree = (ImageView)this.findViewById(id.question_and_feedback_selecter_iv_three);
      this.mIvFour = (ImageView)this.findViewById(id.question_and_feedback_selecter_iv_four);
      this.mEditText = (EditText)this.findViewById(id.question_and_feedback_edit);
      this.mTvLength = (TextView)this.findViewById(id.question_and_feedback_textlength);
      this.txt1 = (TextView)this.findViewById(id.txt1);
      this.mIvQuestionInput = (ImageView)this.findViewById(id.iv_question_input);
      this.mIvQuestionSelect = (ImageView)this.findViewById(id.iv_question_select);
      this.reQuestionBg = (RelativeLayout)this.findViewById(id.re_question_bg);
      this.mIvQuestionInput.setImageResource(drawable.icon_question_and_feedback_input);
      this.mIvQuestionSelect.setImageResource(drawable.icon_question_and_feedback_selecter);
      this.reQuestionBg.setBackgroundResource(drawable.bg_question_and_feedback);
      this.setOnClickListener(id.rl_title);
      this.setOnClickListener(id.question_and_feedback_selecter_layout_one);
      this.setOnClickListener(id.question_and_feedback_selecter_layout_two);
      this.setOnClickListener(id.question_and_feedback_selecter_layout_three);
      this.setOnClickListener(id.question_and_feedback_selecter_layout_four);
      this.setOnClickListener(id.question_and_feedback_submit);
      this.mEditText.setLongClickable(false);
   }

   public void initdata() {
      this.mTvTitle.setText(string.title_question_and_feedback);
      TextView var2 = this.txt1;
      StringBuilder var1 = new StringBuilder();
      var1.append(ResourceUtils.getString(string.question_and_feedback_tip1));
      var1.append(ResourceUtils.getString(string.question_and_feedback_tip2));
      var2.setText(var1.toString());
      this.mEditText.addTextChangedListener(new TextWatcher(this) {
         final QuestionAndFeedbackActivity this$0;

         public void afterTextChanged(Editable var1) {
         }

         public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
         }

         public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
         }
      });
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      int var2 = var1.getId();
      if (var2 == id.rl_title) {
         this.finish();
      } else if (var2 == id.question_and_feedback_selecter_layout_one) {
         this.setIvDefault(this.mIvTwo, this.mIvThree, this.mIvFour);
         this.mIntTwo = 0;
         this.mIntThree = 0;
         this.mIntFour = 0;
         var2 = this.mIntOne + 1;
         this.mIntOne = var2;
         this.switchIv(this.mIvOne, var2);
      } else if (var2 == id.question_and_feedback_selecter_layout_two) {
         this.setIvDefault(this.mIvOne, this.mIvThree, this.mIvFour);
         this.mIntOne = 0;
         this.mIntThree = 0;
         this.mIntFour = 0;
         var2 = this.mIntTwo + 1;
         this.mIntTwo = var2;
         this.switchIv(this.mIvTwo, var2);
      } else if (var2 == id.question_and_feedback_selecter_layout_three) {
         this.setIvDefault(this.mIvOne, this.mIvTwo, this.mIvFour);
         this.mIntOne = 0;
         this.mIntTwo = 0;
         this.mIntFour = 0;
         var2 = this.mIntThree + 1;
         this.mIntThree = var2;
         this.switchIv(this.mIvThree, var2);
      } else if (var2 == id.question_and_feedback_selecter_layout_four) {
         this.setIvDefault(this.mIvOne, this.mIvTwo, this.mIvThree);
         this.mIntOne = 0;
         this.mIntTwo = 0;
         this.mIntThree = 0;
         var2 = this.mIntFour + 1;
         this.mIntFour = var2;
         this.switchIv(this.mIvFour, var2);
      } else if (var2 == id.question_and_feedback_submit) {
         String var3 = this.mEditText.getText().toString();
         this.mStringContent = var3;
         if (TextUtils.isEmpty(var3)
            && this.getBoolean(this.mIntOne)
            && this.getBoolean(this.mIntTwo)
            && this.getBoolean(this.mIntThree)
            && this.getBoolean(this.mIntFour)) {
            this.showToast(this.getResources().getString(string.feedback_not_empty));
         } else {
            HashMap var9 = new HashMap();
            StringBuilder var4 = new StringBuilder();
            var4.append(this.getQuestionType());
            var4.append("");
            var9.put("oralFeedbackReasonId", var4.toString());
            if (TextUtils.isEmpty(this.mStringContent)) {
               var9.put("feedbackContent", "");
            } else {
               var9.put("feedbackContent", this.mStringContent);
            }

            var4 = new StringBuilder();
            var4.append(this.mOralId);
            var4.append("");
            var9.put("oralId", var4.toString());
            this.toNetWorkNew(
               NetUrl.VIDEOFEEDBACK, new Gson().toJson(var9), SpokenReadStatusResponse.class, this.getResources().getString(string.feedback_getting)
            );
         }
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
      this.disPross();
      if (var1 == 148) {
         BaseResponse var4 = (BaseResponse)var3;
         this.showToast(var4.message);
         if (var4.code == 0) {
            this.finish();
         }
      }
   }

   public void onfail(int var1, String var2) {
      this.disPross();
      this.showToast(MyUtils.getString(string.error_data));
   }

   public void reflash() {
      EditText var1 = this.mEditText;
      var1.setSelection(var1.getText().length());
   }

   public boolean setHasWL() {
      return false;
   }

   public void setIvDefault(ImageView... var1) {
      int var3 = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         var1[var2].setSelected(false);
      }
   }

   public String setTag() {
      return this.getString(string.title_question_and_feedback);
   }

   public int setXMLView() {
      return PadType.I5 != AppManagerKt.getDeviceType() && PadType.I5NORMAL != AppManagerKt.getDeviceType()
         ? layout.activity_question_and_feedback
         : layout.activity_question_and_feedback_i5;
   }

   public void switchIv(ImageView var1, int var2) {
      if (this.getBoolean(var2)) {
         this.switchIv(var1, false);
      } else {
         this.switchIv(var1, true);
      }
   }

   public void switchIv(ImageView var1, boolean var2) {
      var1.setSelected(var2);
   }
}

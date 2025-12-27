package com.tope365.readapp.maincomponent.ui.activity.personal;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommonnet.interfaces.OnServerResponseListener;
import com.readapp.basecommonnet.retrofit.BaseModel;
import com.readapp.basecommonnet.retrofit.newModel.LableInfo;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.tope365.readapp.maincomponent.ui.adapter.LableEditAdapter;
import com.tope365.readapp.maincomponent.ui.adapter.LableEditAdapter.OnTagClickListener;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.ToastUtils;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.module.message.SplitRequest;
import com.tpln.refactor.R.string;
import com.tpln.refactor.databinding.ActivityLableEditBinding;
import com.tpln.view.widget.sougoutext.CloudEditText;
import com.tpln.view.widget.sougoutext.CloudEditText.OnCloudChangeListener;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s.h.e.l.l.C;

@Route(
   name = "习题存折，标签编辑",
   path = "/maincomponent/lable_edit"
)
public class LableEditActivity extends BaseBlueTitleActivity {
   private static final String TAG = LableEditActivity.class.getSimpleName();
   private ActivityLableEditBinding binding;
   private String boodID;
   private String favoriteSentenceID;
   private LableEditAdapter mAdapter;
   private int mCurrentWhat;
   private final OnClickListener mOnClickListener;
   private final OnCloudChangeListener mOnCloudChangeListener = new OnCloudChangeListener(this) {
      final LableEditActivity this$0;

      public void onChange(boolean var1, List<String> var2) {
      }
   };
   private final OnTagClickListener mOnTagClickListener;
   private final OnServerResponseListener onServerResponseListener;
   private String sentenceIndex;
   private String tagType;

   static {
      C.i(167772182);
   }

   public LableEditActivity() {
      this.mOnClickListener = new com.tope365.readapp.maincomponent.ui.activity.personal.a(this);
      this.mOnTagClickListener = new OnTagClickListener(this) {
         final LableEditActivity this$0;

         public void onClick(int var1, LableInfo var2) {
         }
      };
      this.onServerResponseListener = new OnServerResponseListener(this) {
         final LableEditActivity this$0;

         public void error(int var1, Throwable var2) {
         }

         public void reTry(int var1) {
         }

         public void success(int var1, boolean var2, BaseModel var3) {
         }
      };
   }

   private void requestLableDatas() {
      HashMap var1 = new HashMap();
      var1.put("bookId", this.boodID);
      var1.put("sentenceIndex", this.sentenceIndex);
      var1.put("tagType", this.tagType);
      SplitRequest.getInstance().studentFavoriteSentenceEdit(this, JsonUtil.INSTANCE.toJson(var1), this.onServerResponseListener);
   }

   public boolean dispatchTouchEvent(MotionEvent var1) {
      if (var1.getAction() != 0) {
         return this.getWindow().superDispatchTouchEvent(var1) ? true : this.onTouchEvent(var1);
      } else {
         if (this.isShouldHideInput(this.getCurrentFocus(), var1)) {
            List var2 = this.binding.cetText.getAllReturnStringList();
            if (!this.mAdapter.isHave(var2)) {
               if (var2 == null || var2.size() <= 0 || var2.size() > 5) {
                  ToastUtils.show(AppManagerKt.getApplication(), this.getString(string.error_max_tag));
                  this.binding.cetText.clearFastSpans();
               } else if (!this.binding.cetText.isHave()) {
                  this.binding.cetText.flushSpans(false);
                  this.mAdapter.notifyDataChanged(var2);
               }
            }
         }

         return super.dispatchTouchEvent(var1);
      }
   }

   public void init() {
      this.showLoadDialog(this.getString(string.data_isdoing));
      int var1 = this.mCurrentWhat;
      if (var1 != 2111) {
         if (var1 == 2112) {
            this.requestLableUpdate();
         }
      } else {
         this.requestLableDatas();
      }
   }

   public boolean isShouldHideInput(View var1, MotionEvent var2) {
      boolean var9 = var1 instanceof CloudEditText;
      boolean var8 = false;
      boolean var7 = var8;
      if (var9) {
         int[] var10 = new int[]{0, 0};
         var1.getLocationInWindow(var10);
         int var6 = var10[0];
         int var3 = var10[1];
         int var4 = var1.getHeight();
         int var5 = var1.getWidth();
         if (var2.getX() > (float)var6 && var2.getX() < (float)(var5 + var6) && var2.getY() > (float)var3 && var2.getY() < (float)(var4 + var3)) {
            return var8;
         }

         var7 = true;
      }

      return var7;
   }

   protected native void onCreate(Bundle var1);

   public void requestLableUpdate() {
      List var2 = this.binding.cetText.getAllReturnStringList();
      JSONArray var1 = new JSONArray();
      Iterator var6 = var2.iterator();

      while (var6.hasNext()) {
         var1.put((String)var6.next());
      }

      JSONObject var7 = new JSONObject();

      try {
         StringBuilder var3 = new StringBuilder();
         var3.append("");
         var3.append(this.favoriteSentenceID);
         var7.put("favoriteSentenceId", var3.toString());
         var3 = new StringBuilder();
         var3.append("");
         var3.append(this.boodID);
         var7.put("bookId", var3.toString());
         var3 = new StringBuilder();
         var3.append("");
         var3.append(this.sentenceIndex);
         var7.put("sentenceIndex", var3.toString());
         var7.put("sentenceTags", var1);
         if (var1.length() == 0 || "[]".equals(var7)) {
            ToastUtils.show(AppManagerKt.getApplication(), ResourceUtils.getString(string.spoken_lable));
            return;
         }
      } catch (JSONException var4) {
         var4.printStackTrace();
      }

      StringBuilder var5 = new StringBuilder();
      var5.append("");
      var5.append(var7);
      L.e(var5.toString());
      this.showLoadDialog(this.getString(string.data_isrequest));
      SplitRequest.getInstance().addSentenceTags(this, var7.toString(), this.onServerResponseListener);
   }
}

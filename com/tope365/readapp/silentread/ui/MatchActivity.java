package com.tope365.readapp.silentread.ui;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.view.animation.Animation.AnimationListener;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.readapp.basecommon.commonutils.NoFastClickUtils;
import com.readapp.basecommon.utils.SilentExamCacheUtils;
import com.readapp.basecommonnet.oldhelper.NetUrl;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tope365.readapp.silentread.entity.RandomPkResponse;
import com.tope365.readapp.silentread.utils.GlideLoadUtils;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.ToastUtils;
import com.tpln.core.utils.net.NetworkUtilsKt;
import com.tpln.refactor.R.anim;
import com.tpln.refactor.R.color;
import com.tpln.refactor.R.dimen;
import com.tpln.refactor.R.drawable;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import s.h.e.l.l.C;

@Route(
   name = "随机匹配页面",
   path = "/enread/randommatch"
)
public class MatchActivity extends BaseMvcActivity implements OnClickListener, RequestListener<Drawable> {
   private String bookId;
   private int challengeType;
   private int count;
   private RelativeLayout emptyLayout;
   private boolean hasEnterExamTest = false;
   private boolean isBack;
   private ImageView ivBack;
   private ImageView ivHead;
   private ImageView ivLeft;
   private ImageView ivMatching;
   private ImageView ivPk;
   private ImageView ivPlaceHolder;
   private ImageView ivRight;
   private ImageView ivStatus;
   private Animation leftInAnimation;
   private ConstraintLayout leftLayout;
   private TranslateAnimation leftTranslate;
   private String pkHead;
   private String pkId;
   private String pkName;
   private Animation rightInAnimation;
   private ConstraintLayout rightLayout;
   private TranslateAnimation rightTranslate;
   private ScaleAnimation scaleAnimation;
   private TextView tvNameLeft;
   private TextView tvNameRight;
   private TextView tvPlaceHolder;
   private TextView tvRetry;
   private TextView tvStatus;
   private TextView tvTitle;
   private ConstraintLayout userInfoLayout;

   static {
      C.i(167772186);
   }

   public MatchActivity() {
      this.challengeType = 1;
      this.count = 0;
   }

   private void executeAnimations() {
      Animation var1 = AnimationUtils.loadAnimation(this, anim.anim_pk_left_in);
      this.leftInAnimation = var1;
      var1.setFillAfter(true);
      this.leftLayout.startAnimation(this.leftInAnimation);
      var1 = AnimationUtils.loadAnimation(this, anim.anim_pk_right_in);
      this.rightInAnimation = var1;
      var1.setFillAfter(true);
      this.rightLayout.startAnimation(this.rightInAnimation);
      ScaleAnimation var3 = new ScaleAnimation(2.0F, 1.0F, 2.0F, 1.0F, 1, 0.5F, 1, 0.5F);
      this.scaleAnimation = var3;
      var3.setDuration(20L);
      this.rightInAnimation.setAnimationListener(new AnimationListener(this) {
         final MatchActivity this$0;

         public void onAnimationEnd(Animation var1) {
         }

         public void onAnimationRepeat(Animation var1) {
         }

         public void onAnimationStart(Animation var1) {
         }
      });
      this.scaleAnimation.setAnimationListener(new AnimationListener(this) {
         final MatchActivity this$0;

         public void onAnimationEnd(Animation var1) {
         }

         public void onAnimationRepeat(Animation var1) {
         }

         public void onAnimationStart(Animation var1) {
         }
      });
   }

   private void loadNetErrorPage() {
      this.emptyLayout.setVisibility(0);
      this.tvRetry.setVisibility(0);
      this.ivPlaceHolder.setBackgroundResource(drawable.icon_holder_net_error);
      this.tvPlaceHolder.setText(this.getResources().getString(string.net_error_click_retry));
   }

   private void loadPlayerInfo(String var1, String var2) {
      int var4 = (int)this.getResources().getDimension(dimen.x2);
      TPSKV var7 = TPSKV.INSTANCE;
      String var6 = TPSKVExtKt.getStudentAvatar(var7);
      int var3 = color.white;
      int var5 = drawable.icon_sr_default_head;
      GlideLoadUtils.loadCircleImageWithBorder(this, var6, var3, var5, var4, this.ivLeft, this);
      this.tvNameLeft.setText(TPSKVExtKt.getEnStudentName(var7));
      if (!TextUtils.isEmpty(var1)) {
         this.tvNameRight.setText(var1);
      }

      GlideLoadUtils.loadCircleImageWithBorder(this, var2, var3, var5, var4, this.ivRight, this);
   }

   private void loadServerErrorPage() {
      this.emptyLayout.setVisibility(0);
      this.tvRetry.setVisibility(0);
      this.ivPlaceHolder.setBackgroundResource(drawable.icon_holder_empty);
      this.tvPlaceHolder.setText(this.getResources().getString(string.server_error_retry));
   }

   private void matchPkPlayer() {
      GlideLoadUtils.loadAnGif(this, drawable.icon_matching, this.ivMatching);
      if (!NetworkUtilsKt.isNetConnected()) {
         this.loadNetErrorPage();
      } else {
         NetUrl var1 = NetUrl.RANDOMMATCH;
         StringBuilder var2 = new StringBuilder();
         var2.append("english-book-web/silence/randomMatching/");
         var2.append(this.bookId);
         var1.setUrl(var2.toString());
         this.toNetWorkNew(NetUrl.RANDOMMATCH, null, RandomPkResponse.class, null);
      }
   }

   private void showMatchResultLayout() {
      if (this.challengeType == 1) {
         this.ivHead.setVisibility(8);
         this.ivMatching.setVisibility(8);
         this.tvStatus.setText(this.getString(string.random_match_success));
      } else {
         this.tvStatus.setText(this.getString(string.ready_success));
      }

      this.userInfoLayout.setVisibility(0);
      this.executeAnimations();
   }

   public void initBefore() {
      this.challengeType = this.getIntent().getExtras().getInt("challenge_type");
      this.bookId = this.getIntent().getExtras().getString("bookID");
      this.pkId = this.getIntent().getStringExtra("pkId");
      this.pkName = this.getIntent().getStringExtra("pkName");
      this.pkHead = this.getIntent().getStringExtra("pkHead");
   }

   public void initView() {
      this.ivBack = (ImageView)this.findViewById(id.iv_back);
      this.ivHead = (ImageView)this.findViewById(id.iv_head);
      this.ivStatus = (ImageView)this.findViewById(id.iv_silent_status);
      this.ivMatching = (ImageView)this.findViewById(id.iv_match_status);
      this.leftLayout = (ConstraintLayout)this.findViewById(id.layout_left);
      this.rightLayout = (ConstraintLayout)this.findViewById(id.layout_right);
      this.ivLeft = (ImageView)this.findViewById(id.ivLeft);
      this.ivRight = (ImageView)this.findViewById(id.ivRight);
      this.tvNameLeft = (TextView)this.findViewById(id.tv_left_name);
      this.tvNameRight = (TextView)this.findViewById(id.tv_right_name);
      this.userInfoLayout = (ConstraintLayout)this.findViewById(id.layout_user_info);
      this.ivPk = (ImageView)this.findViewById(id.iv_pk);
      this.tvStatus = (TextView)this.findViewById(id.tv_status);
      this.tvTitle = (TextView)this.findViewById(id.tv_title);
      if (this.challengeType == 1) {
         this.emptyLayout = (RelativeLayout)this.findViewById(id.empty_layout);
         this.ivPlaceHolder = (ImageView)this.findViewById(id.iv_place_holder);
         this.tvPlaceHolder = (TextView)this.findViewById(id.tv_place_holder);
         TextView var1 = (TextView)this.findViewById(id.tv_retry);
         this.tvRetry = var1;
         var1.setOnClickListener(this);
         this.ivMatching.setVisibility(0);
         this.ivHead.setVisibility(0);
         this.tvStatus.setText(this.getResources().getString(string.random_match_ing));
         this.tvTitle.setText(this.getResources().getString(string.random_match));
      } else {
         this.tvStatus.setText(this.getResources().getString(string.friend_ready_ing));
         this.tvTitle.setText(this.getResources().getString(string.challenge_friend));
      }

      this.ivBack.setOnClickListener(this);
   }

   public void initdata() {
      GlideLoadUtils.loadAnGifOneTimes(this, drawable.icon_silent_read_status, this.ivStatus);
      if (this.challengeType == 1) {
         this.matchPkPlayer();
      } else {
         this.loadPlayerInfo(this.pkName, this.pkHead);
      }
   }

   public void onBackPressed() {
      this.isBack = true;
      super.onBackPressed();
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      int var2 = var1.getId();
      if (var2 == id.iv_back) {
         if (NoFastClickUtils.isFastClick()) {
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
            return;
         }

         this.isBack = true;
         this.finish();
      } else if (var2 == id.tv_retry) {
         if (NoFastClickUtils.isFastClick()) {
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
            return;
         }

         this.matchPkPlayer();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   protected native void onCreate(Bundle var1);

   protected void onDestroy() {
      super.onDestroy();
      this.leftLayout.clearAnimation();
      this.rightLayout.clearAnimation();
      this.ivPk.clearAnimation();
      if (this.hasEnterExamTest) {
         SilentExamCacheUtils.pauseCountScreenTime();
      } else {
         SilentExamCacheUtils.resetScreenTime();
      }
   }

   public boolean onLoadFailed(@Nullable GlideException var1, Object var2, Target<Drawable> var3, boolean var4) {
      this.showMatchResultLayout();
      return false;
   }

   protected void onPause() {
      super.onPause();
      SilentExamCacheUtils.pauseCountScreenTime();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean onResourceReady(Drawable var1, Object var2, Target<Drawable> var3, DataSource var4, boolean var5) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label128: {
         int var6;
         try {
            var6 = this.count + 1;
            this.count = var6;
         } catch (Throwable var26) {
            var10000 = var26;
            boolean var10001 = false;
            break label128;
         }

         if (var6 == 2) {
            try {
               this.showMatchResultLayout();
            } catch (Throwable var25) {
               var10000 = var25;
               boolean var28 = false;
               break label128;
            }
         }

         label117:
         try {
            // $VF: monitorexit
            return false;
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var29 = false;
            break label117;
         }
      }

      while (true) {
         Throwable var27 = var10000;

         try {
            // $VF: monitorexit
            throw var27;
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var30 = false;
            continue;
         }
      }
   }

   protected void onResume() {
      super.onResume();
      SilentExamCacheUtils.startCountScreenTime();
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
      if (var1 == 923) {
         RandomPkResponse var4 = (RandomPkResponse)var3;
         if (var4 != null && var4.getCode() == 0 && var4.getData() != null) {
            if (this.emptyLayout.getVisibility() == 0) {
               this.emptyLayout.setVisibility(8);
            }

            this.pkId = var4.getData().getPkStudentId();
            this.loadPlayerInfo(var4.getData().getPkStudentName(), var4.getData().getPkPortraitUrl());
         } else {
            this.showToast(var4.message);
            this.loadServerErrorPage();
         }
      }
   }

   public void onfail(int var1, String var2) {
      if (var1 == 923) {
         ToastUtils.show(AppManagerKt.getApplication(), var2);
         this.loadServerErrorPage();
      }
   }

   public void reflash() {
   }

   public boolean setHasWL() {
      return true;
   }

   public String setTag() {
      return null;
   }

   public int setXMLView() {
      return layout.sr_activity_match;
   }
}

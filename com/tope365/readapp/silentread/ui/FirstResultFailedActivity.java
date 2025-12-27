package com.tope365.readapp.silentread.ui;

import android.graphics.drawable.Drawable;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.silentread.entity.SilentExamTestUpdateResponse.SilentExamTestUpdateModel;
import com.tpln.core.router.provider.StatisticService;

@Route(
   name = "默读首次答题结果失败页面",
   path = "/silentread/firstresultfailed"
)
public class FirstResultFailedActivity extends BaseMvcActivity implements RequestListener<Drawable> {
   private LinearLayout bottomLl;
   private int count;
   private int isFavorite;
   private boolean isLow;
   private ImageView ivCollect;
   private ImageView ivGoldRate;
   private ImageView ivLeft;
   private RelativeLayout ivResult;
   private ImageView ivResultShine;
   private ImageView ivRight;
   private ImageView ivpK;
   private Animation leftInAnimation;
   private ConstraintLayout leftLayout;
   private TranslateAnimation leftTranslate;
   private StatisticService mStatisticService;
   private SilentExamTestUpdateModel model;
   private LinearLayout operation_layout2;
   private Animation rightInAnimation;
   private ConstraintLayout rightLayout;
   private TranslateAnimation rightTranslate;
   private ScaleAnimation scaleAnimation;
   private TextView tvAnalysic;
   private TextView tvBookLevel;
   private TextView tvContinue;
   private TextView tvLeft;
   private TextView tvNextModule2;
   private TextView tvRateLeft;
   private TextView tvRateRight;
   private TextView tvRight;
   private TextView tvRightNum;
   private TextView tvTimeLeft;
   private TextView tvTimeRight;
   private TextView tvTryAgain;
   private TextView tvWrongNum;

   private void collectOrUncollectBook() {
   }

   private void executeAnimations() {
   }

   private String getAnswer(int var1) {
      return null;
   }

   private void toRecommendPage() {
   }

   public void initBefore() {
   }

   public void initView() {
   }

   public void initdata() {
   }

   protected void onDestroy() {
   }

   public boolean onLoadFailed(@Nullable GlideException var1, Object var2, Target<Drawable> var3, boolean var4) {
      return false;
   }

   public boolean onResourceReady(Drawable var1, Object var2, Target<Drawable> var3, DataSource var4, boolean var5) {
      return false;
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
   }

   public void onfail(int var1, String var2) {
   }

   public void reflash() {
   }

   public boolean setHasWL() {
      return false;
   }

   public String setTag() {
      return null;
   }

   public int setXMLView() {
      return 0;
   }
}

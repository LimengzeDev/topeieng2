package com.tope365.readapp.silentread.ui;

import android.graphics.drawable.Drawable;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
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
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.silentread.entity.SilentExamTestUpdateResponse.SilentExamTestUpdateModel;
import com.tope365.readapp.silentread.widget.ScoreView;
import com.tpln.core.router.provider.StatisticService;

@Route(
   name = "默读首次答题结果成功页面",
   path = "/silentread/firstresultsuccess"
)
public class FirstResultSuccessActivity extends BaseMvcActivity implements RequestListener<Drawable> {
   private int count;
   private Animation countryTranslate;
   private Animation gradeTranslate;
   private RelativeLayout ivCountryRank;
   private ImageView ivGoldRate;
   private RelativeLayout ivGradeRank;
   private ImageView ivLeft;
   private ImageView ivLeftResult;
   private RelativeLayout ivResult;
   private ImageView ivResultShine;
   private ImageView ivRight;
   private ImageView ivRightResult;
   private ImageView ivpK;
   private Animation leftInAnimation;
   private ConstraintLayout leftLayout;
   private TranslateAnimation leftTranslate;
   private StatisticService mStatisticService;
   private SilentExamTestUpdateModel model;
   private Animation rightInAnimation;
   private ConstraintLayout rightLayout;
   private TranslateAnimation rightTranslate;
   private ScaleAnimation scaleAnimation;
   private Animation scoreTranslate;
   private ScoreView svCountry;
   private ScoreView svGrade;
   private ScoreView svTotal;
   private TextView tvAnalysis;
   private TextView tvBookLevel;
   private TextView tvLeft;
   private TextView tvNextModule;
   private TextView tvRankCountry;
   private TextView tvRankGrade;
   private TextView tvRateLeft;
   private TextView tvRateRight;
   private TextView tvRight;
   private TextView tvRightNum;
   private TextView tvTimeLeft;
   private TextView tvTimeRight;
   private TextView tvWrongNum;

   private void executeAnimations() {
   }

   private void showCountryAnimation() {
   }

   private void startGradeAnimation() {
   }

   private void startResultAnimation() {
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

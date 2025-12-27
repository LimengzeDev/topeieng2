package com.tope365.readapp.silentread.ui;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.silentread.adapter.RankAdapter;
import com.tope365.readapp.silentread.entity.RankResponse.RankModel;
import java.text.SimpleDateFormat;
import java.util.List;

@Route(
   name = "排行榜页",
   path = "/silentread/rank"
)
public class RankActivity extends BaseMvcActivity implements OnClickListener {
   private String bookId;
   private int defaultSelect;
   private RelativeLayout emptyLayout;
   private ImageView ivBack;
   private ImageView ivFirst;
   private ImageView ivHolder;
   private ImageView ivSecond;
   private ImageView ivThird;
   private RankAdapter mAdapter;
   private RecyclerView mRecyclerView;
   private SimpleDateFormat sdf;
   private TextView tvFirstName;
   private TextView tvFirstRate;
   private TextView tvFirstTime;
   private TextView tvHolder;
   private TextView tvLeftTab;
   private TextView tvRetry;
   private TextView tvRightTab;
   private TextView tvSecondName;
   private TextView tvSecondRate;
   private TextView tvSecondTime;
   private TextView tvThirdName;
   private TextView tvThirdRate;
   private TextView tvThirdTime;

   private void getClassRank() {
   }

   private void getNationRank() {
   }

   private void loadDataPage(boolean var1) {
   }

   private void loadNetErrorPage() {
   }

   private void loadServerErrorPage() {
   }

   private void loadTopThree(List<RankModel> var1) {
   }

   private void loadTopThreeImgWithBorder(ImageView var1, String var2, int var3) {
   }

   private void selectGradeTab() {
   }

   private void selectNationTab() {
   }

   private void setRankEmpty(ImageView var1, TextView var2, TextView var3, TextView var4) {
   }

   private void setRankEmpty(ImageView var1, TextView var2, TextView var3, TextView var4, int var5) {
   }

   private void setRankInfo(ImageView var1, TextView var2, TextView var3, TextView var4, RankModel var5, int var6) {
   }

   private void setTopThreeEmpty() {
   }

   public void initBefore() {
   }

   public void initView() {
   }

   public void initdata() {
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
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

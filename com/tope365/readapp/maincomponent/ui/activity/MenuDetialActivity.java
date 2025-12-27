package com.tope365.readapp.maincomponent.ui.activity;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.View.OnClickListener;
import android.view.WindowManager.LayoutParams;
import android.view.animation.AccelerateInterpolator;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.AdapterView.OnItemClickListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.bigkoo.pickerview.builder.OptionsPickerBuilder;
import com.bigkoo.pickerview.listener.OnOptionsSelectListener;
import com.bigkoo.pickerview.view.OptionsPickerView;
import com.google.gson.Gson;
import com.readapp.basecommon.commonutils.image.IImageLoader.Options;
import com.readapp.basecommon.image.ImageLoaderUtil;
import com.readapp.basecommon.utils.MyUtils;
import com.readapp.basecommon.widget.BaseDialog;
import com.readapp.basecommonnet.oldhelper.BasePageResponse;
import com.readapp.basecommonnet.oldhelper.GetParams;
import com.readapp.basecommonnet.oldhelper.NetUrl;
import com.readapp.basecommonnet.oldhelper.PostParams;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.controller.adapter.BookTextListAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.BookTextTrueListAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.HomeWorkOriginAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.HomeWorkPublishingAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.HomeWorkVolumeAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.HomeWorkperiodAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.MenuDetialAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.MenuDetialPressAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.MenuDetialZeroAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.MenuDetialpartAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.MenuDetialvolumeAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.MenuTrueDetialAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.TrueTiTypeAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.BookTextListAdapter.onClickListener;
import com.tope365.readapp.maincomponent.model.bean.MaterialLessonModel;
import com.tope365.readapp.maincomponent.model.bean.MaterialLessonTrueInfoModel;
import com.tope365.readapp.maincomponent.model.bean.MaterialUnitListModel;
import com.tope365.readapp.maincomponent.model.bean.MaterialunitModel;
import com.tope365.readapp.maincomponent.model.bean.SaveResponseCityListMode;
import com.tope365.readapp.maincomponent.model.bean.SaveResponseInfoMode;
import com.tope365.readapp.maincomponent.model.bean.SelectTrueYearInfoMode;
import com.tope365.readapp.maincomponent.model.bean.MaterialunitModel.DataBean;
import com.tope365.readapp.maincomponent.model.bean.MaterialunitModel.DataBean.StartingPointBean;
import com.tope365.readapp.maincomponent.model.response.HomeWorkOriginResponse;
import com.tope365.readapp.maincomponent.model.response.HomeWorkPeriodResponse;
import com.tope365.readapp.maincomponent.model.response.HomeWorkPublishingResponse;
import com.tope365.readapp.maincomponent.model.response.HomeWorkVolumeResponse;
import com.tope365.readapp.maincomponent.model.response.MaterialLessonRepsonse;
import com.tope365.readapp.maincomponent.model.response.MaterialLessonTrueResponse;
import com.tope365.readapp.maincomponent.model.response.MaterialUnitListModelResponse;
import com.tope365.readapp.maincomponent.model.response.MaterialunitResponse;
import com.tope365.readapp.maincomponent.model.response.PeriodResponse;
import com.tope365.readapp.maincomponent.model.response.SaveResponse;
import com.tope365.readapp.maincomponent.model.response.SelectBookRecordRespone;
import com.tope365.readapp.maincomponent.model.response.SelectTrueYearResponse;
import com.tope365.readapp.maincomponent.model.response.TruetopicTypeResponse;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.L;
import com.tpln.refactor.R.color;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import com.tpln.refactor.R.style;
import com.tpln.sensors.SensorUtilsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

@Route(
   name = "教材选择",
   path = "/maincomponent/menudetail"
)
public class MenuDetialActivity extends BaseMvcActivity implements OnClickListener, OnItemClickListener {
   String PressID;
   private String TAG = "knowledge_MenuDetialActivity";
   MenuDetialpartAdapter adapter;
   BookTextListAdapter adapter_booktext;
   private MenuDetialAdapter adapter_period;
   private MenuDetialPressAdapter adapter_press;
   private MenuTrueDetialAdapter adapter_true;
   BookTextTrueListAdapter adapter_truebooktext;
   private MenuDetialZeroAdapter adapter_zero;
   private String bookKind;
   private String bookKinds;
   String cityID;
   private View coverSure;
   List<MaterialLessonModel> data;
   MaterialunitModel dataBean1;
   DataBean dataBean2;
   StartingPointBean dataBean3;
   Dialog dialog;
   private ImageView guideIv;
   private View guideView;
   private HomeWorkOriginAdapter homeWorkOriginAdapter;
   private HomeWorkVolumeAdapter homeWorkVolumeAdapter;
   int homeWorkgradeKind;
   private HomeWorkperiodAdapter homeWorkperiodAdapter;
   private boolean isClick;
   private String isFull_part;
   private String isFull_period;
   private String isFull_press;
   private String isFull_volume;
   private String isFull_zero;
   private String isSelectFive;
   private String isSelectFour;
   private String isSelectThird;
   private String isSelectTwo;
   String istrueType;
   String istrueTypeID;
   private ImageView iv_back;
   private ImageView iv_question_mark;
   private String json;
   private View lineView;
   private List<MaterialUnitListModel> listModels;
   private String mGuidePicUrl;
   String materialUnitID;
   MaterialunitResponse model;
   ListView myListView;
   private TextView noticeTv;
   private ArrayList<SaveResponseInfoMode> options1Items;
   private ArrayList<ArrayList<String>> options2Items;
   private ArrayList<SelectTrueYearInfoMode> options4Items;
   PeriodResponse periodResponse;
   String provinceID;
   String provincename;
   private BaseDialog questionMarkDialog;
   private int requestCode;
   private String requestTag = "";
   private String requestTags = "111";
   private String selectlcName;
   private String showTitle;
   String startingPointID;
   private LinearLayout startpoint_ll;
   int studySectionID;
   private String teachingMaterialId = "-1";
   String teacingid;
   String termKindID;
   private ListView textbookListview;
   private TrueTiTypeAdapter tiTypeAdapter;
   private String title;
   private LinearLayout top_view_layout;
   List<MaterialLessonTrueInfoModel> truedata;
   private TextView tvTitle;
   private LinearLayout tv_area_layout;
   private LinearLayout tv_cbs_layout;
   private LinearLayout tv_cefour_layout;
   private LinearLayout tv_five_layout;
   private TextView tv_readedlist;
   private TextView tv_select_area;
   private TextView tv_select_first;
   private TextView tv_select_five;
   private TextView tv_select_four;
   private TextView tv_select_second;
   private TextView tv_select_third;
   private TextView tv_select_type;
   private TextView tv_select_year;
   private TextView tv_showtitle;
   private TextView tv_textbook_kewen;
   private LinearLayout tv_type_layout;
   private LinearLayout tv_year_layout;
   private HomeWorkPublishingAdapter workPublishingAdapter;
   String yearID;

   public MenuDetialActivity() {
      this.dataBean2 = null;
      this.dataBean3 = null;
      this.dataBean1 = null;
      this.bookKinds = "0";
      this.requestCode = 0;
      this.options1Items = new ArrayList<>();
      this.options4Items = new ArrayList<>();
      this.options2Items = new ArrayList<>();
      this.mGuidePicUrl = "";
      this.isClick = false;
   }

   private void getAreaCityInfo() {
      PostParams var2 = new PostParams();
      StringBuilder var1 = new StringBuilder();
      var1.append(this.studySectionID);
      var1.append("");
      var2.addParams("studySection", var1.toString());
      this.toNetWorkNew(NetUrl.GETTRUEAREACITYINFO, new Gson().toJson(var2), SaveResponse.class, this.getResources().getString(string.menu_get_info));
   }

   private void getHomeWorkOriginData() {
      GetParams var1 = new GetParams();
      var1.addParams("bookKind", this.bookKind);
      this.toNetWorkNew(
         NetUrl.GETHOMEWORKORIGINDATA, new Gson().toJson(var1), HomeWorkOriginResponse.class, this.getResources().getString(string.menu_get_info)
      );
   }

   private void getHomeWorkPeriod() {
      GetParams var1 = new GetParams();
      var1.addParams("bookKind", this.bookKind);
      this.toNetWorkNew(
         NetUrl.GETHOMEWORKPERIODDATA, new Gson().toJson(var1), HomeWorkPeriodResponse.class, this.getResources().getString(string.menu_get_info)
      );
   }

   private void getHomeWorkPublishingData() {
      GetParams var1 = new GetParams();
      var1.addParams("bookKind", this.bookKind);
      this.toNetWorkNew(
         NetUrl.GETHOMEWORKPUBLISHINGDATA, new Gson().toJson(var1), HomeWorkPublishingResponse.class, this.getResources().getString(string.menu_get_info)
      );
   }

   private void getHomeWorkVolumeData() {
      GetParams var1 = new GetParams();
      var1.addParams("bookKind", this.bookKind);
      this.toNetWorkNew(
         NetUrl.GETHOMEWORKVOLUMEDATA, new Gson().toJson(var1), HomeWorkVolumeResponse.class, this.getResources().getString(string.menu_get_info)
      );
   }

   private void getMaterialUnitName(String var1) {
      PostParams var2 = new PostParams();
      var2.addParams("teachingMaterialId", var1);
      this.toNetWorkNew(
         NetUrl.GETMATERIALUNITLISTDATA, new Gson().toJson(var2), MaterialUnitListModelResponse.class, this.getResources().getString(string.menu_get_unit)
      );
   }

   private void getQueryBookInfo() {
      PostParams var1 = new PostParams();
      var1.addParams("bookKind", this.bookKind);
      this.toNetWorkNew(NetUrl.SELECTBOOKRECORD, new Gson().toJson(var1), SelectBookRecordRespone.class, this.getResources().getString(string.menu_get_info));
   }

   private void getTimePickerView2() {
      OptionsPickerBuilder var2 = new OptionsPickerBuilder(this, new OnOptionsSelectListener(this) {
         final MenuDetialActivity this$0;

         public void onOptionsSelect(int var1, int var2, int var3, View var4) {
         }
      });
      var2.f(this.getResources().getString(string.cancel));
      var2.s(this.getResources().getString(string.sure0));
      var2.g(20);
      var2.o(true);
      var2.t(-16777216);
      Resources var3 = this.getResources();
      int var1 = color.bg_all;
      var2.d(var3.getColor(var1));
      var2.v(this.getResources().getColor(var1));
      var3 = this.getResources();
      var1 = color.shen_blue;
      var2.r(var3.getColor(var1));
      var2.e(this.getResources().getColor(var1));
      var2.b(false);
      OptionsPickerView var5 = var2.a();
      var5.z(this.options4Items);
      var5.u();
   }

   private void getTrueTiDataInfo() {
      this.lineView.setVisibility(0);
      this.tv_textbook_kewen.setVisibility(0);
      this.textbookListview.setVisibility(0);
      PostParams var1 = new PostParams();
      var1.addParams("bookKind", this.bookKind);
      var1.addParams("provinceId", this.provinceID);
      String var2 = this.cityID;
      if (var2 != null && !var2.equals("")) {
         var1.addParams("cityId", this.cityID);
      } else {
         var1.addParams("cityId", "");
      }

      StringBuilder var3 = new StringBuilder();
      var3.append(this.studySectionID);
      var3.append("");
      var1.addParams("studySection", var3.toString());
      var1.addParams("paperType", this.istrueTypeID);
      var1.addParams("year", this.yearID);
      this.toNetWorkNew(
         NetUrl.GETTRUETIDATAINFO, new Gson().toJson(var1), MaterialLessonTrueResponse.class, this.getResources().getString(string.menu_get_class)
      );
   }

   private void getTrueTiType() {
      PostParams var1 = new PostParams();
      var1.addParams("provinceId", this.provinceID);
      String var2 = this.cityID;
      if (var2 != null && !var2.equals("")) {
         var1.addParams("cityId", this.cityID);
      } else {
         var1.addParams("cityId", "");
      }

      StringBuilder var3 = new StringBuilder();
      var3.append(this.studySectionID);
      var3.append("");
      var1.addParams("studySection", var3.toString());
      this.toNetWorkNew(NetUrl.GETTRUTYPEINFO, new Gson().toJson(var1), TruetopicTypeResponse.class, this.getResources().getString(string.menu_get_info));
   }

   private void getTrueTiYear() {
      PostParams var1 = new PostParams();
      var1.addParams("provinceId", this.provinceID);
      String var2 = this.cityID;
      if (var2 != null && !var2.equals("")) {
         var1.addParams("cityId", this.cityID);
      } else {
         var1.addParams("cityId", "");
      }

      StringBuilder var3 = new StringBuilder();
      var3.append(this.studySectionID);
      var3.append("");
      var1.addParams("studySection", var3.toString());
      this.toNetWorkNew(NetUrl.GETTRUETIYEARMOUNTH, new Gson().toJson(var1), SelectTrueYearResponse.class, this.getResources().getString(string.menu_get_year));
   }

   private void hideGuideView() {
      if (!this.isDestroyed() && !this.isFinishing()) {
         this.guideView.setVisibility(8);
      }
   }

   private void initAdapter(List<MaterialLessonModel> var1) {
      this.data = var1;
      BookTextListAdapter var2 = new BookTextListAdapter(this, null);
      this.adapter_booktext = var2;
      var2.b();
      this.adapter_booktext.a(var1);
      this.textbookListview.setAdapter(this.adapter_booktext);
      this.textbookListview.setOnItemClickListener(this);
      this.adapter_booktext.j(new onClickListener(this) {
         final MenuDetialActivity this$0;

         public void onRead(int var1) {
         }

         public void onTest(int var1) {
         }
      });
   }

   private void initTrueAdapter(List<MaterialLessonTrueInfoModel> var1) {
      this.truedata = var1;
      BookTextTrueListAdapter var2 = new BookTextTrueListAdapter(this, null);
      this.adapter_truebooktext = var2;
      var2.b();
      this.adapter_truebooktext.a(var1);
      this.textbookListview.setAdapter(this.adapter_truebooktext);
      this.textbookListview.setOnItemClickListener(this);
      this.adapter_truebooktext.j(new com.tope365.readapp.maincomponent.controller.adapter.BookTextTrueListAdapter.onClickListener(this) {
         final MenuDetialActivity this$0;

         public void onRead(int var1) {
         }

         public void onTest(int var1) {
         }
      });
   }

   private void onItemClickRead(int var1) {
      if (!this.isClick) {
         this.isClick = true;
         if (this.requestTag.equals("textbook")) {
            SensorUtilsKt.bindTrack("1438101390025381645", new HashMap());
         }

         Intent var2 = new Intent("fromBooklist");
         if (!this.bookKind.equals("3")) {
            TPSKV.INSTANCE.setStudentBookId(this.data.get(var1).getBookID());
            StringBuilder var3 = new StringBuilder();
            var3.append(this.data.get(var1).getBookID());
            var3.append("");
            L.e(var3.toString());
         } else {
            TPSKV.INSTANCE.setStudentBookId(this.truedata.get(var1).getBookId());
            StringBuilder var4 = new StringBuilder();
            var4.append(this.truedata.get(var1).getBookId());
            var4.append("");
            L.e(var4.toString());
         }

         this.setResult(-1, var2);
         this.sendBroadcast(var2);
         this.finish();
      }
   }

   private void onItemClickTest(int var1) {
      String var2;
      if (!this.bookKind.equals("3")) {
         var2 = this.data.get(var1).getBookID();
      } else {
         var2 = this.truedata.get(var1).getBookId();
      }

      Bundle var3 = new Bundle();
      var3.putString("bookID", var2);
      this.toActivity("/enbook/examtest", var3, false);
   }

   private void pullDataBookList() {
      this.lineView.setVisibility(0);
      this.tv_textbook_kewen.setVisibility(0);
      this.textbookListview.setVisibility(0);
      PostParams var1 = new PostParams();
      var1.addParams("bookKind", this.bookKind);
      if (!this.bookKinds.equals("10")) {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.studySectionID);
         var2.append("");
         var1.addParams("studySection", var2.toString());
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append(this.homeWorkgradeKind);
         var3.append("");
         var1.addParams("gradeKind", var3.toString());
      }

      var1.addParams("pressId", this.PressID);
      var1.addParams("startingPoint", this.startingPointID);
      var1.addParams("termKind", this.termKindID);
      StringBuilder var4 = new StringBuilder();
      var4.append(this.materialUnitID);
      var4.append("");
      var1.addParams("materialUnitId", var4.toString());
      var1.addParams("teachingMaterialId", this.teacingid);
      var1.addParams("type", "1");
      var1.addParams("teachingMaterialId", this.teachingMaterialId);
      this.toNetWorkNew(
         NetUrl.GETMATERIALLESSONDATA, new Gson().toJson(var1), MaterialLessonRepsonse.class, this.getResources().getString(string.menu_get_class)
      );
   }

   private void selectItemValue(String var1) {
      String var2 = this.selectlcName;
      if (var2 != null && !var2.equals("") && !this.bookKind.equals("3") && !this.bookKinds.equals("10")) {
         MenuDetialAdapter var11 = new MenuDetialAdapter(this, this.model.getData());
         this.adapter_period = var11;
         MaterialunitModel var12 = (MaterialunitModel)var11.getItem(0);

         for (MaterialunitModel var13 : this.model.getData()) {
            if (var13.getStudySection() == this.studySectionID) {
               this.dataBean1 = var13;
            }
         }

         MaterialunitModel var14 = this.dataBean1;
         if (var14 != null && var14.getData() != null && this.dataBean1.getData().size() > 0) {
            MenuDetialPressAdapter var15 = new MenuDetialPressAdapter(this, this.dataBean1.getData());
            this.adapter_press = var15;
            DataBean var16 = (DataBean)var15.getItem(0);

            for (DataBean var25 : this.dataBean1.getData()) {
               if (var25.getPressID().equals(this.PressID)) {
                  this.dataBean2 = var25;
               }
            }
         }

         DataBean var18 = this.dataBean2;
         if (var18 != null && var18.getStartingPoint() != null && this.dataBean2.getStartingPoint().size() > 0) {
            MenuDetialZeroAdapter var19 = new MenuDetialZeroAdapter(this, this.dataBean2.getStartingPoint());
            this.adapter_zero = var19;
            StartingPointBean var20 = (StartingPointBean)var19.getItem(0);

            for (StartingPointBean var21 : this.dataBean2.getStartingPoint()) {
               if (var21.getStartingPointID().equals(this.startingPointID)) {
                  this.dataBean3 = var21;
               }
            }
         }
      }

      if (var1.equals("period3")) {
         Gson var22 = new Gson();
         String var27 = this.json;
         if (var27 != null && !var27.equals("")) {
            this.periodResponse = (PeriodResponse)var22.fromJson(this.json, PeriodResponse.class);
         }

         PeriodResponse var23 = this.periodResponse;
         if (var23 != null && var23.isSuccess() && this.periodResponse.getData().size() > 0 && this.periodResponse.getData() != null) {
            MenuTrueDetialAdapter var24 = new MenuTrueDetialAdapter(this, this.periodResponse.getData());
            this.adapter_true = var24;
            this.myListView.setAdapter(var24);
         } else {
            this.showToast(this.getResources().getString(string.data_error_call_customer_service));
            this.finish();
         }

         this.myListView.setOnItemClickListener(new OnItemClickListener(this) {
            final MenuDetialActivity this$0;

            @SensorsDataInstrumented
            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
            }
         });
      }

      if (var1.equals("period")) {
         if (this.model.getData() != null && this.model.getData().size() > 0) {
            MenuDetialAdapter var4 = new MenuDetialAdapter(this, this.model.getData());
            this.adapter_period = var4;
            this.myListView.setAdapter(var4);
         }

         this.myListView.setOnItemClickListener(new OnItemClickListener(this) {
            final MenuDetialActivity this$0;

            @SensorsDataInstrumented
            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
            }
         });
      } else if (var1.equals("press")) {
         MaterialunitModel var5 = this.dataBean1;
         if (var5 != null) {
            if (var5.getData() != null && this.dataBean1.getData().size() > 0) {
               MenuDetialPressAdapter var6 = new MenuDetialPressAdapter(this, this.dataBean1.getData());
               this.adapter_press = var6;
               this.myListView.setAdapter(var6);
            }

            this.myListView.setOnItemClickListener(new OnItemClickListener(this) {
               final MenuDetialActivity this$0;

               @SensorsDataInstrumented
               public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
               }
            });
         }
      } else if (var1.equals("zero")) {
         DataBean var7 = this.dataBean2;
         if (var7 == null || var7.getStartingPoint() == null || this.dataBean2.getStartingPoint().size() <= 0) {
            return;
         }

         MenuDetialZeroAdapter var8 = new MenuDetialZeroAdapter(this, this.dataBean2.getStartingPoint());
         this.adapter_zero = var8;
         this.myListView.setAdapter(var8);
         this.myListView.setOnItemClickListener(new OnItemClickListener(this) {
            final MenuDetialActivity this$0;

            @SensorsDataInstrumented
            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
            }
         });
      } else if (var1.equals("volume")) {
         StartingPointBean var9 = this.dataBean3;
         if (var9 == null || var9.getTermKind() == null || this.dataBean3.getTermKind().size() <= 0) {
            return;
         }

         MenuDetialvolumeAdapter var10 = new MenuDetialvolumeAdapter(this, this.dataBean3.getTermKind());
         this.myListView.setAdapter(var10);
         this.myListView.setOnItemClickListener(new OnItemClickListener(this) {
            final MenuDetialActivity this$0;

            @SensorsDataInstrumented
            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
            }
         });
      } else if (var1.equals("part")) {
         this.myListView.setAdapter(this.adapter);
         this.myListView.setOnItemClickListener(new OnItemClickListener(this) {
            final MenuDetialActivity this$0;

            @SensorsDataInstrumented
            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
            }
         });
      }
   }

   private void showAreaPickerView() {
      OptionsPickerBuilder var2 = new OptionsPickerBuilder(this, new OnOptionsSelectListener(this) {
         final MenuDetialActivity this$0;

         public void onOptionsSelect(int var1, int var2, int var3, View var4) {
         }
      });
      var2.f(this.getResources().getString(string.cancel));
      var2.s(this.getResources().getString(string.sure0));
      var2.g(20);
      var2.o(true);
      var2.t(-16777216);
      Resources var3 = this.getResources();
      int var1 = color.bg_all;
      var2.d(var3.getColor(var1));
      var2.v(this.getResources().getColor(var1));
      var3 = this.getResources();
      var1 = color.shen_blue;
      var2.r(var3.getColor(var1));
      var2.e(this.getResources().getColor(var1));
      var2.b(false);
      OptionsPickerView var5 = var2.a();
      var5.A(this.options1Items, this.options2Items);
      var5.u();
   }

   private void showGuideView() {
      if (!this.isDestroyed() && !this.isFinishing()) {
         if (!TextUtils.isEmpty(this.mGuidePicUrl)) {
            this.guideView.setVisibility(0);
         } else {
            this.showToast(string.error_data);
         }
      }
   }

   private void showQuestionMarkDialog() {
      if (this.questionMarkDialog == null) {
         this.questionMarkDialog = new BaseDialog()
            .create(this)
            .setIsCancelable(false)
            .setIsCanceledOnTouchOutside(false)
            .setTitle(this.getResources().getString(string.book_question_mark_title))
            .setContent(this.getResources().getString(string.book_question_mark_desc))
            .setAccept(this.getResources().getString(string.ok), q.a);
      }

      this.questionMarkDialog.show();
   }

   public void assignViews() {
      this.iv_back = (ImageView)this.findViewById(id.iv_back);
      this.tvTitle = (TextView)this.findViewById(id.tv_title);
      this.noticeTv = (TextView)this.findViewById(id.noticeTv);
      this.lineView = this.findViewById(id.line_view);
      this.guideView = this.findViewById(id.guideView);
      this.guideIv = (ImageView)this.findViewById(id.guideIv);
      this.coverSure = this.findViewById(id.coverSure);
      this.textbookListview = (ListView)this.findViewById(id.textbook_listview);
      this.startpoint_ll = (LinearLayout)this.findViewById(id.startpoint_ll);
      this.tv_textbook_kewen = (TextView)this.findViewById(id.tv_textbook_kewen);
      this.tv_readedlist = (TextView)this.findViewById(id.tv_readedlist);
      this.tv_select_first = (TextView)this.findViewById(id.tv_select_first);
      this.tv_select_second = (TextView)this.findViewById(id.tv_select_second);
      this.tv_select_third = (TextView)this.findViewById(id.tv_select_third);
      this.tv_select_four = (TextView)this.findViewById(id.tv_select_four);
      this.tv_select_five = (TextView)this.findViewById(id.tv_select_five);
      this.top_view_layout = (LinearLayout)this.findViewById(id.top_view_layout);
      this.tv_cbs_layout = (LinearLayout)this.findViewById(id.tv_cbs_layout);
      this.tv_cefour_layout = (LinearLayout)this.findViewById(id.tv_cefour_layout);
      this.tv_five_layout = (LinearLayout)this.findViewById(id.tv_five_layout);
      this.tv_showtitle = (TextView)this.findViewById(id.tv_showtitle);
      this.tv_area_layout = (LinearLayout)this.findViewById(id.tv_area_layout);
      this.tv_type_layout = (LinearLayout)this.findViewById(id.tv_type_layout);
      this.tv_year_layout = (LinearLayout)this.findViewById(id.tv_year_layout);
      this.tv_select_area = (TextView)this.findViewById(id.tv_select_area);
      this.tv_select_type = (TextView)this.findViewById(id.tv_select_type);
      this.tv_select_year = (TextView)this.findViewById(id.tv_select_year);
      ImageView var1 = (ImageView)this.findViewById(id.iv_question_mark);
      this.iv_question_mark = var1;
      var1.setOnClickListener(this);
      this.tv_readedlist.setOnClickListener(this);
      this.top_view_layout.setOnClickListener(this);
      this.tv_cbs_layout.setOnClickListener(this);
      this.startpoint_ll.setOnClickListener(this);
      this.tv_cefour_layout.setOnClickListener(this);
      this.tv_five_layout.setOnClickListener(this);
      this.iv_back.setOnClickListener(this);
      this.tv_area_layout.setOnClickListener(this);
      this.tv_type_layout.setOnClickListener(this);
      this.tv_year_layout.setOnClickListener(this);
      this.noticeTv.setOnClickListener(this);
      this.guideIv.setOnClickListener(this);
      this.coverSure.setOnClickListener(this);
      this.hideGuideView();
   }

   protected void createDetialDialog() {
      this.dialog = new Dialog(this, style.BottomDialog);
      View var1 = ((LayoutInflater)this.getSystemService("layout_inflater"))
         .inflate(layout.activity_detial_view, (ViewGroup)this.findViewById(id.layout_myview));
      this.myListView = (ListView)var1.findViewById(id.mlistview);
      this.dialog.setContentView(var1);
      Window var3 = this.dialog.getWindow();
      this.dialog.show();
      this.getWindowManager().getDefaultDisplay();
      LayoutParams var2 = this.dialog.getWindow().getAttributes();
      var2.x = 0;
      var2.y = 0;
      var2.width = this.getResources().getDisplayMetrics().widthPixels;
      var1.measure(0, 0);
      this.dialog.getWindow().setAttributes(var2);
      var3.setGravity(80);
   }

   public void initBefore() {
      Bundle var1 = this.getIntent().getExtras();
      if (var1 != null) {
         this.requestTag = var1.getString("requestTag");
         this.requestTags = var1.getString("requestTags");
         this.title = var1.getString("title");
         this.json = var1.getString("json");
         this.showTitle = var1.getString("showtitle");
      }

      String var2 = this.requestTags;
      if (var2 != null && !var2.equals("")) {
         this.requestTags.equals("lessonoutreading");
      } else {
         this.requestTags = "111";
      }

      if (this.requestTag.equals("textbook")) {
         this.bookKind = "2";
      } else if (this.requestTag.equals("nce")) {
         this.bookKind = "5";
      } else if (this.requestTag.equals("kidbox")) {
         this.bookKind = "6";
      } else if (this.requestTag.equals("outreading")) {
         this.bookKind = "4";
      } else if (this.requestTag.equals("oldexam")) {
         this.bookKind = "3";
      }
   }

   public void initView() {
      this.assignViews();
      String var1 = this.showTitle;
      if (var1 != null) {
         this.tv_showtitle.setText(var1);
      }

      if (this.bookKind.equals("3")) {
         this.tv_cbs_layout.setVisibility(8);
         this.startpoint_ll.setVisibility(8);
         this.tv_cefour_layout.setVisibility(8);
         this.tv_five_layout.setVisibility(8);
         this.tv_area_layout.setVisibility(0);
         this.tv_type_layout.setVisibility(0);
         this.tv_year_layout.setVisibility(0);
      }

      if ("2".equals(this.bookKind)) {
         this.noticeTv.setVisibility(0);
      } else {
         this.noticeTv.setVisibility(8);
      }
   }

   public void initdata() {
      this.isFull_period = MyUtils.getString(string.menu_section);
      this.tvTitle.setText(this.title);
      String var2 = this.json;
      if (var2 != null && !var2.equals("")) {
         try {
            Gson var6 = new Gson();
            this.model = (MaterialunitResponse)var6.fromJson(this.json, MaterialunitResponse.class);
         } catch (Exception var4) {
            var4.printStackTrace();
         }

         MaterialunitResponse var7 = this.model;
         if (var7 != null && var7.isSuccess() && this.model.getData() != null) {
            StringBuilder var8 = new StringBuilder();
            var8.append(this.model.getData().toString());
            var8.append("");
            L.il("json_data", var8.toString());
         } else {
            this.showToast(this.getString(string.menu_data_error));
            this.finish();
         }
      }

      if (this.model == null) {
         this.showToast(this.getString(string.menu_data_error));
         this.finish();
      }

      if (this.requestTag.equals("kidbox") || this.requestTag.equals("nce") || this.requestTags.equals("lessonoutreading")) {
         this.top_view_layout.setTranslationY(0.0F);
         this.top_view_layout
            .animate()
            .translationY((float)(-this.top_view_layout.getHeight()))
            .setInterpolator(new AccelerateInterpolator(2.0F))
            .setStartDelay(50L)
            .setDuration(500L)
            .start();
         this.top_view_layout.setVisibility(0);
         if (this.model.getData() != null && this.model.getData().size() > 0) {
            for (int var1 = 0; var1 < this.model.getData().size(); var1++) {
               L.il("nce", "nce come in");
               this.adapter_period = new MenuDetialAdapter(this, this.model.getData());
               StringBuilder var9 = new StringBuilder();
               var9.append(this.model.getData());
               var9.append("");
               L.il("nce", var9.toString());
               this.studySectionID = ((MaterialunitModel)this.adapter_period.getItem(var1)).getStudySection();

               for (MaterialunitModel var3 : this.model.getData()) {
                  if (var3.getStudySection() == this.studySectionID) {
                     this.dataBean1 = var3;
                     StringBuilder var16 = new StringBuilder();
                     var16.append(this.dataBean1);
                     var16.append("");
                     L.il("nce", var16.toString());
                  }
               }
            }
         }

         MaterialunitModel var11 = this.dataBean1;
         if (var11 != null) {
            List var12 = var11.getData();
            if (var12 != null && var12.size() > 0) {
               if (!this.requestTags.equals("lessonoutreading")) {
                  this.tv_select_second.setText(((DataBean)var12.get(0)).getPressName());
               }

               Iterator var13 = var12.iterator();
               if (var13.hasNext()) {
                  this.dataBean2 = (DataBean)var13.next();
               }
            }
         }

         if (this.dataBean2 != null) {
            for (int var5 = 0; var5 < this.dataBean2.getStartingPoint().size(); var5++) {
               if (!TextUtils.isEmpty(((StartingPointBean)this.dataBean2.getStartingPoint().get(var5)).getStartingPointName())) {
                  this.startpoint_ll.setTranslationY(0.0F);
                  this.startpoint_ll
                     .animate()
                     .translationY(0.0F)
                     .setInterpolator(new AccelerateInterpolator(2.0F))
                     .setStartDelay(50L)
                     .setDuration(500L)
                     .start();
                  this.startpoint_ll.setVisibility(0);
               } else {
                  this.startpoint_ll.setTranslationY(0.0F);
                  this.startpoint_ll
                     .animate()
                     .translationY((float)(-this.startpoint_ll.getHeight()))
                     .setInterpolator(new AccelerateInterpolator(2.0F))
                     .setStartDelay(50L)
                     .setDuration(500L)
                     .start();
                  this.startpoint_ll.setVisibility(8);
                  if (!this.requestTags.equals("lessonoutreading")) {
                     this.isFull_press = "111";
                     this.isFull_zero = "222";
                  } else {
                     this.isFull_press = null;
                     this.isFull_zero = null;
                  }

                  MenuDetialZeroAdapter var14 = new MenuDetialZeroAdapter(this, this.dataBean2.getStartingPoint());
                  this.adapter_zero = var14;
                  this.startingPointID = ((StartingPointBean)var14.getItem(0)).getStartingPointID();

                  for (StartingPointBean var15 : this.dataBean2.getStartingPoint()) {
                     if (var15.getStartingPointID().equals(this.startingPointID)) {
                        this.dataBean3 = var15;
                     }
                  }
               }
            }
         }
      }

      this.getQueryBookInfo();
   }

   protected void onActivityResult(int var1, int var2, Intent var3) {
      super.onActivityResult(var1, var2, var3);
      if (var1 == 0 && var3 != null && var3.getStringExtra("resultCode").equals("finish")) {
         this.finish();
      }
   }

   public void onBackPressed() {
      if (this.guideView.getVisibility() == 0) {
         this.hideGuideView();
      } else {
         super.onBackPressed();
      }
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      if (!MyUtils.isFastClick()) {
         L.e("点击过快");
         SensorsDataAutoTrackHelper.trackViewOnClick(var1);
      } else {
         int var5 = var1.getId();
         if (var5 == id.tv_readedlist) {
            if (this.requestTag.equals("textbook")) {
               SensorUtilsKt.bindTrack("1438923243324402782", new HashMap());
            }

            Bundle var6 = new Bundle();
            var6.putString("type", this.bookKind);
            var6.putString("requestTag", this.requestTag);
            this.toActivityForResult("/maincomponent/menualreadyreadlist", var6, this.requestCode);
         } else if (var5 == id.top_view_layout) {
            if (this.requestTag.equals("textbook")) {
               SensorUtilsKt.bindTrack("1438825957344125904", new HashMap());
            }

            this.createDetialDialog();
            if (this.bookKind.equals("3")) {
               this.selectItemValue("period3");
            } else if (this.bookKinds.equals("10")) {
               this.getHomeWorkPeriod();
            } else {
               this.selectItemValue("period");
            }
         } else {
            int var4 = id.tv_cbs_layout;
            byte var3 = 0;
            int var2 = 0;
            if (var5 == var4) {
               if (this.tv_select_first.getText().toString().equals(this.getResources().getString(string.menu_section))) {
                  this.showToast(this.getResources().getString(string.menu_select_last));
                  SensorsDataAutoTrackHelper.trackViewOnClick(var1);
                  return;
               }

               if (this.requestTag.equals("textbook")) {
                  HashMap var10 = new HashMap();
                  MaterialunitModel var7 = this.dataBean1;
                  if (var7 != null && var7.getData() != null && this.dataBean1.getData().size() > 0) {
                     StringBuilder var8;
                     for (var8 = new StringBuilder(""); var2 < this.dataBean1.getData().size(); var2++) {
                        StringBuilder var13 = new StringBuilder();
                        var13.append(((DataBean)this.dataBean1.getData().get(var2)).getPressID());
                        var13.append(",");
                        var8.append(var13.toString());
                     }

                     var10.put("press_id", var8.toString());
                  }

                  SensorUtilsKt.bindTrack("1438728577374227835", var10);
               }

               if ((!this.requestTag.equals("nce") || this.bookKinds.equals("10")) && (!this.requestTag.equals("kidbox") || this.bookKinds.equals("10"))) {
                  String var11 = this.isFull_period;
                  if ((var11 == null || var11.equals(this.getResources().getString(string.menu_section)))
                     && this.isSelectTwo == null
                     && !this.requestTags.equals("lessonoutreading")) {
                     this.showToast(this.getResources().getString(string.menu_select_last));
                     SensorsDataAutoTrackHelper.trackViewOnClick(var1);
                     return;
                  }

                  this.createDetialDialog();
                  if (!this.bookKinds.equals("10")) {
                     this.selectItemValue("press");
                  } else {
                     this.getHomeWorkPublishingData();
                  }
               } else {
                  this.createDetialDialog();
                  this.selectItemValue("press");
               }
            } else if (var5 == id.startpoint_ll) {
               if (this.requestTag.equals("textbook")) {
                  SensorUtilsKt.bindTrack("1438391545827583728", new HashMap());
               }

               if (this.tv_select_second.getText().toString().equals(this.getResources().getString(string.menu_press))) {
                  this.showToast(this.getResources().getString(string.menu_select_last));
                  SensorsDataAutoTrackHelper.trackViewOnClick(var1);
                  return;
               }

               if (this.isFull_press == null && this.isSelectThird == null) {
                  this.showToast(this.getResources().getString(string.menu_select_last));
                  SensorsDataAutoTrackHelper.trackViewOnClick(var1);
                  return;
               }

               if (this.requestTag.equals("textbook")) {
                  SensorUtilsKt.bindTrack("1438898224050444469", new HashMap());
               }

               this.createDetialDialog();
               if (!this.bookKinds.equals("10")) {
                  this.selectItemValue("zero");
               } else {
                  this.getHomeWorkOriginData();
               }
            } else if (var5 == id.tv_cefour_layout) {
               if (this.requestTag.equals("textbook")) {
                  SensorUtilsKt.bindTrack("1438457585067656569", new HashMap());
               }

               if (this.tv_select_third.getText().toString().equals(this.getResources().getString(string.menu_start_point0))
                  && this.startpoint_ll.getVisibility() == 0) {
                  this.showToast(this.getResources().getString(string.menu_select_last));
                  SensorsDataAutoTrackHelper.trackViewOnClick(var1);
                  return;
               }

               if (this.isFull_zero == null && this.isSelectFour == null && this.isSelectTwo == null) {
                  this.showToast(this.getResources().getString(string.menu_select_last));
                  SensorsDataAutoTrackHelper.trackViewOnClick(var1);
                  return;
               }

               if (this.requestTag.equals("textbook")) {
                  SensorUtilsKt.bindTrack("1438171667231032536", new HashMap());
               }

               this.createDetialDialog();
               if (!this.bookKinds.equals("10")) {
                  this.selectItemValue("volume");
               } else {
                  this.getHomeWorkVolumeData();
               }
            } else if (var5 == id.tv_five_layout) {
               if (this.requestTag.equals("textbook")) {
                  HashMap var12 = new HashMap();
                  List var14 = this.listModels;
                  if (var14 != null && var14.size() > 0) {
                     StringBuilder var15 = new StringBuilder("");

                     for (int var9 = var3; var9 < this.listModels.size(); var9++) {
                        StringBuilder var16 = new StringBuilder();
                        var16.append(this.listModels.get(var9).getMaterialUnitID());
                        var16.append(",");
                        var15.append(var16.toString());
                     }

                     var12.put("press_id", var15.toString());
                  }

                  SensorUtilsKt.bindTrack("1438333903387154832", var12);
               }

               if (this.tv_select_four.getText().toString().equals(this.getResources().getString(string.menu_volume0))) {
                  this.showToast(this.getResources().getString(string.menu_select_last));
                  SensorsDataAutoTrackHelper.trackViewOnClick(var1);
                  return;
               }

               if (this.requestTag.equals("textbook")) {
                  SensorUtilsKt.bindTrack("1438426958629399975", new HashMap());
               }

               if (this.isFull_volume == null && this.isSelectFour == null) {
                  this.showToast(this.getResources().getString(string.menu_select_last));
                  SensorsDataAutoTrackHelper.trackViewOnClick(var1);
                  return;
               }

               if (!this.bookKinds.equals("10")) {
                  this.createDetialDialog();
                  this.selectItemValue("part");
               } else {
                  this.createDetialDialog();
                  this.selectItemValue("part");
               }
            } else if (var5 == id.tv_area_layout) {
               if (this.isFull_period.equals(this.getResources().getString(string.menu_section))) {
                  this.showToast(this.getResources().getString(string.menu_select_last));
                  SensorsDataAutoTrackHelper.trackViewOnClick(var1);
                  return;
               }

               this.getAreaCityInfo();
            } else if (var5 == id.tv_type_layout) {
               if (this.provincename == null) {
                  this.showToast(this.getResources().getString(string.menu_select_last));
                  SensorsDataAutoTrackHelper.trackViewOnClick(var1);
                  return;
               }

               this.createDetialDialog();
               this.getTrueTiType();
            } else if (var5 == id.tv_year_layout) {
               if (this.istrueType == null) {
                  this.showToast(this.getResources().getString(string.menu_select_last));
                  SensorsDataAutoTrackHelper.trackViewOnClick(var1);
                  return;
               }

               this.getTrueTiYear();
            } else if (var5 == id.iv_back) {
               this.finish();
            } else if (var5 == id.rl_title) {
               this.finish();
            } else if (var5 == id.iv_question_mark) {
               this.showQuestionMarkDialog();
            } else if (var5 == id.noticeTv) {
               this.showGuideView();
            } else if (var5 == id.coverSure) {
               this.hideGuideView();
            }
         }

         SensorsDataAutoTrackHelper.trackViewOnClick(var1);
      }
   }

   @SensorsDataInstrumented
   public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
      int var6;
      if (!this.bookKind.equals("3")) {
         var6 = this.data.get(var3).getHasExercise();
      } else {
         var6 = 0;
      }

      if (var6 == 0) {
         this.onItemClickRead(var3);
      }

      SensorsDataAutoTrackHelper.trackListView(var1, var2, var3);
   }

   protected void onStop() {
      super.onStop();
      if (this.requestTag.equals("textbook")) {
         SensorUtilsKt.bindTrack("1438917916822547736", new HashMap());
      }
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
      if (var1 != 84) {
         if (var1 != 85) {
            if (var1 != 105) {
               switch (var1) {
                  case 107:
                     this.disPross();
                     SaveResponse var16 = (SaveResponse)var3;
                     if (var16 != null && var16.isSuccess()) {
                        ArrayList var17 = var16.getData();
                        this.options1Items = var17;
                        if (var17 != null && var17.size() > 0) {
                           ArrayList var18 = this.options2Items;
                           if (var18 != null && var18.size() > 0) {
                              this.options2Items.clear();
                           }

                           for (int var5 = 0; var5 < this.options1Items.size(); var5++) {
                              ArrayList var19 = new ArrayList();
                              if (this.options1Items.get(var5).getCityList() != null && this.options1Items.get(var5).getCityList().size() != 0) {
                                 for (int var4 = 0; var4 < this.options1Items.get(var5).getCityList().size(); var4++) {
                                    var19.add(((SaveResponseCityListMode)this.options1Items.get(var5).getCityList().get(var4)).getCityName());
                                 }
                              } else {
                                 var19.add("");
                              }

                              this.options2Items.add(var19);
                           }

                           ArrayList var20 = this.options2Items;
                           if (var20 != null && var20.size() > 0) {
                              this.showAreaPickerView();
                           }
                        }
                     } else {
                        this.showToast(this.getResources().getString(string.data_error_call_customer_service));
                     }
                     break;
                  case 108:
                     this.disPross();
                     var3 = var3;
                     if (var3 != null && var3.isSuccess()) {
                        TrueTiTypeAdapter var15 = new TrueTiTypeAdapter(this, var3.getData());
                        this.tiTypeAdapter = var15;
                        this.myListView.setAdapter(var15);
                        this.myListView.setOnItemClickListener(new OnItemClickListener(this, var3) {
                           final MenuDetialActivity this$0;
                           final TruetopicTypeResponse val$typeResponse;

                           @SensorsDataInstrumented
                           public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                           }
                        });
                     } else {
                        this.showToast(this.getResources().getString(string.data_error_call_customer_service));
                     }
                     break;
                  case 109:
                     this.disPross();
                     SelectTrueYearResponse var13 = (SelectTrueYearResponse)var3;
                     if (var13 != null && var13.isSuccess()) {
                        ArrayList var14 = var13.getData();
                        this.options4Items = var14;
                        if (var14 != null && var14.size() > 0) {
                           this.getTimePickerView2();
                        }
                     } else {
                        this.showToast(this.getResources().getString(string.data_error_call_customer_service));
                     }
                     break;
                  case 110:
                     this.disPross();
                     MaterialLessonTrueResponse var10 = (MaterialLessonTrueResponse)var3;
                     if (var10 == null || !var10.isSuccess()) {
                        this.lineView.setVisibility(8);
                        BookTextTrueListAdapter var12 = this.adapter_truebooktext;
                        if (var12 != null) {
                           var12.b();
                           this.showToast(this.getResources().getString(string.data_error_call_customer_service));
                        } else {
                           this.showToast(this.getResources().getString(string.data_error_call_customer_service));
                        }
                     } else if (var10.getData() != null && var10.getData().size() != 0) {
                        this.initTrueAdapter(var10.getData());
                     } else {
                        this.lineView.setVisibility(8);
                        BookTextTrueListAdapter var11 = this.adapter_truebooktext;
                        if (var11 != null) {
                           var11.b();
                           this.showToast(this.getResources().getString(string.data_error_call_customer_service));
                        } else {
                           this.showToast(this.getResources().getString(string.data_null_please_select_again));
                        }
                     }
                     break;
                  case 111:
                     this.disPross();
                     HomeWorkPeriodResponse var9 = (HomeWorkPeriodResponse)var3;
                     if (var9 == null || var9.code != 200) {
                        this.showToast(this.getResources().getString(string.data_error_call_customer_service));
                     } else if (var9.getData() != null && var9.getData().size() > 0) {
                        HomeWorkperiodAdapter var36 = new HomeWorkperiodAdapter(this, var9.getData());
                        this.homeWorkperiodAdapter = var36;
                        this.myListView.setAdapter(var36);
                        this.myListView.setOnItemClickListener(new OnItemClickListener(this, var9) {
                           final MenuDetialActivity this$0;
                           final HomeWorkPeriodResponse val$homeworkPeriodResponse;

                           @SensorsDataInstrumented
                           public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                           }
                        });
                     }
                     break;
                  case 112:
                     this.disPross();
                     HomeWorkPublishingResponse var35 = (HomeWorkPublishingResponse)var3;
                     if (var35 == null || var35.code != 200) {
                        this.showToast(this.getResources().getString(string.data_error_call_customer_service));
                     } else if (var35.getData() != null && var35.getData().size() > 0) {
                        HomeWorkPublishingAdapter var8 = new HomeWorkPublishingAdapter(this, var35.getData());
                        this.workPublishingAdapter = var8;
                        this.myListView.setAdapter(var8);
                        this.myListView.setOnItemClickListener(new OnItemClickListener(this, var35) {
                           final MenuDetialActivity this$0;
                           final HomeWorkPublishingResponse val$workPublishingResponse;

                           @SensorsDataInstrumented
                           public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                           }
                        });
                     }
                     break;
                  case 113:
                     this.disPross();
                     HomeWorkOriginResponse var34 = (HomeWorkOriginResponse)var3;
                     if (var34 == null || var34.code != 200) {
                        this.showToast(this.getResources().getString(string.data_error_call_customer_service));
                     } else if (var34.getData() != null && var34.getData().size() > 0) {
                        HomeWorkOriginAdapter var7 = new HomeWorkOriginAdapter(this, var34.getData());
                        this.homeWorkOriginAdapter = var7;
                        this.myListView.setAdapter(var7);
                        this.myListView.setOnItemClickListener(new OnItemClickListener(this, var34) {
                           final MenuDetialActivity this$0;
                           final HomeWorkOriginResponse val$homeWorkOriginResponse;

                           @SensorsDataInstrumented
                           public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                           }
                        });
                     }
                     break;
                  case 114:
                     this.disPross();
                     HomeWorkVolumeResponse var6 = (HomeWorkVolumeResponse)var3;
                     if (var6 == null || var6.code != 200) {
                        this.showToast(this.getResources().getString(string.data_error_call_customer_service));
                     } else if (var6.getData() != null && var6.getData().size() > 0) {
                        HomeWorkVolumeAdapter var33 = new HomeWorkVolumeAdapter(this, var6.getData());
                        this.homeWorkVolumeAdapter = var33;
                        this.myListView.setAdapter(var33);
                        this.myListView.setOnItemClickListener(new OnItemClickListener(this, var6) {
                           final MenuDetialActivity this$0;
                           final HomeWorkVolumeResponse val$homeWorkVolumeResponse;

                           @SensorsDataInstrumented
                           public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                           }
                        });
                     }
               }
            } else {
               this.disPross();
               SelectBookRecordRespone var21 = (SelectBookRecordRespone)var3;
               if (var21 != null && var21.isSuccess()) {
                  if (!this.bookKind.equals("3")) {
                     if (var21.getData() != null && var21.getData().getBookKind() != null) {
                        if (!TextUtils.isEmpty(var21.getData().getTeachingMaterialId())) {
                           this.teachingMaterialId = var21.getData().getTeachingMaterialId();
                        }

                        if (!this.bookKinds.equals("10")) {
                           if (var21.getData().getStudySectionName() != null && !var21.getData().getStudySectionName().equals("")) {
                              String var43 = var21.getData().getStudySectionName();
                              this.selectlcName = var43;
                              this.tv_select_first.setText(var43);
                              this.top_view_layout.setVisibility(0);
                           } else {
                              this.top_view_layout.setVisibility(8);
                           }
                        } else if (var21.getData().getGradeKindName() != null && !var21.getData().getGradeKindName().equals("")) {
                           String var44 = var21.getData().getGradeKindName();
                           this.selectlcName = var44;
                           this.tv_select_first.setText(var44);
                        }

                        if (var21.getData().getPressName() != null && !var21.getData().getPressName().equals("")) {
                           String var45 = var21.getData().getPressName();
                           this.isSelectTwo = var45;
                           this.selectlcName = var45;
                           this.tv_select_second.setText(var45);
                        }

                        if (var21.getData().getStartingPointName() != null && !var21.getData().getStartingPointName().equals("")) {
                           String var46 = var21.getData().getStartingPointName();
                           this.isSelectThird = var46;
                           this.tv_select_third.setText(var46);
                        } else {
                           this.startpoint_ll.setVisibility(8);
                        }

                        if (var21.getData().getTermKindName() != null && !var21.getData().getTermKindName().equals("")) {
                           String var47 = var21.getData().getTermKindName();
                           this.isSelectFour = var47;
                           this.tv_select_four.setText(var47);
                        }

                        if (var21.getData().getMaterialUnitName() != null && !var21.getData().getMaterialUnitName().equals("")) {
                           String var48 = var21.getData().getMaterialUnitName();
                           this.isSelectFive = var48;
                           this.tv_select_five.setText(var48);
                        }

                        this.bookKind = var21.getData().getBookKind();
                        this.studySectionID = var21.getData().getStudySection();
                        this.PressID = var21.getData().getPressId();
                        this.startingPointID = var21.getData().getStartingPoint();
                        this.termKindID = var21.getData().getTermKind();
                        this.materialUnitID = var21.getData().getMaterialUnitId();
                        this.teacingid = var21.getData().getTeachingMaterialId();
                        this.pullDataBookList();
                        this.getMaterialUnitName(this.teacingid);
                     } else {
                        this.textbookListview.setVisibility(8);
                        this.lineView.setVisibility(8);
                        this.tv_textbook_kewen.setVisibility(8);
                     }
                  } else if (var21.getData() != null && var21.getData().getBookKind() != null) {
                     if (var21.getData().getStudySectionName() != null && !var21.getData().getStudySectionName().equals("")) {
                        String var38 = var21.getData().getStudySectionName();
                        this.selectlcName = var38;
                        this.isFull_period = var38;
                        this.tv_select_first.setText(var38);
                     }

                     if (var21.getData().getProvinceName() != null
                        && !var21.getData().equals("")
                        && var21.getData().getCityName() != null
                        && !var21.getData().getCityName().equals("")) {
                        StringBuilder var40 = new StringBuilder();
                        var40.append(var21.getData().getProvinceName());
                        var40.append(var21.getData().getCityName());
                        String var41 = var40.toString();
                        this.provincename = var41;
                        this.tv_select_area.setText(var41);
                     } else if (var21.getData().getProvinceName() != null && !var21.getData().equals("")) {
                        String var39 = var21.getData().getProvinceName();
                        this.provincename = var39;
                        this.tv_select_area.setText(var39);
                     }

                     if (var21.getData().getPaperTypeName() != null && !var21.getData().equals("")) {
                        String var42 = var21.getData().getPaperTypeName();
                        this.istrueType = var42;
                        this.tv_select_type.setText(var42);
                     }

                     if (var21.getData().getYear() != null && !var21.getData().equals("")) {
                        this.tv_select_year.setText(var21.getData().getYear());
                     }

                     this.bookKind = var21.getData().getBookKind();
                     this.provinceID = var21.getData().getProvinceId();
                     this.cityID = var21.getData().getCityId();
                     this.studySectionID = var21.getData().getStudySection();
                     this.istrueTypeID = var21.getData().getPaperType();
                     this.yearID = var21.getData().getYear();
                     this.getTrueTiDataInfo();
                  } else {
                     this.textbookListview.setVisibility(8);
                     this.lineView.setVisibility(8);
                     this.tv_textbook_kewen.setVisibility(8);
                  }
               }

               if (var21 != null && var21.getData() != null) {
                  this.mGuidePicUrl = var21.getData().getTeachingMaterialGuide();
               }

               if (!TextUtils.isEmpty(this.mGuidePicUrl)) {
                  Options var22 = Options.defaultOptionsNoRes();
                  ImageLoaderUtil.getInstance().loadUrlDefault(this.guideIv.getContext(), var22, this.mGuidePicUrl, this.guideIv);
               }

               if ("2".equals(this.bookKind)) {
                  MaterialunitResponse var23 = this.model;
                  if (var23 == null
                     || var23.getData() == null
                     || this.model.getData().isEmpty()
                     || ((MaterialunitModel)this.model.getData().get(0)).getData() == null
                     || ((MaterialunitModel)this.model.getData().get(0)).getData().isEmpty()
                     || "-1".equals(((DataBean)((MaterialunitModel)this.model.getData().get(0)).getData().get(0)).getPressID())) {
                     this.guideView.postDelayed(new r(this), 1000L);
                  }
               }
            }
         } else {
            this.disPross();
            MaterialLessonRepsonse var24 = (MaterialLessonRepsonse)var3;
            if (var24 == null || !var24.isSuccess()) {
               this.lineView.setVisibility(8);
               BookTextListAdapter var28 = this.adapter_booktext;
               if (var28 != null) {
                  var28.b();
                  StringBuilder var29 = new StringBuilder();
                  var29.append(this.getResources().getString(string.menu_dont_have_book));
                  var29.append(this.title);
                  this.showToast(var29.toString());
               } else {
                  StringBuilder var30 = new StringBuilder();
                  var30.append(this.getResources().getString(string.menu_dont_have_book));
                  var30.append(this.title);
                  this.showToast(var30.toString());
               }
            } else if (var24.getData() != null && var24.getData().size() != 0) {
               this.initAdapter(var24.getData());
            } else {
               this.lineView.setVisibility(8);
               BookTextListAdapter var25 = this.adapter_booktext;
               if (var25 != null) {
                  var25.b();
                  StringBuilder var26 = new StringBuilder();
                  var26.append(this.getResources().getString(string.menu_dont_have_book));
                  var26.append(this.title);
                  this.showToast(var26.toString());
               } else {
                  StringBuilder var27 = new StringBuilder();
                  var27.append(this.getResources().getString(string.menu_dont_have_book));
                  var27.append(this.title);
                  this.showToast(var27.toString());
               }
            }
         }
      } else {
         this.disPross();
         MaterialUnitListModelResponse var31 = (MaterialUnitListModelResponse)var3;
         if (var31 != null && var31.isSuccess()) {
            BasePageResponse var32 = var31.data;
            if (var32 != null && var32.getRecords() != null && !var32.getRecords().isEmpty()) {
               this.listModels = var32.getRecords();
               this.adapter = new MenuDetialpartAdapter(this, this.listModels);
               this.teachingMaterialId = this.teacingid;
            }
         } else {
            this.showToast(this.getResources().getString(string.data_error_call_customer_service));
         }
      }
   }

   public void onfail(int var1, String var2) {
      this.showToast(var2);
      this.disPross();
   }

   public void reflash() {
      if (this.requestTag.equals("textbook")) {
         SensorUtilsKt.bindTrack("1438854560214635781", new HashMap());
      }
   }

   public boolean setHasWL() {
      return false;
   }

   public String setTag() {
      return this.getResources().getString(string.menu_teaching_material);
   }

   public int setXMLView() {
      return layout.activity_textbook;
   }
}

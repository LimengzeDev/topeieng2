package com.tope365.readapp.maincomponent.ui.activity;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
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
import com.readapp.basecommon.utils.MyUtils;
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
import com.tpln.refactor.R.drawable;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import com.tpln.refactor.R.style;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

@Route(
   name = "配套阅读",
   path = "/maincomponent/menudetailknowledge"
)
public class MenuDetialKnowledgeActivity extends BaseMvcActivity implements OnClickListener, OnItemClickListener {
   private String PressID;
   private String TAG = "knowledge_MenuDetialActivity";
   private MenuDetialpartAdapter adapter;
   private BookTextListAdapter adapter_booktext;
   private MenuDetialAdapter adapter_period;
   private MenuDetialPressAdapter adapter_press;
   private MenuTrueDetialAdapter adapter_true;
   private BookTextTrueListAdapter adapter_truebooktext;
   private MenuDetialZeroAdapter adapter_zero;
   private String bookKind;
   private String bookKinds;
   private String cityID;
   private List<MaterialLessonModel> data;
   MaterialunitModel dataBean1;
   DataBean dataBean2;
   StartingPointBean dataBean3;
   Dialog dialog;
   private HomeWorkOriginAdapter homeWorkOriginAdapter;
   private HomeWorkVolumeAdapter homeWorkVolumeAdapter;
   private int homeWorkgradeKind;
   private HomeWorkperiodAdapter homeWorkperiodAdapter;
   private String isFull_part;
   private String isFull_period;
   private String isFull_press;
   private String isFull_volume;
   private String isFull_zero;
   private String isSelectFive;
   private String isSelectFour;
   private String isSelectThird;
   private String isSelectTwo;
   private String istrueType;
   private String istrueTypeID;
   private ImageView iv_back;
   private String json;
   private View lineView;
   private List<MaterialUnitListModel> listModels;
   private LinearLayout ll_tabBar_layout;
   private String materialUnitID;
   MaterialunitResponse model;
   private ListView myListView;
   private ArrayList<SaveResponseInfoMode> options1Items;
   private ArrayList<ArrayList<String>> options2Items;
   private ArrayList<SelectTrueYearInfoMode> options4Items;
   PeriodResponse periodResponse;
   private String provinceID;
   private String provincename;
   private int readType;
   private int requestCode;
   private String requestTag = "";
   private String requestTags = "111";
   private String selectlcName;
   private String showTitle;
   private String startingPointID;
   private LinearLayout startpoint_ll;
   private int studySectionID;
   private String teachingMaterialId;
   private String teacingid;
   private String termKindID;
   private int testType;
   private ListView textbookListview;
   private TrueTiTypeAdapter tiTypeAdapter;
   private String title;
   private LinearLayout top_view_layout;
   private List<MaterialLessonTrueInfoModel> truedata;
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
   private TextView tv_textbook_extensiveReading;
   private TextView tv_textbook_kewen;
   private TextView tv_textbook_read;
   private LinearLayout tv_type_layout;
   private LinearLayout tv_year_layout;
   private HomeWorkPublishingAdapter workPublishingAdapter;
   private String yearID;

   public MenuDetialKnowledgeActivity() {
      this.bookKinds = "0";
      this.teachingMaterialId = "-1";
      this.readType = 2;
      this.testType = 1;
      this.requestCode = 0;
      this.dataBean2 = null;
      this.dataBean3 = null;
      this.dataBean1 = null;
      this.options1Items = new ArrayList<>();
      this.options4Items = new ArrayList<>();
      this.options2Items = new ArrayList<>();
   }

   private void getAreaCityInfo() {
      PostParams var1 = new PostParams();
      StringBuilder var2 = new StringBuilder();
      var2.append(this.studySectionID);
      var2.append("");
      var1.addParams("studySection", var2.toString());
      this.toNetWorkNew(NetUrl.GETTRUEAREACITYINFO, new Gson().toJson(var1), SaveResponse.class, this.getResources().getString(string.menu_get_info));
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
      HashMap var2 = new HashMap();
      var2.put("teachingMaterialId", var1);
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
         final MenuDetialKnowledgeActivity this$0;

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
      this.ll_tabBar_layout.setVisibility(0);
      this.textbookListview.setVisibility(0);
      PostParams var1 = new PostParams();
      var1.addParams("bookKind", this.bookKind);
      var1.addParams("provinceID", this.provinceID);
      String var2 = this.cityID;
      if (var2 != null && !var2.equals("")) {
         var1.addParams("cityID", this.cityID);
      } else {
         var1.addParams("cityID", "");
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
      var1.addParams("provinceID", this.provinceID);
      String var2 = this.cityID;
      if (var2 != null && !var2.equals("")) {
         var1.addParams("cityID", this.cityID);
      } else {
         var1.addParams("cityID", "");
      }

      StringBuilder var3 = new StringBuilder();
      var3.append(this.studySectionID);
      var3.append("");
      var1.addParams("studySection", var3.toString());
      this.toNetWorkNew(NetUrl.GETTRUTYPEINFO, new Gson().toJson(var1), TruetopicTypeResponse.class, this.getResources().getString(string.menu_get_info));
   }

   private void getTrueTiYear() {
      PostParams var1 = new PostParams();
      var1.addParams("provinceID", this.provinceID);
      String var2 = this.cityID;
      if (var2 != null && !var2.equals("")) {
         var1.addParams("cityID", this.cityID);
      } else {
         var1.addParams("cityID", "");
      }

      StringBuilder var3 = new StringBuilder();
      var3.append(this.studySectionID);
      var3.append("");
      var1.addParams("studySection", var3.toString());
      var1.addParams("paperType", this.istrueTypeID);
      this.toNetWorkNew(NetUrl.GETTRUETIYEARMOUNTH, new Gson().toJson(var1), SelectTrueYearResponse.class, this.getResources().getString(string.menu_get_year));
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
         final MenuDetialKnowledgeActivity this$0;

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
         final MenuDetialKnowledgeActivity this$0;

         public void onRead(int var1) {
         }

         public void onTest(int var1) {
         }
      });
   }

   private void onItemClickRead(int var1) {
      if (!this.bookKind.equals("3")) {
         TPSKV.INSTANCE.setStudentBookId(this.data.get(var1).getBookID());
         Intent var2 = new Intent("fromBooklist");
         this.setResult(-1, var2);
         this.sendBroadcast(var2);
         this.adapter_booktext.b();
      } else {
         TPSKV.INSTANCE.setStudentBookId(this.truedata.get(var1).getBookId());
         Intent var3 = new Intent("fromBooklist");
         this.setResult(-1, var3);
         this.sendBroadcast(var3);
         this.adapter_truebooktext.b();
      }

      this.finish();
   }

   private void onItemClickTest(int var1) {
      String var2;
      if (!this.bookKind.equals("3")) {
         var2 = this.data.get(var1).getBookID();
      } else {
         var2 = this.truedata.get(var1).getBookId();
      }

      Bundle var4 = new Bundle();
      StringBuilder var3 = new StringBuilder();
      var3.append(var2);
      var3.append("");
      var4.putString("bookID", var3.toString());
      var4.putInt("exerciseKind", this.testType);
      var4.putInt("isOptional", 1);
      this.toActivity("/enbook/examtest", var4, false);
   }

   private void pullDataBookList() {
      if (TextUtils.isEmpty(this.materialUnitID)) {
         StringBuilder var3 = new StringBuilder();
         var3.append(this.getResources().getString(string.menu_dont_have_book));
         var3.append(this.title);
         this.showToast(var3.toString());
      } else {
         this.lineView.setVisibility(0);
         this.tv_textbook_kewen.setVisibility(0);
         this.ll_tabBar_layout.setVisibility(0);
         this.textbookListview.setVisibility(0);
         PostParams var1 = new PostParams();
         var1.addParams("bookKind", this.bookKind);
         if (!this.bookKinds.equals("10")) {
            StringBuilder var2 = new StringBuilder();
            var2.append(this.studySectionID);
            var2.append("");
            var1.addParams("studySection", var2.toString());
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append(this.homeWorkgradeKind);
            var4.append("");
            var1.addParams("gradeKind", var4.toString());
         }

         var1.addParams("pressId", this.PressID);
         var1.addParams("startingPoint", this.startingPointID);
         var1.addParams("termKind", this.termKindID);
         StringBuilder var5 = new StringBuilder();
         var5.append(this.materialUnitID);
         var5.append("");
         var1.addParams("materialUnitId", var5.toString());
         var1.addParams("teachingMaterialId", this.teacingid);
         var5 = new StringBuilder();
         var5.append(this.readType);
         var5.append("");
         var1.addParams("type", var5.toString());
         var1.addParams("teachingMaterialId", this.teachingMaterialId);
         this.toNetWorkNew(
            NetUrl.GETMATERIALLESSONDATA, new Gson().toJson(var1), MaterialLessonRepsonse.class, this.getResources().getString(string.menu_get_class)
         );
      }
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
         Gson var27 = new Gson();
         var2 = this.json;
         if (var2 != null && !var2.equals("")) {
            this.periodResponse = (PeriodResponse)var27.fromJson(this.json, PeriodResponse.class);
         }

         PeriodResponse var23 = this.periodResponse;
         if (var23 != null && var23.code == 200 && var23.getData().size() > 0 && this.periodResponse.getData() != null) {
            MenuTrueDetialAdapter var24 = new MenuTrueDetialAdapter(this, this.periodResponse.getData());
            this.adapter_true = var24;
            this.myListView.setAdapter(var24);
         } else {
            this.showToast(this.getResources().getString(string.data_error_call_customer_service));
            this.finish();
         }

         this.myListView.setOnItemClickListener(new OnItemClickListener(this) {
            final MenuDetialKnowledgeActivity this$0;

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
            final MenuDetialKnowledgeActivity this$0;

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
               final MenuDetialKnowledgeActivity this$0;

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
            final MenuDetialKnowledgeActivity this$0;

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
            final MenuDetialKnowledgeActivity this$0;

            @SensorsDataInstrumented
            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
            }
         });
      } else if (var1.equals("part")) {
         this.myListView.setAdapter(this.adapter);
         this.myListView.setOnItemClickListener(new OnItemClickListener(this) {
            final MenuDetialKnowledgeActivity this$0;

            @SensorsDataInstrumented
            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
            }
         });
      }
   }

   private void showAreaPickerView() {
      OptionsPickerBuilder var2 = new OptionsPickerBuilder(this, new OnOptionsSelectListener(this) {
         final MenuDetialKnowledgeActivity this$0;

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

   public void assignViews() {
      this.iv_back = (ImageView)this.findViewById(id.iv_back);
      this.tvTitle = (TextView)this.findViewById(id.tv_title);
      this.lineView = this.findViewById(id.line_view);
      this.textbookListview = (ListView)this.findViewById(id.textbook_listview);
      this.startpoint_ll = (LinearLayout)this.findViewById(id.startpoint_ll);
      this.ll_tabBar_layout = (LinearLayout)this.findViewById(id.ll_tabBar_layout);
      this.tv_textbook_kewen = (TextView)this.findViewById(id.tv_textbook_kewen);
      this.tv_textbook_extensiveReading = (TextView)this.findViewById(id.tv_textbook_extensiveReading);
      this.tv_textbook_read = (TextView)this.findViewById(id.tv_textbook_read);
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
      this.tv_textbook_kewen.setOnClickListener(this);
      this.tv_textbook_extensiveReading.setOnClickListener(this);
      this.tv_textbook_read.setOnClickListener(this);
   }

   protected void createDetialDialog() {
      this.dialog = new Dialog(this, style.BottomDialog);
      View var2 = ((LayoutInflater)this.getSystemService("layout_inflater"))
         .inflate(layout.activity_detial_view, (ViewGroup)this.findViewById(id.layout_myview));
      this.myListView = (ListView)var2.findViewById(id.mlistview);
      this.dialog.setContentView(var2);
      Window var1 = this.dialog.getWindow();
      this.dialog.show();
      this.getWindowManager().getDefaultDisplay();
      LayoutParams var3 = this.dialog.getWindow().getAttributes();
      var3.x = 0;
      var3.y = 0;
      var3.width = this.getResources().getDisplayMetrics().widthPixels;
      var2.measure(0, 0);
      this.dialog.getWindow().setAttributes(var3);
      var1.setGravity(80);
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
   }

   public void initdata() {
      this.isFull_period = MyUtils.getString(string.menu_section);
      this.tvTitle.setText(this.title);
      String var2 = this.json;
      if (var2 != null && !var2.equals("")) {
         MaterialunitResponse var5 = (MaterialunitResponse)new Gson().fromJson(this.json, MaterialunitResponse.class);
         this.model = var5;
         if (var5 != null && var5.isSuccess() && this.model.getData() != null) {
            StringBuilder var6 = new StringBuilder();
            var6.append(this.model.getData().toString());
            var6.append("");
            L.il("json_data", var6.toString());
         } else {
            this.showToast(this.getResources().getString(string.data_error_call_customer_service));
            this.finish();
         }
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
               StringBuilder var7 = new StringBuilder();
               var7.append(this.model.getData());
               var7.append("");
               L.il("nce", var7.toString());
               this.studySectionID = ((MaterialunitModel)this.adapter_period.getItem(var1)).getStudySection();

               for (MaterialunitModel var3 : this.model.getData()) {
                  if (var3.getStudySection() == this.studySectionID) {
                     this.dataBean1 = var3;
                     StringBuilder var14 = new StringBuilder();
                     var14.append(this.dataBean1);
                     var14.append("");
                     L.il("nce", var14.toString());
                  }
               }
            }
         }

         MaterialunitModel var9 = this.dataBean1;
         if (var9 != null) {
            List var10 = var9.getData();
            if (var10 != null && var10.size() > 0) {
               if (!this.requestTags.equals("lessonoutreading")) {
                  this.tv_select_second.setText(((DataBean)var10.get(0)).getPressName());
               }

               Iterator var11 = var10.iterator();
               if (var11.hasNext()) {
                  this.dataBean2 = (DataBean)var11.next();
               }
            }
         }

         if (this.dataBean2 != null) {
            for (int var4 = 0; var4 < this.dataBean2.getStartingPoint().size(); var4++) {
               if (!TextUtils.isEmpty(((StartingPointBean)this.dataBean2.getStartingPoint().get(var4)).getStartingPointName())) {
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

                  MenuDetialZeroAdapter var12 = new MenuDetialZeroAdapter(this, this.dataBean2.getStartingPoint());
                  this.adapter_zero = var12;
                  this.startingPointID = ((StartingPointBean)var12.getItem(0)).getStartingPointID();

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
      super.onBackPressed();
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      if (!MyUtils.isFastClick()) {
         L.e("点击过快");
         SensorsDataAutoTrackHelper.trackViewOnClick(var1);
      } else {
         int var2 = var1.getId();
         if (var2 == id.tv_readedlist) {
            Bundle var3 = new Bundle();
            var3.putString("type", this.bookKind);
            var3.putString("requestTag", this.requestTag);
            this.toActivityForResult("/maincomponent/menualreadyreadlist", var3, this.requestCode);
         } else if (var2 == id.top_view_layout) {
            this.createDetialDialog();
            if (this.bookKind.equals("3")) {
               this.selectItemValue("period3");
            } else if (this.bookKinds.equals("10")) {
               this.getHomeWorkPeriod();
            } else {
               this.selectItemValue("period");
            }
         } else if (var2 == id.tv_cbs_layout) {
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
         } else if (var2 == id.startpoint_ll) {
            if (this.isFull_press == null && this.isSelectThird == null) {
               this.showToast(this.getResources().getString(string.menu_select_last));
               SensorsDataAutoTrackHelper.trackViewOnClick(var1);
               return;
            }

            this.createDetialDialog();
            if (!this.bookKinds.equals("10")) {
               this.selectItemValue("zero");
            } else {
               this.getHomeWorkOriginData();
            }
         } else if (var2 == id.tv_cefour_layout) {
            if (this.isFull_zero == null && this.isSelectFour == null && this.isSelectTwo == null) {
               this.showToast(this.getResources().getString(string.menu_select_last));
               SensorsDataAutoTrackHelper.trackViewOnClick(var1);
               return;
            }

            this.createDetialDialog();
            if (!this.bookKinds.equals("10")) {
               this.selectItemValue("volume");
            } else {
               this.getHomeWorkVolumeData();
            }
         } else if (var2 == id.tv_five_layout) {
            if (this.isFull_volume == null && this.isSelectFour == null) {
               this.showToast(this.getResources().getString(string.menu_select_last));
               SensorsDataAutoTrackHelper.trackViewOnClick(var1);
               return;
            }

            this.createDetialDialog();
            this.selectItemValue("part");
         } else if (var2 == id.tv_area_layout) {
            if (this.isFull_period.equals(this.getResources().getString(string.menu_section))) {
               this.showToast(this.getResources().getString(string.menu_select_last));
               SensorsDataAutoTrackHelper.trackViewOnClick(var1);
               return;
            }

            this.getAreaCityInfo();
         } else if (var2 == id.tv_type_layout) {
            if (this.provincename == null) {
               this.showToast(this.getResources().getString(string.menu_select_last));
               SensorsDataAutoTrackHelper.trackViewOnClick(var1);
               return;
            }

            this.createDetialDialog();
            this.getTrueTiType();
         } else if (var2 == id.tv_year_layout) {
            if (this.istrueType == null) {
               this.showToast(this.getResources().getString(string.menu_select_last));
               SensorsDataAutoTrackHelper.trackViewOnClick(var1);
               return;
            }

            this.getTrueTiYear();
         } else if (var2 == id.iv_back) {
            this.finish();
         } else if (var2 == id.rl_title) {
            this.finish();
         } else if (var2 == id.tv_textbook_kewen) {
            this.tv_textbook_kewen.setTextColor(this.getResources().getColor(color.white));
            TextView var12 = this.tv_textbook_extensiveReading;
            Resources var4 = this.getResources();
            var2 = color.text_its_blue;
            var12.setTextColor(var4.getColor(var2));
            this.tv_textbook_read.setTextColor(this.getResources().getColor(var2));
            this.tv_textbook_kewen.setBackground(this.getResources().getDrawable(drawable.bg_knowledge_readtab_select));
            var12 = this.tv_textbook_extensiveReading;
            var4 = this.getResources();
            var2 = drawable.bg_knowledge_readtab_noselect;
            var12.setBackground(var4.getDrawable(var2));
            this.tv_textbook_read.setBackground(this.getResources().getDrawable(var2));
            this.readType = 4;
            this.testType = 2;
            this.bookKind = "1";
            this.title = this.getResources().getString(string.menu_intensive_read);
            this.pullDataBookList();
         } else if (var2 == id.tv_textbook_extensiveReading) {
            TextView var14 = this.tv_textbook_kewen;
            Resources var19 = this.getResources();
            var2 = color.text_its_blue;
            var14.setTextColor(var19.getColor(var2));
            this.tv_textbook_extensiveReading.setTextColor(this.getResources().getColor(color.white));
            this.tv_textbook_read.setTextColor(this.getResources().getColor(var2));
            var14 = this.tv_textbook_kewen;
            var19 = this.getResources();
            var2 = drawable.bg_knowledge_readtab_noselect;
            var14.setBackground(var19.getDrawable(var2));
            this.tv_textbook_extensiveReading.setBackground(this.getResources().getDrawable(drawable.bg_knowledge_readtab_select));
            this.tv_textbook_read.setBackground(this.getResources().getDrawable(var2));
            this.readType = 3;
            this.testType = 0;
            this.bookKind = "1";
            this.title = this.getResources().getString(string.menu_extensive_read);
            this.pullDataBookList();
         } else if (var2 == id.tv_textbook_read) {
            TextView var16 = this.tv_textbook_kewen;
            Resources var21 = this.getResources();
            var2 = color.text_its_blue;
            var16.setTextColor(var21.getColor(var2));
            this.tv_textbook_extensiveReading.setTextColor(this.getResources().getColor(var2));
            this.tv_textbook_read.setTextColor(this.getResources().getColor(color.white));
            var16 = this.tv_textbook_kewen;
            var21 = this.getResources();
            var2 = drawable.bg_knowledge_readtab_noselect;
            var16.setBackground(var21.getDrawable(var2));
            this.tv_textbook_extensiveReading.setBackground(this.getResources().getDrawable(var2));
            this.tv_textbook_read.setBackground(this.getResources().getDrawable(drawable.bg_knowledge_readtab_select));
            this.readType = 2;
            this.testType = 1;
            this.bookKind = "4";
            this.title = this.getResources().getString(string.menu_topic_read);
            this.pullDataBookList();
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

   public <E> void onSuccess(int var1, String var2, E var3) {
      String var5 = this.TAG;
      StringBuilder var6 = new StringBuilder();
      var6.append("onSuccess\ntype: ");
      var6.append(var1);
      var6.append("\njson: ");
      var6.append(var2);
      Log.e(var5, var6.toString());
      if (var1 != 84) {
         if (var1 != 85) {
            if (var1 != 105) {
               switch (var1) {
                  case 107:
                     this.disPross();
                     SaveResponse var18 = (SaveResponse)var3;
                     if (var18 != null && var18.code == 200) {
                        ArrayList var19 = var18.getData();
                        this.options1Items = var19;
                        if (var19 != null && var19.size() > 0) {
                           ArrayList var20 = this.options2Items;
                           if (var20 != null && var20.size() > 0) {
                              this.options2Items.clear();
                           }

                           for (int var7 = 0; var7 < this.options1Items.size(); var7++) {
                              ArrayList var21 = new ArrayList();
                              if (this.options1Items.get(var7).getCityList() != null && this.options1Items.get(var7).getCityList().size() != 0) {
                                 for (int var4 = 0; var4 < this.options1Items.get(var7).getCityList().size(); var4++) {
                                    var21.add(((SaveResponseCityListMode)this.options1Items.get(var7).getCityList().get(var4)).getCityName());
                                 }
                              } else {
                                 var21.add("");
                              }

                              this.options2Items.add(var21);
                           }

                           ArrayList var22 = this.options2Items;
                           if (var22 != null && var22.size() > 0) {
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
                     if (var3 != null && var3.code == 200) {
                        TrueTiTypeAdapter var17 = new TrueTiTypeAdapter(this, var3.getData());
                        this.tiTypeAdapter = var17;
                        this.myListView.setAdapter(var17);
                        this.myListView.setOnItemClickListener(new OnItemClickListener(this, var3) {
                           final MenuDetialKnowledgeActivity this$0;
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
                     SelectTrueYearResponse var15 = (SelectTrueYearResponse)var3;
                     if (var15 != null && var15.code == 200) {
                        ArrayList var16 = var15.getData();
                        this.options4Items = var16;
                        if (var16 != null && var16.size() > 0) {
                           this.getTimePickerView2();
                        }
                     } else {
                        this.showToast(this.getResources().getString(string.data_error_call_customer_service));
                     }
                     break;
                  case 110:
                     this.disPross();
                     MaterialLessonTrueResponse var12 = (MaterialLessonTrueResponse)var3;
                     if (var12 == null || var12.code != 200) {
                        this.lineView.setVisibility(8);
                        BookTextTrueListAdapter var14 = this.adapter_truebooktext;
                        if (var14 != null) {
                           var14.b();
                           this.showToast(this.getResources().getString(string.data_error_call_customer_service));
                        } else {
                           this.showToast(this.getResources().getString(string.data_error_call_customer_service));
                        }
                     } else if (var12.getData() != null && var12.getData().size() != 0) {
                        this.initTrueAdapter(var12.getData());
                     } else {
                        this.lineView.setVisibility(8);
                        BookTextTrueListAdapter var13 = this.adapter_truebooktext;
                        if (var13 != null) {
                           var13.b();
                           this.showToast(this.getResources().getString(string.data_error_call_customer_service));
                        } else {
                           this.showToast(this.getResources().getString(string.data_error_call_customer_service));
                        }
                     }
                     break;
                  case 111:
                     this.disPross();
                     HomeWorkPeriodResponse var36 = (HomeWorkPeriodResponse)var3;
                     if (var36 == null || var36.code != 200) {
                        this.showToast(this.getResources().getString(string.data_error_call_customer_service));
                     } else if (var36.getData() != null && var36.getData().size() > 0) {
                        HomeWorkperiodAdapter var11 = new HomeWorkperiodAdapter(this, var36.getData());
                        this.homeWorkperiodAdapter = var11;
                        this.myListView.setAdapter(var11);
                        this.myListView.setOnItemClickListener(new OnItemClickListener(this, var36) {
                           final MenuDetialKnowledgeActivity this$0;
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
                        HomeWorkPublishingAdapter var10 = new HomeWorkPublishingAdapter(this, var35.getData());
                        this.workPublishingAdapter = var10;
                        this.myListView.setAdapter(var10);
                        this.myListView.setOnItemClickListener(new OnItemClickListener(this, var35) {
                           final MenuDetialKnowledgeActivity this$0;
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
                        HomeWorkOriginAdapter var9 = new HomeWorkOriginAdapter(this, var34.getData());
                        this.homeWorkOriginAdapter = var9;
                        this.myListView.setAdapter(var9);
                        this.myListView.setOnItemClickListener(new OnItemClickListener(this, var34) {
                           final MenuDetialKnowledgeActivity this$0;
                           final HomeWorkOriginResponse val$homeWorkOriginResponse;

                           @SensorsDataInstrumented
                           public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                           }
                        });
                     }
                     break;
                  case 114:
                     this.disPross();
                     HomeWorkVolumeResponse var33 = (HomeWorkVolumeResponse)var3;
                     if (var33 == null || var33.code != 200) {
                        this.showToast(this.getResources().getString(string.data_error_call_customer_service));
                     } else if (var33.getData() != null && var33.getData().size() > 0) {
                        HomeWorkVolumeAdapter var8 = new HomeWorkVolumeAdapter(this, var33.getData());
                        this.homeWorkVolumeAdapter = var8;
                        this.myListView.setAdapter(var8);
                        this.myListView.setOnItemClickListener(new OnItemClickListener(this, var33) {
                           final MenuDetialKnowledgeActivity this$0;
                           final HomeWorkVolumeResponse val$homeWorkVolumeResponse;

                           @SensorsDataInstrumented
                           public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                           }
                        });
                     }
               }
            } else {
               this.disPross();
               SelectBookRecordRespone var23 = (SelectBookRecordRespone)var3;
               if (var23 != null && var23.isSuccess()) {
                  if (!this.bookKind.equals("3")) {
                     if (var23.getData() != null && var23.getData().getBookKind() != null) {
                        if (!TextUtils.isEmpty(var23.getData().getTeachingMaterialId())) {
                           this.teachingMaterialId = var23.getData().getTeachingMaterialId();
                        }

                        if (!this.bookKinds.equals("10")) {
                           if (var23.getData().getStudySectionName() != null && !var23.getData().getStudySectionName().equals("")) {
                              String var39 = var23.getData().getStudySectionName();
                              this.selectlcName = var39;
                              this.tv_select_first.setText(var39);
                              this.top_view_layout.setVisibility(0);
                           } else {
                              this.top_view_layout.setVisibility(8);
                           }
                        } else if (var23.getData().getGradeKindName() != null && !var23.getData().getGradeKindName().equals("")) {
                           String var38 = var23.getData().getGradeKindName();
                           this.selectlcName = var38;
                           this.tv_select_first.setText(var38);
                        }

                        if (var23.getData().getPressName() != null && !var23.getData().getPressName().equals("")) {
                           String var40 = var23.getData().getPressName();
                           this.isSelectTwo = var40;
                           this.selectlcName = var40;
                           this.tv_select_second.setText(var40);
                        }

                        if (var23.getData().getStartingPointName() != null && !var23.getData().getStartingPointName().equals("")) {
                           String var41 = var23.getData().getStartingPointName();
                           this.isSelectThird = var41;
                           this.tv_select_third.setText(var41);
                        } else {
                           this.startpoint_ll.setVisibility(8);
                        }

                        if (var23.getData().getTermKindName() != null && !var23.getData().getTermKindName().equals("")) {
                           String var42 = var23.getData().getTermKindName();
                           this.isSelectFour = var42;
                           this.tv_select_four.setText(var42);
                        }

                        if (var23.getData().getMaterialUnitName() != null && !var23.getData().getMaterialUnitName().equals("")) {
                           String var43 = var23.getData().getMaterialUnitName();
                           this.isSelectFive = var43;
                           this.tv_select_five.setText(var43);
                        }

                        this.bookKind = var23.getData().getBookKind();
                        this.studySectionID = var23.getData().getStudySection();
                        this.PressID = var23.getData().getPressId();
                        this.startingPointID = var23.getData().getStartingPoint();
                        this.termKindID = var23.getData().getTermKind();
                        this.materialUnitID = var23.getData().getMaterialUnitId();
                        this.teacingid = var23.getData().getTeachingMaterialId();
                        this.pullDataBookList();
                        this.getMaterialUnitName(this.teacingid);
                     }
                  } else if (var23.getData() != null && var23.getData().getBookKind() != null) {
                     if (var23.getData().getStudySectionName() != null && !var23.getData().getStudySectionName().equals("")) {
                        String var44 = var23.getData().getStudySectionName();
                        this.selectlcName = var44;
                        this.isFull_period = var44;
                        this.tv_select_first.setText(var44);
                     }

                     if (var23.getData().getProvinceName() != null
                        && !var23.getData().equals("")
                        && var23.getData().getCityName() != null
                        && !var23.getData().getCityName().equals("")) {
                        StringBuilder var46 = new StringBuilder();
                        var46.append(var23.getData().getProvinceName());
                        var46.append(var23.getData().getCityName());
                        String var47 = var46.toString();
                        this.provincename = var47;
                        this.tv_select_area.setText(var47);
                     } else if (var23.getData().getProvinceName() != null && !var23.getData().equals("")) {
                        String var45 = var23.getData().getProvinceName();
                        this.provincename = var45;
                        this.tv_select_area.setText(var45);
                     }

                     if (var23.getData().getPaperTypeName() != null && !var23.getData().equals("")) {
                        String var48 = var23.getData().getPaperTypeName();
                        this.istrueType = var48;
                        this.tv_select_type.setText(var48);
                     }

                     if (var23.getData().getYear() != null && !var23.getData().equals("")) {
                        this.tv_select_year.setText(var23.getData().getYear());
                     }

                     this.bookKind = var23.getData().getBookKind();
                     this.provinceID = var23.getData().getProvinceId();
                     this.cityID = var23.getData().getCityId();
                     this.studySectionID = var23.getData().getStudySection();
                     this.istrueTypeID = var23.getData().getPaperType();
                     this.yearID = var23.getData().getYear();
                     this.getTrueTiDataInfo();
                  }
               }
            }
         } else {
            this.disPross();
            MaterialLessonRepsonse var24 = (MaterialLessonRepsonse)var3;
            if (var24 == null || !var24.isSuccess()) {
               this.lineView.setVisibility(4);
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
               this.lineView.setVisibility(4);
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
   }

   public boolean setHasWL() {
      return false;
   }

   public String setTag() {
      return "教材";
   }

   public int setXMLView() {
      return layout.activity_textbook_knowledge;
   }
}

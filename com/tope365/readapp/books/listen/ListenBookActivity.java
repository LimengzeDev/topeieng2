package com.tope365.readapp.books.listen;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.Animator.AnimatorListener;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.AssetManager;
import android.graphics.Rect;
import android.media.MediaPlayer;
import android.media.MediaPlayer.OnCompletionListener;
import android.media.MediaPlayer.OnErrorListener;
import android.media.MediaPlayer.OnPreparedListener;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.launcher.ARouter;
import com.crash.EnCrashUtils;
import com.crash.EnBaseCrash.AppBookCrash;
import com.google.gson.Gson;
import com.readapp.basecommon.AppConstant;
import com.readapp.basecommon.commonutils.AppUtils;
import com.readapp.basecommon.commonutils.Utils;
import com.readapp.basecommon.commonutils.File.BaseFileUtils;
import com.readapp.basecommon.commonutils.File.BaseFileUtils.OnFileZipListener;
import com.readapp.basecommon.commonutils.download.FileDownLoaderUtils;
import com.readapp.basecommon.commonutils.download.FileDownLoaderUtils.OnDownLoadListener;
import com.readapp.basecommon.commonutils.image.ImageLoaderUtil;
import com.readapp.basecommon.utils.MyUtils;
import com.readapp.basecommon.widget.BaseDialog;
import com.readapp.basecommon.widget.DialogInterface;
import com.readapp.basecommon.widget.DialogInterface.onDialogAccpetClickListener;
import com.readapp.basecommon.widget.DialogInterface.onDialogCancelClickListener;
import com.readapp.basecommonnet.oldhelper.BaseResponse;
import com.readapp.basecommonnet.oldhelper.GetParams;
import com.readapp.basecommonnet.oldhelper.NetUrl;
import com.readapp.basecommonnet.retrofit.newModel.Recommend;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.books.viewModel.BookViewModel;
import com.tope365.readapp.maincomponent.controller.adapter.ListenBookListViewAdapter;
import com.tope365.readapp.maincomponent.controller.adapter.ListenBookListViewAdapter.getLongClickListener;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tope365.readapp.maincomponent.utils.FormatBookUtil;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.ThreadManager;
import com.tpln.core.utils.ViewUtilsKt;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.core.utils.international.InternationalConfig;
import com.tpln.exam.listening.ConstantsKt;
import com.tpln.module.exts.TpskvSpExtKt;
import com.tpln.refactor.R.color;
import com.tpln.refactor.R.drawable;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import com.tpln.sensors.SensorUtilsKt;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import s.h.e.l.l.C;

@Route(
   name = "书籍聆听",
   path = "/enread/listenbook"
)
public class ListenBookActivity extends BaseMvcActivity implements OnClickListener, getLongClickListener {
   private boolean A;
   private File A0;
   private boolean B;
   private FileInputStream B0;
   private boolean C;
   private TextView C0;
   private LottieAnimationView D;
   private TextView D0;
   private RelativeLayout E0;
   private RelativeLayout F0;
   private RelativeLayout G0;
   private List<HashMap<String, String>> H0;
   private List<Map<String, Object>> I0;
   private ListenBookListViewAdapter J0;
   private ListView K0;
   private long L0;
   private long M0;
   private long N0;
   private int O0;
   private Handler P0;
   public BroadcastReceiver Q0;
   private int R0;
   private BookViewModel a = new BookViewModel();
   private String b;
   private int c = 1;
   private int d;
   private int e = 0;
   private int f;
   private long g = 0L;
   private int h;
   private int i = -1;
   private int j;
   private int k;
   private ImageView k0;
   private int l;
   private int m;
   private int n = 0;
   private String o;
   private String p;
   private ImageView p0;
   private String q;
   private String r;
   private String s;
   private String t;
   private String u;
   private ImageView u0;
   private String v;
   private ImageView v0;
   private String w;
   private ImageView w0;
   private boolean x = false;
   private ImageView x0;
   private boolean y = false;
   private MediaPlayer y0;
   private boolean z = false;
   private RelativeLayout z0;

   static {
      s.h.e.l.l.C.i(167772170);
   }

   public ListenBookActivity() {
      this.B = false;
      this.C = false;
      this.H0 = new ArrayList<>();
      this.I0 = new ArrayList<>();
      this.M0 = 0L;
      this.N0 = 0L;
      this.P0 = new Handler(this, Looper.getMainLooper()) {
         final ListenBookActivity a;

         public void handleMessage(Message var1) {
         }
      };
      this.Q0 = new BroadcastReceiver(this) {
         final ListenBookActivity a;

         public void onReceive(Context var1, Intent var2) {
         }
      };
      this.R0 = 0;
   }

   private void Y(String var1, String var2, String var3, OnFileZipListener var4) {
      this.showProgressDialog(ResourceUtils.getString(string.book_search));
      String var5;
      if (this.e == 1) {
         var5 = BaseFileUtils.isBookZipExists(AppConstant.LISTEN_DOWNLOAD_ZIP_PATH, var1, var2);
      } else {
         var5 = BaseFileUtils.isBookZipExists(AppConstant.GLocalReadDataDownLoadPath, var1, var2);
      }

      if (!TextUtils.isEmpty(var5)) {
         StringBuilder var6 = new StringBuilder();
         var6.append(var1);
         var6.append("");
         BaseFileUtils.unZipBook(var3, var6.toString(), var2, new OnFileZipListener(this, var1, var2, var4) {
            final String a;
            final String b;
            final OnFileZipListener c;
            final ListenBookActivity d;

            public void zipPath(String var1) {
            }
         });
      } else {
         var4.zipPath(null);
      }
   }

   private void Z(Recommend var1) {
      if (var1 != null) {
         if (var1.getBookBranch() == 17) {
            TPSKV var2 = TPSKV.INSTANCE;
            TPSKVExtKt.setQuickestBookIdFavoriteStatus(var2, var1.isFavorite());
            if (var2.getIsCrashCourse() != 1 && var2.getIsCrashCourse() != 4 && var2.getIsCrashCourse() != 5) {
               this.a.getAppointListen(var1.getBookId(), 5, 5, new c(this));
            } else {
               this.a.c(new h(this));
            }
         } else {
            TPSKV var3 = TPSKV.INSTANCE;
            if (var3.getIsCrashCourse() == 2) {
               var3.setCrashCourseJson(JsonUtil.INSTANCE.toJson(var1));
            }

            this.finish();
         }
      } else {
         ARouter.getInstance().build("/ETPListen/advanced_retelling").navigation();
         this.finish();
      }
   }

   private void a0(int var1, String var2) {
      int var3 = this.K0.getMeasuredHeight();
      View var7 = this.J0.getView(var1, null, this.K0);
      var7.measure(0, 0);
      int var4 = var7.getMeasuredHeight();
      if (var4 > var3) {
         StringBuilder var16 = new StringBuilder();
         var16.append("listView的展示高度:");
         var16.append(var3);
         var16.append("\n当前item高度:");
         var16.append(var4);
         L.e(var16.toString());
         this.K0.setSelection(var1);

         try {
            if (this.J0.i() != null) {
               var1 = ((String)this.I0.get(var1).get("text")).indexOf(var2);
               Layout var17 = this.J0.i().getLayout();
               Rect var14 = new Rect();
               var17.getLineBounds(var17.getLineForOffset(var1), var14);
               var1 = var14.bottom;
               StringBuilder var15 = new StringBuilder();
               var15.append("字符顶部y坐标:");
               var15.append(var1);
               L.e(var15.toString());
               this.K0.smoothScrollBy(var1 - var3 + var3 - 100, 500);
            }
         } catch (Exception var8) {
            L.e(var8.getMessage());
         }
      } else {
         ListenBookListViewAdapter var12 = this.J0;
         int var6 = var1 - 1;
         View var13 = var12.getView(var6, null, this.K0);
         var13.measure(0, 0);
         int var5 = var13.getMeasuredHeight();
         if (var1 > 0 && this.I0.get(var6).get("image") == null) {
            this.K0.setSelection(var1);
         } else {
            this.K0.setSelection(var6);
            var1 = var5 + var4;
            if (var1 > var3) {
               this.K0.smoothScrollBy(var1 - var3, 200);
            }
         }
      }
   }

   private void assignViews() {
      ConstantsKt.setExamListenTime(0L);
      this.x0 = (ImageView)this.findViewById(id.iv_back);
      this.C0 = (TextView)this.findViewById(id.tv_title);
      this.D = (LottieAnimationView)this.findViewById(id.etpListenTvListenIntensively);
      this.D0 = (TextView)this.findViewById(id.etpListenTvFullTextHint);
      this.z0 = (RelativeLayout)this.findViewById(id.rl_play);
      this.F0 = (RelativeLayout)this.findViewById(id.bookListenRlBottomBar);
      this.G0 = (RelativeLayout)this.findViewById(id.etpListenRlBottomBar);
      this.K0 = (ListView)this.findViewById(id.lv_book);
      if (this.e == 1) {
         this.k0 = (ImageView)this.findViewById(id.etpListenIvFavorite);
      } else {
         this.k0 = (ImageView)this.findViewById(id.iv_favorite);
      }

      if (this.e == 1) {
         this.p0 = (ImageView)this.findViewById(id.etpListenIvStart);
      } else {
         this.p0 = (ImageView)this.findViewById(id.iv_start);
      }

      if (this.e == 1) {
         this.u0 = (ImageView)this.findViewById(id.etpListenIvEnd);
      } else {
         this.u0 = (ImageView)this.findViewById(id.iv_end);
      }

      if (this.e == 1) {
         this.v0 = (ImageView)this.findViewById(id.etpListenIvModel);
      } else {
         this.v0 = (ImageView)this.findViewById(id.iv_listen_mode);
      }

      if (this.e == 1) {
         ImageView var1 = (ImageView)this.findViewById(id.etpListenIvOriginal);
         this.w0 = var1;
         var1.setOnClickListener(this);
         this.D.setOnClickListener(new OnClickListener(this) {
            final ListenBookActivity a;

            @SensorsDataInstrumented
            public void onClick(View var1) {
            }
         });
      } else {
         this.w0 = (ImageView)this.findViewById(id.title_iv_right);
      }

      this.E0 = (RelativeLayout)this.findViewById(id.title_layout_right);
      this.k0.setOnClickListener(this);
      this.v0.setOnClickListener(this);
      this.K0.setVisibility(8);
      this.p0.setOnClickListener(this);
      this.u0.setOnClickListener(this);
      this.x0.setOnClickListener(this);
      this.E0.setOnClickListener(this);
   }

   private void changeListenMode() {
      boolean var1 = this.x ^ true;
      this.x = var1;
      if (var1) {
         if (this.e == 1) {
            this.v0.setImageResource(drawable.icon_listen_model_one_open);
         } else {
            this.v0.setImageResource(drawable.icon_loop_new);
         }

         this.showToast(ResourceUtils.getString(string.switched_to_loop_tip));
      } else {
         if (this.e == 1) {
            this.v0.setImageResource(drawable.icon_listen_model_one_close);
         } else {
            this.v0.setImageResource(drawable.icon_listen_mode_one_new);
         }

         this.showToast(ResourceUtils.getString(string.switched_to_single_play_tip));
      }
   }

   private void downloadBook(String var1, String var2, String var3, int var4, String var5, String var6) {
      this.showProgressDialog(ResourceUtils.getString(string.book_downloading));
      FileDownLoaderUtils var7 = new FileDownLoaderUtils();
      var7.setOnDownLoadListener(new OnDownLoadListener(this, var6, var2, var3, var4, var5) {
         final String a;
         final String b;
         final String c;
         final int d;
         final String e;
         final ListenBookActivity f;

         public void completed() {
         }

         public void error(Throwable var1) {
         }

         public void onPause() {
         }

         public void progress(int var1) {
         }
      });
      StringBuilder var8 = new StringBuilder();
      var8.append(AppConstant.GLocalReadDataDownLoadPath);
      var8.append(var2);
      var8.append("-");
      var8.append(var3);
      var8.append(".zip");
      var7.ienglishDownLoad(var1, var8.toString());
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private int getSentenceNum(String var1, int var2, String var3, String var4) {
      AppUtils.getSystemTime();
      byte var9 = 0;
      int var7 = 1;
      int var5 = 0;

      int var6;
      label133:
      while (true) {
         var6 = var5;
         if (var7 >= this.H0.size()) {
            break;
         }

         Map var11 = this.H0.get(var7);
         var6 = var5;
         if (!TextUtils.isEmpty((CharSequence)var11.get("text"))) {
            String var12 = (String)var11.get("text");
            var3.substring(var2);
            var6 = var5;
            if (var3.contains(var12)) {
               var6 = var5;
               if (var12.contains(var1)) {
                  var6 = var3.indexOf(var12, 0);

                  while (var12.length() + var6 < var2 && var6 != -1) {
                     var6 = var3.indexOf(var12, var6 + 1);
                  }

                  if (var6 == -1) {
                     var6 = var5;
                  } else {
                     label146: {
                        var6 = var5;

                        label140: {
                           try {
                              var5 = Integer.parseInt((String)var11.get("sentenceNum"));
                           } catch (Exception var20) {
                              boolean var10001 = false;
                              break label140;
                           }

                           var6 = var5;

                           String[] var13;
                           try {
                              var13 = var4.split(",");
                           } catch (Exception var19) {
                              boolean var32 = false;
                              break label140;
                           }

                           var6 = var5;

                           int var10;
                           try {
                              var10 = var13.length;
                           } catch (Exception var18) {
                              boolean var33 = false;
                              break label140;
                           }

                           int var8 = 0;

                           while (true) {
                              if (var8 < var10) {
                                 var6 = var5;

                                 label111: {
                                    try {
                                       if (Integer.parseInt(var13[var8]) == var5) {
                                          break label111;
                                       }
                                    } catch (Exception var21) {
                                       boolean var34 = false;
                                       break label140;
                                    }

                                    var8++;
                                    continue;
                                 }

                                 var30 = true;
                                 break;
                              }

                              var30 = false;
                              break;
                           }

                           if (!var30) {
                              var6 = var5;
                              break label146;
                           }

                           var6 = var5;

                           try {
                              var2 -= var3.indexOf(var12);
                           } catch (Exception var17) {
                              boolean var35 = false;
                              break label140;
                           }

                           if (var2 <= 0) {
                              var6 = var5;
                              break;
                           }

                           var6 = var5;

                           try {
                              var3 = var12.substring(0, var2).split(" ");
                           } catch (Exception var16) {
                              boolean var36 = false;
                              break label140;
                           }

                           var6 = var5;

                           try {
                              var7 = var3.length;
                           } catch (Exception var15) {
                              boolean var37 = false;
                              break label140;
                           }

                           var2 = var9;

                           while (true) {
                              var6 = var5;
                              if (var2 >= var7) {
                                 break label133;
                              }

                              var6 = var5;

                              try {
                                 TextUtils.equals(var3[var2].replaceAll("\"", "").toLowerCase(), var1.toLowerCase());
                              } catch (Exception var14) {
                                 boolean var38 = false;
                                 break;
                              }

                              var2++;
                           }
                        }

                        EnCrashUtils var26 = EnCrashUtils.a;
                        StringBuilder var22 = new StringBuilder();
                        var22.append("查词INDEX ERROR=");
                        var22.append((String)var11.get("text"));
                        var26.c("API001", var22.toString(), new AppBookCrash());
                        break;
                     }
                  }
               }
            }
         }

         var7++;
         var5 = var6;
      }

      AppUtils.getSystemTime();
      return var6;
   }

   private void loadDataBook() {
      if (this.d == 1) {
         this.k0.setImageResource(drawable.icon_collection_new_yes);
      } else if (this.e == 1) {
         this.k0.setImageResource(drawable.icon_listen_collect_no);
      } else {
         this.k0.setImageResource(drawable.icon_collection_new_no);
      }

      this.Y(this.b, this.w, this.t, new OnFileZipListener(this) {
         final ListenBookActivity a;

         public void zipPath(String var1) {
         }
      });
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void play() {
      this.setStartWL();
      this.p0.setVisibility(8);
      this.u0.setVisibility(0);
      byte var1;
      if (this.H0.get(0).get("text") != null) {
         var1 = 0;
      } else {
         var1 = 1;
      }

      Map var4 = null;
      int var2 = 0;
      int var3 = var1;

      while (true) {
         if (var3 >= this.H0.size()) {
            var104 = false;
            break;
         }

         var4 = this.H0.get(var3);
         var1 = var2;
         if (var4 != null) {
            var1 = var2;
            if (var4.get("text") != null) {
               var1 = ++var2;
               if (var2 == this.c) {
                  var104 = true;
                  break;
               }
            }
         }

         var3++;
         var2 = var1;
      }

      if (!var104) {
         this.showToast(ResourceUtils.getString(string.finished_listening));
         this.K0.setVisibility(4);
         this.z0.setVisibility(4);
         this.l = 0;
         this.D.q();
         this.procReadOver();
      } else {
         Exception var10000;
         label585: {
            label556: {
               try {
                  var1 = Integer.parseInt((String)var4.get("indexInList"));
                  var107 = (String)var4.get("text");
                  this.positionHide(var107, var1, this.j);
                  if (!this.y) {
                     if (var1 - this.k >= 2) {
                        this.r0(var1, var107);
                     }
                     break label556;
                  }
               } catch (Exception var102) {
                  var10000 = var102;
                  boolean var10001 = false;
                  break label585;
               }

               try {
                  this.r0(var1, var107);
               } catch (Exception var101) {
                  var10000 = var101;
                  boolean var138 = false;
                  break label585;
               }
            }

            try {
               this.A = false;
               if (this.l == 0) {
                  this.l = 1;
                  this.k = var1;
               }
            } catch (Exception var100) {
               var10000 = var100;
               boolean var139 = false;
               break label585;
            }

            AssetManager var5;
            try {
               var5 = this.getAssets();
               var108 = FormatBookUtil.c(this.c, this.u);
            } catch (Exception var99) {
               var10000 = var99;
               boolean var140 = false;
               break label585;
            }

            if (var108 == null) {
               try {
                  var114 = var5.openFd("wav/a1.wav");
               } catch (Exception var92) {
                  var10000 = var92;
                  boolean var148 = false;
                  break label585;
               }

               label577: {
                  label519: {
                     try {
                        try {
                           StringBuilder var125 = new StringBuilder();
                           var125.append("file name = ");
                           var125.append(this.c);
                           L.dl("onCompletion", var125.toString());
                           MediaPlayer var126 = new MediaPlayer();
                           this.y0 = var126;
                           var126.setDataSource(var114.getFileDescriptor(), var114.getStartOffset(), var114.getLength());
                           this.y0.prepare();
                           break label577;
                        } catch (IOException var94) {
                           var122 = var94;
                        }
                     } catch (Throwable var95) {
                        var10000 = var95;
                        boolean var149 = false;
                        break label519;
                     }

                     label514:
                     try {
                        String var7 = this.getClass().getSimpleName();
                        StringBuilder var132 = new StringBuilder();
                        var132.append("mediaPlayer");
                        var132.append(var122.getMessage());
                        L.il(var7, var132.toString());
                        EnCrashUtils var133 = EnCrashUtils.a;
                        StringBuilder var134 = new StringBuilder();
                        var134.append("mediaPlayer");
                        var134.append(var122.getMessage());
                        var7 = var134.toString();
                        AppBookCrash var124 = new AppBookCrash();
                        var133.c("SYS001", var7, var124);
                        break label577;
                     } catch (Throwable var93) {
                        var10000 = var93;
                        boolean var150 = false;
                        break label514;
                     }
                  }

                  Throwable var123 = var10000;

                  try {
                     var114.close();
                     throw var123;
                  } catch (Exception var85) {
                     var10000 = var85;
                     boolean var151 = false;
                     break label585;
                  }
               }

               try {
                  var114.close();
               } catch (Exception var91) {
                  var10000 = var91;
                  boolean var152 = false;
                  break label585;
               }
            } else {
               try {
                  File var119 = new File(var108);
                  this.A0 = var119;
               } catch (Exception var90) {
                  var10000 = var90;
                  boolean var141 = false;
                  break label585;
               }

               label534: {
                  label578: {
                     label579: {
                        try {
                           try {
                              FileInputStream var112 = new FileInputStream(this.A0);
                              this.B0 = var112;
                              MediaPlayer var113 = new MediaPlayer();
                              this.y0 = var113;
                              var113.setDataSource(this.B0.getFD());
                              this.y0.prepare();
                              break label578;
                           } catch (IOException var97) {
                              var120 = var97;
                           }
                        } catch (Throwable var98) {
                           var10000 = var98;
                           boolean var142 = false;
                           break label579;
                        }

                        try {
                           String var6 = this.getClass().getSimpleName();
                           StringBuilder var110 = new StringBuilder();
                           var110.append("mediaPlayer");
                           var110.append(var120.getMessage());
                           L.il(var6, var110.toString());
                           EnCrashUtils var111 = EnCrashUtils.a;
                           StringBuilder var130 = new StringBuilder();
                           var130.append("mediaPlayer");
                           var130.append(var120.getMessage());
                           var6 = var130.toString();
                           AppBookCrash var121 = new AppBookCrash();
                           var111.c("SYS001", var6, var121);
                        } catch (Throwable var96) {
                           var10000 = var96;
                           boolean var143 = false;
                           break label579;
                        }

                        try {
                           this.B0.close();
                           break label534;
                        } catch (Exception var88) {
                           var10000 = var88;
                           boolean var145 = false;
                           break label585;
                        }
                     }

                     Throwable var109 = var10000;

                     try {
                        this.B0.close();
                        this.B0 = null;
                        throw var109;
                     } catch (Exception var84) {
                        var10000 = var84;
                        boolean var144 = false;
                        break label585;
                     }
                  }

                  try {
                     this.B0.close();
                  } catch (Exception var89) {
                     var10000 = var89;
                     boolean var146 = false;
                     break label585;
                  }
               }

               try {
                  this.B0 = null;
               } catch (Exception var87) {
                  var10000 = var87;
                  boolean var147 = false;
                  break label585;
               }
            }

            try {
               if (this.z) {
                  MediaPlayer var116 = this.y0;
                  OnPreparedListener var127 = new OnPreparedListener(this) {
                     final ListenBookActivity a;

                     public void onPrepared(MediaPlayer var1) {
                     }
                  };
                  var116.setOnPreparedListener(var127);
                  MediaPlayer var128 = this.y0;
                  OnCompletionListener var117 = new OnCompletionListener(this) {
                     final ListenBookActivity a;

                     public void onCompletion(MediaPlayer var1) {
                     }
                  };
                  var128.setOnCompletionListener(var117);
                  MediaPlayer var118 = this.y0;
                  OnErrorListener var129 = new OnErrorListener(this) {
                     final ListenBookActivity a;

                     public boolean onError(MediaPlayer var1, int var2, int var3) {
                        return false;
                     }
                  };
                  var118.setOnErrorListener(var129);
               }

               return;
            } catch (Exception var86) {
               var10000 = var86;
               boolean var153 = false;
            }
         }

         Exception var115 = var10000;
         EnCrashUtils.a.c("UNK003", var115.getMessage(), new AppBookCrash());
         L.dl("MainStudyActivity", "Play里面暂停");
         var115.printStackTrace();
      }
   }

   private void playFavoriteAnim(boolean var1) {
      ObjectAnimator var2 = ObjectAnimator.ofFloat(this.k0, "scaleX", new float[]{1.0F, 1.2F, 1.0F});
      ObjectAnimator var3 = ObjectAnimator.ofFloat(this.k0, "scaleY", new float[]{1.0F, 1.2F, 1.0F});
      AnimatorSet var4 = new AnimatorSet();
      var4.playTogether(new Animator[]{var2, var3});
      var4.setDuration(1200L);
      var4.start();
      var4.addListener(new AnimatorListener(this, var1) {
         final boolean a;
         final ListenBookActivity b;

         public void onAnimationCancel(Animator var1) {
         }

         public void onAnimationEnd(Animator var1) {
         }

         public void onAnimationRepeat(Animator var1) {
         }

         public void onAnimationStart(Animator var1) {
         }
      });
   }

   private void positionHide(String var1, int var2, int var3) {
      if (var2 != this.h) {
         this.i = -1;
      }

      this.h = var2;
      this.v = var1;
      String var7 = (String)((Map)this.J0.getItem(var2)).get("text");
      int var5 = var7.indexOf(var1, this.i);
      int var4 = var5;
      if (var5 < 0) {
         var4 = var7.indexOf(var1);
      }

      var5 = var1.length() + var4;
      if (this.A && var3 == -16777216) {
         this.i = var5;
      }

      String var6 = var1;
      if (!this.B) {
         StringBuilder var9 = new StringBuilder();
         var9.append("        ");
         var9.append(var1);
         var6 = var9.toString();
      }

      if (var3 == -16777216) {
         var5 = var7.length();
         var4 = 0;
      }

      this.J0.j(var6, var4, var5, var2, var3, this.K0);
   }

   private void procReadOver() {
      this.C = true;
      this.c = 1;
      this.n++;
      this.setStartReading(false);
      this.loadDataBook();
      this.s0(1, this.O0);
   }

   private void q0(int var1, String var2) {
      this.K0.post(new f(this, var1, var2));
   }

   private void r0(int var1, String var2) {
      if (this.A) {
         int var4 = this.K0.getFirstVisiblePosition();
         int var3 = this.K0.getLastVisiblePosition();
         if (var4 > var1 || var1 > var3) {
            this.q0(var1, var2);
         } else if (var1 == var4 || var1 == var3) {
            this.q0(var1, var2);
         }
      }

      this.A = false;
   }

   private void readUserAgreementFromAsset(String var1, String var2, String var3) {
      this.showProgressDialog(ResourceUtils.getString(string.book_parsing));
      ThreadManager.Companion.getINSTANCE().setExecutors(new e(this, var1, var2, var3));
   }

   private int removeReadedBook(String var1) {
      for (int var2 = 0; var2 < 3; var2++) {
         StringBuilder var3 = new StringBuilder();
         var3.append(AppConstant.GLocalReadDataPath);
         var3.append(AppConstant.GSEP);
         var3.append(this.b);
         var3.append("-");
         var3.append(var1);
         var3.append("-");
         var3.append(var2);
         File var5 = new File(var3.toString());
         if (var5.exists() && !this.b.equals("0")) {
            StringBuilder var4 = new StringBuilder();
            var4.append(var5.getAbsolutePath());
            var4.append(AppUtils.getSystemTime());
            File var6 = new File(var4.toString());
            var5.renameTo(var6);
            if (var6.exists()) {
               BaseFileUtils.deleteDir(var6);
            }
         }
      }

      return -1;
   }

   private int removeReadedBookZIP(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: new java/lang/StringBuilder
      // 003: astore 3
      // 004: aload 3
      // 005: invokespecial java/lang/StringBuilder.<init> ()V
      // 008: aload 3
      // 009: getstatic com/readapp/basecommon/AppConstant.GLocalReadDataDownLoadPath Ljava/lang/String;
      // 00c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 00f: pop
      // 010: aload 3
      // 011: getstatic com/readapp/basecommon/AppConstant.GSEP Ljava/lang/String;
      // 014: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 017: pop
      // 018: aload 3
      // 019: aload 0
      // 01a: getfield com/tope365/readapp/books/listen/ListenBookActivity.b Ljava/lang/String;
      // 01d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 020: pop
      // 021: aload 3
      // 022: ldc_w "-"
      // 025: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 028: pop
      // 029: aload 3
      // 02a: aload 1
      // 02b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 02e: pop
      // 02f: aload 3
      // 030: ldc_w ".zip"
      // 033: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 036: pop
      // 037: aload 3
      // 038: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 03b: astore 4
      // 03d: new java/io/File
      // 040: astore 3
      // 041: aload 3
      // 042: aload 4
      // 044: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 047: aload 3
      // 048: invokevirtual java/io/File.exists ()Z
      // 04b: istore 2
      // 04c: iload 2
      // 04d: ifeq 09e
      // 050: aload 0
      // 051: getfield com/tope365/readapp/books/listen/ListenBookActivity.b Ljava/lang/String;
      // 054: ldc_w "0"
      // 057: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 05a: ifne 09e
      // 05d: new java/io/File
      // 060: astore 5
      // 062: new java/lang/StringBuilder
      // 065: astore 4
      // 067: aload 4
      // 069: invokespecial java/lang/StringBuilder.<init> ()V
      // 06c: aload 4
      // 06e: aload 3
      // 06f: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 072: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 075: pop
      // 076: aload 4
      // 078: invokestatic com/readapp/basecommon/commonutils/AppUtils.getSystemTime ()J
      // 07b: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
      // 07e: pop
      // 07f: aload 5
      // 081: aload 4
      // 083: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 086: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 089: aload 3
      // 08a: aload 5
      // 08c: invokevirtual java/io/File.renameTo (Ljava/io/File;)Z
      // 08f: pop
      // 090: aload 5
      // 092: invokevirtual java/io/File.exists ()Z
      // 095: ifeq 09e
      // 098: aload 5
      // 09a: invokestatic com/readapp/basecommon/commonutils/File/BaseFileUtils.deleteDir (Ljava/io/File;)Z
      // 09d: pop
      // 09e: new java/lang/StringBuilder
      // 0a1: astore 3
      // 0a2: aload 3
      // 0a3: invokespecial java/lang/StringBuilder.<init> ()V
      // 0a6: aload 3
      // 0a7: getstatic com/readapp/basecommon/AppConstant.GLocalReadDataDownLoadPath Ljava/lang/String;
      // 0aa: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ad: pop
      // 0ae: aload 3
      // 0af: getstatic com/readapp/basecommon/AppConstant.GSEP Ljava/lang/String;
      // 0b2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b5: pop
      // 0b6: aload 3
      // 0b7: aload 0
      // 0b8: getfield com/tope365/readapp/books/listen/ListenBookActivity.b Ljava/lang/String;
      // 0bb: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0be: pop
      // 0bf: aload 3
      // 0c0: ldc_w "-"
      // 0c3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0c6: pop
      // 0c7: aload 3
      // 0c8: aload 1
      // 0c9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0cc: pop
      // 0cd: aload 3
      // 0ce: ldc_w ".zip.temp"
      // 0d1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0d4: pop
      // 0d5: aload 3
      // 0d6: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0d9: astore 3
      // 0da: new java/io/File
      // 0dd: astore 1
      // 0de: aload 1
      // 0df: aload 3
      // 0e0: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 0e3: aload 1
      // 0e4: invokevirtual java/io/File.exists ()Z
      // 0e7: ifeq 133
      // 0ea: aload 0
      // 0eb: getfield com/tope365/readapp/books/listen/ListenBookActivity.b Ljava/lang/String;
      // 0ee: ldc_w "0"
      // 0f1: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0f4: ifne 133
      // 0f7: new java/io/File
      // 0fa: astore 3
      // 0fb: new java/lang/StringBuilder
      // 0fe: astore 4
      // 100: aload 4
      // 102: invokespecial java/lang/StringBuilder.<init> ()V
      // 105: aload 4
      // 107: aload 1
      // 108: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 10b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 10e: pop
      // 10f: aload 4
      // 111: invokestatic com/readapp/basecommon/commonutils/AppUtils.getSystemTime ()J
      // 114: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
      // 117: pop
      // 118: aload 3
      // 119: aload 4
      // 11b: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 11e: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 121: aload 1
      // 122: aload 3
      // 123: invokevirtual java/io/File.renameTo (Ljava/io/File;)Z
      // 126: pop
      // 127: aload 3
      // 128: invokevirtual java/io/File.exists ()Z
      // 12b: ifeq 133
      // 12e: aload 3
      // 12f: invokestatic com/readapp/basecommon/commonutils/File/BaseFileUtils.deleteDir (Ljava/io/File;)Z
      // 132: pop
      // 133: bipush -1
      // 134: ireturn
      // 135: astore 3
      // 136: getstatic com/crash/EnCrashUtils.a Lcom/crash/EnCrashUtils;
      // 139: astore 1
      // 13a: new java/lang/StringBuilder
      // 13d: astore 4
      // 13f: aload 4
      // 141: invokespecial java/lang/StringBuilder.<init> ()V
      // 144: aload 4
      // 146: ldc_w "zip error :"
      // 149: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 14c: pop
      // 14d: aload 4
      // 14f: aload 3
      // 150: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
      // 153: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 156: pop
      // 157: aload 4
      // 159: aload 0
      // 15a: getfield com/tope365/readapp/books/listen/ListenBookActivity.u Ljava/lang/String;
      // 15d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 160: pop
      // 161: aload 4
      // 163: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 166: astore 4
      // 168: new com/crash/EnBaseCrash$AppBookCrash
      // 16b: astore 3
      // 16c: aload 3
      // 16d: invokespecial com/crash/EnBaseCrash$AppBookCrash.<init> ()V
      // 170: aload 1
      // 171: ldc_w "CLI003"
      // 174: aload 4
      // 176: aload 3
      // 177: invokevirtual com/crash/EnCrashUtils.c (Ljava/lang/String;Ljava/lang/String;Lcom/crash/EnBaseCrash;)V
      // 17a: bipush -1
      // 17b: ireturn
      // 17c: astore 1
      // 17d: goto 17a
   }

   private void s0(int var1, int var2) {
      if (this.e == 0) {
         this.O0 = 0;
         GetParams var3 = new GetParams();
         StringBuilder var4 = new StringBuilder();
         var4.append(this.b);
         var4.append("");
         var3.addParams("bookId", var4.toString());
         var4 = new StringBuilder();
         var4.append(var2);
         var4.append("");
         var3.addParams("time", var4.toString());
         if (TPSKV.INSTANCE.getIsCrashCourse() == 1) {
            var3.addParams("moduleType", "5");
         } else {
            var3.addParams("moduleType", "2");
         }

         if (var1 == 1) {
            this.toNetWorkNew(NetUrl.POSTLISTENTIMEBOOK, JsonUtil.INSTANCE.toJson(var3), BaseResponse.class, null);
         } else {
            this.toNetWorkNew(
               NetUrl.POSTLISTENTIME, JsonUtil.INSTANCE.toJson(var3), BaseResponse.class, ResourceUtils.getString(string.listening_to_data_uploading)
            );
         }
      }
   }

   private void setFavoriteStatus() {
      TPSKV var1 = TPSKV.INSTANCE;
      if (var1.getIsCrashCourse() == 1) {
         HashMap var2 = new HashMap();
         var2.put("bookId", this.b);
         var2.put("moduleType", 5);
         this.toNetWorkNew(NetUrl.QUICKEST_FAVORITE, new Gson().toJson(var2), BaseResponse.class, null);
      } else if (var1.getIsCrashCourse() == 4) {
         HashMap var3 = new HashMap();
         var3.put("bookId", this.b);
         this.toNetWorkNew(NetUrl.SETFAVORITE_URL, new Gson().toJson(var3), BaseResponse.class, null);
      } else if (this.e == 1) {
         if (this.d == 1) {
            this.R0 = 0;
         } else {
            this.R0 = 1;
         }

         HashMap var4 = new HashMap();
         var4.put("listenSourceId", this.b);
         var4.put("favoriteStatus", this.R0);
         this.toNetWorkNew(NetUrl.SETFAVORITEBOOK_URL, new Gson().toJson(var4), BaseResponse.class, null);
      } else {
         HashMap var5 = new HashMap();
         var5.put("bookId", this.b);
         this.toNetWorkNew(NetUrl.SETFAVORITE_URL, new Gson().toJson(var5), BaseResponse.class, null);
      }

      this.k0.setClickable(false);
   }

   private void showExitDialog() {
      String var1;
      if (this.e == 1) {
         var1 = ResourceUtils.getString(string.exit_etp_listening_tip);
      } else {
         var1 = ResourceUtils.getString(string.exit_listening_tip);
      }

      new BaseDialog()
         .create(this)
         .setIsCancelable(false)
         .setIsCanceledOnTouchOutside(false)
         .setTitle(ResourceUtils.getString(string.etp_close_tip))
         .setContent(var1)
         .setAccept(ResourceUtils.getString(string.book_dialog_yes), new onDialogAccpetClickListener(this) {
            final ListenBookActivity a;

            public void accept(Object var1, DialogInterface var2) {
            }
         })
         .setCancel(ResourceUtils.getString(string.book_dialog_no), new onDialogCancelClickListener(this) {
            public void cancel(Object var1, DialogInterface var2) {
            }
         })
         .show();
   }

   public void allSentence(String var1) {
   }

   public void initBefore() {
      this.b = this.getIntent().getStringExtra("currentBookId");
      this.w = this.getIntent().getStringExtra("bookVersion");
      this.f = this.getIntent().getIntExtra("level", 0);
      this.o = this.getIntent().getStringExtra("bookName");
      this.d = this.getIntent().getIntExtra("isFavorite", 0);
      this.e = this.getIntent().getIntExtra("isFromType", 0);
      this.r = this.getIntent().getStringExtra("downPath");
      this.s = this.getIntent().getStringExtra("imageType");
      this.t = this.getIntent().getStringExtra("bookPwd");
      this.B = this.getIntent().getBooleanExtra("isMiddleShow", false);
      this.j = this.getResources().getColor(color.text_green);
      this.getIntent().getStringExtra("teacherTaskID");
      if (this.e == 1) {
         this.p = this.getIntent().getStringExtra("resourceCode");
         this.q = this.getIntent().getStringExtra("sourceType");
      }

      TPSKV var1 = TPSKV.INSTANCE;
      if (var1.getIsCrashCourse() == 2 || var1.getIsCrashCourse() == 3) {
         this.q = "2";
      }
   }

   public void initView() {
      this.L0 = System.currentTimeMillis();
      this.assignViews();
      if (InternationalConfig.getStatus("closeTranslation")) {
         IntentFilter var1 = new IntentFilter();
         var1.addAction("com.dict.touchWord");
         this.registerReceiver(this.Q0, var1);
      }
   }

   public void initdata() {
      this.z0.setVisibility(4);
      this.K0.setVisibility(8);
      if (this.e == 1) {
         this.C0.setText(ResourceUtils.getString(string.dialog_home_more_listen_all_tip));
         this.v0.setImageResource(drawable.icon_listen_model_one_close);
         if (AppManagerKt.isInternationChannel()) {
            this.w0.setImageResource(drawable.icon_listen_original_close_sea);
         } else {
            this.w0.setImageResource(drawable.icon_listen_original_close);
         }
      } else {
         this.C0.setText(ResourceUtils.getString(string.dialog_home_more_listen_tip));
         this.v0.setImageResource(drawable.icon_listen_mode_one_new);
         this.w0.setImageResource(drawable.icon_listen_text_show_no);
      }

      if (this.e == 1) {
         if ("1".equals(this.q)) {
            this.k0.setVisibility(0);
         } else {
            this.k0.setVisibility(8);
         }
      }

      TPSKV var1 = TPSKV.INSTANCE;
      if (var1.getIsCrashCourse() == 2 || var1.getIsCrashCourse() == 3) {
         this.k0.setVisibility(8);
      }

      if (this.e == 1) {
         this.E0.setVisibility(8);
         this.D0.setVisibility(0);
         if (AppManagerKt.isInternationChannel()) {
            this.D0.setTextSize(2, 16.0F);
         }

         this.F0.setVisibility(8);
         this.G0.setVisibility(0);
         this.P0.postDelayed(new Runnable(this) {
            final ListenBookActivity a;

            @Override
            public void run() {
            }
         }, 2000L);
      } else {
         this.E0.setVisibility(0);
         this.F0.setVisibility(0);
         this.G0.setVisibility(8);
      }
   }

   public void onBackPressed() {
      this.showExitDialog();
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      if (!ViewUtilsKt.interceptFastClick(var1)) {
         SensorsDataAutoTrackHelper.trackViewOnClick(var1);
      } else {
         int var2 = var1.getId();
         int var3 = id.iv_start;
         String var5 = "循环播放";
         if (var2 == var3 || var2 == id.etpListenIvStart) {
            Pair var11 = TuplesKt.a("book_id", this.b);
            Pair var13 = TuplesKt.a("is_text", this.y);
            Pair var12 = TuplesKt.a("is_like", this.d);
            if (!this.x) {
               var5 = "单次播放";
            }

            SensorUtilsKt.bindTrack(
               "1432609602624688128",
               SensorUtilsKt.createSensorMap(new Pair[]{var11, var13, var12, TuplesKt.a("play_mode", var5), TuplesKt.a("status", this.z)})
            );
            this.setStartReading(true);
         } else if (var2 == id.iv_end || var2 == id.etpListenIvEnd) {
            Pair var8 = TuplesKt.a("book_id", this.b);
            Pair var6 = TuplesKt.a("is_text", this.y);
            Pair var7 = TuplesKt.a("is_like", this.d);
            if (!this.x) {
               var5 = "单次播放";
            }

            SensorUtilsKt.bindTrack(
               "1432609602624688128", SensorUtilsKt.createSensorMap(new Pair[]{var8, var6, var7, TuplesKt.a("play_mode", var5), TuplesKt.a("status", this.z)})
            );
            this.setStartReading(false);
         } else if (var2 == id.iv_back) {
            this.showExitDialog();
         } else if (var2 == id.iv_favorite || var2 == id.etpListenIvFavorite) {
            SensorUtilsKt.bindTrack(
               "1432610236954447872", SensorUtilsKt.createSensorMap(new Pair[]{TuplesKt.a("book_id", this.b), TuplesKt.a("status", this.d)})
            );
            this.setFavoriteStatus();
         } else if (var2 != id.iv_listen_mode && var2 != id.etpListenIvModel) {
            if (var2 == id.title_layout_right || var2 == id.etpListenIvOriginal) {
               var2 = this.e;
               if (var2 == 1 && !this.C) {
                  this.showToast(ResourceUtils.getString(string.etplisten_all_over_again_hint));
               } else {
                  boolean var4 = this.y ^ true;
                  this.y = var4;
                  if (var4) {
                     if (var2 == 1) {
                        if (AppManagerKt.isInternationChannel()) {
                           this.w0.setImageResource(drawable.icon_listen_original_open_sea);
                        } else {
                           this.w0.setImageResource(drawable.icon_listen_original_open);
                        }
                     } else {
                        this.w0.setImageResource(drawable.icon_listen_text_show);
                     }
                  } else if (var2 == 1) {
                     if (AppManagerKt.isInternationChannel()) {
                        this.w0.setImageResource(drawable.icon_listen_original_close_sea);
                     } else {
                        this.w0.setImageResource(drawable.icon_listen_original_close);
                     }
                  } else {
                     this.w0.setImageResource(drawable.icon_listen_text_show_no);
                  }

                  ListenBookListViewAdapter var10 = this.J0;
                  if (var10 != null) {
                     var10.k(this.y);
                     this.J0.notifyDataSetChanged();
                  } else {
                     this.showToast(ResourceUtils.getString(string.please_retry));
                     L.el("ListenBookActivity", "===== study_adapter == null");
                  }
               }
            }
         } else if (MyUtils.isFastClick()) {
            this.changeListenMode();
         }

         SensorsDataAutoTrackHelper.trackViewOnClick(var1);
      }
   }

   protected native void onCreate(Bundle var1);

   protected void onDestroy() {
      super.onDestroy();
      MediaPlayer var1 = this.y0;
      if (var1 != null) {
         var1.stop();
         this.y0.release();
      }

      SensorUtilsKt.bindTrack(
         "1432610556543635456",
         SensorUtilsKt.createSensorMap(
            new Pair[]{TuplesKt.a("book_id", this.b), TuplesKt.a("reason", "页面销毁"), TuplesKt.a("stay_seconds", (System.currentTimeMillis() - this.L0) / 1000L)}
         )
      );
      if (InternationalConfig.getStatus("closeTranslation")) {
         this.unregisterReceiver(this.Q0);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public void onPause() {
      super.onPause();
      ConstantsKt.onPauseExamListenTime();
      this.setStartReading(false);

      label30: {
         IOException var10000;
         label34: {
            FileInputStream var1;
            try {
               var1 = this.B0;
            } catch (IOException var3) {
               var10000 = var3;
               boolean var10001 = false;
               break label34;
            }

            if (var1 == null) {
               break label30;
            }

            try {
               var1.close();
               this.B0 = null;
               break label30;
            } catch (IOException var2) {
               var10000 = var2;
               boolean var6 = false;
            }
         }

         IOException var4 = var10000;
         var4.printStackTrace();
      }

      ImageLoaderUtil.getInstance().clearMemoryCache(Utils.getApp());
      MediaPlayer var5 = this.y0;
      if (var5 != null && var5.isPlaying()) {
         this.y0.stop();
         this.y0.release();
         this.y0 = null;
         this.p0.setVisibility(0);
         this.u0.setVisibility(8);
      }
   }

   protected void onResume() {
      super.onResume();
      L.e("ListenBookActivity onResume() 全文聆听界面");
      ConstantsKt.startExamListenTime();
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
      StringBuilder var5 = new StringBuilder();
      var5.append("onSuccess type:");
      var5.append(var1);
      var5.append(";速成: ");
      TPSKV var6 = TPSKV.INSTANCE;
      var5.append(var6.getIsCrashCourse());
      L.e(var5.toString());
      if (var1 != 53) {
         if (var1 == 269 || var1 == 271) {
            this.disPross();
            int var4 = ((BaseResponse)var3).code;
            if (var1 != 271) {
               this.finish();
            }
         } else if (var1 == 272) {
            if (var6.getIsCrashCourse() == 1 || var6.getIsCrashCourse() == 4 || var6.getIsCrashCourse() == 5) {
               this.a.getRecommend(new d(this));
            } else if (var6.getIsCrashCourse() == 2) {
               this.a.getQuickestFavoriteLearn(this.b, new g(this));
            }
         }
      } else {
         BaseResponse var7 = (BaseResponse)var3;
         if (var7.code == 0) {
            if (this.d == 0) {
               this.d = 1;
               this.playFavoriteAnim(true);
            } else {
               this.d = 0;
               this.playFavoriteAnim(false);
            }
         } else {
            this.showToast(var7.message);
            this.k0.setClickable(true);
         }
      }
   }

   public void onfail(int var1, String var2) {
      StringBuilder var4 = new StringBuilder();
      var4.append("onfail type:");
      var4.append(var1);
      var4.append(";速成: ");
      TPSKV var3 = TPSKV.INSTANCE;
      var4.append(var3.getIsCrashCourse());
      L.e(var4.toString());
      this.disPross();
      if (var1 == 269) {
         this.finish();
      } else {
         if (var1 == 272 && (var3.getIsCrashCourse() == 1 || var3.getIsCrashCourse() == 2)) {
            ARouter.getInstance().build("/ETPListen/advanced_retelling").navigation();
            this.finish();
         }
      }
   }

   public void reflash() {
      SensorUtilsKt.bindTrack(
         "1432609227909763072",
         SensorUtilsKt.createSensorMap(new Pair[]{TuplesKt.a("book_id", this.b), TuplesKt.a("source", TpskvSpExtKt.getJumpBookType(TPSKV.INSTANCE))})
      );
      this.loadDataBook();
   }

   public boolean setHasWL() {
      return true;
   }

   public void setStartReading(boolean var1) {
      if (var1) {
         this.N0 = System.currentTimeMillis();
         this.P0.sendEmptyMessageDelayed(100, 1000L);
         if (!this.z) {
            this.z = true;
            this.A = true;
            MediaPlayer var4 = this.y0;
            if (var4 != null && var4.isPlaying()) {
               this.y0.stop();
               this.y0.release();
               this.y0 = null;
            } else {
               this.play();
            }

            this.p0.setVisibility(8);
            this.u0.setVisibility(0);
         }
      } else {
         if (this.N0 > 0L) {
            long var2 = System.currentTimeMillis() - this.N0;
            if (var2 > 0L) {
               this.M0 += var2;
            }

            this.N0 = 0L;
         }

         this.P0.removeCallbacksAndMessages(null);
         this.z = false;
         MediaPlayer var5 = this.y0;
         if (var5 != null && var5.isPlaying()) {
            this.y0.stop();
            this.y0.release();
            this.y0 = null;
         }

         this.p0.setVisibility(0);
         this.u0.setVisibility(8);
      }
   }

   public String setTag() {
      return "听书";
   }

   public int setXMLView() {
      return layout.activity_onlylisten_book;
   }

   public interface OnLoadListner {
      void onSuccess();
   }
}

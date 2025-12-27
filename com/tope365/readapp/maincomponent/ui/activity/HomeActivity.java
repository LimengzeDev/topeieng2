package com.tope365.readapp.maincomponent.ui.activity

import android.animation.Animator
import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.animation.Animator.AnimatorListener
import android.annotation.SuppressLint
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.LifecycleOwnerKt
import com.alibaba.android.arouter.facade.annotation.Route
import com.alibaba.android.arouter.launcher.ARouter
import com.readapp.basecommon.AppConstant
import com.readapp.basecommon.SensorConstantKt
import com.readapp.basecommon.commonutils.File.BaseFileUtils
import com.readapp.basecommon.commonutils.download.FileDownLoaderUtils
import com.readapp.basecommon.commonutils.download.FileDownLoaderUtils.OnDownLoadListener
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt
import com.tope365.readapp.maincomponent.response.HoverViewIsShowInfo
import com.tpln.core.base.constants.PluginEnterPath
import com.tpln.core.exts.FileExtsKt
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppInstallUtilsKt
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.L
import com.tpln.core.utils.LDBus
import com.tpln.core.utils.PadType
import com.tpln.core.utils.ResourceUtils
import com.tpln.core.utils.ToastUtils
import com.tpln.core.utils.international.InternationalConfig
import com.tpln.core.utils.multilanguage.LanguageUtilKt
import com.tpln.module.home.CMHomeActivity
import com.tpln.orx.operating.view.hover.HoverView
import com.tpln.orx.operating.view.hover.helpers.HoverViewHelper
import com.tpln.orx.operating.view.hover.interfaces.OnHoverViewClickListener
import com.tpln.orx.operating.view.hover.interfaces.OnHoverViewCloseClickListener
import com.tpln.plugin_load.bean.PluginBean
import com.tpln.plugin_load.exts.ActivityKt
import com.tpln.refactor.R.string
import com.tpln.refactor.databinding.ActivityAppHomeRootBinding
import com.tpln.sensors.SensorUtilsKt
import com.tpln.view.theme.ThemeResourceManager
import java.io.File
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.DelayKt
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

@Route(name = "主页面", path = "/maincomponent/main")
class HomeActivity : CMHomeActivity {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var reloadEtpPlugin: Boolean


   private fun downloadHoverZip(url: String, path: String, hoverViewIsShowInfo: HoverViewIsShowInfo?) {
      var var4: FileDownLoaderUtils = new FileDownLoaderUtils();
      var4.setOnDownLoadListener(new OnDownLoadListener(this, var2, var3) {
         final HoverViewIsShowInfo $hoverViewIsShowInfo;
         final java.lang.String $path;
         final HomeActivity this$0;

         {
            this.this$0 = var1;
            this.$path = var2;
            this.$hoverViewIsShowInfo = var3;
         }

         public void completed() {
            HomeActivity.access$unZipHoverResource(this.this$0, this.$path, this.$hoverViewIsShowInfo);
         }

         public void error(@NotNull java.lang.Throwable var1) {
            Intrinsics.g(var1, "e");
            L.e("------>error: 小i资源包下载失败");
            HomeActivity.access$updateHover(this.this$0, true, true, this.$hoverViewIsShowInfo);
         }

         public void onPause() {
         }

         public void progress(int var1) {
            var var2: StringBuilder = new StringBuilder();
            var2.append("progress: ");
            var2.append(var1);
            L.dl("------>", var2.toString());
         }
      });
      var var5: StringBuilder = new StringBuilder();
      var5.append(var2);
      var5.append(File.separator);
      var5.append("hover.zip");
      var4.downLoadFile(var1, var5.toString());
   }

   private fun initHoverView() {
      this.updateHover(false, false, null);
      var var1: LDBus = LDBus.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("h5_open_native_page#");
      var2.append(HomeActivity.class.getSimpleName());
      var1.observer(var2.toString(), new Function1<Object, Unit>(this) {
         final HomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@Nullable Object var1) {
            if (var1 != null) {
               var var7: java.lang.String = var1.toString();
               var var3: Int = var7.length() - 1;
               var var9: Int = 0;
               var var4: Boolean = false;

               while (var9 <= var3) {
                  var var5: Int;
                  if (!var4) {
                     var5 = var9;
                  } else {
                     var5 = var3;
                  }

                  var var11: Boolean;
                  if (Intrinsics.i(var7.charAt(var5), 32) <= 0) {
                     var11 = true;
                  } else {
                     var11 = false;
                  }

                  if (!var4) {
                     if (!var11) {
                        var4 = true;
                     } else {
                        var9++;
                     }
                  } else {
                     if (!var11) {
                        break;
                     }

                     var3--;
                  }
               }

               var var10: Boolean;
               if (var7.subSequence(var9, var3 + 1).toString().length() == 0) {
                  var10 = true;
               } else {
                  var10 = false;
               }

               if (!var10) {
                  var1 = var1.toString();
                  switch (var1.hashCode()) {
                     case 49:
                        if (var1.equals("1")) {
                           HomeActivity.access$selectItem(this.this$0, 0);
                           LDBus.INSTANCE.sendSpecial("action.home_jump_etp_page", "");
                        }
                        break;
                     case 50:
                        if (var1.equals("2")) {
                           HomeActivity.access$selectItem(this.this$0, 0);
                           LDBus.INSTANCE.sendSpecial("action.home_jump_book_page", "");
                        }
                        break;
                     case 51:
                        if (var1.equals("3")) {
                           this.this$0.openGrowthParadise();
                        }
                        break;
                     case 52:
                        if (var1.equals("4")) {
                           HomeActivity.access$selectItem(this.this$0, 0);
                           LDBus.INSTANCE.sendSpecial("action.home_jump_smart_push_page", "");
                        }
                        break;
                     case 53:
                        if (var1.equals("5")) {
                           ARouter.getInstance().build("/orx/operating/activities_list").withString("from_type", "type_etp").navigation();
                        }
                     default:
                  }
               }
            }
         }
      });
   }

   private fun initOfflineInfo() {
      BuildersKt.d(LifecycleOwnerKt.getLifecycleScope(this), null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null) {
         private Object L$0;
         int label;
         final HomeActivity this$0;

         {
            super(2, var2);
            this.this$0 = var1;
         }

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            var var3: Function2 = new <anonymous constructor>(this.this$0, var2);
            var3.L$0 = var1;
            return var3;
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            var var3: Any = IntrinsicsKt.d();
            if (this.label != 0) {
               if (this.label != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var3 = this.L$0 as CoroutineScope;

               try {
                  ResultKt.b(var1);
               } catch (Exception var6) {
                  return Unit.a;
               }

               var1 = (CoroutineScope)var3;
            } else {
               ResultKt.b(var1);
               var1 = this.L$0 as CoroutineScope;

               try {
                  this.L$0 = var1;
                  this.label = 1;
                  if (DelayKt.a(1800000L, this) === var3) {
                     return var3;
                  }
               } catch (Exception var5) {
                  return Unit.a;
               }
            }

            try {
               if (!CoroutineScopeKt.f(var1)) {
                  return Unit.a;
               }
            } catch (Exception var7) {
               return Unit.a;
            }

            try {
               HomeActivity.access$getMViewModel(this.this$0).getOfflineInfo(<unrepresentable>.INSTANCE);
            } catch (Exception var4) {
            }

            return Unit.a;
         }
      }, 3, null);
   }

   private fun initPlauginByPackage(pluginPackage: String) {
      this.getMViewModel().getPluginByPackage(var1, new Function1<PluginBean, Unit>(this, var1) {
         final java.lang.String $pluginPackage;
         final HomeActivity this$0;

         {
            super(1);
            this.this$0 = var1;
            this.$pluginPackage = var2;
         }

         public final void invoke(@Nullable PluginBean var1) {
            var var10: Unit;
            if (var1 != null) {
               var var3: java.lang.String = this.$pluginPackage;
               var var6: HomeActivity = this.this$0;
               var var7: PluginEnterPath = PluginEnterPath.GROWTHPARADISE;
               if (Intrinsics.b(PluginEnterPath.GROWTHPARADISE.getPackageName(), var3)) {
                  var var4: java.lang.String;
                  if (AppConstant.getIsTest() != 3 && AppConstant.getIsTest() != 101) {
                     var4 = "0";
                  } else {
                     var4 = "1";
                  }

                  if (AppManagerKt.getDeviceType() === PadType.I3) {
                     var3 = "i3";
                  } else if (AppManagerKt.getDeviceType() === PadType.I4) {
                     var3 = "i4";
                  } else if (AppManagerKt.getDeviceType() != PadType.I5 && AppManagerKt.getDeviceType() != PadType.I5NORMAL) {
                     var3 = "other";
                  } else {
                     var3 = "i5";
                  }

                  var var8: Bundle = new Bundle();
                  var var9: TPSKV = TPSKV.INSTANCE;
                  var8.putString("growth_paradise_student_id", TPSKV.INSTANCE.getStudentId());
                  var8.putString("growth_paradise_token", var9.getToken());
                  var8.putString("growth_paradise_isqa", var4);
                  var var13: StringBuilder = new StringBuilder();
                  var13.append(LanguageUtilKt.getCurrentLanguageType());
                  var13.append("");
                  var8.putString("growth_paradise_lang", var13.toString());
                  var8.putString("growth_paradise_timezone", var9.getTimeZone());
                  var8.putString("growth_paradise_padtype", var3);
                  var8.putString("growth_paradise_product_power", var9.getProductType());
                  var3 = "0";
                  if (AppManagerKt.isInternationChannel()) {
                     var3 = "1";
                  }

                  var8.putString("growth_paradise_isInternationChannel", var3);
                  var1.setClassPath(var7.getEnterActivityPath());
                  ActivityKt.openPlugin(var6, var1, var8, true, 4000L);
               }

               var10 = Unit.a;
            } else {
               var10 = null;
            }

            if (var10 == null) {
               ToastUtils.show(this.this$0, ResourceUtils.getString(string.en_plugin_no_open));
            }
         }
      });
   }

   private fun isDesktopUser(): Boolean {
      var var1: Boolean;
      if (this.isFinishing()
         || AppInstallUtilsKt.isInstallApkByName("com.tpln.clauncher", this)
         || !TPSKVExtKt.getEnginee(TPSKV.INSTANCE)
         || AppManagerKt.getDeviceType() != PadType.I4 && AppManagerKt.getDeviceType() != PadType.I5 && AppManagerKt.getDeviceType() != PadType.I5NORMAL) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private fun isDesktopUserInstalled(): Boolean {
      var var1: Boolean;
      if (this.isFinishing()
         || !AppInstallUtilsKt.isInstallApkByName("com.tpln.clauncher", this)
         || !TPSKVExtKt.getEnginee(TPSKV.INSTANCE)
         || AppManagerKt.getDeviceType() != PadType.I4 && AppManagerKt.getDeviceType() != PadType.I5 && AppManagerKt.getDeviceType() != PadType.I5NORMAL) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private fun isDesktopUserToUnInstall(): Boolean {
      var var1: Boolean;
      if (this.isFinishing()
         || !AppInstallUtilsKt.isInstallApkByName("com.tpln.clauncher", this)
         || !TPSKVExtKt.getEngineeToUnInstall(TPSKV.INSTANCE)
         || AppManagerKt.getDeviceType() != PadType.I4 && AppManagerKt.getDeviceType() != PadType.I5 && AppManagerKt.getDeviceType() != PadType.I5NORMAL) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private fun unZipHoverResource(path: String, hoverViewIsShowInfo: HoverViewIsShowInfo?) {
      try {
         var var3: StringBuilder = new StringBuilder();
         var3.append(var1);
         var var4: java.lang.String = File.separator;
         var3.append(File.separator);
         var3.append("hover.zip");
         var var8: java.lang.String = var3.toString();
         var var5: StringBuilder = new StringBuilder();
         var5.append(var1);
         var5.append(var4);
         var5.append("hover");
         BaseFileUtils.upZipFileKeepDir(var8, var5.toString(), new o(this, var2));
      } catch (Exception var6) {
         var6.printStackTrace();
         L.e("------>completed: 小i资源包解压失败");
      }
   }

   @JvmStatic
   fun `unZipHoverResource$lambda-3`(var0: HomeActivity, var1: HoverViewIsShowInfo, var2: java.lang.String) {
      Intrinsics.g(var0, "this$0");
      var0.runOnUiThread(new p(var0, var1));
   }

   @JvmStatic
   fun `unZipHoverResource$lambda-3$lambda-2`(var0: HomeActivity, var1: HoverViewIsShowInfo) {
      Intrinsics.g(var0, "this$0");
      var0.updateHover(true, true, var1);
   }

   private fun updateHover(isShow: Boolean, hasNew: Boolean, hoverViewIsShowInfo: HoverViewIsShowInfo?) {
      var var6: HoverView = (this.getBinding() as ActivityAppHomeRootBinding).rlHoverView;
      var var5: Int = var6.getVisibility();
      var var4: Byte = 0;
      if (var5 == 0 || var1) {
         SensorUtilsKt.bindTrack$default("1433771534752813056", SensorConstantKt.getSensorMap(0), null, null, null, 28, null);
      }

      if (!var1) {
         var4 = 8;
      }

      if (var6.getVisibility() != var4 || var2) {
         var6.setVisibility(var4);
         if (var1) {
            var var7: StringBuilder = new StringBuilder();
            var7.append("initHoverView: ");
            var var8: Int;
            if (var3 != null) {
               var8 = var3.getIconType();
            } else {
               var8 = null;
            }

            var7.append(var8);
            L.d(var7.toString());
            var6.setOnHoverViewClickListener(new OnHoverViewClickListener() {
               public void onClicked(@NotNull View var1) {
                  Intrinsics.g(var1, "view");
                  SensorUtilsKt.bindTrack$default("1433771862076297216", SensorConstantKt.getSensorMap(0), null, null, null, 28, null);
                  ARouter.getInstance().build("/orx/operating/activities_list").withString("from_type", "type_home").navigation();
               }
            });
            var6.setOnHoverViewCloseClickListener(
               new OnHoverViewCloseClickListener(this, var6) {
                  final HoverView $this_run;
                  final HomeActivity this$0;

                  {
                     this.this$0 = var1;
                     this.$this_run = var2;
                  }

                  @SuppressLint({"ObjectAnimatorBinding"})
                  public void onClicked(@NotNull View var1) {
                     Intrinsics.g(var1, "view");
                     SensorUtilsKt.bindTrack$default("1438477517798711782", SensorConstantKt.getSensorMap(0), null, null, null, 28, null);
                     if (!HomeActivity.access$isHideCompetition(this.this$0)) {
                        var var5: HoverView = (this.this$0.getBinding() as ActivityAppHomeRootBinding).rlHoverView;
                        var var2: Float;
                        if (HomeActivity.access$isShowGrowthTabMenu(this.this$0)) {
                           var2 = 550.0F;
                        } else {
                           var2 = 500.0F;
                        }

                        var5.setPivotX(var2);
                        (this.this$0.getBinding() as ActivityAppHomeRootBinding).rlHoverView.setPivotY(1200.0F);
                        var var6: ObjectAnimator = ObjectAnimator.ofFloat(
                           (this.this$0.getBinding() as ActivityAppHomeRootBinding).rlHoverView, "scaleX", new float[]{1.0F, 0.0F}
                        );
                        var var4: ObjectAnimator = ObjectAnimator.ofFloat(
                           (this.this$0.getBinding() as ActivityAppHomeRootBinding).rlHoverView, "scaleY", new float[]{1.0F, 0.0F}
                        );
                        var var3: AnimatorSet = new AnimatorSet();
                        var3.addListener(new AnimatorListener(this.$this_run, this.this$0) {
                           final HoverView $this_run$inlined;
                           final HomeActivity this$0;

                           public void onAnimationCancel(@NotNull Animator var1) {
                           }

                           public void onAnimationEnd(@NotNull Animator var1) {
                           }

                           public void onAnimationRepeat(@NotNull Animator var1) {
                           }

                           public void onAnimationStart(@NotNull Animator var1) {
                           }
                        });
                        var3.play(var6).with(var4);
                        var3.setDuration(300L);
                        var3.start();
                     }
                  }
               }
            );
            var6.initData();
         }
      }
   }

   override fun `_$_clearFindViewByIdCache`() {
      this._$_findViewCache.clear();
   }

   override fun `_$_findCachedViewById`(var1: Int): View? {
      var var4: java.util.Map = this._$_findViewCache;
      var var3: View = this._$_findViewCache.get(var1);
      var var2: View = var3;
      if (var3 == null) {
         var2 = this.findViewById(var1);
         if (var2 != null) {
            var4.put(var1, var2);
         } else {
            var2 = null;
         }
      }

      return var2;
   }

   public override fun getHoverViewIsShow() {
      if (!InternationalConfig.getStatus("activityCenter")) {
         L.d("活动中心关闭了，小i自然不用展示");
      } else {
         this.getMViewModel().getAuthority(new Function1<HoverViewIsShowInfo, Unit>(this) {
            final HomeActivity this$0;

            {
               super(1);
               this.this$0 = var1;
            }

            public final void invoke(@Nullable HoverViewIsShowInfo var1) {
               if (var1 == null) {
                  HomeActivity.access$updateHover(this.this$0, false, false, null);
               }

               var var7: Unit;
               if (var1 != null) {
                  var var4: HomeActivity = this.this$0;
                  if (AppManagerKt.isInternationChannel() || !var1.getShowIcon()) {
                     HomeActivity.access$updateHover(var4, false, false, var1);
                  } else if (!TextUtils.isEmpty(var1.getFloatAssetsMd5()) && !TextUtils.isEmpty(var1.getFloatAssetsPath())) {
                     var var3: File = var4.getExternalFilesDir(null);
                     var var9: java.lang.String;
                     if (var3 != null) {
                        var9 = var3.getAbsolutePath();
                     } else {
                        var9 = null;
                     }

                     if (var9 == null) {
                        var9 = "";
                     } else {
                        Intrinsics.f(var9, "getExternalFilesDir(null)?.absolutePath ?: \"\"");
                     }

                     var var5: File = new File(var9, "hover");
                     if (!var5.exists()) {
                        var5.mkdirs();
                        var var15: java.lang.String = var1.getFloatAssetsPath();
                        Intrinsics.d(var15);
                        var var20: java.lang.String = var5.getAbsolutePath();
                        Intrinsics.f(var20, "file.absolutePath");
                        HomeActivity.access$downloadHoverZip(var4, var15, var20, var1);
                     } else if (var5.isFile() && var5.delete()) {
                        var5 = new File(var9, "hover");
                        var5.mkdirs();
                        var var14: java.lang.String = var1.getFloatAssetsPath();
                        Intrinsics.d(var14);
                        var var19: java.lang.String = var5.getAbsolutePath();
                        Intrinsics.f(var19, "file.absolutePath");
                        HomeActivity.access$downloadHoverZip(var4, var14, var19, var1);
                     } else {
                        var var6: File = new File(var5.getAbsoluteFile(), "hover.zip");
                        if (var6.exists() && (var1.getFloatAssetsMd5() == null || Intrinsics.b(var1.getFloatAssetsMd5(), FileExtsKt.fileGetMD5(var6)))) {
                           var6 = new File(var5.getAbsoluteFile(), "hover");
                           if (!var6.exists()) {
                              var var13: java.lang.String = var5.getAbsolutePath();
                              Intrinsics.f(var13, "file.absolutePath");
                              HomeActivity.access$unZipHoverResource(var4, var13, var1);
                           } else {
                              label107: {
                                 if (!var6.exists() || var6.list() != null) {
                                    var var8: Boolean;
                                    label65: {
                                       var var11: Array<java.lang.String> = var6.list();
                                       if (var11 != null) {
                                          if (var11.length == 0) {
                                             var8 = true;
                                          } else {
                                             var8 = false;
                                          }

                                          if (!var8) {
                                             var8 = true;
                                             break label65;
                                          }
                                       }

                                       var8 = false;
                                    }

                                    if (var8) {
                                       HomeActivity.access$updateHover(var4, true, false, var1);
                                       break label107;
                                    }
                                 }

                                 BaseFileUtils.deleteDir(var6);
                                 var var12: java.lang.String = var5.getAbsolutePath();
                                 Intrinsics.f(var12, "file.absolutePath");
                                 HomeActivity.access$unZipHoverResource(var4, var12, var1);
                              }
                           }
                        } else {
                           BaseFileUtils.deleteDir(var5);
                           var5 = new File(var9, "hover");
                           var5.mkdirs();
                           var var10: java.lang.String = var1.getFloatAssetsPath();
                           Intrinsics.d(var10);
                           var var17: java.lang.String = var5.getAbsolutePath();
                           Intrinsics.f(var17, "file.absolutePath");
                           HomeActivity.access$downloadHoverZip(var4, var10, var17, var1);
                        }
                     }
                  } else {
                     HomeActivity.access$updateHover(var4, true, false, var1);
                  }

                  var7 = Unit.a;
               } else {
                  var7 = null;
               }

               if (var7 == null) {
                  HomeActivity.access$updateHover(this.this$0, false, false, null);
               }
            }
         });
      }
   }

   public override fun initView() {
      super.initView();
      this.initHoverView();
      this.initOfflineInfo();
      var var2: Int = ThemeResourceManager.INSTANCE.getThemeColorResource("theme_home_color_statubar");
      var var1: Int;
      if (var2 != null) {
         var1 = var2;
      } else {
         var1 = -1;
      }

      this.getWindow().setStatusBarColor(var1);
      var var3: WindowInsetsControllerCompat = WindowCompat.a(this.getWindow(), this.getWindow().getDecorView());
      if (var3 != null) {
         var3.c(true);
      }
   }

   public override fun onTabChangedExt(tabId: String?) {
      super.onTabChangedExt(var1);
      LDBus.INSTANCE.sendSpecial("ld_bus_refresh_growth_boss", "");
      if (var1 != null) {
         HoverViewHelper.INSTANCE.setOnBottomTabChanged(var1);
      }
   }

   public override fun subOpenGrowthParadise() {
      this.registerGrowthParadiseReceiver();
      this.initPlauginByPackage(PluginEnterPath.GROWTHPARADISE.getPackageName());
   }
}

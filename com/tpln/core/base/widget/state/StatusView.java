package com.tpln.core.base.widget.state

import android.content.Context
import android.content.res.Resources
import android.content.res.TypedArray
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.BitmapFactory.Options
import android.text.TextUtils
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.view.View.OnClickListener
import android.view.animation.Animation
import android.widget.Button
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.annotation.DrawableRes
import androidx.annotation.RequiresApi
import androidx.annotation.StringRes
import com.airbnb.lottie.ImageAssetDelegate
import com.airbnb.lottie.LottieAnimationView
import com.airbnb.lottie.LottieImageAsset
import com.qihoo360.replugin.RePlugin
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.core.R
import com.tpln.core.base.constants.ConstantsKt
import com.tpln.core.exts.ImageViewKt
import com.tpln.core.exts.ViewKt
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.L
import java.io.File
import java.io.FileInputStream
import java.lang.ref.SoftReference
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull

class StatusView : RelativeLayout, OnClickListener {
   @JvmStatic
   public StatusView.Companion Companion = new StatusView.Companion(null);
   @JvmStatic
   public int STATE_EMPTY = 3;
   @JvmStatic
   public int STATE_ERROR = 2;
   @JvmStatic
   public int STATE_FINISH = 4;
   @JvmStatic
   public int STATE_LOADING = 1;
   @JvmStatic
   public int STATE_NONE = 0;

   private final var mEmptyLayoutId: Int
   private final var mEmptyView: View?
   private final var mErrorLayoutId: Int
   private final var mErrorView: View?
   private final val mErrorViewCreatedListener: com.tpln.core.base.widget.state.StatusView.OnViewCreatedListener
   private final var mLayoutInflater: LayoutInflater?
   private final var mLoadingLayoutId: Int
   private final var mLoadingView: View?
   private final val mLoadingViewCreatedListener: com.tpln.core.base.widget.state.StatusView.OnViewCreatedListener?
   private final var mLottieView: SoftReference<LottieAnimationView?>?
   private final var mOnRetryListener: com.tpln.core.base.widget.state.StatusView.OnRetryListener?
   private final var mState: Int

   @JvmOverloads
   fun StatusView(var1: Context) {
      Intrinsics.g(var1, "context");
      this(var1, null, 0, 6, null);
   }

   @JvmOverloads
   fun StatusView(var1: Context, var2: AttributeSet?) {
      Intrinsics.g(var1, "context");
      this(var1, var2, 0, 4, null);
   }

   @JvmOverloads
   public constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : Intrinsics.g(var1, "context") {
      super(var1, var2, var3);
      this.mErrorViewCreatedListener = new StatusView.OnViewCreatedListener(this) {
         final StatusView this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onViewCreated(@NotNull View var1) {
            Intrinsics.g(var1, "view");
            this.this$0.setOnClickListener(this.this$0);
         }
      };
      var var4: TypedArray = var1.obtainStyledAttributes(var2, R.styleable.StatusView, var3, 0);
      Intrinsics.f(var4, "context.obtainStyledAttr…tusView, defStyleAttr, 0)");
      this.inflateView(var1, var4);
   }

   @RequiresApi(api = 21)
   public constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int, defStyleRes: Int) : Intrinsics.g(var1, "context") {
      super(var1, var2, var3, var4);
      this.mErrorViewCreatedListener = new StatusView.OnViewCreatedListener(this) {
         final StatusView this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onViewCreated(@NotNull View var1) {
            Intrinsics.g(var1, "view");
            this.this$0.setOnClickListener(this.this$0);
         }
      };
      var var5: TypedArray = var1.obtainStyledAttributes(var2, R.styleable.StatusView, var3, var4);
      Intrinsics.f(var5, "context.obtainStyledAttr…efStyleAttr, defStyleRes)");
      this.inflateView(var1, var5);
   }

   private fun checkLanguageResourcePath(filePath: String): String {
      if (new File(var1).exists()) {
         return var1;
      } else {
         var var2: StringBuilder = new StringBuilder();
         var2.append('-');
         var2.append(TPSKV.INSTANCE.getLanguage());
         return StringsKt.E(var1, var2.toString(), "", false, 4, null);
      }
   }

   private fun inflateView(context: Context, typedArray: TypedArray) {
      this.mLayoutInflater = LayoutInflater.from(var1);
      this.mEmptyLayoutId = var2.getResourceId(R.styleable.StatusView_emptyLayout, 0);
      this.mLoadingLayoutId = var2.getResourceId(R.styleable.StatusView_loadingLayout, 0);
      this.mErrorLayoutId = var2.getResourceId(R.styleable.StatusView_errorLayout, 0);
      var2.recycle();
   }

   private fun LottieAnimationView.setCustomImageAndAnimationDelegate(lottieName: String, imagePath: String) {
      var var6: java.lang.String = AppManagerKt.getAppPackageName();
      if (Intrinsics.b(AppManagerKt.isPlugin(), java.lang.Boolean.TRUE)) {
         var6 = RePlugin.getHostContext().getApplicationContext().getPackageName();
         Intrinsics.f(var6, "getHostContext().applicationContext.packageName");
      }

      var var7: StringBuilder = new StringBuilder();
      var7.append(ConstantsKt.getEnvPath());
      var7.append(var6);
      var7.append("/theme_resource/drawable-");
      var7.append(TPSKV.INSTANCE.getLanguage());
      var7.append('/');
      var7.append(var3);
      var6 = var7.toString();
      var7 = new StringBuilder();
      var7.append(var6);
      var7.append(var2);
      var var18: File = new File(this.checkLanguageResourcePath(var7.toString()));
      var7 = new StringBuilder();
      var7.append(var18.getParent());
      var7.append('/');
      var7.append(var3);
      var var21: java.lang.String = var7.toString();
      var var15: Boolean;
      if (var2.length() > 0) {
         var15 = true;
      } else {
         var15 = false;
      }

      if (var15 && var18.exists()) {
         try {
            var1.setImageAssetDelegate(new StatusView.CustomImageAssetDelegate(var21));
            var1.t(new FileInputStream(var18), null);
         } catch (Exception var8) {
            var8.printStackTrace();
         }
      } else {
         var var10000: Exception;
         label67: {
            var15 = true;
            label44:
            if (var3 != null) {
               label49: {
                  try {
                     if (var3.length() == 0) {
                        break label49;
                     }
                  } catch (Exception var11) {
                     var10000 = var11;
                     break label67;
                  }

                  var15 = false;
                  break label44;
               }

               var15 = true;
            }

            if (!var15) {
               try {
                  var1.setImageAssetsFolder(var3);
               } catch (Exception var10) {
                  var10000 = var10;
                  break label67;
               }
            }

            try {
               var1.setAnimation(var2);
               return;
            } catch (Exception var9) {
               var10000 = var9;
            }
         }

         var10000.printStackTrace();
      }
   }

   @SensorsDataInstrumented
   public open fun onClick(v: View) {
      Intrinsics.g(var1, "v");
      if (this.mOnRetryListener != null) {
         this.mOnRetryListener.onRetry(var1);
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   protected open fun onDetachedFromWindow() {
      if (this.mLottieView != null) {
         var var2: LottieAnimationView = this.mLottieView.get();
         if (var2 != null) {
            var2.h();
         }
      }

      var var5: Animation;
      label29: {
         if (this.mLottieView != null) {
            var var4: LottieAnimationView = this.mLottieView.get();
            if (var4 != null) {
               var5 = var4.getAnimation();
               break label29;
            }
         }

         var5 = null;
      }

      if (var5 != null && this.mLottieView != null) {
         var var7: LottieAnimationView = this.mLottieView.get();
         if (var7 != null) {
            var7.clearAnimation();
         }
      }

      if (this.mLottieView != null) {
         this.mLottieView.clear();
      }

      super.onDetachedFromWindow();
   }

   public fun setOnRetryListener(mOnRetryListener: com.tpln.core.base.widget.state.StatusView.OnRetryListener?) {
      this.mOnRetryListener = var1;
   }

   public fun showContent() {
      if (this.mState != 4) {
         this.mState = 4;
         if (this.getVisibility() == 0) {
            this.setVisibility(8);
            if (this.mLottieView != null) {
               var var2: LottieAnimationView = this.mLottieView.get();
               if (var2 != null) {
                  var2.h();
               }
            }

            var var5: Animation;
            label32: {
               if (this.mLottieView != null) {
                  var var4: LottieAnimationView = this.mLottieView.get();
                  if (var4 != null) {
                     var5 = var4.getAnimation();
                     break label32;
                  }
               }

               var5 = null;
            }

            if (var5 != null && this.mLottieView != null) {
               var var7: LottieAnimationView = this.mLottieView.get();
               if (var7 != null) {
                  var7.clearAnimation();
               }
            }

            if (this.mLottieView != null) {
               this.mLottieView.clear();
            }
         }
      }
   }

   @JvmOverloads
   fun showEmpty(@StringRes var1: Int?) {
      showEmpty$default(this, var1, 0, false, null, null, 30, null);
   }

   @JvmOverloads
   fun showEmpty(@StringRes var1: Int?, @DrawableRes var2: Int) {
      showEmpty$default(this, var1, var2, false, null, null, 28, null);
   }

   @JvmOverloads
   fun showEmpty(@StringRes var1: Int?, @DrawableRes var2: Int, var3: Boolean) {
      showEmpty$default(this, var1, var2, var3, null, null, 24, null);
   }

   @JvmOverloads
   fun showEmpty(@StringRes var1: Int?, @DrawableRes var2: Int, var3: Boolean, var4: java.lang.String) {
      Intrinsics.g(var4, "showButtonText");
      showEmpty$default(this, var1, var2, var3, var4, null, 16, null);
   }

   @JvmOverloads
   public fun showEmpty(tips: Int?, drawable: Int, showButton: Boolean, showButtonText: String, todo: () -> Unit) {
      Intrinsics.g(var4, "showButtonText");
      Intrinsics.g(var5, "todo");
      if (this.mState != 3) {
         if (var2 == -1) {
            var var10: java.lang.String = AppManagerKt.getMetaDataByString("default_empty");
            if (!TextUtils.isEmpty(var10)) {
               if (Intrinsics.b(AppManagerKt.isPlugin(), java.lang.Boolean.TRUE)) {
                  L.i("showEmpty，当前是插件");
                  var var7: Resources = RePlugin.getHostContext().getResources();
                  var var8: StringBuilder = new StringBuilder();
                  var8.append(RePlugin.getHostContext().getPackageName());
                  var8.append(":drawable/");
                  var8.append(var10);
                  var2 = var7.getIdentifier(var8.toString(), null, null);
               } else {
                  L.i("showEmpty，当前不是插件");
                  var2 = this.getContext().getResources().getIdentifier(var10, "drawable", this.getContext().getPackageName());
               }
            } else {
               var2 = R.drawable.data_is_empty;
            }
         }

         if (this.mOnRetryListener != null) {
            this.mOnRetryListener = null;
         }

         if (this.getVisibility() == 8) {
            this.setVisibility(0);
         }

         this.mState = 3;
         if (this.mLoadingView != null) {
            this.mLoadingView.setVisibility(8);
         }

         if (this.mErrorView != null) {
            this.mErrorView.setVisibility(8);
         }

         var var18: View = this.mEmptyView;
         if (this.mEmptyView != null) {
            Intrinsics.d(this.mEmptyView);
            var18.setVisibility(0);
         } else if (this.mEmptyLayoutId != 0) {
            if (this.mLayoutInflater != null) {
               var18 = this.mLayoutInflater.inflate(this.mEmptyLayoutId, this, false);
            } else {
               var18 = null;
            }

            this.mEmptyView = var18;
            if (var18 != null) {
               var var38: java.lang.String = AppManagerKt.getMetaDataByString("default_lottie_folder_empty");
               var var34: java.lang.String = AppManagerKt.getMetaDataByString("default_lottie_animation_empty");
               var var11: ImageView = var18.findViewById(R.id.empty_iv) as ImageView;
               var var12: View = var18.findViewById(R.id.empty_lottie);
               Intrinsics.f(var12, "findViewById(R.id.empty_lottie)");
               this.mLottieView = new SoftReference<>(var12 as LottieAnimationView);
               if (!TextUtils.isEmpty(var38) && !TextUtils.isEmpty(var34)) {
                  var var22: StringBuilder = new StringBuilder();
                  var22.append("showEmpty，当前是LottieView,lottieLoading=");
                  var22.append(var38);
                  var22.append(",lottieAnimation=");
                  var22.append(var34);
                  L.i(var22.toString());
                  if (var11 != null) {
                     var11.setVisibility(8);
                  }

                  var var24: LottieAnimationView;
                  if (this.mLottieView != null) {
                     var24 = this.mLottieView.get();
                  } else {
                     var24 = null;
                  }

                  if (var24 != null) {
                     var24.setVisibility(0);
                  }

                  var var26: LottieAnimationView;
                  if (this.mLottieView != null) {
                     var26 = this.mLottieView.get();
                  } else {
                     var26 = null;
                  }

                  if (var26 != null) {
                     var26.setScale(0.9F);
                  }

                  if (this.mLottieView != null) {
                     var var28: LottieAnimationView = this.mLottieView.get();
                     if (var28 != null) {
                        Intrinsics.f(var28, "get()");
                        this.setCustomImageAndAnimationDelegate(var28, var34, var38);
                     }
                  }

                  if (this.mLottieView != null) {
                     var var30: LottieAnimationView = this.mLottieView.get();
                     if (var30 != null) {
                        var30.q();
                     }
                  }
               } else {
                  if (var11 != null) {
                     var11.setVisibility(0);
                  }

                  var var36: LottieAnimationView;
                  if (this.mLottieView != null) {
                     var36 = this.mLottieView.get();
                  } else {
                     var36 = null;
                  }

                  if (var36 != null) {
                     var36.setVisibility(8);
                  }

                  var var37: Options = new Options();
                  BitmapFactory.decodeResource(var18.getResources(), var2, var37);
                  if (var11 != null && var2 > 0) {
                     if (var37.outMimeType != null && StringsKt.t(var37.outMimeType, "gif", false, 2, null)) {
                        ImageViewKt.showGifImage(var11, var2);
                     } else {
                        var11.setImageResource(var2);
                     }

                     var11.setVisibility(0);
                  } else if (var11 != null) {
                     Intrinsics.f(var11, "emptyIv");
                     var11.setVisibility(8);
                  }
               }
            }

            var var32: TextView;
            if (this.mEmptyView != null) {
               var32 = this.mEmptyView.findViewById(R.id.empty_tv) as TextView;
            } else {
               var32 = null;
            }

            label136: {
               if (var32 != null) {
                  if (var1 != null) {
                     var2 = var1;
                  } else {
                     var2 = 0;
                  }

                  if (var2 > 0) {
                     if (var1 != null) {
                        var2 = var1;
                     } else {
                        var2 = 0;
                     }

                     var32.setText(var2);
                     var32.setVisibility(0);
                     break label136;
                  }
               }

               if (var32 != null) {
                  var32.setVisibility(8);
               }
            }

            if (var3) {
               var var13: Button = null;
               if (this.mEmptyView != null) {
                  var13 = this.mEmptyView.findViewById(R.id.btn_empty_retry) as Button;
               }

               if (var13 != null) {
                  var13.setVisibility(0);
                  if (!TextUtils.isEmpty(var4)) {
                     var13.setText(var4);
                  }

                  ViewKt.clickDelay$default(var13, new Function1<Button, Unit>(var5) {
                     final Function0<Unit> $todo;

                     public final void invoke(@NotNull Button var1) {
                     }
                  }, 0, 0, false, 14, null);
               }
            }

            this.addView(this.mEmptyView);
         }
      }
   }

   public fun showEmpty(tips: Int?, drawable: Int?) {
      var var3: Int;
      if (var2 != null) {
         var3 = var2;
      } else {
         var3 = -1;
      }

      showEmpty$default(this, var1, var3, false, null, null, 28, null);
   }

   public fun showError(tips: Int, errorIcon: Int) {
      showError$default(this, this.getContext().getResources().getString(var1), var2, false, null, null, 28, null);
   }

   public fun showError(tips: Int, errorIcon: Int?) {
      var var3: java.lang.String = this.getContext().getResources().getString(var1);
      if (var2 != null) {
         var1 = var2;
      } else {
         var1 = -1;
      }

      showError$default(this, var3, var1, false, null, null, 28, null);
   }

   @JvmOverloads
   fun showError(var1: java.lang.String?) {
      showError$default(this, var1, 0, false, null, null, 30, null);
   }

   @JvmOverloads
   fun showError(var1: java.lang.String?, @DrawableRes var2: Int) {
      showError$default(this, var1, var2, false, null, null, 28, null);
   }

   @JvmOverloads
   fun showError(var1: java.lang.String?, @DrawableRes var2: Int, var3: Boolean) {
      showError$default(this, var1, var2, var3, null, null, 24, null);
   }

   @JvmOverloads
   fun showError(var1: java.lang.String?, @DrawableRes var2: Int, var3: Boolean, var4: java.lang.String) {
      Intrinsics.g(var4, "showButtonText");
      showError$default(this, var1, var2, var3, var4, null, 16, null);
   }

   @JvmOverloads
   public fun showError(tips: String?, errorIcon: Int, showButton: Boolean, showButtonText: String, retry: () -> Unit) {
      Intrinsics.g(var4, "showButtonText");
      Intrinsics.g(var5, "retry");
      if (this.mState != 2) {
         if (var2 == -1) {
            var var7: java.lang.String = AppManagerKt.getMetaDataByString("default_error");
            if (!TextUtils.isEmpty(var7)) {
               if (Intrinsics.b(AppManagerKt.isPlugin(), java.lang.Boolean.TRUE)) {
                  L.i("showError，当前是插件");
                  var var8: Resources = RePlugin.getHostContext().getResources();
                  var var10: StringBuilder = new StringBuilder();
                  var10.append(RePlugin.getHostContext().getPackageName());
                  var10.append(":drawable/");
                  var10.append(var7);
                  var2 = var8.getIdentifier(var10.toString(), null, null);
               } else {
                  L.i("showError，当前不是插件");
                  var2 = this.getContext().getResources().getIdentifier(var7, "drawable", this.getContext().getPackageName());
               }
            } else {
               var2 = R.drawable.ic_error;
            }
         }

         if (this.getVisibility() == 8) {
            this.setVisibility(0);
         }

         this.mState = 2;
         if (this.mLoadingView != null) {
            this.mLoadingView.setVisibility(8);
         }

         if (this.mEmptyView != null) {
            this.mEmptyView.setVisibility(8);
         }

         if (this.mErrorView != null) {
            if (this.mErrorView != null) {
               this.mErrorView.setVisibility(0);
            }
         } else if (this.mErrorLayoutId != 0) {
            var var18: View;
            if (this.mLayoutInflater != null) {
               var18 = this.mLayoutInflater.inflate(this.mErrorLayoutId, this, false);
            } else {
               var18 = null;
            }

            this.mErrorView = var18;
            if (var18 != null) {
               var var11: java.lang.String = AppManagerKt.getMetaDataByString("default_lottie_folder_error");
               var var36: java.lang.String = AppManagerKt.getMetaDataByString("default_lottie_animation_error");
               var var12: ImageView = var18.findViewById(R.id.error_iv) as ImageView;
               var var22: View = var18.findViewById(R.id.error_lottie);
               Intrinsics.f(var22, "findViewById(R.id.error_lottie)");
               this.mLottieView = new SoftReference<>(var22 as LottieAnimationView);
               if (!TextUtils.isEmpty(var11) && !TextUtils.isEmpty(var36)) {
                  var var27: StringBuilder = new StringBuilder();
                  var27.append("showError，当前是LottieView,lottieLoading=");
                  var27.append(var11);
                  var27.append(",lottieAnimation=");
                  var27.append(var36);
                  L.i(var27.toString());
                  if (var12 != null) {
                     var12.setVisibility(8);
                  }

                  var var29: LottieAnimationView;
                  if (this.mLottieView != null) {
                     var29 = this.mLottieView.get();
                  } else {
                     var29 = null;
                  }

                  if (var29 != null) {
                     var29.setVisibility(0);
                  }

                  var var31: LottieAnimationView;
                  if (this.mLottieView != null) {
                     var31 = this.mLottieView.get();
                  } else {
                     var31 = null;
                  }

                  if (var31 != null) {
                     var31.setScale(0.9F);
                  }

                  if (this.mLottieView != null) {
                     var var33: LottieAnimationView = this.mLottieView.get();
                     if (var33 != null) {
                        Intrinsics.f(var33, "get()");
                        this.setCustomImageAndAnimationDelegate(var33, var36, var11);
                     }
                  }

                  if (this.mLottieView != null) {
                     var var35: LottieAnimationView = this.mLottieView.get();
                     if (var35 != null) {
                        var35.q();
                     }
                  }
               } else {
                  if (var12 != null) {
                     var12.setVisibility(0);
                  }

                  var var24: LottieAnimationView;
                  if (this.mLottieView != null) {
                     var24 = this.mLottieView.get();
                  } else {
                     var24 = null;
                  }

                  if (var24 != null) {
                     var24.setVisibility(8);
                  }

                  var var25: Options = new Options();
                  BitmapFactory.decodeResource(var18.getResources(), var2, var25);
                  if (var25.outMimeType != null && StringsKt.t(var25.outMimeType, "gif", false, 2, null)) {
                     Intrinsics.f(var12, "errorImg");
                     ImageViewKt.showGifImage(var12, var2);
                  } else {
                     var12.setImageResource(var2);
                  }
               }

               this.addView(this.mErrorView, var18.getLayoutParams());
               this.mErrorViewCreatedListener.onViewCreated(var18);
            }
         }

         var var20: TextView;
         if (this.mErrorView != null) {
            var20 = this.mErrorView.findViewById(R.id.error_tv) as TextView;
         } else {
            var20 = null;
         }

         if (var20 != null && var1 != null) {
            var20.setText(var1);
         }

         if (var3) {
            var var13: Button = null;
            if (this.mErrorView != null) {
               var13 = this.mErrorView.findViewById(R.id.btn_error_retry) as Button;
            }

            if (var13 != null) {
               var13.setVisibility(0);
               if (!TextUtils.isEmpty(var4)) {
                  var13.setText(var4);
               }

               ViewKt.clickDelay$default(var13, new Function1<Button, Unit>(var5) {
                  final Function0<Unit> $retry;

                  public final void invoke(@NotNull Button var1) {
                  }
               }, 0, 0, false, 14, null);
            }
         }
      }
   }

   public fun showLoading(showLoading: Int?, loadingIcon: Int) {
      if (this.mState != 1) {
         var var3: Int = var2;
         if (var2 == -1) {
            var var6: java.lang.String = AppManagerKt.getMetaDataByString("default_loading");
            if (!TextUtils.isEmpty(var6)) {
               if (Intrinsics.b(AppManagerKt.isPlugin(), java.lang.Boolean.TRUE)) {
                  L.i("showLoading，当前是插件");
                  var var7: Resources = RePlugin.getHostContext().getResources();
                  var var4: StringBuilder = new StringBuilder();
                  var4.append(RePlugin.getHostContext().getPackageName());
                  var4.append(":drawable/");
                  var4.append(var6);
                  var3 = var7.getIdentifier(var4.toString(), null, null);
               } else {
                  L.i("showLoading，当前不是插件");
                  var3 = this.getContext().getResources().getIdentifier(var6, "drawable", this.getContext().getPackageName());
               }
            } else {
               var3 = R.drawable.ic_loading;
            }
         }

         if (this.getVisibility() == 8) {
            this.setVisibility(0);
         }

         this.mState = 1;
         var var11: View = this.mLoadingView;
         if (this.mLoadingView != null) {
            Intrinsics.d(this.mLoadingView);
            var11.setVisibility(0);
         } else if (this.mLoadingLayoutId != 0) {
            var var12: LayoutInflater = this.mLayoutInflater;
            Intrinsics.d(this.mLayoutInflater);
            var var27: View = var12.inflate(this.mLoadingLayoutId, this, false);
            this.mLoadingView = var27;
            if (var27 != null) {
               var var28: ImageView = var27.findViewById(R.id.load_iv) as ImageView;
               var11 = var27.findViewById(R.id.load_lottie);
               Intrinsics.f(var11, "findViewById(R.id.load_lottie)");
               this.mLottieView = new SoftReference<>(var11 as LottieAnimationView);
               if (!TextUtils.isEmpty(AppManagerKt.getLottieLoading()) && !TextUtils.isEmpty(AppManagerKt.getLottieAnimation())) {
                  var var18: StringBuilder = new StringBuilder();
                  var18.append("showLoading，当前是LottieView,lottieLoading=");
                  var18.append(AppManagerKt.getLottieLoading());
                  var18.append(",lottieAnimation=");
                  var18.append(AppManagerKt.getLottieAnimation());
                  L.i(var18.toString());
                  if (var28 != null) {
                     var28.setVisibility(8);
                  }

                  var var20: LottieAnimationView;
                  if (this.mLottieView != null) {
                     var20 = this.mLottieView.get();
                  } else {
                     var20 = null;
                  }

                  if (var20 != null) {
                     var20.setVisibility(0);
                  }

                  var var21: LottieAnimationView = null;
                  if (this.mLottieView != null) {
                     var21 = this.mLottieView.get();
                  }

                  if (var21 != null) {
                     var21.setScale(0.9F);
                  }

                  if (this.mLottieView != null) {
                     var var23: LottieAnimationView = this.mLottieView.get();
                     if (var23 != null) {
                        Intrinsics.f(var23, "get()");
                        this.setCustomImageAndAnimationDelegate(var23, AppManagerKt.getLottieAnimation(), AppManagerKt.getLottieLoading());
                     }
                  }

                  if (this.mLottieView != null) {
                     var var25: LottieAnimationView = this.mLottieView.get();
                     if (var25 != null) {
                        var25.q();
                     }
                  }
               } else {
                  if (var28 != null) {
                     var28.setVisibility(0);
                  }

                  var var15: LottieAnimationView;
                  if (this.mLottieView != null) {
                     var15 = this.mLottieView.get();
                  } else {
                     var15 = null;
                  }

                  if (var15 != null) {
                     var15.setVisibility(8);
                  }

                  var var16: Options = new Options();
                  BitmapFactory.decodeResource(var27.getResources(), var3, var16);
                  if (var16.outMimeType != null && StringsKt.t(var16.outMimeType, "gif", false, 2, null)) {
                     Intrinsics.f(var28, "loadIv");
                     ImageViewKt.showGifImage(var28, var3);
                  } else {
                     var28.setImageResource(var3);
                  }
               }

               var var26: TextView = var27.findViewById(R.id.loadingTv) as TextView;
               if (var26 != null) {
                  if (var1 != null && var1 != -1) {
                     var26.setVisibility(0);
                     var26.setText(var27.getResources().getString(var1));
                  } else {
                     var26.setVisibility(8);
                  }
               }

               this.addView(var27);
               if (this.mLoadingViewCreatedListener != null) {
                  this.mLoadingViewCreatedListener.onViewCreated(var27);
               }
            }
         }

         var var9: View = this.mErrorView;
         if (this.mErrorView != null) {
            Intrinsics.d(this.mErrorView);
            var9.setVisibility(8);
         }

         var var10: View = this.mEmptyView;
         if (this.mEmptyView != null) {
            Intrinsics.d(this.mEmptyView);
            var10.setVisibility(8);
         }
      }
   }

   public fun showLoading(showLoading: Int?, loadingIcon: Int?) {
      var var3: Int;
      if (var2 != null) {
         var3 = var2;
      } else {
         var3 = -1;
      }

      this.showLoading(var1, var3);
   }

   public fun showLoading(loadingStr: String?, loadingIcon: Int) {
      if (this.mState != 1) {
         var var3: Int = var2;
         if (var2 == -1) {
            var var4: java.lang.String = AppManagerKt.getMetaDataByString("default_loading");
            if (!TextUtils.isEmpty(var4)) {
               if (Intrinsics.b(AppManagerKt.isPlugin(), java.lang.Boolean.TRUE)) {
                  L.i("showLoading，当前是插件");
                  var var6: Resources = RePlugin.getHostContext().getResources();
                  var var7: StringBuilder = new StringBuilder();
                  var7.append(RePlugin.getHostContext().getPackageName());
                  var7.append(":drawable/");
                  var7.append(var4);
                  var3 = var6.getIdentifier(var7.toString(), null, null);
               } else {
                  L.i("showLoading，当前不是插件");
                  var3 = this.getContext().getResources().getIdentifier(var4, "drawable", this.getContext().getPackageName());
               }
            } else {
               var3 = R.drawable.ic_loading;
            }
         }

         if (this.getVisibility() == 8) {
            this.setVisibility(0);
         }

         this.mState = 1;
         var var11: View = this.mLoadingView;
         if (this.mLoadingView != null) {
            Intrinsics.d(this.mLoadingView);
            var11.setVisibility(0);
         } else if (this.mLoadingLayoutId != 0) {
            var var12: LayoutInflater = this.mLayoutInflater;
            Intrinsics.d(this.mLayoutInflater);
            var var27: View = var12.inflate(this.mLoadingLayoutId, this, false);
            this.mLoadingView = var27;
            if (var27 != null) {
               var var28: ImageView = var27.findViewById(R.id.load_iv) as ImageView;
               var11 = var27.findViewById(R.id.load_lottie);
               Intrinsics.f(var11, "findViewById(R.id.load_lottie)");
               this.mLottieView = new SoftReference<>(var11 as LottieAnimationView);
               if (!TextUtils.isEmpty(AppManagerKt.getLottieLoading()) && !TextUtils.isEmpty(AppManagerKt.getLottieAnimation())) {
                  var var18: StringBuilder = new StringBuilder();
                  var18.append("showLoading，当前是LottieView,lottieLoading=");
                  var18.append(AppManagerKt.getLottieLoading());
                  var18.append(",lottieAnimation=");
                  var18.append(AppManagerKt.getLottieAnimation());
                  L.i(var18.toString());
                  if (var28 != null) {
                     var28.setVisibility(8);
                  }

                  var var20: LottieAnimationView;
                  if (this.mLottieView != null) {
                     var20 = this.mLottieView.get();
                  } else {
                     var20 = null;
                  }

                  if (var20 != null) {
                     var20.setVisibility(0);
                  }

                  var var21: LottieAnimationView = null;
                  if (this.mLottieView != null) {
                     var21 = this.mLottieView.get();
                  }

                  if (var21 != null) {
                     var21.setScale(0.9F);
                  }

                  if (this.mLottieView != null) {
                     var var23: LottieAnimationView = this.mLottieView.get();
                     if (var23 != null) {
                        Intrinsics.f(var23, "get()");
                        this.setCustomImageAndAnimationDelegate(var23, AppManagerKt.getLottieAnimation(), AppManagerKt.getLottieLoading());
                     }
                  }

                  if (this.mLottieView != null) {
                     var var25: LottieAnimationView = this.mLottieView.get();
                     if (var25 != null) {
                        var25.q();
                     }
                  }
               } else {
                  if (var28 != null) {
                     var28.setVisibility(0);
                  }

                  var var15: LottieAnimationView;
                  if (this.mLottieView != null) {
                     var15 = this.mLottieView.get();
                  } else {
                     var15 = null;
                  }

                  if (var15 != null) {
                     var15.setVisibility(8);
                  }

                  var var16: Options = new Options();
                  BitmapFactory.decodeResource(var27.getResources(), var3, var16);
                  if (var16.outMimeType != null && StringsKt.t(var16.outMimeType, "gif", false, 2, null)) {
                     Intrinsics.f(var28, "loadIv");
                     ImageViewKt.showGifImage(var28, var3);
                  } else {
                     var28.setImageResource(var3);
                  }
               }

               var var26: TextView = var27.findViewById(R.id.loadingTv) as TextView;
               if (var26 != null) {
                  if (var1 == null) {
                     var26.setVisibility(8);
                  } else {
                     var26.setVisibility(0);
                     var26.setText(var1);
                  }
               }

               this.addView(var27);
               if (this.mLoadingViewCreatedListener != null) {
                  this.mLoadingViewCreatedListener.onViewCreated(var27);
               }
            }
         }

         var var9: View = this.mErrorView;
         if (this.mErrorView != null) {
            Intrinsics.d(this.mErrorView);
            var9.setVisibility(8);
         }

         var var10: View = this.mEmptyView;
         if (this.mEmptyView != null) {
            Intrinsics.d(this.mEmptyView);
            var10.setVisibility(8);
         }
      }
   }

   companion object Companion private constructor() {
      public const val STATE_EMPTY: Int
      public const val STATE_ERROR: Int
      public const val STATE_FINISH: Int
      public const val STATE_LOADING: Int
      public const val STATE_NONE: Int

   }

   private class CustomImageAssetDelegate(imagePath: String) : ImageAssetDelegate {
      private final val imagePath: String


      public open fun fetchBitmap(asset: LottieImageAsset): Bitmap? {
         return null;
      }
   }

   interface OnRetryListener {
      public abstract fun onRetry(view: View?) {
      }
   }

   interface OnViewCreatedListener {
      public abstract fun onViewCreated(view: View) {
      }
   }
}

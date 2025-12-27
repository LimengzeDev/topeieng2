package com.tpln.orx.operating.view.hover

import android.animation.ValueAnimator
import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Point
import android.os.Handler
import android.os.Looper
import android.os.Message
import android.text.TextUtils
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup.LayoutParams
import android.widget.ImageView
import android.widget.RelativeLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.customview.widget.ViewDragHelper
import androidx.customview.widget.ViewDragHelper.Callback
import com.airbnb.lottie.LottieAnimationView
import com.airbnb.lottie.LottieComposition
import com.airbnb.lottie.LottieCompositionFactory
import com.airbnb.lottie.LottieImageAsset
import com.tpln.core.exts.ViewKt
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.LDBus
import com.tpln.orx.R
import com.tpln.orx.operating.ext.TPSKVExtKt
import com.tpln.orx.operating.view.hover.helpers.HoverViewHelper
import com.tpln.orx.operating.view.hover.infos.HoverInfo
import com.tpln.orx.operating.view.hover.interfaces.OnHoverViewClickListener
import com.tpln.orx.operating.view.hover.interfaces.OnHoverViewCloseClickListener
import java.io.File
import java.io.FileInputStream
import java.io.FileNotFoundException
import java.util.LinkedHashMap
import java.util.Objects
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

class HoverView @JvmOverloads  public constructor(xContext: Context?, attrs: AttributeSet?, defStyleAttr: Int) : RelativeLayout {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var abortDrag: Boolean
   private final var closeListener: OnHoverViewCloseClickListener?
   private final val defHeight: Int
   private final val defWidth: Int
   private final val drawViewWidth: Int
   private final var firstOnLayout: Boolean
   private final var gifIsFree: Boolean
   private final val handler: <unrepresentable>
   private final var hoverViewVisible: Boolean
   private final var isBookOrMoviePlaying: Boolean
   private final var isBookOrMovieScroll: Boolean
   private final var isDragging: Boolean
   private final var isDraggingInterceptor: Boolean
   private final var isFirstDrag: Boolean
   private final var isHalfHiding: Boolean
   private final var ivClose: ImageView?
   private final var ivHover: LottieAnimationView?
   private final var listener: OnHoverViewClickListener?
   private final val mAutoBackOriginPos: Point
   private final val mContext: Context?
   private final var mDragView: View?
   private final val mHoverInfo: HoverInfo
   private final var mLastX: Float
   private final var mLastY: Float
   private final var mValueAnimator: ValueAnimator?
   private final var mViewDragHelper: ViewDragHelper?
   private final var maliceOperation: Boolean
   private final var maliceOperationCount: Int
   private final var moveDownTime: Long
   private final var preJsonPath: String

   @JvmOverloads
   fun HoverView(var1: Context?) {
      this(var1, null, 0, 6, null);
   }

   @JvmOverloads
   fun HoverView(var1: Context?, var2: AttributeSet?) {
      this(var1, var2, 0, 4, null);
   }

   init {
      this._$_findViewCache = new LinkedHashMap<>();
      Intrinsics.d(var1);
      super(var1, var2, var3);
      this.mContext = var1;
      this.mAutoBackOriginPos = new Point();
      this.drawViewWidth = this.getResources().getDimensionPixelOffset(R.dimen.dp_130);
      this.gifIsFree = true;
      this.isFirstDrag = true;
      this.firstOnLayout = true;
      this.hoverViewVisible = true;
      this.mLastX = -1.0F;
      this.mLastY = -1.0F;
      this.mHoverInfo = new HoverInfo();
      this.preJsonPath = "";
      this.defWidth = 800;
      this.defHeight = 1280;
      this.handler = new Handler(this, Looper.getMainLooper()) {
         final HoverView this$0;

         {
            super(var2);
            this.this$0 = var1;
         }

         public void handleMessage(@NotNull Message var1) {
            Intrinsics.g(var1, "msg");
            if (var1.what != 1) {
               if (var1.what != 2) {
                  if (var1.what != 3) {
                     if (var1.what == 4 && HoverView.access$isBookOrMoviePlaying$p(this.this$0)) {
                        var var3: LottieAnimationView = HoverView.access$getIvHover$p(this.this$0);
                        if (var3 != null) {
                           ViewKt.gone(var3);
                        }

                        var var4: ImageView = HoverView.access$getIvClose$p(this.this$0);
                        if (var4 != null) {
                           ViewKt.gone(var4);
                        }
                     }
                  } else {
                     HoverView.access$setMaliceOperation$p(this.this$0, false);
                     HoverView.access$setGifIsFree$p(this.this$0, true);
                     this.this$0.showHoverView();
                  }
               } else if (!HoverView.access$getMaliceOperation$p(this.this$0)) {
                  HoverView.access$hideBubbleView(this.this$0);
               }
            } else {
               HoverView.access$handleMsgToView(this.this$0, var1.arg1);
            }
         }
      };
      this.inflateLocalXml();
      this.mViewDragHelper = ViewDragHelper.o(this, 1.0F, new Callback(this) {
         final HoverView this$0;

         {
            this.this$0 = var1;
         }

         public int clampViewPositionHorizontal(@NotNull View var1, int var2, int var3) {
            Intrinsics.g(var1, "child");
            var var5: Int = this.this$0.getPaddingLeft();
            var var4: Int = this.this$0.getWidth();
            var1 = HoverView.access$getMDragView$p(this.this$0);
            Intrinsics.d(var1);
            return RangesKt.d(RangesKt.b(var2, var5), var4 - var1.getWidth() - var5);
         }

         public int clampViewPositionVertical(@NotNull View var1, int var2, int var3) {
            Intrinsics.g(var1, "child");
            var3 = this.this$0.getPaddingTop();
            var var4: Int = this.this$0.getHeight();
            var1 = HoverView.access$getMDragView$p(this.this$0);
            Intrinsics.d(var1);
            return RangesKt.d(RangesKt.b(var2, var3), var4 - var1.getHeight() - var3);
         }

         public int getViewHorizontalDragRange(@NotNull View var1) {
            Intrinsics.g(var1, "child");
            if (HoverView.access$isFirstDrag$p(this.this$0)) {
               HoverView.access$resetPositionX(this.this$0);
               HoverView.access$setFirstDrag$p(this.this$0, false);
            }

            return this.this$0.getMeasuredWidth() - var1.getMeasuredWidth();
         }

         public int getViewVerticalDragRange(@NotNull View var1) {
            Intrinsics.g(var1, "child");
            return this.this$0.getMeasuredHeight() - var1.getMeasuredHeight();
         }

         public void onViewPositionChanged(@NotNull View var1, int var2, int var3, int var4, int var5) {
            Intrinsics.g(var1, "changedView");
            super.onViewPositionChanged(var1, var2, var3, var4, var5);
            if (Intrinsics.b(var1, HoverView.access$getMDragView$p(this.this$0))) {
               HoverView.access$setMLastX$p(this.this$0, var1.getX());
               HoverView.access$setMLastY$p(this.this$0, var1.getY());
            }
         }

         public void onViewReleased(@NotNull View var1, float var2, float var3) {
            Intrinsics.g(var1, "releasedChild");
            if (Intrinsics.b(var1, HoverView.access$getMDragView$p(this.this$0))) {
               var var4: ViewDragHelper = HoverView.access$getMViewDragHelper$p(this.this$0);
               if (var4 != null) {
                  var4.Q(HoverView.access$getMAutoBackOriginPos$p(this.this$0).x, (int)var1.getY());
               }

               this.this$0.invalidate();
            }
         }

         public boolean tryCaptureView(@NotNull View var1, int var2) {
            Intrinsics.g(var1, "child");
            return Intrinsics.b(var1, HoverView.access$getMDragView$p(this.this$0));
         }
      });
      this.initObservers();
   }

   private fun checkMoveState() {
      this.maliceOperation = false;
      this.maliceOperationCount++;
      if (this.mViewDragHelper != null) {
         this.mViewDragHelper.b();
      }

      if (this.maliceOperationCount > 1) {
         this.maliceOperationCount = 0;
         this.maliceOperation = true;
         if (this.mDragView != null) {
            this.mDragView.setEnabled(false);
         }

         this.showHoverView();
         this.handler.removeMessages(1);
         this.handler.sendMessageDelayed(HoverViewHelper.INSTANCE.getMessage(4102), 2000L);
      } else {
         if (this.mDragView != null) {
            this.mDragView.setEnabled(true);
         }

         this.gifIsFree = false;
         if (this.ivHover != null) {
            ViewKt.visible(this.ivHover);
         }

         this.showHoverView();
         this.handler.sendEmptyMessageDelayed(2, 15000L);
      }
   }

   private fun getHoverViewPointX(): Int {
      var var2: Int = this.getMeasuredWidth();
      var var4: LottieAnimationView = this.ivHover;
      Intrinsics.d(this.ivHover);
      var var3: Int = var4.getMeasuredWidth();
      var var1: Int = var2;
      if (var2 == 0) {
         var1 = (int)((float)this.defWidth * this.mHoverInfo.getXPoint());
      }

      var2 = var3;
      if (var3 == 0) {
         var2 = 195;
      }

      return var1 - var2;
   }

   private fun getHoverViewPointY(): Int {
      var var2: Int = this.getMeasuredHeight();
      var var4: LottieAnimationView = this.ivHover;
      Intrinsics.d(this.ivHover);
      var var3: Int = var4.getMeasuredHeight();
      var var1: Int = var2;
      if (var2 == 0) {
         var1 = (int)((float)this.defHeight * this.mHoverInfo.getYPoint());
      }

      var2 = var3;
      if (var3 == 0) {
         var2 = 195;
      }

      return var1 - var2;
   }

   private fun handleMsgToView(visibleType: Int): HoverView {
      if (this.mDragView != null) {
         this.mDragView.clearAnimation();
      }

      if (this.mValueAnimator != null) {
         this.mValueAnimator.cancel();
      }

      this.mValueAnimator = null;
      if (var1 != 4100) {
         if (var1 != 4102) {
            if (var1 != 4104) {
               if (var1 == 4114) {
                  if (this.mDragView != null) {
                     this.mDragView.setEnabled(false);
                  }

                  this.startToHideAnimation();
               }
            } else {
               if (this.mDragView != null) {
                  this.mDragView.setEnabled(true);
               }

               this.showHoverView();
               this.resetDragViewParams();
            }
         } else {
            this.startToHideAnimation();
            this.maliceOperation = true;
            this.handler.sendEmptyMessageDelayed(3, 300000L);
         }
      } else {
         if (this.mDragView != null) {
            this.mDragView.setEnabled(true);
         }

         if (this.gifIsFree) {
            this.loadLottieJson("hover_half");
         } else {
            this.loadLottieJson("hover_half_bubble");
         }
      }

      this.resetPositionX();
      return this;
   }

   private fun hideBubbleView() {
      this.gifIsFree = true;
      if (!this.isBookOrMoviePlaying) {
         if (this.ivHover != null) {
            ViewKt.visible(this.ivHover);
         }

         if (TPSKVExtKt.isHoverViewFirstLoad(TPSKV.INSTANCE, TPSKV.INSTANCE.getStudentId()) && this.gifIsFree) {
            this.loadLottieJson("hover_first");
         } else {
            this.loadLottieJson("hover_normal");
         }
      }

      this.resetDragViewParams();
   }

   @SuppressLint(["InflateParams"])
   private fun inflateLocalXml() {
      this.addView(LayoutInflater.from(this.mContext).inflate(R.layout.view_hover_view, null));
   }

   private fun initObservers() {
      var var1: Context = this.mContext;
      Objects.requireNonNull(this.mContext, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
      var var2: AppCompatActivity = var1 as AppCompatActivity;
      var var3: LDBus = LDBus.INSTANCE;
      LDBus.INSTANCE.multiObservers(var2, "hover_event_key_start_scroll", new Function1<Object, Unit>(this) {
         final HoverView this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull Object var1) {
            Intrinsics.g(var1, "it");
            HoverView.access$setIsBookOrMovieScroll(this.this$0, true);
         }
      });
      var3.multiObservers(var2, "hover_event_key_stop_scroll", new Function1<Object, Unit>(this) {
         final HoverView this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull Object var1) {
            Intrinsics.g(var1, "it");
            HoverView.access$setIsBookOrMovieScroll(this.this$0, false);
         }
      });
      var3.multiObservers(var2, "hover_event_key_player", new Function1<Object, Unit>(this) {
         final HoverView this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull Object var1) {
            Intrinsics.g(var1, "it");
            HoverView.access$setIsBookOrMoviePlaying(this.this$0, true);
         }
      });
      var3.multiObservers(var2, "hover_event_key_stop", new Function1<Object, Unit>(this) {
         final HoverView this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull Object var1) {
            Intrinsics.g(var1, "it");
            HoverView.access$setIsBookOrMoviePlaying(this.this$0, false);
         }
      });
      var3.multiObservers(var2, "hover_event_key_resident_entrance", new Function1<Object, Unit>(this) {
         final HoverView this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull Object var1) {
            Intrinsics.g(var1, "it");
            HoverView.access$setTodayIsClicked(this.this$0);
         }
      });
      var3.multiObservers(var2, "hover_event_key_change_tab", new Function1<Object, Unit>(this) {
         final HoverView this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@Nullable Object var1) {
            HoverView.access$setBookOrMoviePlaying$p(this.this$0, false);
            HoverView.access$setBookOrMovieScroll$p(this.this$0, false);
            if (var1 != null && !TextUtils.isEmpty(var1.toString())) {
               var1 = var1.toString();
               switch (var1.hashCode()) {
                  case -232385113:
                     if (!var1.equals("hover_event_key_clicked_tab_1")) {
                        return;
                     }
                     break;
                  case -232385112:
                     if (!var1.equals("hover_event_key_clicked_tab_2")) {
                        return;
                     }
                     break;
                  case -232385110:
                     if (var1.equals("hover_event_key_clicked_tab_4")) {
                        HoverView.access$setTabClickedChangeHoverViewVisible(this.this$0, false);
                     }

                     return;
                  case 430010699:
                     if (var1.equals("hover_event_key_clicked_top_tab")) {
                        HoverView.access$setTabClickedChangeHoverViewVisible(this.this$0, true);
                     }

                     return;
                  default:
                     return;
               }

               HoverView.access$setTabClickedChangeHoverViewVisible(this.this$0, true);
            }
         }
      });
   }

   private fun loadLottieJson(jsonPath: String) {
      if (TextUtils.isEmpty(this.preJsonPath) || !Intrinsics.b(this.preJsonPath, var1)) {
         if (!Intrinsics.b(var1, "hover_first") && !Intrinsics.b(var1, "hover_normal")) {
            if (this.ivClose != null) {
               ViewKt.gone(this.ivClose);
            }
         } else if (this.ivClose != null) {
            ViewKt.visible(this.ivClose);
         }

         if (Intrinsics.b(var1, "hover_half")) {
            LDBus.INSTANCE.sendSpecial("hover_view_state_change_with_half", "");
         }

         if (this.ivHover != null) {
            this.ivHover.setImageAssetsFolder(null);
         }

         if (this.ivHover != null) {
            this.ivHover.setImageAssetDelegate(null);
         }

         LottieCompositionFactory.c(this.mContext);
         var var14: File = this.getContext().getExternalFilesDir(null);
         var var15: java.lang.String;
         if (var14 != null) {
            var15 = var14.getAbsolutePath();
         } else {
            var15 = null;
         }

         var var6: StringBuilder = new StringBuilder();
         var6.append(var15);
         var6.append("/hover/hover");
         var14 = new File(var6.toString());
         this.preJsonPath = var1;
         if (this.ivHover != null) {
            this.ivHover.setRepeatCount(-1);
         }

         if (var14.exists() && var14.isDirectory()) {
            var var3: Boolean;
            label77: {
               var var22: Array<java.lang.String> = var14.list();
               var3 = false;
               if (var22 != null) {
                  var var2: Boolean;
                  if (var22.length == 0) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  if (!var2) {
                     break label77;
                  }
               }

               var3 = true;
            }

            if (!var3) {
               var6 = new StringBuilder();
               var6.append(var14.getAbsolutePath());
               var6.append('/');
               var6.append(var1);
               var6.append(".json");
               var var24: File = new File(var6.toString());
               var var19: e = new e(var14);
               if (this.ivHover != null) {
                  this.ivHover.setImageAssetDelegate(var19);
               }

               try {
                  var10 = new FileInputStream(var24);
               } catch (FileNotFoundException var7) {
                  var7.printStackTrace();
                  var10 = null;
               }

               LottieCompositionFactory.i(var10, "").f(new d(this));
               return;
            }
         }

         if (this.ivHover != null) {
            this.ivHover.setImageAssetsFolder("hover/images/");
         }

         var var18: LottieAnimationView = this.ivHover;
         if (this.ivHover != null) {
            var var20: StringBuilder = new StringBuilder();
            var20.append("hover/");
            var20.append(var1);
            var20.append(".json");
            var18.setAnimation(var20.toString());
         }

         if (this.ivHover != null) {
            this.ivHover.q();
         }
      }
   }

   @JvmStatic
   fun `loadLottieJson$lambda-11`(var0: File, var1: LottieImageAsset): Bitmap {
      Intrinsics.g(var0, "$file");
      var var2: StringBuilder = new StringBuilder();
      var2.append(var0.getAbsolutePath());
      var2.append("/images/");
      var2.append(var1.b());
      return BitmapFactory.decodeFile(var2.toString());
   }

   @JvmStatic
   fun `loadLottieJson$lambda-12`(var0: HoverView, var1: LottieComposition) {
      Intrinsics.g(var0, "this$0");
      if (var0.ivHover != null) {
         var0.ivHover.setComposition(var1);
      }

      if (var0.ivHover != null) {
         var0.ivHover.q();
      }
   }

   private fun now(): Long {
      return System.currentTimeMillis();
   }

   @JvmStatic
   fun `onFinishInflate$lambda-8`(var0: HoverView, var1: View, var2: MotionEvent): Boolean {
      Intrinsics.g(var0, "this$0");
      var var3: Int;
      if (var2 != null) {
         var3 = var2.getAction();
      } else {
         var3 = null;
      }

      if (var3 != null && var3 == 0) {
         var0.moveDownTime = var0.now();
         var0.handler.removeMessages(1);
         if (var0.mDragView != null) {
            var0.mDragView.clearAnimation();
         }

         if (var0.mValueAnimator != null) {
            var0.mValueAnimator.cancel();
         }

         var0.resetDragViewParams();
      }

      return false;
   }

   private fun resetDragViewParams() {
      this.resetDragViewParams(0);
   }

   private fun resetDragViewParams(rightMargin: Int) {
      var var2: View = this.mDragView;
      if (this.mDragView != null) {
         var var3: LayoutParams = this.mDragView.getLayoutParams();
         Objects.requireNonNull(var3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
         var var4: android.widget.RelativeLayout.LayoutParams = var3 as android.widget.RelativeLayout.LayoutParams;
         (var3 as android.widget.RelativeLayout.LayoutParams).setMargins(0, 0, var1, 0);
         var2.setLayoutParams(var4);
      }
   }

   private fun resetPivotScale() {
      var var2: Boolean;
      if (this.getPivotX() == 0.0F) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (!var2) {
         if (this.getScaleX() == 1.0F) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            this.setPivotX(0.0F);
            this.setPivotY(0.0F);
            this.setScaleX(1.0F);
            this.setScaleY(1.0F);
         }
      }
   }

   private fun resetPositionX() {
      this.mAutoBackOriginPos.x = this.getHoverViewPointX();
      this.mLastX = (float)this.mAutoBackOriginPos.x;
      var var1: Boolean;
      if (this.mLastY == -1.0F) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         this.mLastY = (float)this.getHoverViewPointY();
      }
   }

   private fun restorePosition() {
      var var9: View = this.mDragView;
      Intrinsics.d(this.mDragView);
      var var16: LayoutParams = var9.getLayoutParams();
      Objects.requireNonNull(var16, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
      var var5: Int = (var16 as android.widget.RelativeLayout.LayoutParams).rightMargin;
      var var3: Boolean;
      if (this.mLastX == -1.0F) {
         var3 = 1;
      } else {
         var3 = 0;
      }

      if (var3) {
         if (this.mLastY == -1.0F) {
            var3 = (boolean)1;
         } else {
            var3 = (boolean)0;
         }

         if (var3) {
            var9 = this.mDragView;
            if (this.mDragView != null) {
               var var2: Float = (float)this.getMeasuredWidth() * this.mHoverInfo.getXPoint() - (float)var9.getMeasuredWidth();
               var var11: Float = var2;
               if (var2 <= 0.0F) {
                  var11 = 0.0F;
               }

               this.mLastX = var11;
               this.mLastY = (float)this.getMeasuredHeight() * this.mHoverInfo.getYPoint();
            }
         }
      }

      var var10: View = this.mDragView;
      if (this.mDragView != null) {
         var var7: Int = (int)this.mLastX;
         var var6: Int = (int)this.mLastY;
         var3 = (int)this.mLastX;
         Intrinsics.d(this.mDragView);
         var var15: Int = var10.getMeasuredWidth();
         var var8: Int = (int)this.mLastY;
         var9 = this.mDragView;
         Intrinsics.d(this.mDragView);
         var10.layout(var7 - var5, var6, var3 + var15 - var5, var8 + var9.getMeasuredHeight());
      }
   }

   private fun setIsBookOrMoviePlaying(isBookOrMoviePlayingFlag: Boolean) {
      this.isBookOrMoviePlaying = var1;
      this.handler.removeMessages(1);
      this.showHoverView();
      if (this.isBookOrMoviePlaying) {
         this.handler.sendMessageDelayed(HoverViewHelper.INSTANCE.getMessage(4114), 2000L);
      }
   }

   private fun setIsBookOrMovieScroll(isBookOrMovieScrollFlag: Boolean) {
      this.isBookOrMovieScroll = var1;
      if (!this.isBookOrMoviePlaying) {
         if (this.mDragView != null) {
            this.mDragView.setEnabled(true);
         }

         this.gifIsFree = true;
      }

      this.showHoverView();
   }

   private fun setTabClickedChangeHoverViewVisible(tabClickedFlag: Boolean) {
      this.hoverViewVisible = var1;
      this.showHoverView();
   }

   private fun setTodayIsClicked() {
      this.maliceOperation = false;
      this.gifIsFree = true;
      TPSKVExtKt.isClickedHoverView(TPSKV.INSTANCE, TPSKV.INSTANCE.getStudentId());
      if (this.isHalfHiding) {
         this.loadLottieJson("hover_half");
      } else {
         this.loadLottieJson("hover_normal");
      }
   }

   @JvmStatic
   fun `showHoverView$lambda-1$lambda-0`(var0: LottieAnimationView, var1: HoverView) {
      Intrinsics.g(var0, "$it");
      Intrinsics.g(var1, "this$0");
      ViewKt.gone(var0);
      if (var1.ivClose != null) {
         ViewKt.gone(var1.ivClose);
      }
   }

   private fun startToHideAnimation() {
      var var1: ValueAnimator = ValueAnimator.ofInt(new int[]{1, 50});
      this.mValueAnimator = var1;
      if (var1 != null) {
         var1.setDuration(1000L);
      }

      if (this.mValueAnimator != null) {
         this.mValueAnimator.addUpdateListener(new a(this));
      }

      if (this.mValueAnimator != null) {
         this.mValueAnimator.start();
      }
   }

   @JvmStatic
   fun `startToHideAnimation$lambda-3`(var0: HoverView, var1: ValueAnimator) {
      Intrinsics.g(var0, "this$0");
      var var5: Any = var1.getAnimatedValue();
      Objects.requireNonNull(var5, "null cannot be cast to non-null type kotlin.Int");
      var var4: Int = var5 as Integer;
      if (var0.mDragView != null) {
         if (!TextUtils.isEmpty(var0.preJsonPath) && !Intrinsics.b(var0.preJsonPath, "hover_hide")) {
            if (var0.mDragView != null) {
               var0.mDragView.clearAnimation();
            }

            if (var0.mValueAnimator != null) {
               var0.mValueAnimator.cancel();
            }

            var0.resetDragViewParams();
         } else {
            var0.resetDragViewParams((int)((float)0 - (float)var4 / 50.0F * (float)var0.drawViewWidth));
         }
      }
   }

   fun `_$_clearFindViewByIdCache`() {
      this._$_findViewCache.clear();
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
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

   public open fun computeScroll() {
      var var1: ViewDragHelper = this.mViewDragHelper;
      Intrinsics.d(this.mViewDragHelper);
      if (var1.n(true)) {
         this.invalidate();
      }
   }

   public fun initData(): HoverView {
      this.preJsonPath = "";
      if (this.ivHover != null) {
         this.ivHover.h();
      }

      this.loadLottieJson("hover_dragging");
      this.showHoverView();
      this.resetPivotScale();
      return this;
   }

   protected open fun onDetachedFromWindow() {
      this.gifIsFree = true;
      this.abortDrag = false;
      this.isDragging = false;
      this.isFirstDrag = true;
      this.firstOnLayout = true;
      this.maliceOperation = false;
      this.isBookOrMovieScroll = false;
      this.isBookOrMoviePlaying = false;
      this.isDraggingInterceptor = false;
      this.handler.removeMessages(1);
      this.handler.removeMessages(2);
      this.handler.removeMessages(3);
      this.handler.removeMessages(4);
      super.onDetachedFromWindow();
   }

   @SuppressLint(["ClickableViewAccessibility"])
   protected open fun onFinishInflate() {
      super.onFinishInflate();
      this.mDragView = this.findViewById(R.id.ll_root);
      this.ivHover = this.findViewById(R.id.iv_hover) as LottieAnimationView;
      this.ivClose = this.findViewById(R.id.iv_close) as ImageView;
      this.showHoverView();
      if (this.mDragView != null) {
         ViewKt.clickDelay$default(this.mDragView, new Function1<View, Unit>(this) {
            final HoverView this$0;

            {
               super(1);
               this.this$0 = var1;
            }

            public final void invoke(@NotNull View var1) {
               Intrinsics.g(var1, "it");
               HoverView.access$setMaliceOperation$p(this.this$0, false);
               HoverView.access$setGifIsFree$p(this.this$0, true);
               TPSKVExtKt.isClickedHoverView(TPSKV.INSTANCE, TPSKV.INSTANCE.getStudentId());
               var var3: OnHoverViewClickListener = HoverView.access$getListener$p(this.this$0);
               if (var3 != null) {
                  var3.onClicked(var1);
               }

               if (HoverView.access$isHalfHiding$p(this.this$0)) {
                  HoverView.access$loadLottieJson(this.this$0, "hover_half");
               } else {
                  HoverView.access$loadLottieJson(this.this$0, "hover_normal");
               }
            }
         }, 0, 0, false, 14, null);
      }

      if (this.ivClose != null) {
         ViewKt.clickDelay$default(this.ivClose, new Function1<ImageView, Unit>(this) {
            final HoverView this$0;

            {
               super(1);
               this.this$0 = var1;
            }

            public final void invoke(@NotNull ImageView var1) {
               Intrinsics.g(var1, "it");
               var var2: OnHoverViewCloseClickListener = HoverView.access$getCloseListener$p(this.this$0);
               if (var2 != null) {
                  var2.onClicked(var1);
               }
            }
         }, 0, 0, false, 14, null);
      }

      if (this.mDragView != null) {
         this.mDragView.setOnTouchListener(new b(this));
      }
   }

   public open fun onInterceptTouchEvent(event: MotionEvent?): Boolean {
      var var5: View;
      try {
         var5 = this.mDragView;
      } catch (IllegalArgumentException var13) {
         return false;
      }

      var var2: Boolean;
      label77: {
         label76: {
            if (var5 != null) {
               try {
                  if (!var5.isEnabled()) {
                     break label76;
                  }
               } catch (IllegalArgumentException var12) {
                  return false;
               }
            }

            var2 = false;
            break label77;
         }

         var2 = true;
      }

      if (var2) {
         try {
            var15 = this.mViewDragHelper;
         } catch (IllegalArgumentException var11) {
            return false;
         }

         if (var15 != null) {
            try {
               var15.a();
            } catch (IllegalArgumentException var10) {
               return false;
            }
         }
      }

      label61: {
         label60: {
            if (var1 != null) {
               try {
                  if (var1.getAction() == 0) {
                     break label60;
                  }
               } catch (IllegalArgumentException var9) {
                  return false;
               }
            }

            var2 = false;
            break label61;
         }

         var2 = true;
      }

      label52:
      if (var2) {
         try {
            if (!HoverViewHelper.INSTANCE.fastDrag()) {
               break label52;
            }

            var16 = this.mViewDragHelper;
         } catch (IllegalArgumentException var8) {
            return false;
         }

         if (var16 != null) {
            try {
               var16.a();
            } catch (IllegalArgumentException var7) {
               return false;
            }
         }
      }

      try {
         var var17: ViewDragHelper = this.mViewDragHelper;
         Intrinsics.d(this.mViewDragHelper);
         Intrinsics.d(var1);
         return var17.R(var1);
      } catch (IllegalArgumentException var6) {
         return false;
      }
   }

   protected open fun onLayout(changed: Boolean, l: Int, t: Int, r: Int, b: Int) {
      super.onLayout(var1, var2, var3, var4, var5);
      if (var1 && !HoverViewHelper.INSTANCE.getScreenPortrait()) {
         this.firstOnLayout = true;
         this.mLastX = -1.0F;
         this.mLastY = -1.0F;
      }

      if (this.firstOnLayout) {
         var var6: View = this.mDragView;
         if (this.mDragView != null) {
            this.mAutoBackOriginPos.x = this.mDragView.getLeft();
            this.mAutoBackOriginPos.y = var6.getTop();
         }

         this.firstOnLayout = false;
      }

      this.restorePosition();
   }

   @SuppressLint(["ClickableViewAccessibility"])
   public open fun onTouchEvent(event: MotionEvent?): Boolean {
      if (var1 != null) {
         var var2: Int;
         try {
            var2 = var1.getAction();
         } catch (IllegalArgumentException var16) {
            return false;
         }

         var var3: Boolean = true;
         if (var2 != 1) {
            if (var2 == 2) {
               try {
                  if (!this.isDragging) {
                     this.isDragging = true;
                     this.loadLottieJson("hover_dragging");
                     if (HoverViewHelper.INSTANCE.queryHistoryIsMalice(this.now())) {
                        this.isDraggingInterceptor = true;
                        this.checkMoveState();
                     }
                  }
               } catch (IllegalArgumentException var12) {
                  return false;
               }

               try {
                  if (!this.abortDrag && this.now() - this.moveDownTime > 10000L) {
                     this.abortDrag = true;
                     this.moveDownTime = this.now();
                     this.checkMoveState();
                  }
               } catch (IllegalArgumentException var15) {
                  return false;
               }
            }
         } else {
            label122: {
               var var4: Boolean;
               label123: {
                  try {
                     if (!this.abortDrag && !this.isDraggingInterceptor) {
                        this.handler.removeMessages(1);
                        var4 = this.isHalfHiding;
                        break label123;
                     }
                  } catch (IllegalArgumentException var14) {
                     return false;
                  }

                  var var5: View;
                  try {
                     if (this.maliceOperationCount != 1 || this.gifIsFree) {
                        break label122;
                     }

                     var5 = this.mDragView;
                  } catch (IllegalArgumentException var13) {
                     return false;
                  }

                  if (var5 != null) {
                     try {
                        var5.setEnabled(true);
                     } catch (IllegalArgumentException var10) {
                        return false;
                     }
                  }

                  try {
                     this.showHoverView();
                     break label122;
                  } catch (IllegalArgumentException var9) {
                     return false;
                  }
               }

               var var17: Short;
               if (var4) {
                  var17 = 4104;
               } else {
                  var17 = 4100;
               }

               if (var4) {
                  var3 = false;
               }

               try {
                  this.isHalfHiding = var3;
                  this.handler.sendMessage(HoverViewHelper.INSTANCE.getMessage(var17));
               } catch (IllegalArgumentException var11) {
                  return false;
               }
            }

            try {
               this.abortDrag = false;
               this.isDragging = false;
               this.isDraggingInterceptor = false;
            } catch (IllegalArgumentException var8) {
               return false;
            }
         }

         var var19: ViewDragHelper;
         try {
            var19 = this.mViewDragHelper;
         } catch (IllegalArgumentException var7) {
            return false;
         }

         if (var19 != null) {
            try {
               var19.H(var1);
            } catch (IllegalArgumentException var6) {
            }
         }
      }

      return false;
   }

   public fun setOnHoverViewClickListener(mOnHoverViewClickListener: OnHoverViewClickListener?) {
      this.listener = var1;
   }

   public fun setOnHoverViewCloseClickListener(mOnHoverViewCloseClickListener: OnHoverViewCloseClickListener?) {
      this.closeListener = var1;
   }

   public fun showHoverView(): HoverView {
      var var1: Boolean = true;
      if (this.mDragView != null) {
         this.mDragView.setEnabled(true);
      }

      if (this.ivHover != null) {
         label83: {
            if (this.hoverViewVisible) {
               if (this.isBookOrMoviePlaying) {
                  this.loadLottieJson("hover_hide");
               } else {
                  if (TPSKVExtKt.isHoverViewFirstLoad(TPSKV.INSTANCE, TPSKV.INSTANCE.getStudentId()) && this.gifIsFree && !this.isBookOrMovieScroll) {
                     if (this.isHalfHiding) {
                        this.loadLottieJson("hover_half");
                     } else {
                        this.loadLottieJson("hover_first");
                     }
                     break label83;
                  }

                  if (!this.maliceOperation) {
                     if (!this.gifIsFree) {
                        this.loadLottieJson("hover_half_bubble");
                     } else if (this.isBookOrMovieScroll) {
                        this.loadLottieJson("hover_half");
                     } else if (this.isHalfHiding) {
                        this.loadLottieJson("hover_half");
                     } else {
                        this.loadLottieJson("hover_normal");
                     }
                     break label83;
                  }

                  if (this.mDragView != null) {
                     this.mDragView.setEnabled(false);
                  }

                  if (this.moveDownTime != 0L && this.now() - this.moveDownTime > 300000L) {
                     if (this.isHalfHiding) {
                        this.loadLottieJson("hover_half");
                     } else {
                        this.loadLottieJson("hover_normal");
                     }

                     this.maliceOperation = false;
                     break label83;
                  }

                  this.loadLottieJson("hover_hide");
               }
            }

            var1 = false;
         }

         if (var1 && !this.isBookOrMoviePlaying) {
            ViewKt.visible(this.ivHover);
            if (this.ivClose != null) {
               ViewKt.visible(this.ivClose);
            }

            this.resetDragViewParams();
         } else if (!this.hoverViewVisible) {
            ViewKt.gone(this.ivHover);
            if (this.ivClose != null) {
               ViewKt.gone(this.ivClose);
            }
         } else if (this.isBookOrMoviePlaying) {
            this.handler.removeMessages(4);
            if (this.mDragView != null) {
               this.mDragView.setEnabled(false);
            }

            this.handler.sendEmptyMessageDelayed(4, 3000L);
         } else {
            this.ivHover.postDelayed(new c(this.ivHover, this), 3000L);
         }
      }

      this.resetPositionX();
      return this;
   }
}

package com.tpln.core.utils.animator

import android.animation.Animator
import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.view.View
import kotlin.jvm.internal.Intrinsics

class AnimationUtil {
   public fun alpha(view: View, from: Float, to: Float, durationTime: Long, repeatCounts: Int): ObjectAnimator {
      Intrinsics.g(var1, "view");
      var var7: ObjectAnimator = ObjectAnimator.ofFloat(var1, "alpha", new float[]{var2, var3});
      var7.setDuration(var4);
      var7.setRepeatCount(var6);
      var7.start();
      Intrinsics.f(var7, "ofFloat(view, \"alpha\", f…nts\n        start()\n    }");
      return var7;
   }

   public fun rotation(view: View, from: Float, to: Float, durationTime: Long, repeatCounts: Int): ObjectAnimator {
      Intrinsics.g(var1, "view");
      var var7: ObjectAnimator = ObjectAnimator.ofFloat(var1, "rotation", new float[]{var2, var3});
      var7.setDuration(var4);
      var7.setRepeatCount(var6);
      var7.start();
      Intrinsics.f(var7, "ofFloat(view, \"rotation\"…        start()\n        }");
      return var7;
   }

   public fun scaleX(view: View, from: Float, to: Float, durationTime: Long, repeatCounts: Int): ObjectAnimator {
      Intrinsics.g(var1, "view");
      var var7: ObjectAnimator = ObjectAnimator.ofFloat(var1, "scaleX", new float[]{var2, var3});
      var7.setDuration(var4);
      var7.setRepeatCount(var6);
      var7.start();
      Intrinsics.f(var7, "ofFloat(view, \"scaleX\", …nts\n        start()\n    }");
      return var7;
   }

   public fun shake(view: View, durationTime: Long, repeatCounts: Int): AnimatorSet {
      Intrinsics.g(var1, "view");
      var var5: AnimatorSet = new AnimatorSet();
      var var6: ObjectAnimator = ObjectAnimator.ofFloat(var1, "rotation", new float[]{0.0F, 90.0F, 0.0F});
      var6.setRepeatCount(var4);
      var var7: ObjectAnimator = ObjectAnimator.ofFloat(var1, "scaleX", new float[]{1.0F, 0.5F, 1.0F});
      var7.setRepeatCount(var4);
      var5.playTogether(new Animator[]{var6, var7});
      var5.setDuration(var2);
      var5.start();
      return var5;
   }

   public fun translationX(view: View, from: Float, to: Float, durationTime: Long, repeatCounts: Int): ObjectAnimator {
      Intrinsics.g(var1, "view");
      var var7: ObjectAnimator = ObjectAnimator.ofFloat(var1, "translationX", new float[]{var2, var3});
      var7.setDuration(var4);
      var7.setRepeatCount(var6);
      var7.start();
      Intrinsics.f(var7, "ofFloat(view, \"translati…nts\n        start()\n    }");
      return var7;
   }
}

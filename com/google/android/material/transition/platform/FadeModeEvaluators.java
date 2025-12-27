package com.google.android.material.transition.platform;

import androidx.annotation.RequiresApi;

@RequiresApi(21)
class FadeModeEvaluators {
   private static final FadeModeEvaluator CROSS = new FadeModeEvaluator() {
      @Override
      public FadeModeResult evaluate(float var1, float var2, float var3, float var4) {
         return FadeModeResult.startOnTop(TransitionUtils.lerp(255, 0, var2, var3, var1), TransitionUtils.lerp(0, 255, var2, var3, var1));
      }
   };
   private static final FadeModeEvaluator IN = new FadeModeEvaluator() {
      @Override
      public FadeModeResult evaluate(float var1, float var2, float var3, float var4) {
         return FadeModeResult.endOnTop(255, TransitionUtils.lerp(0, 255, var2, var3, var1));
      }
   };
   private static final FadeModeEvaluator OUT = new FadeModeEvaluator() {
      @Override
      public FadeModeResult evaluate(float var1, float var2, float var3, float var4) {
         return FadeModeResult.startOnTop(TransitionUtils.lerp(255, 0, var2, var3, var1), 255);
      }
   };
   private static final FadeModeEvaluator THROUGH = new FadeModeEvaluator() {
      @Override
      public FadeModeResult evaluate(float var1, float var2, float var3, float var4) {
         var4 = (var3 - var2) * var4 + var2;
         return FadeModeResult.startOnTop(TransitionUtils.lerp(255, 0, var2, var4, var1), TransitionUtils.lerp(0, 255, var4, var3, var1));
      }
   };

   private FadeModeEvaluators() {
   }

   static FadeModeEvaluator get(int var0, boolean var1) {
      if (var0 != 0) {
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 == 3) {
                  return THROUGH;
               } else {
                  StringBuilder var4 = new StringBuilder();
                  var4.append("Invalid fade mode: ");
                  var4.append(var0);
                  throw new IllegalArgumentException(var4.toString());
               }
            } else {
               return CROSS;
            }
         } else {
            FadeModeEvaluator var3;
            if (var1) {
               var3 = OUT;
            } else {
               var3 = IN;
            }

            return var3;
         }
      } else {
         FadeModeEvaluator var2;
         if (var1) {
            var2 = IN;
         } else {
            var2 = OUT;
         }

         return var2;
      }
   }
}

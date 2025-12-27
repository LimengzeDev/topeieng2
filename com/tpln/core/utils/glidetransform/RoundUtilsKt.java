package com.tpln.core.utils.glidetransform

import com.tpln.core.utils.glidetransform.GlideRoundedCornersTransform.CornerType

public fun directionToCornerType(direction: RoundDirection): CornerType {
   return null;
}

@JvmSynthetic
// $VF: Class flags could not be determined
internal class WhenMappings {
   @JvmStatic
   public int[] $EnumSwitchMapping$0;

   @JvmStatic
   fun {
      var var0: IntArray = new int[RoundDirection.values().length];
      var0[RoundDirection.LEFT.ordinal()] = 1;
      var0[RoundDirection.TOP.ordinal()] = 2;
      var0[RoundDirection.RIGHT.ordinal()] = 3;
      var0[RoundDirection.BOTTOM.ordinal()] = 4;
      var0[RoundDirection.TOP_LEFT.ordinal()] = 5;
      var0[RoundDirection.TOP_RIGHT.ordinal()] = 6;
      var0[RoundDirection.BOTTOM_LEFT.ordinal()] = 7;
      var0[RoundDirection.BOTTOM_RIGHT.ordinal()] = 8;
      var0[RoundDirection.TOP_LEFT_BOTTOM_RIGHT.ordinal()] = 9;
      var0[RoundDirection.TOP_RIGHT_BOTTOM_LEFT.ordinal()] = 10;
      var0[RoundDirection.TOP_LEFT_TOP_RIGHT_BOTTOM_RIGHT.ordinal()] = 11;
      var0[RoundDirection.TOP_RIGHT_BOTTOM_RIGHT_BOTTOM_LEFT.ordinal()] = 12;
      $EnumSwitchMapping$0 = var0;
   }
}

package com.tpln.deepread.question.circlebar

class ColorPickGradient {
   @JvmStatic
   public ColorPickGradient.Companion Companion = new ColorPickGradient.Companion(null);
   @JvmStatic
   private int[] PICKCOLORBAR_COLORS = new int[]{-2162688, -56798, -35721, -143305, -6890962};
   @JvmStatic
   private float[] PICKCOLORBAR_POSITIONS = new float[]{0.0F, 0.25F, 0.5F, 0.75F, 1.0F};

   private final var mColorArr: IntArray
   private final val mColorPosition: FloatArray



   public fun getAreaRadio(radio: Float, startPosition: Float, endPosition: Float): Float {
      return 0.0F;
   }

   public fun getColor(radio: Float): Int {
      return 0;
   }

   public fun getColorFrom(startColor: Int, endColor: Int, radio: Float): Int {
      return 0;
   }

   companion object Companion private constructor() {
      public final val PICKCOLORBAR_COLORS: IntArray
      public final val PICKCOLORBAR_POSITIONS: FloatArray

   }
}

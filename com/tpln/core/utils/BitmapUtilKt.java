package com.tpln.core.utils

import android.annotation.SuppressLint
import android.graphics.Bitmap
import android.graphics.BitmapFactory.Options
import android.widget.ImageView

private fun calculateInSampleSize(options: Options, reqWidth: Int, reqHeight: Int): Int {
   return 0;
}

public fun createQRImage(url: String?, ivQrcode: ImageView) {
}

public fun decodeSampledBitmapFromFile(pathName: String?, reqWidth: Int, reqHeight: Int): Bitmap? {
   return null;
}

@SuppressLint(["UseCompatLoadingForDrawables"])
public fun getBitmap(vectorDrawableId: Int): Bitmap? {
   return null;
}

public fun rotateImageView(bitmap: Bitmap, angle: Int): Bitmap? {
   return null;
}

public fun saveImage(bitmap: Bitmap, path: String?): String {
   return null;
}

public fun zoomBitmap(bm: Bitmap, reqWidth: Int, reqHeight: Int): Bitmap? {
   return null;
}


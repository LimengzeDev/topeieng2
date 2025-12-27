package com.tpln.core.utils.libffmpeg

import android.media.MediaCodec
import android.media.MediaCodec.BufferInfo
import androidx.annotation.RequiresApi
import java.io.ByteArrayOutputStream
import java.nio.ByteBuffer

@RequiresApi(21)
class AacEncode {
   private ByteBuffer[] inputBuffers;
   private ByteBuffer[] outputBuffers;

   public final var bufferInfo: BufferInfo
      internal set
   public final var inputBuffers: Array<ByteBuffer>?
      internal set
   private final var mediaCodec: MediaCodec?
   private final val mediaType: String
   public final var outputBuffers: Array<ByteBuffer>?
      internal set
   public final var outputStream: ByteArrayOutputStream
      internal set
   public final var presentationTimeUs: Long
      internal set


   private fun addADTStoPacket(packet: ByteArray, packetLen: Int) {
   }

   private fun computePresentationTime(frameIndex: Long): Long {
      return 0L;
   }

   public fun close() {
   }

   @Throws(java/lang/Exception::class)
   public fun offerEncoder(input: ByteArray): ByteArray {
      return null;
   }
}

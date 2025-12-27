package com.xs.record;

import android.media.AudioRecord;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.thread.CancelableCountDownLatch;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PcmToWavUtil {
    private static PcmToWavUtil mInstance;
    private int mBufferSize;
    private int mChannel = 16;
    private int mEncoding = 2;
    private ExecutorService mExecutorService;
    private int mSampleRate = 16000;

    public interface AudioCreateCallBack {
        void audioCreate();
    }

    private PcmToWavUtil(int i, int i2, int i3) {
        this.mSampleRate = i;
        this.mChannel = i2;
        this.mEncoding = i3;
        this.mBufferSize = AudioRecord.getMinBufferSize(i, i2, i3);
    }

    private PcmToWavUtil(int i) {
        this.mBufferSize = i;
        this.mExecutorService = Executors.newSingleThreadExecutor();
        this.mBufferSize = AudioRecord.getMinBufferSize(this.mSampleRate, this.mChannel, this.mEncoding);
    }

    public static final PcmToWavUtil inStance(int i) {
        if (mInstance == null) {
            synchronized (PcmToWavUtil.class) {
                if (mInstance == null) {
                    mInstance = new CancelableCountDownLatch(i);
                }
            }
        }
        return mInstance;
    }

    public void pcmToWav(final String str, final String str2, final AudioCreateCallBack audioCreateCallBack) {
        this.mExecutorService.submit(new Runnable() {
            public void run() {
                try {
                    AudioFormatConvertUtil.pcmToWav(new UniqueKeyTreeMap(str), new UniqueKeyTreeMap(str2), true);
                    AudioCreateCallBack audioCreateCallBack = audioCreateCallBack;
                    if (audioCreateCallBack != null) {
                        audioCreateCallBack.audioCreate();
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public static final PcmToWavUtil newInStance(int i) {
        return new CancelableCountDownLatch(i);
    }

    @Deprecated
    private void writeWaveFileHeader(FileOutputStream fileOutputStream, long j, long j2, long j3, int i, long j4) throws IOException {
        fileOutputStream.write(new byte[]{(byte) 82, (byte) 73, (byte) 70, (byte) 70, (byte) ((int) (j2 & 255)), (byte) ((int) ((j2 >> 8) & 255)), (byte) ((int) ((j2 >> 16) & 255)), (byte) ((int) ((j2 >> 24) & 255)), (byte) 87, (byte) 65, (byte) 86, (byte) 69, (byte) 102, (byte) 109, (byte) 116, (byte) 32, (byte) 16, (byte) 0, (byte) 0, (byte) 0, (byte) 1, (byte) 0, (byte) i, (byte) 0, (byte) ((int) (j3 & 255)), (byte) ((int) ((j3 >> 8) & 255)), (byte) ((int) ((j3 >> 16) & 255)), (byte) ((int) ((j3 >> 24) & 255)), (byte) ((int) (j4 & 255)), (byte) ((int) ((j4 >> 8) & 255)), (byte) ((int) ((j4 >> 16) & 255)), (byte) ((int) ((j4 >> 24) & 255)), (byte) 4, (byte) 0, (byte) 16, (byte) 0, (byte) 100, (byte) 97, (byte) 116, (byte) 97, (byte) ((int) (j & 255)), (byte) ((int) ((j >> 8) & 255)), (byte) ((int) ((j >> 16) & 255)), (byte) ((int) ((j >> 24) & 255))}, 0, 44);
    }
}
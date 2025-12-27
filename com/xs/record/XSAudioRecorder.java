package com.xs.record;

import android.media.AudioRecord;
import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.replugin.ext.parser.ApkParser;
import com.xs.record.PcmToWavUtil.AudioCreateCallBack;
import com.xs.utils.LocalLog;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

public class XSAudioRecorder {
    public static final int AUDIO_TYPE_ELSE = -1;
    public static final int AUDIO_TYPE_MP3 = 2;
    public static final int AUDIO_TYPE_PCM = 0;
    public static final int AUDIO_TYPE_WAV = 1;
    static final int DEFAULT_BUFFER_SIZE = 2048;
    static final int DEFAULT_SAMPLE_RATE = 16000;
    static final int FLAG_RECORDER_CANCEL = 102;
    static final int FLAG_RECORDER_CANCEL_QUIET = 104;
    static final int FLAG_RECORDER_EXCEPTION = 103;
    static final int FLAG_RECORDER_NORMAL = 0;
    static final int FLAG_RECORDER_NULL = 99;
    static final int FLAG_RECORDER_PLAYER = 100;
    static final int FLAG_RECORDER_STOP = 101;
    private static final String TAG = "XSAudioRecorder";
    private volatile int mCurrentFlag;
    private ExecutorService mExecutorService;
    private final AtomicBoolean mIsRecording;

    public interface OnAudioDataCallback {
        void onAudioCreate(String str);

        @WorkerThread
        void onAudioData(byte[] bArr, int i);

        void onBeginRecorder();

        void onCancel();

        void onCancelQuiet();

        void onError(int i, String str);

        void onRecordStop();
    }

    private class AudioRecordRunnable implements Runnable {
        private int audioFormat;
        private int bufferSizeInBytes;
        private int byteBufferSize;
        private int channelConfig;
        private final OnAudioDataCallback mAudioDataCallback;
        private final int mAudioFormat;
        private AudioRecord mAudioRecord;
        private int mAudioType;
        private final byte[] mByteBuffer;
        private final int mByteBufferSize;
        private boolean mEvalStability;
        private FileOutputStream mOutputStream;
        private String mPcmPath;
        private PcmToWavUtil mPcmToWavUtil;
        private String mSavePath;
        private final short[] mShortBuffer;
        private final int mShortBufferSize;
        private int minBufferSize;
        private byte[] muteByte;
        private int sampleRate;

        public void run() {
            String str = "convert: ";
            String str2 = "pcmToWav:   stop";
            Process.setThreadPriority(-19);
            String str3 = XSAudioRecorder.TAG;
            LocalLog.e(str3, "start:   start");
            if (this.mAudioRecord.getState() == 1) {
                try {
                    this.mAudioRecord.startRecording();
                    this.mAudioDataCallback.onBeginRecorder();
                    int i = 3200;
                    while (i > 0) {
                        byte[] bArr = this.mByteBuffer;
                        int read = this.mAudioRecord.read(bArr, 0, bArr.length < i ? bArr.length : i);
                        if (read <= 0) {
                            break;
                        }
                        i -= read;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("discard: ");
                        stringBuilder.append(read);
                        LocalLog.w(str3, stringBuilder.toString());
                    }
                    StringBuilder stringBuilder2;
                    try {
                        int length;
                        if (this.mEvalStability) {
                            byte[] bArr2 = this.muteByte;
                            length = bArr2.length;
                            this.mAudioDataCallback.onAudioData(bArr2, length);
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("writing mute:   ");
                            stringBuilder2.append(this.muteByte);
                            stringBuilder2.append("  ,length: ");
                            stringBuilder2.append(length);
                            LocalLog.w(str3, stringBuilder2.toString());
                        }
                        while (XSAudioRecorder.this.mIsRecording.get()) {
                            if (this.mAudioFormat != 2) {
                                i = this.mAudioRecord.read(this.mByteBuffer, 0, this.mByteBufferSize);
                                if (i <= 0) {
                                    onError(i);
                                    break;
                                }
                                this.mAudioDataCallback.onAudioData(this.mByteBuffer, i);
                                try {
                                    this.mOutputStream.write(this.mByteBuffer, 0, i);
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            } else {
                                length = this.mAudioRecord.read(this.mShortBuffer, 0, this.mShortBufferSize);
                                if (length >= 0) {
                                    byte[] short2byte = short2byte(this.mShortBuffer, length, this.mByteBuffer);
                                    int i2 = length * 2;
                                    this.mAudioDataCallback.onAudioData(short2byte, i2);
                                    try {
                                        this.mOutputStream.write(short2byte, 0, i2);
                                    } catch (IOException e2) {
                                        e2.printStackTrace();
                                    }
                                    stringBuilder2 = new StringBuilder();
                                    stringBuilder2.append("writing:   ");
                                    stringBuilder2.append(short2byte);
                                    stringBuilder2.append("  ");
                                    stringBuilder2.append(i2);
                                    stringBuilder2.append("  >=0 ");
                                    stringBuilder2.append(length);
                                    LocalLog.w(str3, stringBuilder2.toString());
                                } else {
                                    stringBuilder2 = new StringBuilder();
                                    stringBuilder2.append("error:   ret :  ");
                                    stringBuilder2.append(length);
                                    LocalLog.w(str3, stringBuilder2.toString());
                                    if (length == -3) {
                                        continue;
                                    } else if (length != -2) {
                                        if (length == -6) {
                                            this.mAudioRecord = new AudioRecord(1, this.sampleRate, this.channelConfig, this.audioFormat, this.bufferSizeInBytes);
                                        }
                                        onError(length);
                                    }
                                }
                            }
                        }
                        try {
                            this.mOutputStream.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                        this.mAudioRecord.release();
                        this.mAudioRecord = null;
                        if (this.mPcmToWavUtil != null) {
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(str);
                            stringBuilder2.append(this.mSavePath);
                            LocalLog.w(str3, stringBuilder2.toString());
                            this.mPcmToWavUtil.pcmToWav(this.mPcmPath, this.mSavePath, new AudioCreateCallBack() {
                                public void audioCreate() {
                                    AudioRecordRunnable.this.mAudioDataCallback.onAudioCreate(AudioRecordRunnable.this.mSavePath);
                                }
                            });
                        }
                        LocalLog.w(str3, str2);
                        i = XSAudioRecorder.this.mCurrentFlag;
                        if (i != 101) {
                            if (i != 102) {
                                if (i != 104) {
                                    XSAudioRecorder.this.mCurrentFlag = 0;
                                }
                                this.mAudioDataCallback.onCancelQuiet();
                                XSAudioRecorder.this.mCurrentFlag = 0;
                            }
                            this.mAudioDataCallback.onCancel();
                            XSAudioRecorder.this.mCurrentFlag = 0;
                        }
                    } catch (Exception e32) {
                        e32.printStackTrace();
                        try {
                            this.mOutputStream.close();
                        } catch (Exception e322) {
                            e322.printStackTrace();
                        }
                        this.mAudioRecord.release();
                        this.mAudioRecord = null;
                        if (this.mPcmToWavUtil != null) {
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(str);
                            stringBuilder2.append(this.mSavePath);
                            LocalLog.w(str3, stringBuilder2.toString());
                            this.mPcmToWavUtil.pcmToWav(this.mPcmPath, this.mSavePath, /* anonymous class already generated */);
                        }
                        LocalLog.w(str3, str2);
                        i = XSAudioRecorder.this.mCurrentFlag;
                        if (i != 101) {
                            if (i != 102) {
                                if (i != 104) {
                                }
                            }
                        }
                    } catch (Throwable th) {
                        Throwable th2 = th;
                        try {
                            this.mOutputStream.close();
                        } catch (Exception e3222) {
                            e3222.printStackTrace();
                        }
                        this.mAudioRecord.release();
                        this.mAudioRecord = null;
                        if (this.mPcmToWavUtil != null) {
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(str);
                            stringBuilder2.append(this.mSavePath);
                            LocalLog.w(str3, stringBuilder2.toString());
                            this.mPcmToWavUtil.pcmToWav(this.mPcmPath, this.mSavePath, /* anonymous class already generated */);
                        }
                        LocalLog.w(str3, str2);
                        i = XSAudioRecorder.this.mCurrentFlag;
                        if (i == 101) {
                            this.mAudioDataCallback.onRecordStop();
                        } else if (i == 102) {
                            this.mAudioDataCallback.onCancel();
                        } else if (i == 104) {
                            this.mAudioDataCallback.onCancelQuiet();
                        }
                        XSAudioRecorder.this.mCurrentFlag = 0;
                    }
                    this.mAudioDataCallback.onRecordStop();
                    XSAudioRecorder.this.mCurrentFlag = 0;
                } catch (IllegalStateException e4) {
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("startRecording fail: ");
                    stringBuilder3.append(e4.getMessage());
                    LocalLog.w(str3, stringBuilder3.toString());
                    this.mAudioDataCallback.onError(-3, e4.getMessage());
                    return;
                }
            }
            LocalLog.e(str3, "over stop :   start");
        }

        AudioRecordRunnable(XSAudioRecorder xSAudioRecorder, int i, boolean z, byte[] bArr, String str, int i2, int i3, int i4, int i5, @NonNull int i6, OnAudioDataCallback onAudioDataCallback) {
            int i7 = i;
            String str2 = str;
            int i8 = i3;
            int i9 = i6;
            XSAudioRecorder.this = xSAudioRecorder;
            this.byteBufferSize = i7;
            this.mEvalStability = z;
            this.muteByte = bArr;
            int i10 = i4;
            this.sampleRate = i10;
            int i11 = i5;
            this.channelConfig = i11;
            this.audioFormat = i9;
            this.mAudioFormat = i9;
            int minBufferSize = AudioRecord.getMinBufferSize(i4, i5, i6);
            this.minBufferSize = minBufferSize;
            this.mByteBufferSize = i7;
            int i12 = i7 / 2;
            this.mShortBufferSize = i12;
            this.mByteBuffer = new byte[i7];
            this.mShortBuffer = new short[i12];
            this.bufferSizeInBytes = Math.max(minBufferSize, i);
            this.mAudioRecord = new AudioRecord(i2, i10, i11, i9, this.bufferSizeInBytes);
            this.mAudioDataCallback = onAudioDataCallback;
            try {
                String str3 = ".pcm";
                String str4 = ".wav";
                String str5 = ".mp3";
                String str6 = ".m";
                if (str2.endsWith(str3)) {
                    this.mPcmPath = str2;
                    str3 = str2.substring(0, str2.lastIndexOf(str3));
                } else {
                    StringBuilder stringBuilder;
                    if (str2.endsWith(str4)) {
                        i11 = str2.lastIndexOf(str4);
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str2.substring(0, i11));
                        stringBuilder.append(str3);
                        this.mPcmPath = stringBuilder.toString();
                    } else if (str2.endsWith(str5)) {
                        i11 = str2.lastIndexOf(str5);
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str2.substring(0, i11));
                        stringBuilder.append(str3);
                        this.mPcmPath = stringBuilder.toString();
                    } else if (str2.endsWith(str6)) {
                        i11 = str2.lastIndexOf(str6);
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str2.substring(0, i11));
                        stringBuilder.append(str3);
                        this.mPcmPath = stringBuilder.toString();
                    } else {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(str2);
                        stringBuilder2.append(str3);
                        this.mPcmPath = stringBuilder2.toString();
                    }
                    str3 = str2;
                }
                File uniqueKeyTreeMap = new UniqueKeyTreeMap(this.mPcmPath);
                File uniqueKeyTreeMap2;
                if (uniqueKeyTreeMap.exists()) {
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(uniqueKeyTreeMap.getAbsolutePath());
                    stringBuilder3.append(System.currentTimeMillis());
                    uniqueKeyTreeMap2 = new UniqueKeyTreeMap(stringBuilder3.toString());
                    uniqueKeyTreeMap.renameTo(uniqueKeyTreeMap2);
                    uniqueKeyTreeMap2.delete();
                } else {
                    uniqueKeyTreeMap2 = uniqueKeyTreeMap.getParentFile();
                    if (!uniqueKeyTreeMap2.exists()) {
                        uniqueKeyTreeMap2.mkdirs();
                    }
                }
                this.mOutputStream = new ApkParser(uniqueKeyTreeMap);
                this.mAudioType = i8;
                if (i8 == 1 || i8 == 2) {
                    this.mPcmToWavUtil = PcmToWavUtil.inStance(this.bufferSizeInBytes);
                    if (!(str3.endsWith(str4) || str3.endsWith(str5))) {
                        if (!str3.endsWith(str6)) {
                            i8 = this.mAudioType;
                            StringBuilder stringBuilder4;
                            if (i8 == 1) {
                                stringBuilder4 = new StringBuilder();
                                stringBuilder4.append(str3);
                                stringBuilder4.append(str4);
                                this.mSavePath = stringBuilder4.toString();
                                return;
                            } else if (i8 == 2) {
                                stringBuilder4 = new StringBuilder();
                                stringBuilder4.append(str3);
                                stringBuilder4.append(str5);
                                this.mSavePath = stringBuilder4.toString();
                                return;
                            } else {
                                return;
                            }
                        }
                    }
                    this.mSavePath = str3;
                }
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
        }

        @Deprecated
        AudioRecordRunnable(int i, int i2, int i3, int i4, @NonNull OnAudioDataCallback onAudioDataCallback) {
            this.mAudioFormat = i3;
            int minBufferSize = AudioRecord.getMinBufferSize(i, i2, i3);
            this.mByteBufferSize = i4;
            int i5 = i4 / 2;
            this.mShortBufferSize = i5;
            this.mByteBuffer = new byte[i4];
            this.mShortBuffer = new short[i5];
            this.mAudioRecord = new AudioRecord(1, i, i2, i3, Math.max(minBufferSize, i4));
            this.mAudioDataCallback = onAudioDataCallback;
        }

        private void onError(int i) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("onError <0 : ");
            stringBuilder.append(i);
            String stringBuilder2 = stringBuilder.toString();
            String str = XSAudioRecorder.TAG;
            LocalLog.w(str, stringBuilder2);
            XSAudioRecorder.this.stop();
            stringBuilder2 = "表示不恰当的方法导致的失败";
            if (i == -3) {
                LocalLog.w(str, "record fail: ERROR_INVALID_OPERATION");
                this.mAudioDataCallback.onError(i, stringBuilder2);
            } else if (i == -2) {
                LocalLog.w(str, "record fail: ERROR_BAD_VALUE");
                this.mAudioDataCallback.onError(i, stringBuilder2);
            }
        }

        private byte[] short2byte(short[] sArr, int i, byte[] bArr) {
            if (i > sArr.length || i * 2 > bArr.length) {
                LocalLog.w(XSAudioRecorder.TAG, "short2byte: too long short data array");
            }
            for (int i2 = 0; i2 < i; i2++) {
                int i3 = i2 * 2;
                bArr[i3] = (byte) (sArr[i2] & 255);
                bArr[i3 + 1] = (byte) (sArr[i2] >> 8);
            }
            return bArr;
        }
    }

    private static final class Instance {
        private static final XSAudioRecorder INSTANCE = new XSAudioRecorder();

        private Instance() {
        }
    }

    public synchronized boolean start(int i, boolean z, byte[] bArr, String str, int i2, int i3, int i4, int i5, int i6, @NonNull OnAudioDataCallback onAudioDataCallback) {
        synchronized (this) {
            if (this.mIsRecording.get()) {
                stop();
            }
            if (this.mIsRecording.compareAndSet(false, true)) {
                this.mExecutorService.execute(new AudioRecordRunnable(this, i, z, bArr, str, i2, i3, i4, i5, i6, onAudioDataCallback));
                return true;
            }
            return false;
        }
    }

    private XSAudioRecorder() {
        this.mCurrentFlag = 0;
        this.mIsRecording = new AtomicBoolean(false);
        this.mExecutorService = Executors.newSingleThreadExecutor();
    }

    public synchronized void stop() {
        this.mCurrentFlag = 101;
        this.mIsRecording.compareAndSet(true, false);
    }

    public boolean cancel() {
        this.mCurrentFlag = 102;
        return this.mIsRecording.compareAndSet(true, false);
    }

    public void deleteSafe() {
        this.mCurrentFlag = 104;
    }

    public static XSAudioRecorder getInstance() {
        return _ARouter.mContext;
    }

    public boolean isRecording() {
        return this.mIsRecording.get();
    }

    public synchronized boolean start(long j, boolean z, byte[] bArr, String str, int i, int i2, @NonNull OnAudioDataCallback onAudioDataCallback) {
        return start((int) ((32000 * j) / 1000), z, bArr, str, i, i2, DEFAULT_SAMPLE_RATE, 16, 2, onAudioDataCallback);
    }

    public synchronized boolean stopRecord() {
        return this.mIsRecording.compareAndSet(true, false);
    }
}
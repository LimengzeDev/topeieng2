package com.xs.record;

import android.media.AudioTrack;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.facade.Postcard;
import com.xs.utils.LocalLog;
import java.io.RandomAccessFile;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

public final class StreamAudioPlayer {
    private static final int DEFAULT_BUFFER_SIZE = 2048;
    private static final int DEFAULT_SAMPLE_RATE = 16000;
    private static final String TAG = "StreamAudioPlayer";
    public AtomicBoolean mIsPlaying;
    private ExecutorService mPlayExecutorService;
    private PLAY_STATUS mPlay_Status;
    private AudioPlayCompeletedCallback mReplayCallBack;
    private String mReplayPath;

    public interface AudioPlayCompeletedCallback {
        @WorkerThread
        void onAudioPlayCompeleted();
    }

    private class AudioTrackRunnable implements Runnable {
        private byte[] buffer = null;
        private AudioPlayCompeletedCallback mAudioPlayCompletedCallback;
        private AudioTrack mAudioTrack;
        private String mPlayPath;
        private int minBufferSize;

        public void run() {
            String str = "startplayed fail: ";
            String str2 = StreamAudioPlayer.TAG;
            AudioTrack audioTrack = this.mAudioTrack;
            if (audioTrack != null && audioTrack.getState() == 1) {
                RandomAccessFile postcard;
                try {
                    postcard = new Postcard(this.mPlayPath, "r");
                } catch (Exception e) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(e.getMessage());
                    LocalLog.w(str2, stringBuilder.toString());
                    postcard = null;
                }
                try {
                    this.mAudioTrack.play();
                    LocalLog.w(str2, "startplayed");
                } catch (Exception e2) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(str);
                    stringBuilder2.append(e2.getMessage());
                    LocalLog.w(str2, stringBuilder2.toString());
                }
                while (StreamAudioPlayer.this.mIsPlaying.get()) {
                    try {
                        int i;
                        int i2;
                        if (this.buffer != null) {
                            i = 0;
                            for (i2 = 1; i2 <= 15; i2++) {
                                if (this.buffer[i2] == (byte) 0) {
                                    i++;
                                }
                            }
                        } else {
                            i = 0;
                        }
                        if (postcard != null) {
                            byte[] bArr = this.buffer;
                            if (bArr != null) {
                                i2 = postcard.read(bArr, 0, bArr.length);
                                if (i2 == -1) {
                                    break;
                                } else if (i < 10) {
                                    this.mAudioTrack.write(this.buffer, 0, i2);
                                }
                            } else {
                                continue;
                            }
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
                try {
                    this.mAudioTrack.flush();
                    this.mAudioTrack.stop();
                    this.mAudioTrack.release();
                    this.mAudioTrack = null;
                    LocalLog.w(str2, "release sucess");
                } catch (Exception e32) {
                    e32.printStackTrace();
                }
                if (postcard != null) {
                    try {
                        postcard.close();
                    } catch (Exception e322) {
                        e322.printStackTrace();
                    }
                }
                try {
                    if (StreamAudioPlayer.this.mPlay_Status.equals(PLAY_STATUS.START)) {
                        this.mAudioPlayCompletedCallback.onAudioPlayCompeleted();
                        StreamAudioPlayer.this.stopPlay();
                    } else if (StreamAudioPlayer.this.mPlay_Status.equals(PLAY_STATUS.RESTART)) {
                        StreamAudioPlayer.this.onReplay();
                    }
                } catch (Exception e3222) {
                    e3222.printStackTrace();
                }
            }
        }

        AudioTrackRunnable(String str, AudioPlayCompeletedCallback audioPlayCompeletedCallback) {
            AudioTrack audioTrack = this.mAudioTrack;
            if (audioTrack != null) {
                audioTrack.release();
                this.mAudioTrack = null;
            }
            this.mAudioPlayCompletedCallback = audioPlayCompeletedCallback;
            this.mPlayPath = str;
            this.minBufferSize = AudioTrack.getMinBufferSize(StreamAudioPlayer.DEFAULT_SAMPLE_RATE, 4, 2);
            this.mAudioTrack = new AudioTrack(3, StreamAudioPlayer.DEFAULT_SAMPLE_RATE, 4, 2, Math.max(this.minBufferSize, StreamAudioPlayer.DEFAULT_BUFFER_SIZE), 1);
            this.buffer = new byte[Math.max(this.minBufferSize, StreamAudioPlayer.DEFAULT_BUFFER_SIZE)];
        }
    }

    public enum PLAY_STATUS {
        INIT,
        START,
        STOP,
        RESTART
    }

    private static final class StreamAudioPlayerHolder {
        private static final StreamAudioPlayer INSTANCE = new StreamAudioPlayer();

        private StreamAudioPlayerHolder() {
        }
    }

    public int play(String str, AudioPlayCompeletedCallback audioPlayCompeletedCallback) {
        this.mPlay_Status = PLAY_STATUS.START;
        String str2 = TAG;
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (audioPlayCompeletedCallback == null) {
                    LocalLog.w(str2, "can't set empty play_compelete_callback");
                    return 2;
                } else if (!new UniqueKeyTreeMap(str).exists()) {
                    return 4;
                } else {
                    if (!this.mIsPlaying.compareAndSet(false, true)) {
                        return 1;
                    }
                    this.mPlayExecutorService.execute(new AudioTrackRunnable(str, audioPlayCompeletedCallback));
                    return 0;
                }
            }
        }
        LocalLog.w(str2, "can't set empty play_path");
        return 3;
    }

    public void playWithInterrupt(String str, AudioPlayCompeletedCallback audioPlayCompeletedCallback) {
        if (this.mIsPlaying.get()) {
            this.mPlay_Status = PLAY_STATUS.RESTART;
            this.mReplayPath = str;
            this.mReplayCallBack = audioPlayCompeletedCallback;
            this.mIsPlaying.compareAndSet(true, false);
            return;
        }
        play(str, audioPlayCompeletedCallback);
    }

    private StreamAudioPlayer() {
        this.mPlay_Status = PLAY_STATUS.INIT;
        this.mIsPlaying = new AtomicBoolean(false);
        this.mPlayExecutorService = Executors.newSingleThreadExecutor();
    }

    private void onReplay() {
        if (!TextUtils.isEmpty(this.mReplayPath)) {
            AudioPlayCompeletedCallback audioPlayCompeletedCallback = this.mReplayCallBack;
            if (audioPlayCompeletedCallback != null) {
                play(this.mReplayPath, audioPlayCompeletedCallback);
            }
        }
    }

    public int stopPlay() {
        this.mPlay_Status = PLAY_STATUS.STOP;
        this.mIsPlaying.compareAndSet(true, false);
        return 0;
    }

    public static StreamAudioPlayer getInstance() {
        return _ARouter.mContext;
    }
}
package com.xs.record;

import com.qihoo360.replugin.ext.parser.ApkParser;
import com.xs.utils.LocalLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.logging.Logger;

public class AudioFormatConvertUtil {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static String AMR = ".amr";
    private static String MP3 = ".mp3";
    private static String PCM = ".pcm";
    private static final String TAG = "AudioFormatConvertUtil";
    private static String WAV = ".wav";
    private static final Logger logger = Logger.getLogger(AudioFormatConvertUtil.class.getName());

    public static void pcmToWav(File file, File file2, boolean z) throws IOException {
        int read;
        FileInputStream apkParser = new ApkParser(file);
        FileOutputStream apkParser2 = new ApkParser(file2);
        byte[] bArr = new byte[4194304];
        int i = 0;
        for (read = apkParser.read(bArr); read != -1; read = apkParser.read(bArr)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("pcmToWav: ");
            stringBuilder.append(read);
            LocalLog.e("pcmToWav", stringBuilder.toString());
            i += read;
        }
        apkParser.close();
        WaveHeader waveHeader = new WaveHeader();
        waveHeader.fileLength = i + 36;
        waveHeader.FmtHdrLeth = 16;
        waveHeader.BitsPerSample = (short) 16;
        waveHeader.Channels = (short) 1;
        waveHeader.FormatTag = (short) 1;
        waveHeader.SamplesPerSec = 16000;
        short s = (short) ((1 * 16) / 8);
        waveHeader.BlockAlign = s;
        waveHeader.AvgBytesPerSec = s * 16000;
        waveHeader.DataHdrLeth = i;
        byte[] header = waveHeader.getHeader();
        apkParser2.write(header, 0, header.length);
        apkParser = new ApkParser(file);
        for (read = apkParser.read(bArr); read != -1; read = apkParser.read(bArr)) {
            apkParser2.write(bArr, 0, read);
        }
        apkParser.close();
        apkParser2.close();
        String str = TAG;
        LocalLog.w(str, "******pcm转换成功******");
        if (z) {
            file.delete();
            LocalLog.w(str, "******删除源成功******");
        }
    }
}
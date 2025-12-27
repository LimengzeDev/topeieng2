package com.xs.utils;

import android.content.Context;
import android.os.Build.VERSION;
import android.os.Environment;
import android.os.StatFs;
import android.util.Log;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.loader2.PluginContext;
import com.qihoo360.replugin.ext.parser.ApkParser;
import com.xs.ZipMD5Manager;
import com.xs.res.NativeResource;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.apache.http.util.EncodingUtils;

public class AiUtil {
    private static int BUFFER_SIZE = 8192;
    private static String TAG = "AiUtil";

    private static void unzip(Context context, String str, File file) throws IOException {
        InputStream open = context.getAssets().open(str);
        ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(open, BUFFER_SIZE));
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            File file2;
            if (nextEntry == null) {
                zipInputStream.close();
                open.close();
                return;
            } else if (nextEntry.isDirectory()) {
                file2 = new File(file, nextEntry.getName());
                String canonicalPath = file2.getCanonicalPath();
                String str2;
                StringBuilder stringBuilder;
                if (canonicalPath.startsWith(file.getCanonicalPath())) {
                    boolean mkdirs = file2.mkdirs();
                    str2 = TAG;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("create dir result: ");
                    stringBuilder.append(mkdirs);
                    LocalLog.d(str2, stringBuilder.toString());
                } else {
                    str2 = TAG;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("check not insecure canonicalPath");
                    stringBuilder.append(canonicalPath);
                    LocalLog.d(str2, stringBuilder.toString());
                }
            } else {
                file2 = new File(file, nextEntry.getName());
                if (file2.getCanonicalPath().startsWith(file.getCanonicalPath())) {
                    File parentFile = file2.getParentFile();
                    if (!(parentFile == null || parentFile.exists())) {
                        parentFile.mkdirs();
                    }
                    byte[] bArr = new byte[BUFFER_SIZE];
                    FileOutputStream apkParser = new ApkParser(file2);
                    while (true) {
                        int read = zipInputStream.read(bArr, 0, BUFFER_SIZE);
                        if (read <= 0) {
                            break;
                        }
                        apkParser.write(bArr, 0, read);
                    }
                    apkParser.flush();
                    apkParser.close();
                }
            }
        }
    }

    public static String getFilePathFromAssets(Context context, String str) {
        Throwable e;
        File file;
        try {
            file = new File(getFilesDir(context), str);
            try {
                int available = context.getAssets().open(str).available();
                if (!file.exists()) {
                    copyInputStreamToFile(context.getAssets().open(str), file);
                } else if (file.length() != ((long) available)) {
                    if (file.isFile()) {
                        file.delete();
                    }
                    copyInputStreamToFile(context.getAssets().open(str), file);
                }
                return file.getAbsolutePath();
            } catch (Exception e2) {
                e = e2;
                file.delete();
                Log.e(TAG, "failed to open vadbin resource from assets， please check your assets.", e);
                return null;
            }
        } catch (Exception e3) {
            e = e3;
            file = null;
            if (file != null && file.exists() && file.isFile()) {
                file.delete();
            }
            Log.e(TAG, "failed to open vadbin resource from assets， please check your assets.", e);
            return null;
        }
    }

    public static void copyAssetsDataToSD(Context context, String str, String str2) {
        try {
            File parentFile = new UniqueKeyTreeMap(str2).getParentFile();
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
            FileOutputStream uniqueKeyTreeMap = new UniqueKeyTreeMap(str2);
            InputStream open = context.getAssets().open(str);
            byte[] bArr = new byte[1024];
            for (int read = open.read(bArr); read > 0; read = open.read(bArr)) {
                uniqueKeyTreeMap.write(bArr, 0, read);
            }
            uniqueKeyTreeMap.flush();
            open.close();
            uniqueKeyTreeMap.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String getMd5ByString(String str) {
        if (str == null || str.length() == 0) {
            throw new UniqueKeyTreeMap("String to encript cannot be null or zero length");
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            MessageDigest instance = MessageDigest.getInstance("MD5");
            instance.update(str.getBytes());
            byte[] digest = instance.digest();
            for (int i = 0; i < digest.length; i++) {
                if ((digest[i] & 255) < 16) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("0");
                    stringBuilder.append(Integer.toHexString(digest[i] & 255));
                    stringBuffer.append(stringBuilder.toString());
                } else {
                    stringBuffer.append(Integer.toHexString(digest[i] & 255));
                }
            }
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        return stringBuffer.toString();
    }

    public static float megabytesAvailable() {
        try {
            if ("mounted".equals(Environment.getExternalStorageState())) {
                StatFs uniqueKeyTreeMap = new UniqueKeyTreeMap(Environment.getExternalStorageDirectory().getPath());
                int i = VERSION.SDK_INT;
                return ((float) ((i >= 18 ? uniqueKeyTreeMap.getAvailableBlocksLong() : (long) uniqueKeyTreeMap.getAvailableBlocks()) * (i >= 18 ? uniqueKeyTreeMap.getBlockSizeLong() : (long) uniqueKeyTreeMap.getBlockSize()))) / 1048576.0f;
            }
            try {
                String str = TAG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("megabytesAvailable: storage state: ");
                stringBuilder.append(Environment.getExternalStorageState());
                Log.e(str, stringBuilder.toString());
            } catch (Exception e) {
                e.printStackTrace();
            }
            return -1.0f;
        } catch (Exception e2) {
            String str2 = TAG;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("megabytesAvailable:  exception  ");
            stringBuilder2.append(e2.getMessage());
            stringBuilder2.append("  ");
            stringBuilder2.append(e2.getCause());
            Log.e(str2, stringBuilder2.toString());
            e2.printStackTrace();
            return 101.0f;
        }
    }

    private static void removeDirectory(File file) {
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            for (int i = 0; i < listFiles.length; i++) {
                if (listFiles[i].isDirectory()) {
                    ZipMD5Manager.removeDirectory(listFiles[i]);
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(listFiles[i].getAbsolutePath());
                stringBuilder.append(System.currentTimeMillis());
                File uniqueKeyTreeMap = new UniqueKeyTreeMap(stringBuilder.toString());
                listFiles[i].renameTo(uniqueKeyTreeMap);
                uniqueKeyTreeMap.delete();
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(file.getAbsolutePath());
            stringBuilder2.append(System.currentTimeMillis());
            File uniqueKeyTreeMap2 = new UniqueKeyTreeMap(stringBuilder2.toString());
            file.renameTo(uniqueKeyTreeMap2);
            uniqueKeyTreeMap2.delete();
        }
    }

    public static boolean deleteDirectory(String str) {
        String str2 = File.separator;
        if (!str.endsWith(str2)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(str2);
            str = stringBuilder.toString();
        }
        File uniqueKeyTreeMap = new UniqueKeyTreeMap(str);
        if (uniqueKeyTreeMap.exists()) {
            if (uniqueKeyTreeMap.isDirectory()) {
                File[] listFiles = uniqueKeyTreeMap.listFiles();
                boolean z = true;
                for (int i = 0; i < listFiles.length; i++) {
                    if (listFiles[i].isFile()) {
                        z = PluginContext.deleteFile(listFiles[i].getAbsolutePath());
                        if (!z) {
                            break;
                        }
                    } else {
                        z = deleteDirectory(listFiles[i].getAbsolutePath());
                        if (!z) {
                            break;
                        }
                    }
                }
                return !z ? false : uniqueKeyTreeMap.delete();
            }
        }
        return false;
    }

    public static boolean createFile(String str) {
        File uniqueKeyTreeMap = new UniqueKeyTreeMap(str);
        if (uniqueKeyTreeMap.exists() || str.endsWith(File.separator)) {
            return false;
        }
        if (!uniqueKeyTreeMap.getParentFile().exists() && !uniqueKeyTreeMap.getParentFile().mkdirs()) {
            return false;
        }
        try {
            str = uniqueKeyTreeMap.createNewFile();
            return str != null;
        } catch (IOException e) {
            e.printStackTrace();
            PrintStream printStream = System.out;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("创建单个文件");
            stringBuilder.append(str);
            stringBuilder.append("失败！");
            stringBuilder.append(e.getMessage());
            printStream.println(stringBuilder.toString());
            return false;
        }
    }

    public static long getSDAvailableSize(Context context) {
        StatFs uniqueKeyTreeMap = new UniqueKeyTreeMap(context.getExternalFilesDir(null).getPath());
        int i = VERSION.SDK_INT;
        long blockCountLong = i >= 18 ? uniqueKeyTreeMap.getBlockCountLong() : (long) uniqueKeyTreeMap.getBlockCount();
        long availableBlocksLong = i >= 18 ? uniqueKeyTreeMap.getAvailableBlocksLong() : (long) uniqueKeyTreeMap.getAvailableBlocks();
        String str = TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("blockSize * availableBlocks: ");
        blockCountLong *= availableBlocksLong;
        stringBuilder.append(blockCountLong);
        Log.w(str, stringBuilder.toString());
        return blockCountLong;
    }

    public static String readFile(File file) {
        String str = null;
        try {
            FileInputStream apkParser = new ApkParser(file);
            byte[] bArr = new byte[apkParser.available()];
            apkParser.read(bArr);
            str = EncodingUtils.getString(bArr, "UTF-8");
            apkParser.close();
            return str;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return str;
        } catch (IOException e2) {
            e2.printStackTrace();
            return str;
        }
    }

    public static String readFileFromAssets(Context context, String str) {
        String str2 = null;
        try {
            InputStream open = context.getAssets().open(str);
            byte[] bArr = new byte[open.available()];
            open.read(bArr);
            str2 = EncodingUtils.getString(bArr, "UTF-8");
            open.close();
            return str2;
        } catch (IOException e) {
            e.printStackTrace();
            return str2;
        }
    }

    public static void writeToFile(File file, InputStream inputStream) {
        byte[] bArr = new byte[BUFFER_SIZE];
        try {
            FileOutputStream apkParser = new ApkParser(file);
            while (true) {
                int read = inputStream.read(bArr, 0, BUFFER_SIZE);
                if (read > 0) {
                    apkParser.write(bArr, 0, read);
                } else {
                    apkParser.close();
                    return;
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    private static boolean checkResourceIsExist(File file) {
        int i = 0;
        while (i < NativeResource.native_zip_file_names.length) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(file.getAbsolutePath());
            stringBuilder.append(NativeResource.native_zip_file_names[i]);
            if (new UniqueKeyTreeMap(stringBuilder.toString()).exists()) {
                i++;
            } else {
                Log.d(TAG, "checkResourceIsExist : false");
                return false;
            }
        }
        Log.d(TAG, "checkResourceIsExist : true");
        return true;
    }

    private static void copyInputStreamToFile(InputStream inputStream, File file) throws Exception {
        byte[] bArr = new byte[BUFFER_SIZE];
        FileOutputStream apkParser = new ApkParser(file);
        while (true) {
            int read = inputStream.read(bArr, 0, BUFFER_SIZE);
            if (read > 0) {
                apkParser.write(bArr, 0, read);
            } else {
                inputStream.close();
                apkParser.close();
                return;
            }
        }
    }

    public static void writeToFile(String str, String str2) {
        try {
            FileOutputStream uniqueKeyTreeMap = new UniqueKeyTreeMap(str);
            uniqueKeyTreeMap.write(str2.getBytes());
            uniqueKeyTreeMap.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public static long getSDAvailableSize() {
        StatFs uniqueKeyTreeMap = new UniqueKeyTreeMap(Environment.getExternalStorageDirectory().getPath());
        long blockSize = (long) uniqueKeyTreeMap.getBlockSize();
        long availableBlocks = (long) uniqueKeyTreeMap.getAvailableBlocks();
        String str = TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("blockSize * availableBlocks: ");
        blockSize *= availableBlocks;
        stringBuilder.append(blockSize);
        Log.w(str, stringBuilder.toString());
        return blockSize;
    }

    public static void writeToFile(File file, String str) {
        try {
            FileWriter apkParser = new ApkParser(file);
            apkParser.write(str);
            apkParser.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static boolean deleteFile(String str) {
        File uniqueKeyTreeMap = new UniqueKeyTreeMap(str);
        return (uniqueKeyTreeMap.isFile() && uniqueKeyTreeMap.exists()) ? uniqueKeyTreeMap.delete() : false;
    }

    public static File externalFilesDir(Context context) {
        File externalFilesDir = context.getExternalFilesDir(null);
        return (externalFilesDir == null || !externalFilesDir.exists()) ? context.getFilesDir() : externalFilesDir;
    }

    public static File getFilesDir(Context context) {
        File externalFilesDir = context.getExternalFilesDir(null);
        return (externalFilesDir == null || !externalFilesDir.exists()) ? context.getFilesDir() : externalFilesDir;
    }

    public static String getMd5ByFileToUpperCase(File file) throws FileNotFoundException {
        return MD5Utils.getFileMD5(file).toUpperCase();
    }
}
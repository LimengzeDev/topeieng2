package com.xs;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.constraint.OffLineSourceEnum;
import com.constraint.ZipMD5Entity;
import com.qihoo360.replugin.ext.parser.ApkParser;
import com.xs.utils.AiUtil;
import com.xs.utils.LocalLog;
import com.xs.utils.MD5Utils;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONObject;

public class ZipMD5Manager {
    private static final int BUFFER_SIZE = 8192;
    public static final long SD_AVAILABLE_SIZE = 100;
    public static final String SP_SSOUND_SDK = "ssound_sdk";
    private static final String TAG = "ZipMD5Manager";
    private Context mContext;
    private DecErrorCallback mDecErrorCallback;
    private OffLineSourceEnum mOffLineEnum;
    private OnUnzipError mOnUnzipError;
    private SharedPreferences mSharedPreferences;
    private String zipMD5;

    public interface OnUnzipError {
        void unZipError();
    }

    public interface DecErrorCallback {
        void decErrorCallback(Exception exception);
    }

    private static void unzip(InputStream inputStream, File file) throws IOException {
        if (!file.exists()) {
            file.mkdirs();
        }
        ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(inputStream, BUFFER_SIZE));
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry != null) {
                boolean isDirectory = nextEntry.isDirectory();
                String str = "check not insecure canonicalPath";
                String str2 = TAG;
                File file2;
                String canonicalPath;
                StringBuilder stringBuilder;
                if (isDirectory) {
                    file2 = new File(file, nextEntry.getName());
                    canonicalPath = file2.getCanonicalPath();
                    if (canonicalPath.startsWith(file.getCanonicalPath())) {
                        boolean mkdirs = file2.mkdirs();
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("create dir result: ");
                        stringBuilder.append(mkdirs);
                        LocalLog.d(str2, stringBuilder.toString());
                    } else {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str);
                        stringBuilder.append(canonicalPath);
                        LocalLog.d(str2, stringBuilder.toString());
                    }
                } else {
                    canonicalPath = nextEntry.getName();
                    file2 = new File(file, canonicalPath);
                    String canonicalPath2 = file2.getCanonicalPath();
                    if (canonicalPath2.startsWith(file.getCanonicalPath())) {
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
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("current child file is: ");
                        stringBuilder.append(canonicalPath);
                        LocalLog.d(str2, stringBuilder.toString());
                    } else {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(str);
                        stringBuilder2.append(canonicalPath2);
                        LocalLog.d(str2, stringBuilder2.toString());
                    }
                }
            } else {
                zipInputStream.close();
                inputStream.close();
                return;
            }
        }
    }

    private boolean checkMD5IsSame2(File file, ZipMD5Entity zipMD5Entity) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("before zip md5: ");
        stringBuilder.append(zipMD5Entity.zipMD5);
        stringBuilder.append("     current zip md5: ");
        stringBuilder.append(this.zipMD5);
        String stringBuilder2 = stringBuilder.toString();
        String str = TAG;
        LocalLog.d(str, stringBuilder2);
        if (TextUtils.equals(this.zipMD5, zipMD5Entity.zipMD5)) {
            List addResourcePathList = ZipMD5Entity.addResourcePathList(file, this.mOffLineEnum);
            int size = addResourcePathList.size();
            SharedPreferences sharedPreferences = this.mSharedPreferences;
            String str2 = SP_SSOUND_SDK;
            String str3 = "";
            if (size != zipMD5Entity.getJSONLength(sharedPreferences.getString(str2, str3))) {
                LocalLog.w(str, "Offline resources'num don't match, checkResourceIsExist : false");
                return false;
            }
            size = 0;
            while (size < addResourcePathList.size()) {
                File uniqueKeyTreeMap = new UniqueKeyTreeMap((String) addResourcePathList.get(size));
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("file'name: ");
                stringBuilder3.append(uniqueKeyTreeMap.getName());
                LocalLog.d(str, stringBuilder3.toString());
                if (uniqueKeyTreeMap.exists()) {
                    try {
                        if (!zipMD5Entity.loadMD5(this.mSharedPreferences.getString(str2, str3), uniqueKeyTreeMap.getName()).equals(getMd5ByFileToUpperCase(uniqueKeyTreeMap))) {
                            return false;
                        }
                        size++;
                    } catch (FileNotFoundException e) {
                        e.printStackTrace();
                    }
                } else {
                    LocalLog.d(str, "checkResourceIsExist : false");
                    return false;
                }
            }
            LocalLog.d(str, "checkResourceIsExist : true");
            return true;
        }
        LocalLog.w(str, "Offline resources'MD5 don't equal, checkResourceIsExist : false");
        return false;
    }

    private static void removeDirectory(File file) {
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                int i = 0;
                while (i < listFiles.length) {
                    File file2 = listFiles[i];
                    if (file2 != null) {
                        if (file2.isDirectory()) {
                            removeDirectory(file2);
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(file2.getAbsolutePath());
                        stringBuilder.append(System.currentTimeMillis());
                        File uniqueKeyTreeMap = new UniqueKeyTreeMap(stringBuilder.toString());
                        file2.renameTo(uniqueKeyTreeMap);
                        uniqueKeyTreeMap.delete();
                        i++;
                    } else {
                        return;
                    }
                }
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(file.getAbsolutePath());
                stringBuilder2.append(System.currentTimeMillis());
                File uniqueKeyTreeMap2 = new UniqueKeyTreeMap(stringBuilder2.toString());
                file.renameTo(uniqueKeyTreeMap2);
                uniqueKeyTreeMap2.delete();
            }
        }
    }

    public File unzipResourceFile(String str, String str2, String str3, OffLineSourceEnum offLineSourceEnum, DecErrorCallback decErrorCallback) {
        this.mOffLineEnum = offLineSourceEnum;
        File uniqueKeyTreeMap = new UniqueKeyTreeMap(str3);
        ZipMD5Entity resourceEntity = getResourceEntity();
        this.zipMD5 = MD5Utils.getMD5ByInputStream(getResourceInputStream(str, str2));
        boolean z = resourceEntity.isSaveSuccess;
        String str4 = TAG;
        if (!z) {
            unzipFile(uniqueKeyTreeMap, getResourceInputStream(str, str2), resourceEntity, decErrorCallback);
            LocalLog.w(str4, "unzipResourceFile: first success");
        } else if (checkMD5IsSame2(uniqueKeyTreeMap, resourceEntity)) {
            LocalLog.w(str4, "unzipResourceFile: success");
            return uniqueKeyTreeMap;
        } else {
            removeDirectory(uniqueKeyTreeMap);
            unzipFile(uniqueKeyTreeMap, getResourceInputStream(str, str2), resourceEntity, decErrorCallback);
            LocalLog.w(str4, "unzipResourceFile: success[2]");
        }
        return uniqueKeyTreeMap;
    }

    private InputStream getResourceInputStream(String str, String str2) {
        String str3 = TAG;
        try {
            if (TextUtils.isEmpty(str2)) {
                return this.mContext.getAssets().open(str);
            }
            StringBuilder stringBuilder;
            File uniqueKeyTreeMap = new UniqueKeyTreeMap(str2);
            if (!uniqueKeyTreeMap.exists()) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("NativeZipPath is not exists, ");
                stringBuilder.append(str2);
                LocalLog.e(str3, stringBuilder.toString());
            }
            if (!uniqueKeyTreeMap.isFile()) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("NativeZipPath is not a file, ");
                stringBuilder.append(str2);
                LocalLog.e(str3, stringBuilder.toString());
            }
            return new ApkParser(uniqueKeyTreeMap);
        } catch (IOException e) {
            LocalLog.e(str3, e.toString());
            e.printStackTrace();
            return null;
        }
    }

    private void saveResourceMD5(File file, ZipMD5Entity zipMD5Entity) {
        List addResourcePathList = ZipMD5Entity.addResourcePathList(file, this.mOffLineEnum);
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < addResourcePathList.size(); i++) {
            File uniqueKeyTreeMap = new UniqueKeyTreeMap((String) addResourcePathList.get(i));
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("file'name : ");
            stringBuilder.append(uniqueKeyTreeMap.getName());
            stringBuilder.append("   file.exists: ");
            stringBuilder.append(uniqueKeyTreeMap.exists());
            LocalLog.w(TAG, stringBuilder.toString());
            if (uniqueKeyTreeMap.exists()) {
                try {
                    zipMD5Entity.saveMD5(jSONObject, this.mSharedPreferences, uniqueKeyTreeMap.getName(), getMd5ByFileToUpperCase(uniqueKeyTreeMap), this.zipMD5);
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private void unzipFile(File file, InputStream inputStream, ZipMD5Entity zipMD5Entity, DecErrorCallback decErrorCallback) {
        if (100.0f > AiUtil.megabytesAvailable()) {
            OnUnzipError onUnzipError = this.mOnUnzipError;
            if (onUnzipError != null) {
                onUnzipError.unZipError();
            }
            return;
        }
        try {
            unzip(inputStream, file);
        } catch (Exception e) {
            LocalLog.w(TAG, "unzipResourceFile: failed");
            e.printStackTrace();
            if (decErrorCallback != null) {
                decErrorCallback.decErrorCallback(e);
            }
        }
        saveResourceMD5(file, zipMD5Entity);
    }

    public ZipMD5Manager(Context context) {
        this.mContext = context;
        this.mSharedPreferences = context.getSharedPreferences(ZipMD5Manager.class.toString(), 0);
    }

    private static File externalFilesDir(Context context) {
        File externalFilesDir = context.getExternalFilesDir(null);
        return (externalFilesDir == null || !externalFilesDir.exists()) ? context.getFilesDir() : externalFilesDir;
    }

    private void decErrorCallback(Exception exception) {
        DecErrorCallback decErrorCallback = this.mDecErrorCallback;
        if (decErrorCallback != null) {
            decErrorCallback.decErrorCallback(exception);
        }
    }

    private static String getMd5ByFileToUpperCase(File file) throws FileNotFoundException {
        return MD5Utils.getFileMD5(file).toUpperCase();
    }

    @NonNull
    private ZipMD5Entity getResourceEntity() {
        return new UniqueKeyTreeMap(this.mSharedPreferences.getString(SP_SSOUND_SDK, ""));
    }

    private void setDecErrorCallback(DecErrorCallback decErrorCallback) {
        this.mDecErrorCallback = decErrorCallback;
    }

    public void setOnUzipErrorListener(OnUnzipError onUnzipError) {
        this.mOnUnzipError = onUnzipError;
    }
}
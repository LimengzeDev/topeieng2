package com.xs.utils;

import android.content.Context;
import android.os.StrictMode;
import android.os.StrictMode.ThreadPolicy.Builder;
import android.util.Base64;
import android.util.Log;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.replugin.ext.parser.AbstractApkParser;
import com.qihoo360.replugin.ext.parser.ApkParser;
import com.xs.impl.UploadLogListener;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.zip.ZipOutputStream;

public class UploadLogUtil {
    private static UploadLogUtil instance;
    private final int FILE_NO_DATA = 3;
    private final int IS_UPLOADING = 1;
    private final int NO_FILE = 2;
    private final int NO_NETWORK = 5;
    private final String TAG = "UploadLogUtil";
    private final int UPLOAD_FAILED = 4;
    private final int UPLOAD_SUCCESS = 0;
    private boolean isUploading = false;

    public void uploadLog(Context context, String str, String str2, UploadLogListener uploadLogListener) {
        FileNotFoundException e;
        IOException e2;
        Throwable th;
        Throwable th2;
        Context context2 = context;
        UploadLogListener uploadLogListener2 = uploadLogListener;
        String str3 = "UploadLogUtil";
        if (NetWorkUtil.getInstance().isConnected(context2)) {
            StringBuilder stringBuilder = new StringBuilder();
            AbstractApkParser abstractApkParser = null;
            stringBuilder.append(context2.getExternalFilesDir(null));
            stringBuilder.append("/crash.txt");
            File uniqueKeyTreeMap = new UniqueKeyTreeMap(stringBuilder.toString());
            String str4;
            if (!uniqueKeyTreeMap.exists()) {
                str4 = "The file is not exists";
                uploadLogListener2.uploadLogCallback(2, str4);
                Log.e(str3, str4);
                return;
            } else if (uniqueKeyTreeMap.length() <= 0) {
                str4 = "The file'length is zero";
                uploadLogListener2.uploadLogCallback(3, str4);
                Log.e(str3, str4);
                return;
            } else {
                int i = 1;
                String str5;
                if (this.isUploading) {
                    str5 = "The file is being uploaded";
                    uploadLogListener2.uploadLogCallback(1, str5);
                    Log.e(str3, str5);
                    return;
                }
                ArrayList arrayList = new ArrayList();
                List arrayList2 = new ArrayList();
                String valueOf = String.valueOf(new Date().getTime() / 1000);
                stringBuilder = new StringBuilder();
                stringBuilder.append(valueOf);
                stringBuilder.append(str);
                stringBuilder.append(str2);
                String strMD5 = MD5Utils.getStrMD5(stringBuilder.toString());
                stringBuilder = new StringBuilder();
                stringBuilder.append(context2.getExternalFilesDir(null));
                stringBuilder.append("/SDK_temp_file.zip");
                File uniqueKeyTreeMap2 = new UniqueKeyTreeMap(stringBuilder.toString());
                File file;
                try {
                    InputStream apkParser = new ApkParser(uniqueKeyTreeMap);
                    InputStream inputStream;
                    try {
                        String str6;
                        String str7;
                        List list;
                        byte[] bArr = new byte[5242880];
                        this.isUploading = true;
                        while (true) {
                            int read = apkParser.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            inputStream = apkParser;
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(uniqueKeyTreeMap2, false);
                                ZipOutputStream dataOutputStream = new DataOutputStream(fileOutputStream);
                                String str8 = strMD5;
                                dataOutputStream.putNextEntry(new UniqueKeyTreeMap(uniqueKeyTreeMap.getName()));
                                StringBuilder stringBuilder2 = new StringBuilder();
                                stringBuilder2.append("index: ");
                                stringBuilder2.append(i);
                                Log.e(str3, stringBuilder2.toString());
                                Log.e(str3, "compress file start");
                                dataOutputStream.write(bArr, 0, read);
                                Log.e(str3, "compress file end");
                                dataOutputStream.flush();
                                dataOutputStream.close();
                                fileOutputStream.flush();
                                fileOutputStream.close();
                                int i2 = i;
                                file = uniqueKeyTreeMap2;
                                str6 = str8;
                                str8 = str3;
                                str7 = valueOf;
                                list = arrayList2;
                                try {
                                    uploadLog(getBase64Str(uniqueKeyTreeMap2), str, str2, valueOf, i2, str6, true, arrayList, arrayList2);
                                    i = i2 + 1;
                                    strMD5 = str6;
                                    String str9 = str;
                                    String str10 = str2;
                                    apkParser = inputStream;
                                    str3 = str8;
                                    valueOf = str7;
                                    uniqueKeyTreeMap2 = file;
                                    arrayList2 = list;
                                } catch (FileNotFoundException e3) {
                                    e = e3;
                                    abstractApkParser = inputStream;
                                    e.printStackTrace();
                                    abstractApkParser.close();
                                    file.delete();
                                    this.isUploading = false;
                                    return;
                                } catch (IOException e4) {
                                    e2 = e4;
                                    abstractApkParser = inputStream;
                                    try {
                                        e2.printStackTrace();
                                        abstractApkParser.close();
                                        file.delete();
                                        this.isUploading = false;
                                        return;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        th2 = th;
                                        try {
                                            abstractApkParser.close();
                                            file.delete();
                                            this.isUploading = false;
                                        } catch (IOException e22) {
                                            e22.printStackTrace();
                                        }
                                        throw th2;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    th2 = th;
                                    abstractApkParser = inputStream;
                                    abstractApkParser.close();
                                    file.delete();
                                    this.isUploading = false;
                                    throw th2;
                                }
                            } catch (FileNotFoundException e5) {
                                e = e5;
                                file = uniqueKeyTreeMap2;
                                abstractApkParser = inputStream;
                                e.printStackTrace();
                                abstractApkParser.close();
                                file.delete();
                                this.isUploading = false;
                                return;
                            } catch (IOException e6) {
                                e22 = e6;
                                file = uniqueKeyTreeMap2;
                                abstractApkParser = inputStream;
                                e22.printStackTrace();
                                abstractApkParser.close();
                                file.delete();
                                this.isUploading = false;
                                return;
                            } catch (Throwable th5) {
                                th = th5;
                                file = uniqueKeyTreeMap2;
                                th2 = th;
                                abstractApkParser = inputStream;
                                abstractApkParser.close();
                                file.delete();
                                this.isUploading = false;
                                throw th2;
                            }
                        }
                        inputStream = apkParser;
                        file = uniqueKeyTreeMap2;
                        str6 = strMD5;
                        str7 = valueOf;
                        list = arrayList2;
                        int size = arrayList.size();
                        int size2 = list.size();
                        if (size == 0 && size2 == 0) {
                            clearTxt(uniqueKeyTreeMap);
                            uploadLogListener2.uploadLogCallback(0, str6);
                        } else {
                            String str11 = str6;
                            valueOf = "Log upload fail";
                            if (size == size2) {
                                Collection collection;
                                List arrayList3 = new ArrayList();
                                List arrayList4 = new ArrayList();
                                arrayList3.addAll(arrayList);
                                Collection collection2 = list;
                                arrayList4.addAll(collection2);
                                int i3 = 0;
                                while (i3 < arrayList3.size()) {
                                    String str12 = (String) arrayList3.get(i3);
                                    int i4 = i3;
                                    collection = collection2;
                                    int intValue = ((Integer) arrayList4.get(i3)).intValue();
                                    List list2 = arrayList4;
                                    str3 = valueOf;
                                    List list3 = arrayList3;
                                    str5 = str11;
                                    uploadLog(str12, str, str2, str7, intValue, str11, false, arrayList, collection);
                                    i3 = i4 + 1;
                                    str11 = str5;
                                    valueOf = str3;
                                    arrayList4 = list2;
                                    collection2 = collection;
                                    arrayList3 = list3;
                                }
                                collection = collection2;
                                str3 = valueOf;
                                str5 = str11;
                                if (arrayList.size() != 0) {
                                    if (collection.size() != 0) {
                                        uploadLogListener2.uploadLogCallback(4, str3);
                                    }
                                }
                                clearTxt(uniqueKeyTreeMap);
                                uploadLogListener2.uploadLogCallback(0, str5);
                            } else {
                                uploadLogListener2.uploadLogCallback(4, valueOf);
                            }
                        }
                        try {
                            inputStream.close();
                            file.delete();
                            this.isUploading = false;
                        } catch (IOException e222) {
                            e222.printStackTrace();
                        }
                    } catch (FileNotFoundException e7) {
                        e = e7;
                        inputStream = apkParser;
                        file = uniqueKeyTreeMap2;
                        abstractApkParser = inputStream;
                        e.printStackTrace();
                        abstractApkParser.close();
                        file.delete();
                        this.isUploading = false;
                        return;
                    } catch (IOException e8) {
                        e222 = e8;
                        inputStream = apkParser;
                        file = uniqueKeyTreeMap2;
                        abstractApkParser = inputStream;
                        e222.printStackTrace();
                        abstractApkParser.close();
                        file.delete();
                        this.isUploading = false;
                        return;
                    } catch (Throwable th6) {
                        th = th6;
                        inputStream = apkParser;
                        file = uniqueKeyTreeMap2;
                        th2 = th;
                        abstractApkParser = inputStream;
                        abstractApkParser.close();
                        file.delete();
                        this.isUploading = false;
                        throw th2;
                    }
                } catch (FileNotFoundException e9) {
                    e = e9;
                    file = uniqueKeyTreeMap2;
                    e.printStackTrace();
                    abstractApkParser.close();
                    file.delete();
                    this.isUploading = false;
                    return;
                } catch (IOException e10) {
                    e222 = e10;
                    file = uniqueKeyTreeMap2;
                    e222.printStackTrace();
                    abstractApkParser.close();
                    file.delete();
                    this.isUploading = false;
                    return;
                } catch (Throwable th7) {
                    th = th7;
                    file = uniqueKeyTreeMap2;
                    th2 = th;
                    abstractApkParser.close();
                    file.delete();
                    this.isUploading = false;
                    throw th2;
                }
                return;
            }
        }
        uploadLogListener2.uploadLogCallback(5, "Please check the network status");
        Log.e(str3, "no network");
    }

    private void uploadLog(String str, String str2, String str3, String str4, int i, String str5, boolean z, List<String> list, List<Integer> list2) {
        String str6 = "UploadLogUtil";
        Log.e(str6, "upload log start");
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("http://log.client.ssapi.cn:8080/bus?eid=49&est=49&applicationId=%1s&uid=%2s&t=%3s&device_type=android&seq=");
            stringBuilder.append(i);
            stringBuilder.append("&task_id=%4s");
            URL uniqueKeyTreeMap = new UniqueKeyTreeMap(String.format(stringBuilder.toString(), new Object[]{str2, str3, str4, str5}));
            HttpURLConnection httpURLConnection = (HttpURLConnection) uniqueKeyTreeMap.openConnection();
            httpURLConnection.setConnectTimeout(2000);
            httpURLConnection.setReadTimeout(5000);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("ser-Agent", "Fiddler");
            StrictMode.setThreadPolicy(new Builder().permitAll().build());
            PrintWriter dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
            dataOutputStream.print(str);
            dataOutputStream.flush();
            dataOutputStream.close();
            if (httpURLConnection.getResponseCode() == 200 && uniqueKeyTreeMap.toString().equals(httpURLConnection.getURL().toString())) {
                Log.e(str6, "upload success");
                if (!z) {
                    list.remove(str);
                    list2.remove(Integer.valueOf(i));
                }
            } else if (z) {
                Log.e(str6, "upload failed");
                list.add(str);
                list2.add(Integer.valueOf(i));
            } else {
                Log.e(str6, "upload retransmission failure");
            }
        } catch (Exception e) {
            Log.e(str6, "happen  exception ");
            e.printStackTrace();
            if (z) {
                Log.e(str6, "upload failed by exception");
                list.add(str);
                list2.add(Integer.valueOf(i));
            } else {
                Log.e(str6, "upload retransmission failure by exception");
            }
        }
    }

    private UploadLogUtil() {
    }

    private String getBase64Str(File file) {
        Log.e("UploadLogUtil", "get base64 for zip");
        try {
            FileInputStream apkParser = new ApkParser(file);
            byte[] bArr = new byte[((int) file.length())];
            apkParser.read(bArr);
            apkParser.close();
            return Base64.encodeToString(bArr, 2);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private void clearTxt(File file) {
        if (file != null && file.exists()) {
            try {
                new File(file, "rw").getChannel().truncate(0);
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
    }

    public static UploadLogUtil getInstance() {
        synchronized (UploadLogUtil.class) {
            if (instance == null) {
                instance = new UploadLogUtil();
            }
        }
        return instance;
    }
}
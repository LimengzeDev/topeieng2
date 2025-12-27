package com.qihoo360.loader2;

import android.database.Cursor;
import android.database.MatrixCursor;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.model.PluginInfo;

public class BinderCursor extends MatrixCursor {
    Bundle a = new Bundle();

    public static class BinderParcelable implements Parcelable {
        public static final Creator<BinderParcelable> CREATOR = new Creator<BinderParcelable>() {
            /* renamed from: a */
            public BinderParcelable createFromParcel(Parcel parcel) {
                return new BinderParcelable(parcel);
            }

            /* renamed from: b */
            public BinderParcelable[] newArray(int i) {
                return new BinderParcelable[i];
            }
        };
        IBinder a;

        BinderParcelable(IBinder iBinder) {
            this.a = iBinder;
        }

        BinderParcelable(Parcel parcel) {
            this.a = parcel.readStrongBinder();
        }

        BinderParcelable() {
        }

        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeStrongBinder(this.a);
        }

        public int describeContents() {
            return 0;
        }
    }

    public static final IBinder a(Cursor cursor) {
        Bundle extras = cursor.getExtras();
        extras.setClassLoader(BinderCursor.class.getClassLoader());
        BinderParcelable binderParcelable = (BinderParcelable) extras.getParcelable("binder");
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("get binder = ");
            stringBuilder.append(binderParcelable.a);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        return binderParcelable.a;
    }

    public BinderCursor(String[] strArr, IBinder iBinder) {
        super(strArr);
        if (iBinder != null) {
            this.a.putParcelable("binder", new BinderParcelable(iBinder));
        }
    }

    public static final Cursor b(IBinder iBinder) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("query binder = ");
            stringBuilder.append(iBinder);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        return new BinderCursor(PluginInfo.QUERY_COLUMNS, iBinder);
    }

    public Bundle getExtras() {
        return this.a;
    }
}
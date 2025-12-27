package com.qihoo360.mobilesafe.svcmanager;

import android.database.Cursor;
import android.database.MatrixCursor;
import android.os.Bundle;
import android.os.IBinder;
import com.qihoo360.loader2.BinderCursor.BinderParcelable;

class ServiceChannelCursor extends MatrixCursor {
    static final String[] b = new String[]{"s"};
    Bundle a;

    static final IBinder a(Cursor cursor) {
        Bundle extras = cursor.getExtras();
        extras.setClassLoader(ParcelBinder.class.getClassLoader());
        return ((ParcelBinder) extras.getParcelable("servicechannel")).a();
    }

    public ServiceChannelCursor(String[] strArr, IBinder iBinder) {
        super(strArr);
        Bundle bundle = new Bundle();
        this.a = bundle;
        bundle.putParcelable("servicechannel", new BinderParcelable(iBinder));
    }

    static final ServiceChannelCursor b(IBinder iBinder) {
        return new ServiceChannelCursor(b, iBinder);
    }

    public Bundle getExtras() {
        return this.a;
    }
}
package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepName;
import p023C5.C0463a;
import p083J5.BinderC1949u;

@KeepName
/* loaded from: classes3.dex */
public final class BinderWrapper implements Parcelable {
    public static final Parcelable.Creator<BinderWrapper> CREATOR = new C0463a(29);

    /* renamed from: m */
    public final IBinder f26712m;

    public BinderWrapper(BinderC1949u binderC1949u) {
        this.f26712m = binderC1949u;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeStrongBinder(this.f26712m);
    }

    public /* synthetic */ BinderWrapper(Parcel parcel) {
        this.f26712m = parcel.readStrongBinder();
    }
}

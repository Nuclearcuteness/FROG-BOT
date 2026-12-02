package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;
import p023C5.C0463a;
import p040E5.AbstractC0898z;
import p085J7.AbstractC1957d;
import p101L5.C2959a;
import p110M5.InterfaceC3092k;
import p134P5.AbstractC3556s;
import p142Q5.AbstractC3703a;
import p403u3.C11272S;

/* loaded from: classes3.dex */
public final class Status extends AbstractC3703a implements InterfaceC3092k, ReflectedParcelable {

    /* renamed from: m */
    public final int f26697m;

    /* renamed from: n */
    public final String f26698n;

    /* renamed from: o */
    public final PendingIntent f26699o;

    /* renamed from: p */
    public final C2959a f26700p;

    /* renamed from: q */
    public static final Status f26694q = new Status(0, null, null, null);

    /* renamed from: r */
    public static final Status f26695r = new Status(15, null, null, null);

    /* renamed from: s */
    public static final Status f26696s = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new C0463a(22);

    public Status(int i8, String str, PendingIntent pendingIntent, C2959a c2959a) {
        this.f26697m = i8;
        this.f26698n = str;
        this.f26699o = pendingIntent;
        this.f26700p = c2959a;
    }

    @Override // p110M5.InterfaceC3092k
    /* renamed from: a */
    public final Status mo2778a() {
        return this;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f26697m == status.f26697m && AbstractC3556s.m6547h(this.f26698n, status.f26698n) && AbstractC3556s.m6547h(this.f26699o, status.f26699o) && AbstractC3556s.m6547h(this.f26700p, status.f26700p);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f26697m), this.f26698n, this.f26699o, this.f26700p});
    }

    public final String toString() {
        C11272S c11272s = new C11272S(this);
        String str = this.f26698n;
        if (str == null) {
            str = AbstractC0898z.m1983b(this.f26697m);
        }
        c11272s.m18518s(str, "statusCode");
        c11272s.m18518s(this.f26699o, "resolution");
        return c11272s.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 1, 4);
        parcel.writeInt(this.f26697m);
        AbstractC1957d.m4058S(parcel, 2, this.f26698n);
        AbstractC1957d.m4057R(parcel, 3, this.f26699o, i8);
        AbstractC1957d.m4057R(parcel, 4, this.f26700p, i8);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}

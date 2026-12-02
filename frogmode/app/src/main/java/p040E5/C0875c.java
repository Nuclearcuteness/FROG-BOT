package p040E5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p083J5.AbstractC1929a;
import p083J5.C1930b;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;

/* renamed from: E5.c */
/* loaded from: classes3.dex */
public final class C0875c extends AbstractC3703a {

    /* renamed from: m */
    public final long f3122m;

    /* renamed from: n */
    public final long f3123n;

    /* renamed from: o */
    public final String f3124o;

    /* renamed from: p */
    public final String f3125p;

    /* renamed from: q */
    public final long f3126q;

    /* renamed from: r */
    public static final C1930b f3121r = new C1930b("AdBreakStatus", null);
    public static final Parcelable.Creator<C0875c> CREATOR = new C0895w(9);

    public C0875c(long j8, long j9, long j10, String str, String str2) {
        this.f3122m = j8;
        this.f3123n = j9;
        this.f3124o = str;
        this.f3125p = str2;
        this.f3126q = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0875c)) {
            return false;
        }
        C0875c c0875c = (C0875c) obj;
        return this.f3122m == c0875c.f3122m && this.f3123n == c0875c.f3123n && AbstractC1929a.m3974e(this.f3124o, c0875c.f3124o) && AbstractC1929a.m3974e(this.f3125p, c0875c.f3125p) && this.f3126q == c0875c.f3126q;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f3122m), Long.valueOf(this.f3123n), this.f3124o, this.f3125p, Long.valueOf(this.f3126q)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 2, 8);
        parcel.writeLong(this.f3122m);
        AbstractC1957d.m4065Z(parcel, 3, 8);
        parcel.writeLong(this.f3123n);
        AbstractC1957d.m4058S(parcel, 4, this.f3124o);
        AbstractC1957d.m4058S(parcel, 5, this.f3125p);
        AbstractC1957d.m4065Z(parcel, 6, 8);
        parcel.writeLong(this.f3126q);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}

package p101L5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p023C5.C0463a;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;
import p403u3.C11272S;

/* renamed from: L5.c */
/* loaded from: classes3.dex */
public final class C2961c extends AbstractC3703a {
    public static final Parcelable.Creator<C2961c> CREATOR = new C0463a(20);

    /* renamed from: m */
    public final String f10698m;

    /* renamed from: n */
    public final int f10699n;

    /* renamed from: o */
    public final long f10700o;

    public C2961c(String str) {
        this.f10698m = str;
        this.f10700o = 1L;
        this.f10699n = -1;
    }

    /* renamed from: b */
    public final long m5234b() {
        long j8 = this.f10700o;
        return j8 == -1 ? this.f10699n : j8;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2961c) {
            C2961c c2961c = (C2961c) obj;
            String str = this.f10698m;
            if (((str != null && str.equals(c2961c.f10698m)) || (str == null && c2961c.f10698m == null)) && m5234b() == c2961c.m5234b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10698m, Long.valueOf(m5234b())});
    }

    public final String toString() {
        C11272S c11272s = new C11272S(this);
        c11272s.m18518s(this.f10698m, "name");
        c11272s.m18518s(Long.valueOf(m5234b()), "version");
        return c11272s.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4058S(parcel, 1, this.f10698m);
        AbstractC1957d.m4065Z(parcel, 2, 4);
        parcel.writeInt(this.f10699n);
        long m5234b = m5234b();
        AbstractC1957d.m4065Z(parcel, 3, 8);
        parcel.writeLong(m5234b);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }

    public C2961c(String str, long j8, int i8) {
        this.f10698m = str;
        this.f10699n = i8;
        this.f10700o = j8;
    }
}

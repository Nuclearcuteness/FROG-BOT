package p040E5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p083J5.C1930b;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;

/* renamed from: E5.v */
/* loaded from: classes3.dex */
public final class C0894v extends AbstractC3703a {

    /* renamed from: m */
    public final int f3241m;

    /* renamed from: n */
    public final int f3242n;

    /* renamed from: o */
    public final int f3243o;

    /* renamed from: p */
    public static final C1930b f3240p = new C1930b("VideoInfo", null);
    public static final Parcelable.Creator<C0894v> CREATOR = new C0895w(21);

    public C0894v(int i8, int i9, int i10) {
        this.f3241m = i8;
        this.f3242n = i9;
        this.f3243o = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0894v)) {
            return false;
        }
        C0894v c0894v = (C0894v) obj;
        return this.f3242n == c0894v.f3242n && this.f3241m == c0894v.f3241m && this.f3243o == c0894v.f3243o;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3242n), Integer.valueOf(this.f3241m), Integer.valueOf(this.f3243o)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 2, 4);
        parcel.writeInt(this.f3241m);
        AbstractC1957d.m4065Z(parcel, 3, 4);
        parcel.writeInt(this.f3242n);
        AbstractC1957d.m4065Z(parcel, 4, 4);
        parcel.writeInt(this.f3243o);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}

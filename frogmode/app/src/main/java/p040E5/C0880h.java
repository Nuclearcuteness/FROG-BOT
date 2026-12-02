package p040E5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p085J7.AbstractC1957d;
import p134P5.AbstractC3556s;
import p142Q5.AbstractC3703a;

/* renamed from: E5.h */
/* loaded from: classes3.dex */
public final class C0880h extends AbstractC3703a {
    public static final Parcelable.Creator<C0880h> CREATOR = new C0895w(1);

    /* renamed from: m */
    public final String f3141m;

    /* renamed from: n */
    public final String f3142n;

    public C0880h(String str, String str2) {
        this.f3141m = str;
        this.f3142n = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0880h)) {
            return false;
        }
        C0880h c0880h = (C0880h) obj;
        return AbstractC3556s.m6547h(this.f3141m, c0880h.f3141m) && AbstractC3556s.m6547h(this.f3142n, c0880h.f3142n);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3141m, this.f3142n});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4058S(parcel, 1, this.f3141m);
        AbstractC1957d.m4058S(parcel, 2, this.f3142n);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}

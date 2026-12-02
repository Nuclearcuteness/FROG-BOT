package p040E5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p083J5.C1930b;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;

/* renamed from: E5.j */
/* loaded from: classes3.dex */
public final class C0882j extends AbstractC3703a {

    /* renamed from: m */
    public final long f3148m;

    /* renamed from: n */
    public final long f3149n;

    /* renamed from: o */
    public final boolean f3150o;

    /* renamed from: p */
    public final boolean f3151p;

    /* renamed from: q */
    public static final C1930b f3147q = new C1930b("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<C0882j> CREATOR = new C0895w(8);

    public C0882j(long j8, long j9, boolean z8, boolean z9) {
        this.f3148m = Math.max(j8, 0L);
        this.f3149n = Math.max(j9, 0L);
        this.f3150o = z8;
        this.f3151p = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0882j)) {
            return false;
        }
        C0882j c0882j = (C0882j) obj;
        return this.f3148m == c0882j.f3148m && this.f3149n == c0882j.f3149n && this.f3150o == c0882j.f3150o && this.f3151p == c0882j.f3151p;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f3148m), Long.valueOf(this.f3149n), Boolean.valueOf(this.f3150o), Boolean.valueOf(this.f3151p)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 2, 8);
        parcel.writeLong(this.f3148m);
        AbstractC1957d.m4065Z(parcel, 3, 8);
        parcel.writeLong(this.f3149n);
        AbstractC1957d.m4065Z(parcel, 4, 4);
        parcel.writeInt(this.f3150o ? 1 : 0);
        AbstractC1957d.m4065Z(parcel, 5, 4);
        parcel.writeInt(this.f3151p ? 1 : 0);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}

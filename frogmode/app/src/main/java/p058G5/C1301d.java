package p058G5;

import android.os.Parcel;
import android.os.Parcelable;
import p023C5.C0463a;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;

/* renamed from: G5.d */
/* loaded from: classes3.dex */
public final class C1301d extends AbstractC3703a {
    public static final Parcelable.Creator<C1301d> CREATOR = new C0463a(10);

    /* renamed from: m */
    public final String f4457m;

    /* renamed from: n */
    public final int f4458n;

    /* renamed from: o */
    public final String f4459o;

    public C1301d(String str, int i8, String str2) {
        this.f4457m = str;
        this.f4458n = i8;
        this.f4459o = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4058S(parcel, 2, this.f4457m);
        AbstractC1957d.m4065Z(parcel, 3, 4);
        parcel.writeInt(this.f4458n);
        AbstractC1957d.m4058S(parcel, 4, this.f4459o);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}

package p134P5;

import android.os.Parcel;
import android.os.Parcelable;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;

/* renamed from: P5.d */
/* loaded from: classes3.dex */
public final class C3541d extends AbstractC3703a {
    public static final Parcelable.Creator<C3541d> CREATOR = new C3563z(1);

    /* renamed from: m */
    public final C3546i f12849m;

    /* renamed from: n */
    public final boolean f12850n;

    /* renamed from: o */
    public final boolean f12851o;

    /* renamed from: p */
    public final int[] f12852p;

    /* renamed from: q */
    public final int f12853q;

    /* renamed from: r */
    public final int[] f12854r;

    public C3541d(C3546i c3546i, boolean z8, boolean z9, int[] iArr, int i8, int[] iArr2) {
        this.f12849m = c3546i;
        this.f12850n = z8;
        this.f12851o = z9;
        this.f12852p = iArr;
        this.f12853q = i8;
        this.f12854r = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4057R(parcel, 1, this.f12849m, i8);
        AbstractC1957d.m4065Z(parcel, 2, 4);
        parcel.writeInt(this.f12850n ? 1 : 0);
        AbstractC1957d.m4065Z(parcel, 3, 4);
        parcel.writeInt(this.f12851o ? 1 : 0);
        AbstractC1957d.m4055P(parcel, 4, this.f12852p);
        AbstractC1957d.m4065Z(parcel, 5, 4);
        parcel.writeInt(this.f12853q);
        AbstractC1957d.m4055P(parcel, 6, this.f12854r);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}

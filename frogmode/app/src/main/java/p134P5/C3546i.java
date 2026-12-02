package p134P5;

import android.os.Parcel;
import android.os.Parcelable;
import p023C5.C0463a;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;

/* renamed from: P5.i */
/* loaded from: classes3.dex */
public final class C3546i extends AbstractC3703a {
    public static final Parcelable.Creator<C3546i> CREATOR = new C0463a(28);

    /* renamed from: m */
    public final int f12883m;

    /* renamed from: n */
    public final boolean f12884n;

    /* renamed from: o */
    public final boolean f12885o;

    /* renamed from: p */
    public final int f12886p;

    /* renamed from: q */
    public final int f12887q;

    public C3546i(int i8, int i9, int i10, boolean z8, boolean z9) {
        this.f12883m = i8;
        this.f12884n = z8;
        this.f12885o = z9;
        this.f12886p = i9;
        this.f12887q = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 1, 4);
        parcel.writeInt(this.f12883m);
        AbstractC1957d.m4065Z(parcel, 2, 4);
        parcel.writeInt(this.f12884n ? 1 : 0);
        AbstractC1957d.m4065Z(parcel, 3, 4);
        parcel.writeInt(this.f12885o ? 1 : 0);
        AbstractC1957d.m4065Z(parcel, 4, 4);
        parcel.writeInt(this.f12886p);
        AbstractC1957d.m4065Z(parcel, 5, 4);
        parcel.writeInt(this.f12887q);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}

package p134P5;

import android.os.Parcel;
import android.os.Parcelable;
import p023C5.C0463a;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;

/* renamed from: P5.g */
/* loaded from: classes3.dex */
public final class C3544g extends AbstractC3703a {
    public static final Parcelable.Creator<C3544g> CREATOR = new C0463a(25);

    /* renamed from: m */
    public final int f12871m;

    /* renamed from: n */
    public final int f12872n;

    /* renamed from: o */
    public final int f12873o;

    /* renamed from: p */
    public final long f12874p;

    /* renamed from: q */
    public final long f12875q;

    /* renamed from: r */
    public final String f12876r;

    /* renamed from: s */
    public final String f12877s;

    /* renamed from: t */
    public final int f12878t;

    /* renamed from: u */
    public final int f12879u;

    public C3544g(int i8, int i9, int i10, long j8, long j9, String str, String str2, int i11, int i12) {
        this.f12871m = i8;
        this.f12872n = i9;
        this.f12873o = i10;
        this.f12874p = j8;
        this.f12875q = j9;
        this.f12876r = str;
        this.f12877s = str2;
        this.f12878t = i11;
        this.f12879u = i12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 1, 4);
        parcel.writeInt(this.f12871m);
        AbstractC1957d.m4065Z(parcel, 2, 4);
        parcel.writeInt(this.f12872n);
        AbstractC1957d.m4065Z(parcel, 3, 4);
        parcel.writeInt(this.f12873o);
        AbstractC1957d.m4065Z(parcel, 4, 8);
        parcel.writeLong(this.f12874p);
        AbstractC1957d.m4065Z(parcel, 5, 8);
        parcel.writeLong(this.f12875q);
        AbstractC1957d.m4058S(parcel, 6, this.f12876r);
        AbstractC1957d.m4058S(parcel, 7, this.f12877s);
        AbstractC1957d.m4065Z(parcel, 8, 4);
        parcel.writeInt(this.f12878t);
        AbstractC1957d.m4065Z(parcel, 9, 4);
        parcel.writeInt(this.f12879u);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}

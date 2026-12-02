package p274f6;

import android.os.Parcel;
import android.os.Parcelable;
import p085J7.AbstractC1957d;
import p101L5.C2959a;
import p134P5.C3552o;
import p134P5.C3563z;
import p142Q5.AbstractC3703a;

/* renamed from: f6.e */
/* loaded from: classes3.dex */
public final class C7324e extends AbstractC3703a {
    public static final Parcelable.Creator<C7324e> CREATOR = new C3563z(11);

    /* renamed from: m */
    public final int f30086m;

    /* renamed from: n */
    public final C2959a f30087n;

    /* renamed from: o */
    public final C3552o f30088o;

    public C7324e(int i8, C2959a c2959a, C3552o c3552o) {
        this.f30086m = i8;
        this.f30087n = c2959a;
        this.f30088o = c3552o;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 1, 4);
        parcel.writeInt(this.f30086m);
        AbstractC1957d.m4057R(parcel, 2, this.f30087n, i8);
        AbstractC1957d.m4057R(parcel, 3, this.f30088o, i8);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}

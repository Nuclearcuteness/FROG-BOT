package p134P5;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p085J7.AbstractC1957d;
import p101L5.C2961c;
import p142Q5.AbstractC3703a;

/* renamed from: P5.y */
/* loaded from: classes3.dex */
public final class C3562y extends AbstractC3703a {
    public static final Parcelable.Creator<C3562y> CREATOR = new C3563z(0);

    /* renamed from: m */
    public Bundle f12923m;

    /* renamed from: n */
    public C2961c[] f12924n;

    /* renamed from: o */
    public int f12925o;

    /* renamed from: p */
    public C3541d f12926p;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4052M(parcel, 1, this.f12923m);
        AbstractC1957d.m4060U(parcel, 2, this.f12924n, i8);
        AbstractC1957d.m4065Z(parcel, 3, 4);
        parcel.writeInt(this.f12925o);
        AbstractC1957d.m4057R(parcel, 4, this.f12926p, i8);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}

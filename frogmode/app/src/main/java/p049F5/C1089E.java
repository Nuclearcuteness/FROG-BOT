package p049F5;

import android.os.Parcel;
import android.os.Parcelable;
import p023C5.C0463a;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;

/* renamed from: F5.E */
/* loaded from: classes3.dex */
public final class C1089E extends AbstractC3703a {
    public static final Parcelable.Creator<C1089E> CREATOR = new C0463a(5);

    /* renamed from: m */
    public final int f3847m;

    public C1089E(int i8) {
        this.f3847m = i8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 2, 4);
        parcel.writeInt(this.f3847m);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}

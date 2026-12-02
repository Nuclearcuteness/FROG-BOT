package p049F5;

import android.os.Parcel;
import android.os.Parcelable;
import p023C5.C0463a;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;

/* renamed from: F5.D */
/* loaded from: classes3.dex */
public final class C1088D extends AbstractC3703a {
    public static final Parcelable.Creator<C1088D> CREATOR = new C0463a(4);

    /* renamed from: m */
    public final boolean f3846m;

    public C1088D(boolean z8) {
        this.f3846m = z8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 2, 4);
        parcel.writeInt(this.f3846m ? 1 : 0);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}

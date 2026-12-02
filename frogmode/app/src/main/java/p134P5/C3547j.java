package p134P5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p023C5.C0463a;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;

/* renamed from: P5.j */
/* loaded from: classes3.dex */
public final class C3547j extends AbstractC3703a {
    public static final Parcelable.Creator<C3547j> CREATOR = new C0463a(24);

    /* renamed from: m */
    public final int f12888m;

    /* renamed from: n */
    public List f12889n;

    public C3547j(int i8, List list) {
        this.f12888m = i8;
        this.f12889n = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 1, 4);
        parcel.writeInt(this.f12888m);
        AbstractC1957d.m4061V(parcel, 2, this.f12889n);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}

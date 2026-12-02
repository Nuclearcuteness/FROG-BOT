package p083J5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p023C5.C0463a;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;

/* renamed from: J5.c */
/* loaded from: classes3.dex */
public final class C1931c extends AbstractC3703a {
    public static final Parcelable.Creator<C1931c> CREATOR = new C0463a(18);

    /* renamed from: m */
    public final String f6970m;

    public C1931c(String str) {
        this.f6970m = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1931c) {
            return AbstractC1929a.m3974e(this.f6970m, ((C1931c) obj).f6970m);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f6970m});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4058S(parcel, 2, this.f6970m);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}

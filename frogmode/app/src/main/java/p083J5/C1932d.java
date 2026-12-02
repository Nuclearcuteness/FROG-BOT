package p083J5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
import p023C5.C0463a;
import p040E5.C0876d;
import p040E5.C0897y;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;

/* renamed from: J5.d */
/* loaded from: classes3.dex */
public final class C1932d extends AbstractC3703a {
    public static final Parcelable.Creator<C1932d> CREATOR = new C0463a(17);

    /* renamed from: m */
    public double f6971m;

    /* renamed from: n */
    public boolean f6972n;

    /* renamed from: o */
    public int f6973o;

    /* renamed from: p */
    public C0876d f6974p;

    /* renamed from: q */
    public int f6975q;

    /* renamed from: r */
    public C0897y f6976r;

    /* renamed from: s */
    public double f6977s;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1932d)) {
            return false;
        }
        C1932d c1932d = (C1932d) obj;
        if (this.f6971m == c1932d.f6971m && this.f6972n == c1932d.f6972n && this.f6973o == c1932d.f6973o && AbstractC1929a.m3974e(this.f6974p, c1932d.f6974p) && this.f6975q == c1932d.f6975q) {
            C0897y c0897y = this.f6976r;
            if (AbstractC1929a.m3974e(c0897y, c0897y) && this.f6977s == c1932d.f6977s) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Double.valueOf(this.f6971m), Boolean.valueOf(this.f6972n), Integer.valueOf(this.f6973o), this.f6974p, Integer.valueOf(this.f6975q), this.f6976r, Double.valueOf(this.f6977s)});
    }

    public final String toString() {
        return String.format(Locale.ROOT, "volume=%f", Double.valueOf(this.f6971m));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 2, 8);
        parcel.writeDouble(this.f6971m);
        AbstractC1957d.m4065Z(parcel, 3, 4);
        parcel.writeInt(this.f6972n ? 1 : 0);
        AbstractC1957d.m4065Z(parcel, 4, 4);
        parcel.writeInt(this.f6973o);
        AbstractC1957d.m4057R(parcel, 5, this.f6974p, i8);
        AbstractC1957d.m4065Z(parcel, 6, 4);
        parcel.writeInt(this.f6975q);
        AbstractC1957d.m4057R(parcel, 7, this.f6976r, i8);
        AbstractC1957d.m4065Z(parcel, 8, 8);
        parcel.writeDouble(this.f6977s);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}

package p071I1;

import android.os.Parcel;
import android.os.Parcelable;
import p023C5.C0463a;

/* renamed from: I1.T */
/* loaded from: classes3.dex */
public final class C1681T implements Parcelable {
    public static final Parcelable.Creator<C1681T> CREATOR = new C0463a(15);

    /* renamed from: A */
    public final boolean f5914A;

    /* renamed from: m */
    public final String f5915m;

    /* renamed from: n */
    public final String f5916n;

    /* renamed from: o */
    public final boolean f5917o;

    /* renamed from: p */
    public final boolean f5918p;

    /* renamed from: q */
    public final int f5919q;

    /* renamed from: r */
    public final int f5920r;

    /* renamed from: s */
    public final String f5921s;

    /* renamed from: t */
    public final boolean f5922t;

    /* renamed from: u */
    public final boolean f5923u;

    /* renamed from: v */
    public final boolean f5924v;

    /* renamed from: w */
    public final boolean f5925w;

    /* renamed from: x */
    public final int f5926x;

    /* renamed from: y */
    public final String f5927y;

    /* renamed from: z */
    public final int f5928z;

    public C1681T(AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u) {
        this.f5915m = abstractComponentCallbacksC1710u.getClass().getName();
        this.f5916n = abstractComponentCallbacksC1710u.f6078q;
        this.f5917o = abstractComponentCallbacksC1710u.f6087z;
        this.f5918p = abstractComponentCallbacksC1710u.f6043B;
        this.f5919q = abstractComponentCallbacksC1710u.f6051J;
        this.f5920r = abstractComponentCallbacksC1710u.f6052K;
        this.f5921s = abstractComponentCallbacksC1710u.f6053L;
        this.f5922t = abstractComponentCallbacksC1710u.f6056O;
        this.f5923u = abstractComponentCallbacksC1710u.f6085x;
        this.f5924v = abstractComponentCallbacksC1710u.f6055N;
        this.f5925w = abstractComponentCallbacksC1710u.f6054M;
        this.f5926x = abstractComponentCallbacksC1710u.f6066Y.ordinal();
        this.f5927y = abstractComponentCallbacksC1710u.f6081t;
        this.f5928z = abstractComponentCallbacksC1710u.f6082u;
        this.f5914A = abstractComponentCallbacksC1710u.f6061T;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f5915m);
        sb.append(" (");
        sb.append(this.f5916n);
        sb.append(")}:");
        if (this.f5917o) {
            sb.append(" fromLayout");
        }
        if (this.f5918p) {
            sb.append(" dynamicContainer");
        }
        int i8 = this.f5920r;
        if (i8 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i8));
        }
        String str = this.f5921s;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f5922t) {
            sb.append(" retainInstance");
        }
        if (this.f5923u) {
            sb.append(" removing");
        }
        if (this.f5924v) {
            sb.append(" detached");
        }
        if (this.f5925w) {
            sb.append(" hidden");
        }
        String str2 = this.f5927y;
        if (str2 != null) {
            sb.append(" targetWho=");
            sb.append(str2);
            sb.append(" targetRequestCode=");
            sb.append(this.f5928z);
        }
        if (this.f5914A) {
            sb.append(" userVisibleHint");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeString(this.f5915m);
        parcel.writeString(this.f5916n);
        parcel.writeInt(this.f5917o ? 1 : 0);
        parcel.writeInt(this.f5918p ? 1 : 0);
        parcel.writeInt(this.f5919q);
        parcel.writeInt(this.f5920r);
        parcel.writeString(this.f5921s);
        parcel.writeInt(this.f5922t ? 1 : 0);
        parcel.writeInt(this.f5923u ? 1 : 0);
        parcel.writeInt(this.f5924v ? 1 : 0);
        parcel.writeInt(this.f5925w ? 1 : 0);
        parcel.writeInt(this.f5926x);
        parcel.writeString(this.f5927y);
        parcel.writeInt(this.f5928z);
        parcel.writeInt(this.f5914A ? 1 : 0);
    }

    public C1681T(Parcel parcel) {
        this.f5915m = parcel.readString();
        this.f5916n = parcel.readString();
        this.f5917o = parcel.readInt() != 0;
        this.f5918p = parcel.readInt() != 0;
        this.f5919q = parcel.readInt();
        this.f5920r = parcel.readInt();
        this.f5921s = parcel.readString();
        this.f5922t = parcel.readInt() != 0;
        this.f5923u = parcel.readInt() != 0;
        this.f5924v = parcel.readInt() != 0;
        this.f5925w = parcel.readInt() != 0;
        this.f5926x = parcel.readInt();
        this.f5927y = parcel.readString();
        this.f5928z = parcel.readInt();
        this.f5914A = parcel.readInt() != 0;
    }
}

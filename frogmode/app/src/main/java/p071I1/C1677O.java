package p071I1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p023C5.C0463a;

/* renamed from: I1.O */
/* loaded from: classes3.dex */
public final class C1677O implements Parcelable {
    public static final Parcelable.Creator<C1677O> CREATOR = new C0463a(14);

    /* renamed from: m */
    public ArrayList f5897m;

    /* renamed from: n */
    public ArrayList f5898n;

    /* renamed from: o */
    public C1690b[] f5899o;

    /* renamed from: p */
    public int f5900p;

    /* renamed from: q */
    public String f5901q = null;

    /* renamed from: r */
    public ArrayList f5902r = new ArrayList();

    /* renamed from: s */
    public ArrayList f5903s = new ArrayList();

    /* renamed from: t */
    public ArrayList f5904t;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeStringList(this.f5897m);
        parcel.writeStringList(this.f5898n);
        parcel.writeTypedArray(this.f5899o, i8);
        parcel.writeInt(this.f5900p);
        parcel.writeString(this.f5901q);
        parcel.writeStringList(this.f5902r);
        parcel.writeTypedList(this.f5903s);
        parcel.writeTypedList(this.f5904t);
    }
}

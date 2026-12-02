package p038E3;

import android.os.Parcel;
import android.os.Parcelable;
import p434y1.AbstractC12058b;

/* renamed from: E3.S */
/* loaded from: classes3.dex */
public final class C0757S extends AbstractC12058b {
    public static final Parcelable.Creator<C0757S> CREATOR = new C0756Q(0);

    /* renamed from: o */
    public Parcelable f2638o;

    public C0757S(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f2638o = parcel.readParcelable(classLoader == null ? AbstractC0747H.class.getClassLoader() : classLoader);
    }

    @Override // p434y1.AbstractC12058b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        super.writeToParcel(parcel, i8);
        parcel.writeParcelable(this.f2638o, 0);
    }
}

package p188W;

import android.os.Parcel;
import android.os.Parcelable;
import p008B.AbstractC0203L;

/* renamed from: W.f0 */
/* loaded from: classes.dex */
public final class C5134f0 implements Parcelable.ClassLoaderCreator {
    /* renamed from: a */
    public static C5136g0 m8393a(Parcel parcel, ClassLoader classLoader) {
        C5112U c5112u;
        if (classLoader == null) {
            classLoader = C5134f0.class.getClassLoader();
        }
        Object readValue = parcel.readValue(classLoader);
        int readInt = parcel.readInt();
        if (readInt == 0) {
            c5112u = C5112U.f20648o;
        } else if (readInt == 1) {
            c5112u = C5112U.f20651r;
        } else {
            if (readInt != 2) {
                throw new IllegalStateException(AbstractC0203L.m513n("Unsupported MutableState policy ", readInt, " was restored"));
            }
            c5112u = C5112U.f20649p;
        }
        return new C5136g0(readValue, c5112u);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return m8393a(parcel, classLoader);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i8) {
        return new C5136g0[i8];
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return m8393a(parcel, null);
    }
}

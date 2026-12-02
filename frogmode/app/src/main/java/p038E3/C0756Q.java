package p038E3;

import android.os.Parcel;
import android.os.Parcelable;
import p358p.C10432a1;
import p434y1.AbstractC12058b;

/* renamed from: E3.Q */
/* loaded from: classes3.dex */
public final class C0756Q implements Parcelable.ClassLoaderCreator {

    /* renamed from: a */
    public final /* synthetic */ int f2637a;

    public /* synthetic */ C0756Q(int i8) {
        this.f2637a = i8;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f2637a) {
            case 0:
                return new C0757S(parcel, null);
            case 1:
                return new C10432a1(parcel, null);
            default:
                if (parcel.readParcelable(null) == null) {
                    return AbstractC12058b.f50851n;
                }
                throw new IllegalStateException("superState must be null");
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i8) {
        switch (this.f2637a) {
            case 0:
                return new C0757S[i8];
            case 1:
                return new C10432a1[i8];
            default:
                return new AbstractC12058b[i8];
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f2637a) {
            case 0:
                return new C0757S(parcel, classLoader);
            case 1:
                return new C10432a1(parcel, classLoader);
            default:
                if (parcel.readParcelable(classLoader) == null) {
                    return AbstractC12058b.f50851n;
                }
                throw new IllegalStateException("superState must be null");
        }
    }
}

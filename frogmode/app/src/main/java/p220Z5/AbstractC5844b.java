package p220Z5;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import p349o.AbstractC10303E;

/* renamed from: Z5.b */
/* loaded from: classes3.dex */
public abstract class AbstractC5844b {

    /* renamed from: a */
    public static final /* synthetic */ int f23056a = 0;

    static {
        AbstractC5844b.class.getClassLoader();
    }

    /* renamed from: a */
    public static Parcelable m9631a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }

    /* renamed from: b */
    public static void m9632b(Parcel parcel) {
        int dataAvail = parcel.dataAvail();
        if (dataAvail > 0) {
            throw new BadParcelableException(AbstractC10303E.m16467u(dataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }
}

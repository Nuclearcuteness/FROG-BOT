package p067H5;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import p058G5.C1301d;
import p058G5.C1320w;
import p083J5.C1930b;

/* renamed from: H5.k */
/* loaded from: classes3.dex */
public abstract class AbstractC1484k {

    /* renamed from: a */
    public static final C1930b f5205a = new C1930b("MediaSessionUtils", null);

    /* renamed from: a */
    public static ArrayList m3182a(C1320w c1320w) {
        try {
            Parcel m9626D0 = c1320w.m9626D0(c1320w.m9630k0(), 3);
            ArrayList createTypedArrayList = m9626D0.createTypedArrayList(C1301d.CREATOR);
            m9626D0.recycle();
            return createTypedArrayList;
        } catch (RemoteException e3) {
            Object[] objArr = {"getNotificationActions", C1320w.class.getSimpleName()};
            C1930b c1930b = f5205a;
            Log.e(c1930b.f6967a, c1930b.m3979d("Unable to call %s on %s.", objArr), e3);
            return null;
        }
    }

    /* renamed from: b */
    public static int[] m3183b(C1320w c1320w) {
        try {
            Parcel m9626D0 = c1320w.m9626D0(c1320w.m9630k0(), 4);
            int[] createIntArray = m9626D0.createIntArray();
            m9626D0.recycle();
            return createIntArray;
        } catch (RemoteException e3) {
            Object[] objArr = {"getCompactViewActionIndices", C1320w.class.getSimpleName()};
            C1930b c1930b = f5205a;
            Log.e(c1930b.f6967a, c1930b.m3979d("Unable to call %s on %s.", objArr), e3);
            return null;
        }
    }
}

package p172U1;

import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Arrays;
import java.util.List;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;

/* renamed from: U1.f */
/* loaded from: classes3.dex */
public final class BinderC4685f extends Binder {

    /* renamed from: f */
    public static final int f18331f;

    /* renamed from: e */
    public final AbstractC8318Q f18332e;

    static {
        f18331f = Build.VERSION.SDK_INT >= 30 ? IBinder.getSuggestedMaxIpcSizeBytes() : 65536;
    }

    public BinderC4685f(List list) {
        this.f18332e = AbstractC8318Q.m13922p(list);
    }

    /* renamed from: a */
    public static AbstractC8318Q m7767a(IBinder iBinder) {
        int readInt;
        if (iBinder instanceof BinderC4685f) {
            return ((BinderC4685f) iBinder).f18332e;
        }
        C8316O c8316o = AbstractC8318Q.f35904n;
        AbstractC8367u.m13979g(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i8 = 1;
        int i9 = 0;
        int i10 = 0;
        while (i8 != 0) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInt(i9);
                try {
                    iBinder.transact(1, obtain, obtain2, 0);
                    while (true) {
                        readInt = obtain2.readInt();
                        if (readInt == 1) {
                            Bundle readBundle = obtain2.readBundle();
                            readBundle.getClass();
                            int i11 = i10 + 1;
                            int m13903g = AbstractC8312K.m13903g(objArr.length, i11);
                            if (m13903g > objArr.length) {
                                objArr = Arrays.copyOf(objArr, m13903g);
                            }
                            objArr[i10] = readBundle;
                            i9++;
                            i10 = i11;
                        }
                    }
                    obtain2.recycle();
                    obtain.recycle();
                    i8 = readInt;
                } catch (RemoteException e3) {
                    throw new RuntimeException(e3);
                }
            } catch (Throwable th) {
                obtain2.recycle();
                obtain.recycle();
                throw th;
            }
        }
        return AbstractC8318Q.m13920n(i10, objArr);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i8, Parcel parcel, Parcel parcel2, int i9) {
        if (i8 != 1) {
            return super.onTransact(i8, parcel, parcel2, i9);
        }
        if (parcel2 == null) {
            return false;
        }
        AbstractC8318Q abstractC8318Q = this.f18332e;
        int size = abstractC8318Q.size();
        int readInt = parcel.readInt();
        while (readInt < size && parcel2.dataSize() < f18331f) {
            parcel2.writeInt(1);
            parcel2.writeBundle((Bundle) abstractC8318Q.get(readInt));
            readInt++;
        }
        parcel2.writeInt(readInt < size ? 2 : 0);
        return true;
    }
}

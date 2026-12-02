package p240b6;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p185V5.BinderC5038b;
import p203X5.AbstractBinderC5666b;

/* renamed from: b6.a */
/* loaded from: classes3.dex */
public abstract class AbstractBinderC6427a extends Binder implements IInterface {
    @Override // android.os.Binder
    public boolean onTransact(int i8, Parcel parcel, Parcel parcel2, int i9) {
        if (i8 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i8, parcel, parcel2, i9)) {
            return true;
        }
        AbstractBinderC5666b abstractBinderC5666b = (AbstractBinderC5666b) this;
        if (i8 == 1) {
            abstractBinderC5666b.init(BinderC5038b.m8218Q1(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }
        if (i8 == 2) {
            String readString = parcel.readString();
            int i10 = AbstractC6428b.f25930a;
            boolean booleanFlagValue = abstractBinderC5666b.getBooleanFlagValue(readString, parcel.readInt() != 0, parcel.readInt());
            parcel2.writeNoException();
            parcel2.writeInt(booleanFlagValue ? 1 : 0);
            return true;
        }
        if (i8 == 3) {
            int intFlagValue = abstractBinderC5666b.getIntFlagValue(parcel.readString(), parcel.readInt(), parcel.readInt());
            parcel2.writeNoException();
            parcel2.writeInt(intFlagValue);
            return true;
        }
        if (i8 == 4) {
            long longFlagValue = abstractBinderC5666b.getLongFlagValue(parcel.readString(), parcel.readLong(), parcel.readInt());
            parcel2.writeNoException();
            parcel2.writeLong(longFlagValue);
            return true;
        }
        if (i8 != 5) {
            return false;
        }
        String stringFlagValue = abstractBinderC5666b.getStringFlagValue(parcel.readString(), parcel.readString(), parcel.readInt());
        parcel2.writeNoException();
        parcel2.writeString(stringFlagValue);
        return true;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }
}

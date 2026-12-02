package p049F5;

import android.os.Parcel;
import com.google.android.gms.internal.cast.AbstractC6753u;
import p185V5.BinderC5038b;
import p185V5.InterfaceC5037a;
import p229a6.AbstractBinderC6024a;

/* renamed from: F5.B */
/* loaded from: classes3.dex */
public final class BinderC1086B extends AbstractBinderC6024a {

    /* renamed from: f */
    public final InterfaceC1101i f3842f;

    /* renamed from: g */
    public final Class f3843g;

    public BinderC1086B(InterfaceC1101i interfaceC1101i) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", 1);
        this.f3842f = interfaceC1101i;
        this.f3843g = C1096d.class;
    }

    @Override // p229a6.AbstractBinderC6024a
    /* renamed from: P1 */
    public final boolean mo2177P1(int i8, Parcel parcel, Parcel parcel2) {
        Class cls = this.f3843g;
        InterfaceC1101i interfaceC1101i = this.f3842f;
        switch (i8) {
            case 1:
                BinderC5038b binderC5038b = new BinderC5038b(interfaceC1101i);
                parcel2.writeNoException();
                AbstractC6753u.m12047d(parcel2, binderC5038b);
                return true;
            case 2:
                InterfaceC5037a m8218Q1 = BinderC5038b.m8218Q1(parcel.readStrongBinder());
                AbstractC6753u.m12045b(parcel);
                AbstractC1099g abstractC1099g = (AbstractC1099g) BinderC5038b.m8219R1(m8218Q1);
                if (cls.isInstance(abstractC1099g) && interfaceC1101i != null) {
                    interfaceC1101i.mo1080t((AbstractC1099g) cls.cast(abstractC1099g));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                InterfaceC5037a m8218Q12 = BinderC5038b.m8218Q1(parcel.readStrongBinder());
                String readString = parcel.readString();
                AbstractC6753u.m12045b(parcel);
                AbstractC1099g abstractC1099g2 = (AbstractC1099g) BinderC5038b.m8219R1(m8218Q12);
                if (cls.isInstance(abstractC1099g2) && interfaceC1101i != null) {
                    interfaceC1101i.mo1073h((AbstractC1099g) cls.cast(abstractC1099g2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                InterfaceC5037a m8218Q13 = BinderC5038b.m8218Q1(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                AbstractC6753u.m12045b(parcel);
                AbstractC1099g abstractC1099g3 = (AbstractC1099g) BinderC5038b.m8219R1(m8218Q13);
                if (cls.isInstance(abstractC1099g3) && interfaceC1101i != null) {
                    interfaceC1101i.mo1083w((AbstractC1099g) cls.cast(abstractC1099g3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                InterfaceC5037a m8218Q14 = BinderC5038b.m8218Q1(parcel.readStrongBinder());
                AbstractC6753u.m12045b(parcel);
                AbstractC1099g abstractC1099g4 = (AbstractC1099g) BinderC5038b.m8219R1(m8218Q14);
                if (cls.isInstance(abstractC1099g4) && interfaceC1101i != null) {
                    interfaceC1101i.mo1076o((AbstractC1099g) cls.cast(abstractC1099g4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                InterfaceC5037a m8218Q15 = BinderC5038b.m8218Q1(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                AbstractC6753u.m12045b(parcel);
                AbstractC1099g abstractC1099g5 = (AbstractC1099g) BinderC5038b.m8219R1(m8218Q15);
                if (cls.isInstance(abstractC1099g5) && interfaceC1101i != null) {
                    interfaceC1101i.mo1072g((AbstractC1099g) cls.cast(abstractC1099g5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                InterfaceC5037a m8218Q16 = BinderC5038b.m8218Q1(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                AbstractC6753u.m12045b(parcel);
                AbstractC1099g abstractC1099g6 = (AbstractC1099g) BinderC5038b.m8219R1(m8218Q16);
                if (cls.isInstance(abstractC1099g6) && interfaceC1101i != null) {
                    interfaceC1101i.mo1074i((AbstractC1099g) cls.cast(abstractC1099g6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                InterfaceC5037a m8218Q17 = BinderC5038b.m8218Q1(parcel.readStrongBinder());
                int i9 = AbstractC6753u.f27176a;
                boolean z8 = parcel.readInt() != 0;
                AbstractC6753u.m12045b(parcel);
                AbstractC1099g abstractC1099g7 = (AbstractC1099g) BinderC5038b.m8219R1(m8218Q17);
                if (cls.isInstance(abstractC1099g7) && interfaceC1101i != null) {
                    interfaceC1101i.mo1077p((AbstractC1099g) cls.cast(abstractC1099g7), z8);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                InterfaceC5037a m8218Q18 = BinderC5038b.m8218Q1(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                AbstractC6753u.m12045b(parcel);
                AbstractC1099g abstractC1099g8 = (AbstractC1099g) BinderC5038b.m8219R1(m8218Q18);
                if (cls.isInstance(abstractC1099g8) && interfaceC1101i != null) {
                    interfaceC1101i.mo1068a((AbstractC1099g) cls.cast(abstractC1099g8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                InterfaceC5037a m8218Q19 = BinderC5038b.m8218Q1(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                AbstractC6753u.m12045b(parcel);
                AbstractC1099g abstractC1099g9 = (AbstractC1099g) BinderC5038b.m8219R1(m8218Q19);
                if (cls.isInstance(abstractC1099g9) && interfaceC1101i != null) {
                    interfaceC1101i.mo1078r((AbstractC1099g) cls.cast(abstractC1099g9), readInt4);
                }
                parcel2.writeNoException();
                return true;
            case 11:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            default:
                return false;
        }
    }
}

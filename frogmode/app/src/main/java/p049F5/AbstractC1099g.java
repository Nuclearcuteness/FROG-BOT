package p049F5;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.AbstractC6685d;
import com.google.android.gms.internal.cast.C6697g;
import p083J5.C1930b;
import p134P5.AbstractC3556s;
import p185V5.BinderC5038b;
import p185V5.InterfaceC5037a;

/* renamed from: F5.g */
/* loaded from: classes3.dex */
public abstract class AbstractC1099g {

    /* renamed from: b */
    public static final C1930b f3900b = new C1930b("Session", null);

    /* renamed from: a */
    public final InterfaceC1117y f3901a;

    public AbstractC1099g(Context context, String str, String str2) {
        InterfaceC1117y interfaceC1117y;
        try {
            interfaceC1117y = AbstractC6685d.m11930b(context).m11992T1(str, str2, new BinderC1085A(this));
        } catch (C1097e | RemoteException e3) {
            AbstractC6685d.f26976a.m3976a(e3, "Unable to call %s on %s.", "newSessionImpl", C6697g.class.getSimpleName());
            interfaceC1117y = null;
        }
        this.f3901a = interfaceC1117y;
    }

    /* renamed from: a */
    public final void m2212a(int i8) {
        InterfaceC1117y interfaceC1117y = this.f3901a;
        if (interfaceC1117y == null) {
            return;
        }
        try {
            C1115w c1115w = (C1115w) interfaceC1117y;
            Parcel m9630k0 = c1115w.m9630k0();
            m9630k0.writeInt(i8);
            c1115w.m9627P1(m9630k0, 13);
        } catch (RemoteException e3) {
            f3900b.m3976a(e3, "Unable to call %s on %s.", "notifySessionEnded", InterfaceC1117y.class.getSimpleName());
        }
    }

    /* renamed from: b */
    public final int m2213b() {
        AbstractC3556s.m6541b();
        InterfaceC1117y interfaceC1117y = this.f3901a;
        if (interfaceC1117y != null) {
            try {
                C1115w c1115w = (C1115w) interfaceC1117y;
                Parcel m9626D0 = c1115w.m9626D0(c1115w.m9630k0(), 17);
                int readInt = m9626D0.readInt();
                m9626D0.recycle();
                if (readInt >= 211100000) {
                    C1115w c1115w2 = (C1115w) interfaceC1117y;
                    Parcel m9626D02 = c1115w2.m9626D0(c1115w2.m9630k0(), 18);
                    int readInt2 = m9626D02.readInt();
                    m9626D02.recycle();
                    return readInt2;
                }
            } catch (RemoteException e3) {
                f3900b.m3976a(e3, "Unable to call %s on %s.", "getSessionStartType", InterfaceC1117y.class.getSimpleName());
            }
        }
        return 0;
    }

    /* renamed from: c */
    public final InterfaceC5037a m2214c() {
        InterfaceC1117y interfaceC1117y = this.f3901a;
        if (interfaceC1117y != null) {
            try {
                C1115w c1115w = (C1115w) interfaceC1117y;
                Parcel m9626D0 = c1115w.m9626D0(c1115w.m9630k0(), 1);
                InterfaceC5037a m8218Q1 = BinderC5038b.m8218Q1(m9626D0.readStrongBinder());
                m9626D0.recycle();
                return m8218Q1;
            } catch (RemoteException e3) {
                f3900b.m3976a(e3, "Unable to call %s on %s.", "getWrappedObject", InterfaceC1117y.class.getSimpleName());
            }
        }
        return null;
    }
}

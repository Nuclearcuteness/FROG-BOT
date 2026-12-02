package p049F5;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.internal.cast.AbstractC6753u;
import p083J5.C1930b;
import p134P5.AbstractC3556s;
import p185V5.BinderC5038b;
import p185V5.InterfaceC5037a;

/* renamed from: F5.h */
/* loaded from: classes3.dex */
public final class C1100h {

    /* renamed from: c */
    public static final C1930b f3902c = new C1930b("SessionManager", null);

    /* renamed from: a */
    public final C1118z f3903a;

    /* renamed from: b */
    public final Context f3904b;

    public C1100h(C1118z c1118z, Context context) {
        this.f3903a = c1118z;
        this.f3904b = context;
    }

    /* renamed from: a */
    public final void m2215a(InterfaceC1101i interfaceC1101i) {
        if (interfaceC1101i == null) {
            throw new NullPointerException("SessionManagerListener can't be null");
        }
        AbstractC3556s.m6541b();
        try {
            C1118z c1118z = this.f3903a;
            BinderC1086B binderC1086B = new BinderC1086B(interfaceC1101i);
            Parcel m9630k0 = c1118z.m9630k0();
            AbstractC6753u.m12047d(m9630k0, binderC1086B);
            c1118z.m9627P1(m9630k0, 2);
        } catch (RemoteException e3) {
            f3902c.m3976a(e3, "Unable to call %s on %s.", "addSessionManagerListener", C1118z.class.getSimpleName());
        }
    }

    /* renamed from: b */
    public final void m2216b(boolean z8) {
        C1930b c1930b = f3902c;
        AbstractC3556s.m6541b();
        try {
            Log.i(c1930b.f6967a, c1930b.m3979d("End session for %s", this.f3904b.getPackageName()));
            C1118z c1118z = this.f3903a;
            Parcel m9630k0 = c1118z.m9630k0();
            int i8 = AbstractC6753u.f27176a;
            m9630k0.writeInt(1);
            m9630k0.writeInt(z8 ? 1 : 0);
            c1118z.m9627P1(m9630k0, 6);
        } catch (RemoteException e3) {
            c1930b.m3976a(e3, "Unable to call %s on %s.", "endCurrentSession", C1118z.class.getSimpleName());
        }
    }

    /* renamed from: c */
    public final C1096d m2217c() {
        AbstractC3556s.m6541b();
        AbstractC1099g m2218d = m2218d();
        if (m2218d == null || !(m2218d instanceof C1096d)) {
            return null;
        }
        return (C1096d) m2218d;
    }

    /* renamed from: d */
    public final AbstractC1099g m2218d() {
        AbstractC3556s.m6541b();
        try {
            C1118z c1118z = this.f3903a;
            Parcel m9626D0 = c1118z.m9626D0(c1118z.m9630k0(), 1);
            InterfaceC5037a m8218Q1 = BinderC5038b.m8218Q1(m9626D0.readStrongBinder());
            m9626D0.recycle();
            return (AbstractC1099g) BinderC5038b.m8219R1(m8218Q1);
        } catch (RemoteException e3) {
            f3902c.m3976a(e3, "Unable to call %s on %s.", "getWrappedCurrentSession", C1118z.class.getSimpleName());
            return null;
        }
    }

    /* renamed from: e */
    public final void m2219e(InterfaceC1101i interfaceC1101i) {
        AbstractC3556s.m6541b();
        if (interfaceC1101i == null) {
            return;
        }
        try {
            C1118z c1118z = this.f3903a;
            BinderC1086B binderC1086B = new BinderC1086B(interfaceC1101i);
            Parcel m9630k0 = c1118z.m9630k0();
            AbstractC6753u.m12047d(m9630k0, binderC1086B);
            c1118z.m9627P1(m9630k0, 3);
        } catch (RemoteException e3) {
            f3902c.m3976a(e3, "Unable to call %s on %s.", "removeSessionManagerListener", C1118z.class.getSimpleName());
        }
    }
}

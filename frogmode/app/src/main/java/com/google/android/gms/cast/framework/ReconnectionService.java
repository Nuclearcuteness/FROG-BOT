package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.AbstractC6685d;
import com.google.android.gms.internal.cast.AbstractC6753u;
import com.google.android.gms.internal.cast.C6697g;
import p049F5.C1094b;
import p049F5.C1097e;
import p049F5.C1100h;
import p049F5.C1103k;
import p049F5.C1111s;
import p049F5.C1112t;
import p049F5.C1118z;
import p049F5.InterfaceC1114v;
import p083J5.C1930b;
import p134P5.AbstractC3556s;
import p185V5.BinderC5038b;
import p185V5.InterfaceC5037a;

/* loaded from: classes3.dex */
public class ReconnectionService extends Service {

    /* renamed from: n */
    public static final C1930b f26672n = new C1930b("ReconnectionService", null);

    /* renamed from: m */
    public InterfaceC1114v f26673m;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        InterfaceC1114v interfaceC1114v = this.f26673m;
        if (interfaceC1114v != null) {
            try {
                C1112t c1112t = (C1112t) interfaceC1114v;
                Parcel m9630k0 = c1112t.m9630k0();
                AbstractC6753u.m12046c(m9630k0, intent);
                Parcel m9626D0 = c1112t.m9626D0(m9630k0, 3);
                IBinder readStrongBinder = m9626D0.readStrongBinder();
                m9626D0.recycle();
                return readStrongBinder;
            } catch (RemoteException e3) {
                f26672n.m3976a(e3, "Unable to call %s on %s.", "onBind", InterfaceC1114v.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        InterfaceC5037a interfaceC5037a;
        InterfaceC5037a interfaceC5037a2;
        C1094b m2205b = C1094b.m2205b(this);
        m2205b.getClass();
        AbstractC3556s.m6541b();
        C1100h c1100h = m2205b.f3861c;
        c1100h.getClass();
        InterfaceC1114v interfaceC1114v = null;
        try {
            C1118z c1118z = c1100h.f3903a;
            Parcel m9626D0 = c1118z.m9626D0(c1118z.m9630k0(), 7);
            interfaceC5037a = BinderC5038b.m8218Q1(m9626D0.readStrongBinder());
            m9626D0.recycle();
        } catch (RemoteException e3) {
            C1100h.f3902c.m3976a(e3, "Unable to call %s on %s.", "getWrappedThis", C1118z.class.getSimpleName());
            interfaceC5037a = null;
        }
        AbstractC3556s.m6541b();
        C1103k c1103k = m2205b.f3862d;
        c1103k.getClass();
        try {
            C1111s c1111s = c1103k.f3907a;
            Parcel m9626D02 = c1111s.m9626D0(c1111s.m9630k0(), 5);
            interfaceC5037a2 = BinderC5038b.m8218Q1(m9626D02.readStrongBinder());
            m9626D02.recycle();
        } catch (RemoteException e8) {
            C1103k.f3906b.m3976a(e8, "Unable to call %s on %s.", "getWrappedThis", C1111s.class.getSimpleName());
            interfaceC5037a2 = null;
        }
        C1930b c1930b = AbstractC6685d.f26976a;
        if (interfaceC5037a != null && interfaceC5037a2 != null) {
            try {
                interfaceC1114v = AbstractC6685d.m11930b(getApplicationContext()).m11991S1(new BinderC5038b(this), interfaceC5037a, interfaceC5037a2);
            } catch (C1097e | RemoteException e9) {
                AbstractC6685d.f26976a.m3976a(e9, "Unable to call %s on %s.", "newReconnectionServiceImpl", C6697g.class.getSimpleName());
            }
        }
        this.f26673m = interfaceC1114v;
        if (interfaceC1114v != null) {
            try {
                C1112t c1112t = (C1112t) interfaceC1114v;
                c1112t.m9627P1(c1112t.m9630k0(), 1);
            } catch (RemoteException e10) {
                f26672n.m3976a(e10, "Unable to call %s on %s.", "onCreate", InterfaceC1114v.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        InterfaceC1114v interfaceC1114v = this.f26673m;
        if (interfaceC1114v != null) {
            try {
                C1112t c1112t = (C1112t) interfaceC1114v;
                c1112t.m9627P1(c1112t.m9630k0(), 4);
            } catch (RemoteException e3) {
                f26672n.m3976a(e3, "Unable to call %s on %s.", "onDestroy", InterfaceC1114v.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i8, int i9) {
        InterfaceC1114v interfaceC1114v = this.f26673m;
        if (interfaceC1114v != null) {
            try {
                C1112t c1112t = (C1112t) interfaceC1114v;
                Parcel m9630k0 = c1112t.m9630k0();
                AbstractC6753u.m12046c(m9630k0, intent);
                m9630k0.writeInt(i8);
                m9630k0.writeInt(i9);
                Parcel m9626D0 = c1112t.m9626D0(m9630k0, 2);
                int readInt = m9626D0.readInt();
                m9626D0.recycle();
                return readInt;
            } catch (RemoteException e3) {
                f26672n.m3976a(e3, "Unable to call %s on %s.", "onStartCommand", InterfaceC1114v.class.getSimpleName());
            }
        }
        return 2;
    }
}

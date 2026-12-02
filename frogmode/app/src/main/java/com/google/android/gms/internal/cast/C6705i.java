package com.google.android.gms.internal.cast;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import p083J5.C1930b;
import p134P5.AbstractC3556s;
import p436y3.AbstractC12105q;
import p436y3.C12066A;
import p436y3.C12068C;

/* renamed from: com.google.android.gms.internal.cast.i */
/* loaded from: classes3.dex */
public final class C6705i extends AbstractC12105q {

    /* renamed from: b */
    public static final C1930b f27052b = new C1930b("MediaRouterCallback", null);

    /* renamed from: a */
    public final C6701h f27053a;

    public C6705i(C6701h c6701h) {
        AbstractC3556s.m6544e(c6701h);
        this.f27053a = c6701h;
    }

    @Override // p436y3.AbstractC12105q
    /* renamed from: d */
    public final void mo10621d(C12068C c12068c, C12066A c12066a) {
        try {
            C6701h c6701h = this.f27053a;
            String str = c12066a.f50909c;
            Bundle bundle = c12066a.f50924r;
            Parcel m9630k0 = c6701h.m9630k0();
            m9630k0.writeString(str);
            AbstractC6753u.m12046c(m9630k0, bundle);
            c6701h.m9627P1(m9630k0, 1);
        } catch (RemoteException e3) {
            f27052b.m3976a(e3, "Unable to call %s on %s.", "onRouteAdded", C6701h.class.getSimpleName());
        }
    }

    @Override // p436y3.AbstractC12105q
    /* renamed from: e */
    public final void mo10622e(C12068C c12068c, C12066A c12066a) {
        try {
            C6701h c6701h = this.f27053a;
            String str = c12066a.f50909c;
            Bundle bundle = c12066a.f50924r;
            Parcel m9630k0 = c6701h.m9630k0();
            m9630k0.writeString(str);
            AbstractC6753u.m12046c(m9630k0, bundle);
            c6701h.m9627P1(m9630k0, 2);
        } catch (RemoteException e3) {
            f27052b.m3976a(e3, "Unable to call %s on %s.", "onRouteChanged", C6701h.class.getSimpleName());
        }
    }

    @Override // p436y3.AbstractC12105q
    /* renamed from: f */
    public final void mo10623f(C12068C c12068c, C12066A c12066a) {
        try {
            C6701h c6701h = this.f27053a;
            String str = c12066a.f50909c;
            Bundle bundle = c12066a.f50924r;
            Parcel m9630k0 = c6701h.m9630k0();
            m9630k0.writeString(str);
            AbstractC6753u.m12046c(m9630k0, bundle);
            c6701h.m9627P1(m9630k0, 3);
        } catch (RemoteException e3) {
            f27052b.m3976a(e3, "Unable to call %s on %s.", "onRouteRemoved", C6701h.class.getSimpleName());
        }
    }

    @Override // p436y3.AbstractC12105q
    /* renamed from: h */
    public final void mo12000h(C12068C c12068c, C12066A c12066a, int i8) {
        CastDevice m11601b;
        String str;
        CastDevice m11601b2;
        C6701h c6701h = this.f27053a;
        Integer valueOf = Integer.valueOf(i8);
        String str2 = c12066a.f50909c;
        Object[] objArr = {valueOf, str2};
        C1930b c1930b = f27052b;
        Log.i(c1930b.f6967a, c1930b.m3979d("onRouteSelected with reason = %d, routeId = %s", objArr));
        if (c12066a.f50917k != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (m11601b = CastDevice.m11601b(c12066a.f50924r)) != null) {
                    String str3 = m11601b.f26624m;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    c12068c.getClass();
                    for (C12066A c12066a2 : C12068C.m19247f()) {
                        str = c12066a2.f50909c;
                        if (str != null && !str.endsWith("-groupRoute") && (m11601b2 = CastDevice.m11601b(c12066a2.f50924r)) != null) {
                            String str4 = m11601b2.f26624m;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                c1930b.m3977b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e3) {
                c1930b.m3976a(e3, "Unable to call %s on %s.", "onRouteSelected", C6701h.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel m9626D0 = c6701h.m9626D0(c6701h.m9630k0(), 7);
        int readInt = m9626D0.readInt();
        m9626D0.recycle();
        if (readInt < 220400000) {
            Bundle bundle = c12066a.f50924r;
            Parcel m9630k0 = c6701h.m9630k0();
            m9630k0.writeString(str);
            AbstractC6753u.m12046c(m9630k0, bundle);
            c6701h.m9627P1(m9630k0, 4);
            return;
        }
        Bundle bundle2 = c12066a.f50924r;
        Parcel m9630k02 = c6701h.m9630k0();
        m9630k02.writeString(str);
        m9630k02.writeString(str2);
        AbstractC6753u.m12046c(m9630k02, bundle2);
        c6701h.m9627P1(m9630k02, 8);
    }

    @Override // p436y3.AbstractC12105q
    /* renamed from: j */
    public final void mo12001j(C12068C c12068c, C12066A c12066a, int i8) {
        Integer valueOf = Integer.valueOf(i8);
        String str = c12066a.f50909c;
        Object[] objArr = {valueOf, str};
        C1930b c1930b = f27052b;
        Log.i(c1930b.f6967a, c1930b.m3979d("onRouteUnselected with reason = %d, routeId = %s", objArr));
        if (c12066a.f50917k != 1) {
            c1930b.m3977b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            C6701h c6701h = this.f27053a;
            Bundle bundle = c12066a.f50924r;
            Parcel m9630k0 = c6701h.m9630k0();
            m9630k0.writeString(str);
            AbstractC6753u.m12046c(m9630k0, bundle);
            m9630k0.writeInt(i8);
            c6701h.m9627P1(m9630k0, 6);
        } catch (RemoteException e3) {
            c1930b.m3976a(e3, "Unable to call %s on %s.", "onRouteUnselected", C6701h.class.getSimpleName());
        }
    }
}

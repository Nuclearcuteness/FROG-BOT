package p300i5;

import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p231ui.viewinterop.AbstractC6102a;
import java.util.Iterator;
import p008B.AbstractC0203L;
import p008B.AbstractC0254s;
import p041E6.C0900B;
import p041E6.C0913l;
import p044F0.InterfaceC0997J;
import p049F5.C1094b;
import p050F6.AbstractC1148q;
import p062H0.C1386i;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p109M4.C3057n0;
import p141Q4.AbstractC3682f;
import p141Q4.C3679c;
import p150R4.C3857a;
import p159S4.C4124X0;
import p162T.AbstractC4362g2;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p273f5.C7267i0;
import p273f5.C7312x0;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p359p0.C10548x;
import p436y3.C12068C;
import p436y3.C12104p;

/* renamed from: i5.l */
/* loaded from: classes3.dex */
public abstract class AbstractC8150l {

    /* renamed from: a */
    public static final float f34733a = 24;

    /* renamed from: a */
    public static final void m13770a(InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        Object m7903z;
        Object m7903z2;
        float f8;
        c5155q.m8509a0(-1513524827);
        if ((i8 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(context);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8520g || m8497O == obj) {
                try {
                    m7903z = C12068C.m19245d(context);
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                m8497O = (C12068C) m7903z;
                c5155q.m8525i0(m8497O);
            }
            Object obj2 = (C12068C) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8520g2 = c5155q.m8520g(context);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g2 || m8497O2 == obj) {
                try {
                    m7903z2 = C1094b.m2205b(context).m2207a();
                } catch (Throwable th2) {
                    m7903z2 = AbstractC4759u.m7903z(th2);
                }
                m8497O2 = (C12104p) (m7903z2 instanceof C0913l ? null : m7903z2);
                c5155q.m8525i0(m8497O2);
            }
            Object obj3 = (C12104p) m8497O2;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == obj) {
                m507h = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m507h;
            c5155q.m8536q(false);
            boolean m6847i = ((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i();
            float f9 = m6847i ? 48 : 36;
            float f10 = m6847i ? 24 : 19;
            InterfaceC7738q m10221l = AbstractC6079e.m10221l(c7735n, f9);
            C1522f c1522f = AbstractC1523g.f5359a;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC10102f.m16047N(m10221l, c1522f), C10548x.m17061c(m6847i ? 0.58f : 0.42f, C10548x.f44714b), c1522f);
            c5155q.m8506Y(-1746271574);
            boolean m8524i = c5155q.m8524i(obj2) | c5155q.m8524i(obj3);
            Object m8497O3 = c5155q.m8497O();
            if (m8524i || m8497O3 == obj) {
                f8 = f10;
                Object c7267i0 = new C7267i0(obj2, obj3, interfaceC5122Z, false, 4);
                c5155q.m8525i0(c7267i0);
                m8497O3 = c7267i0;
            } else {
                f8 = f10;
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8578d(obj2, obj3, (InterfaceC5042c) m8497O3, c5155q);
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                c5155q.m8506Y(-848958478);
                InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
                int i9 = c5155q.f20740P;
                InterfaceC5142j0 m8533n = c5155q.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, interfaceC7738q);
                InterfaceC1392l.f4899d.getClass();
                InterfaceC5040a interfaceC5040a = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(interfaceC5040a);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                C1386i c1386i = C1390k.f4896g;
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                    AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                AbstractC0254s.m583a(m10176b, c5155q, 0);
                InterfaceC7738q m16142u0 = AbstractC10108l.m16142u0(AbstractC6079e.f24408c, f8 / f34733a);
                c5155q.m8506Y(-1633490746);
                boolean m8524i2 = c5155q.m8524i(context);
                Object m8497O4 = c5155q.m8497O();
                if (m8524i2 || m8497O4 == obj) {
                    m8497O4 = new C4124X0(context, 4);
                    c5155q.m8525i0(m8497O4);
                }
                c5155q.m8536q(false);
                AbstractC6102a.m10281b((InterfaceC5042c) m8497O4, m16142u0, null, c5155q, 0, 4);
                c5155q.m8536q(true);
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(-847634065);
                c5155q.m8506Y(5004770);
                boolean m8524i3 = c5155q.m8524i(context);
                Object m8497O5 = c5155q.m8497O();
                if (m8524i3 || m8497O5 == obj) {
                    m8497O5 = new C7312x0(context, 2);
                    c5155q.m8525i0(m8497O5);
                }
                c5155q.m8536q(false);
                AbstractC4362g2.m7468c((InterfaceC5040a) m8497O5, interfaceC7738q, false, null, AbstractC6929b.m12224b(-1607777276, new C8120i(m10176b, f8), c5155q), c5155q, 196656, 28);
                c5155q.m8536q(false);
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3857a(interfaceC7738q, i8, 5);
        }
    }

    /* renamed from: b */
    public static final void m13771b(Context context) {
        Object m7903z;
        Iterator it = AbstractC1148q.m2345h0(new Intent("android.settings.CAST_SETTINGS"), new Intent("android.settings.WIFI_DISPLAY_SETTINGS"), new Intent("android.settings.WIRELESS_SETTINGS")).iterator();
        while (it.hasNext()) {
            try {
                context.startActivity((Intent) it.next());
                m7903z = C0900B.f3255a;
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (!(m7903z instanceof C0913l)) {
                return;
            }
        }
        C3057n0.f11008a.m5415e("CastButton no system cast settings activity found");
    }
}

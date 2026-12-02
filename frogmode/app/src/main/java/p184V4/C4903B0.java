package p184V4;

import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p017C.C0396I;
import p017C.C0424x;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p188W.C5130d0;
import p195W6.AbstractC5444k;
import p320k5.C9137P7;
import p320k5.C9203X2;
import p333m0.AbstractC10108l;
import p350o0.C10336f;
import p359p0.C10516Y;
import p442z0.AbstractC12295c;
import p442z0.C12293a;
import p442z0.C12294b;

/* renamed from: V4.B0 */
/* loaded from: classes3.dex */
public final class C4903B0 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f19634m;

    /* renamed from: n */
    public final /* synthetic */ int f19635n;

    /* renamed from: o */
    public final /* synthetic */ Object f19636o;

    public /* synthetic */ C4903B0(int i8, Object obj, int i9) {
        this.f19634m = i9;
        this.f19635n = i8;
        this.f19636o = obj;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        boolean z8 = false;
        Object obj2 = null;
        int i8 = this.f19635n;
        Object obj3 = this.f19636o;
        switch (this.f19634m) {
            case 0:
                C10516Y c10516y = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y, "$this$graphicsLayer");
                Iterator it = ((Iterable) ((C0396I) obj3).m966h().f1487j).iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (((C0424x) next).f1495a == i8) {
                            obj2 = next;
                        }
                    }
                }
                float m6300D = AbstractC3487a.m6300D(((((C0424x) obj2) != null ? r2.f1510p : 0) - (-r4.m966h().f1488k)) / ((c10516y.f44640E.mo615b() * 10) + C10336f.m16555e(c10516y.f44639D)), -1.0f, 3.0f);
                float m6300D2 = 1.0f - (AbstractC3487a.m6300D(Math.abs(m6300D), 0.0f, 1.0f) * 0.055f);
                c10516y.m16930l(m6300D2);
                c10516y.m16931m(m6300D2);
                c10516y.m16928j(AbstractC3487a.m6300D(m6300D, -1.0f, 1.0f) * (-5.0f));
                c10516y.m16923e(c10516y.f44640E.mo615b() * 16.0f);
                return c0900b;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    float f8 = AbstractC4925I1.f19757a;
                    ((C5130d0) obj3).m8390g(i8);
                }
                return c0900b;
            case 2:
                KeyEvent keyEvent = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent, "event");
                if (AbstractC12295c.m19546w(keyEvent) != 2 || i8 <= 1) {
                    return Boolean.FALSE;
                }
                long m16107J = AbstractC10108l.m16107J(keyEvent.getKeyCode());
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) obj3;
                if (!C12293a.m19504a(m16107J, C12293a.f51932e)) {
                    if (C12293a.m19504a(m16107J, C12293a.f51933f)) {
                        interfaceC5042c.mo350c(1);
                    }
                    return Boolean.valueOf(z8);
                }
                interfaceC5042c.mo350c(-1);
                z8 = true;
                return Boolean.valueOf(z8);
            default:
                C9203X2 c9203x2 = (C9203X2) obj;
                AbstractC5444k.m9028h(c9203x2, "current");
                List list = c9203x2.f38790c;
                int indexOf = list.indexOf((C9137P7) obj3);
                if (indexOf < 0) {
                    return c9203x2;
                }
                List list2 = list;
                int size = list2.size();
                int i9 = i8 + indexOf;
                if (i9 < 0 || i9 >= size) {
                    return c9203x2;
                }
                ArrayList m2334t1 = AbstractC1147p.m2334t1(list2);
                m2334t1.add(i9, m2334t1.remove(indexOf));
                return C9203X2.m15362a(c9203x2, null, m2334t1, 3);
        }
    }

    public /* synthetic */ C4903B0(Object obj, int i8, int i9) {
        this.f19634m = i9;
        this.f19636o = obj;
        this.f19635n = i8;
    }
}

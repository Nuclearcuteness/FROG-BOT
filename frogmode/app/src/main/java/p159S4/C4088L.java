package p159S4;

import android.view.KeyEvent;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p070I0.C1655x0;
import p070I0.InterfaceC1599e1;
import p129P.AbstractC3487a;
import p150R4.C3781G2;
import p150R4.EnumC3756A1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5128c0;
import p188W.C5130d0;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p219Z4.C5816U;
import p264e5.C6961I0;
import p277g0.C7368u;
import p300i5.AbstractC7937O3;
import p300i5.C8184o3;
import p320k5.C9180U6;
import p329l5.C10052z1;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p333m0.C10100d;
import p333m0.C10101e;
import p350o0.C10333c;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p359p0.C10535k;
import p442z0.AbstractC12295c;
import p442z0.C12293a;
import p442z0.C12294b;

/* renamed from: S4.L */
/* loaded from: classes3.dex */
public final class C4088L implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f14989m;

    /* renamed from: n */
    public final /* synthetic */ Object f14990n;

    /* renamed from: o */
    public final /* synthetic */ Object f14991o;

    public /* synthetic */ C4088L(Object obj, int i8, Object obj2) {
        this.f14989m = i8;
        this.f14990n = obj;
        this.f14991o = obj2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        boolean z8;
        boolean booleanValue;
        int m9570M;
        boolean z9;
        boolean z10;
        C0900B c0900b = C0900B.f3255a;
        boolean z11 = true;
        Object obj2 = this.f14991o;
        Object obj3 = this.f14990n;
        switch (this.f14989m) {
            case 0:
                EnumC3756A1 enumC3756A1 = (EnumC3756A1) obj;
                AbstractC5444k.m9028h(enumC3756A1, "action");
                ((InterfaceC5044e) ((C4115U0) obj3).f15186r).mo3i((C4095N0) obj2, enumC3756A1);
                return c0900b;
            case 1:
                KeyEvent keyEvent = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent, "event");
                boolean z12 = C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51929b) || C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51948u);
                if (z12 && AbstractC12295c.m19546w(keyEvent) == 1) {
                    ((C5816U) obj3).m9618h();
                    ((InterfaceC5040a) obj2).mo15a();
                    z8 = true;
                } else {
                    z8 = z12;
                }
                return Boolean.valueOf(z8);
            case 2:
                KeyEvent keyEvent2 = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent2, "event");
                int keyCode = keyEvent2.getKeyCode();
                int i8 = keyCode != 21 ? keyCode != 22 ? 0 : 1 : -1;
                if (i8 != 0) {
                    if (AbstractC12295c.m19546w(keyEvent2) == 2) {
                        ((C6961I0) obj3).m12252G(i8);
                    }
                    booleanValue = true;
                } else {
                    booleanValue = (keyCode == 19 && AbstractC12295c.m19546w(keyEvent2) == 2) ? ((Boolean) ((InterfaceC5040a) obj2).mo15a()).booleanValue() : false;
                }
                return Boolean.valueOf(booleanValue);
            case 3:
                KeyEvent keyEvent3 = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent3, "event");
                if (AbstractC12295c.m19546w(keyEvent3) != 2) {
                    return Boolean.FALSE;
                }
                long m16107J = AbstractC10108l.m16107J(keyEvent3.getKeyCode());
                C5128c0 c5128c0 = (C5128c0) obj2;
                if (C12293a.m19504a(m16107J, C12293a.f51932e)) {
                    float f8 = AbstractC7937O3.f33126a;
                    m9570M = AbstractC5779a.m9570M(c5128c0.m8386f()) - 1;
                } else {
                    if (!C12293a.m19504a(m16107J, C12293a.f51933f)) {
                        return Boolean.FALSE;
                    }
                    float f9 = AbstractC7937O3.f33126a;
                    m9570M = AbstractC5779a.m9570M(c5128c0.m8386f()) + 1;
                }
                if (m9570M >= 0) {
                    List list = (List) obj3;
                    List list2 = list;
                    if (m9570M < list2.size()) {
                        C8184o3 c8184o3 = (C8184o3) list.get(AbstractC3487a.m6302F(m9570M, AbstractC1148q.m2343f0(list2)));
                        c5128c0.m8387g(m9570M);
                        if (!c8184o3.f34926b) {
                            c8184o3.f34928d.mo15a();
                        }
                        z9 = true;
                        return Boolean.valueOf(z9);
                    }
                }
                z9 = false;
                return Boolean.valueOf(z9);
            case 4:
                ((C7368u) obj3).put((String) obj2, Float.valueOf(((Number) obj).floatValue()));
                return c0900b;
            case 5:
                KeyEvent keyEvent4 = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent4, "event");
                if (keyEvent4.getKeyCode() == 23 || keyEvent4.getKeyCode() == 66) {
                    if (keyEvent4.getAction() == 1 && !keyEvent4.isCanceled()) {
                        ((C5130d0) obj2).m8390g(0);
                        ((InterfaceC5040a) obj3).mo15a();
                    }
                    z10 = true;
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case 6:
                C10101e c10101e = (C10101e) obj;
                AbstractC5444k.m9028h(c10101e, "$this$drawWithCache");
                float f10 = 2;
                float m16554d = (C10336f.m16554d(c10101e.f43267m.mo2995c()) / f10) - (c10101e.mo615b() * 3);
                long m16042I = AbstractC10102f.m16042I(C10336f.m16555e(c10101e.f43267m.mo2995c()) / f10, C10336f.m16552b(c10101e.f43267m.mo2995c()) / f10);
                C10535k m16899i = AbstractC10513V.m16899i();
                int i9 = 0;
                while (i9 < 6) {
                    double radians = Math.toRadians((i9 * 60.0d) + 90.0d);
                    double d8 = m16554d;
                    float f11 = m16554d;
                    float m16533f = C10333c.m16533f(m16042I) + ((float) (Math.cos(radians) * d8));
                    float m16534g = C10333c.m16534g(m16042I) - ((float) (Math.sin(radians) * d8));
                    if (i9 == 0) {
                        m16899i.m17046d(m16533f, m16534g);
                    } else {
                        m16899i.m17045c(m16533f, m16534g);
                    }
                    i9++;
                    m16554d = f11;
                }
                m16899i.m17043a();
                return c10101e.m16032a(new C10100d(new C3781G2((C10052z1) obj3, m16899i, (C9180U6) obj2, 3), 0));
            default:
                KeyEvent keyEvent5 = ((C12294b) obj).f51955a;
                AbstractC5444k.m9028h(keyEvent5, "event");
                if (keyEvent5.getKeyCode() != 66 && keyEvent5.getKeyCode() != 160) {
                    z11 = false;
                } else if (keyEvent5.getAction() == 1) {
                    InterfaceC1599e1 interfaceC1599e1 = (InterfaceC1599e1) obj3;
                    if (interfaceC1599e1 != null) {
                        ((C1655x0) interfaceC1599e1).m3563a();
                    }
                    ((InterfaceC5040a) obj2).mo15a();
                }
                return Boolean.valueOf(z11);
        }
    }
}

package p070I0;

import p041E6.C0907f;
import p062H0.AbstractC1382g;
import p062H0.InterfaceC1395m0;
import p095L.C2753f;
import p095L.C2772y;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p188W.AbstractC5157r;
import p188W.C5115V0;
import p261e0.C6932e;

/* renamed from: I0.S0 */
/* loaded from: classes3.dex */
public abstract class AbstractC1570S0 {

    /* renamed from: a */
    public static final C5115V0 f5526a = new C5115V0(C1565P0.f5519n);

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m3408a(C2772y c2772y, C2753f c2753f, AbstractC3097c abstractC3097c) {
        C1567Q0 c1567q0;
        int i8;
        if (abstractC3097c instanceof C1567Q0) {
            c1567q0 = (C1567Q0) abstractC3097c;
            int i9 = c1567q0.f5522q;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c1567q0.f5522q = i9 - Integer.MIN_VALUE;
                Object obj = c1567q0.f5521p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c1567q0.f5522q;
                if (i8 == 0) {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    throw new C0907f();
                }
                AbstractC4759u.m7881Y(obj);
                if (!c2772y.f31625m.f31637y) {
                    throw new IllegalArgumentException("establishTextInputSession called from an unattached node");
                }
                InterfaceC1395m0 m3017r = AbstractC1382g.m3017r(c2772y);
                C6932e c6932e = (C6932e) AbstractC1382g.m3016q(c2772y).f4649H;
                c6932e.getClass();
                if (AbstractC5157r.m8569X(c6932e, f5526a) != null) {
                    throw new ClassCastException();
                }
                c1567q0.f5522q = 1;
                m3409b(m3017r, c2753f, c1567q0);
                return;
            }
        }
        c1567q0 = new C1567Q0(abstractC3097c);
        Object obj2 = c1567q0.f5521p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c1567q0.f5522q;
        if (i8 == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m3409b(InterfaceC1395m0 interfaceC1395m0, C2753f c2753f, AbstractC3097c abstractC3097c) {
        C1568R0 c1568r0;
        int i8;
        if (abstractC3097c instanceof C1568R0) {
            c1568r0 = (C1568R0) abstractC3097c;
            int i9 = c1568r0.f5524q;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c1568r0.f5524q = i9 - Integer.MIN_VALUE;
                Object obj = c1568r0.f5523p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c1568r0.f5524q;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c1568r0.f5524q = 1;
                    ((C1660z) interfaceC1395m0).m3585L(c2753f, c1568r0);
                    return;
                } else {
                    if (i8 == 1) {
                        AbstractC4759u.m7881Y(obj);
                        throw new C0907f();
                    }
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    throw new C0907f();
                }
            }
        }
        c1568r0 = new C1568R0(abstractC3097c);
        Object obj2 = c1568r0.f5523p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c1568r0.f5524q;
        if (i8 != 0) {
        }
    }
}

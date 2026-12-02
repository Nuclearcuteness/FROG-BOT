package p184V4;

import java.util.List;
import java.util.Set;
import p009B0.C0283N;
import p009B0.C0305v;
import p018C0.C0430d;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p058G5.AbstractC1302e;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p193W4.AbstractC5343e2;
import p211Y4.AbstractC5773p;
import p211Y4.C5775r;
import p222a.AbstractC5852a;
import p228a5.AbstractC5927D0;
import p228a5.C5971a;
import p228a5.C5990j;
import p228a5.EnumC6008s;
import p248c5.C6535S;
import p248c5.C6559x;
import p261e0.C6928a;
import p264e5.AbstractC7027x0;
import p264e5.C7012q;
import p273f5.AbstractC7277l1;
import p293h7.AbstractC7635F;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7937O3;
import p300i5.AbstractC8197p6;
import p340m7.C10207e;
import p350o0.C10333c;
import p425x0.C11885b;
import p425x0.InterfaceC11884a;

/* renamed from: V4.k */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4989k implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f20134m;

    /* renamed from: n */
    public final /* synthetic */ Object f20135n;

    /* renamed from: o */
    public final /* synthetic */ Object f20136o;

    /* renamed from: p */
    public final /* synthetic */ Object f20137p;

    /* renamed from: q */
    public final /* synthetic */ Object f20138q;

    public /* synthetic */ C4989k(Object obj, Object obj2, Object obj3, Object obj4, int i8) {
        this.f20134m = i8;
        this.f20135n = obj;
        this.f20136o = obj2;
        this.f20137p = obj3;
        this.f20138q = obj4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0900B c0900b = C0900B.f3255a;
        Object obj3 = this.f20138q;
        Object obj4 = this.f20137p;
        Object obj5 = this.f20135n;
        Object obj6 = this.f20136o;
        switch (this.f20134m) {
            case 0:
                C10333c c10333c = (C10333c) obj2;
                ((C0305v) obj).m695a();
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) obj6;
                C4977g c4977g = (C4977g) interfaceC5122Z.getValue();
                if (c4977g != null) {
                    float m8389f = ((C5130d0) obj4).m8389f();
                    Float valueOf = m8389f > 0.0f ? Float.valueOf(m8389f) : null;
                    if (valueOf != null) {
                        float floatValue = valueOf.floatValue();
                        C5128c0 c5128c0 = (C5128c0) obj3;
                        AbstractC1302e.m2728h(c5128c0, C10333c.m16534g(c10333c.f44133a) + c5128c0.m8386f());
                        List list = c4977g.f20053a;
                        EnumC5007q enumC5007q = (EnumC5007q) obj5;
                        int indexOf = list.indexOf(enumC5007q);
                        float f8 = 2;
                        if (c5128c0.m8386f() > floatValue / f8 && indexOf < AbstractC1148q.m2344g0(list)) {
                            interfaceC5122Z.setValue(c4977g.m8215d(enumC5007q, indexOf + 1));
                            AbstractC1302e.m2728h(c5128c0, c5128c0.m8386f() - floatValue);
                            break;
                        } else if (c5128c0.m8386f() < (-floatValue) / f8 && indexOf > 0) {
                            interfaceC5122Z.setValue(c4977g.m8215d(enumC5007q, indexOf - 1));
                            AbstractC1302e.m2728h(c5128c0, c5128c0.m8386f() + floatValue);
                            break;
                        }
                    }
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                AbstractC4912E0.m8177n((String) obj5, (InterfaceC5040a) obj6, (InterfaceC5040a) obj4, (InterfaceC7738q) obj3, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                AbstractC5343e2.m8822g((List) obj5, (List) obj6, (InterfaceC5042c) obj4, (InterfaceC5042c) obj3, (C5155q) obj, AbstractC5157r.m8587h0(3457));
                break;
            case 3:
                ((Integer) obj2).getClass();
                AbstractC5773p.m9557e((InterfaceC5040a) obj5, (InterfaceC5042c) obj6, (C7735n) obj4, (C5775r) obj3, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                AbstractC5927D0.m9814d((List) obj5, (InterfaceC5042c) obj6, (C7735n) obj4, (C6928a) obj3, (C5155q) obj, AbstractC5157r.m8587h0(3121));
                break;
            case 5:
                ((Integer) obj2).getClass();
                AbstractC5852a.m9670i((C5971a) obj5, (C5990j) obj6, (EnumC6008s) obj4, (InterfaceC5042c) obj3, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case 6:
                C0305v c0305v = (C0305v) obj;
                C10333c c10333c2 = (C10333c) obj2;
                C6535S c6535s = (C6535S) obj5;
                if (!c6535s.f26399d) {
                    c0305v.m695a();
                    ((C0430d) obj6).m1028a(c0305v.f974b, c0305v.f975c);
                    long m16537j = C10333c.m16537j(((C10333c) c6535s.f26396a.m18567d()).f44133a, c10333c2.f44133a);
                    boolean z8 = Math.abs(C10333c.m16533f(m16537j)) >= c6535s.m11478b() * 0.38f;
                    if (z8 != c6535s.f26400e) {
                        c6535s.f26400e = z8;
                        ((C11885b) ((InterfaceC11884a) obj4)).m19065a(9);
                    }
                    AbstractC7635F.m13243x((C10207e) obj3, null, null, new C6559x(c6535s, m16537j, null), 3);
                    break;
                }
                break;
            case 7:
                ((Integer) obj2).getClass();
                AbstractC7027x0.m12302m((C7012q) obj5, (InterfaceC5040a) obj6, (InterfaceC5040a) obj4, (InterfaceC7738q) obj3, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                AbstractC7277l1.m12580i((List) obj5, (Set) obj6, (InterfaceC5042c) obj4, (InterfaceC5040a) obj3, (C5155q) obj, AbstractC5157r.m8587h0(3073));
                break;
            case 9:
                ((Integer) obj2).getClass();
                AbstractC7937O3.m13556f((String) obj5, (String) obj6, (InterfaceC5040a) obj4, (C6928a) obj3, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            default:
                ((Float) obj2).getClass();
                float f9 = AbstractC8197p6.f35031a;
                ((InterfaceC5040a) ((InterfaceC5122Z) obj6).getValue()).mo15a();
                ((InterfaceC5122Z) obj3).setValue(Long.valueOf(AbstractC8197p6.m13789l(C10333c.m16533f(((C0305v) obj).f975c), (int) (((C0283N) obj5).f927I >> 32), ((Number) ((InterfaceC5122Z) obj4).getValue()).longValue())));
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C4989k(Object obj, Object obj2, Object obj3, Object obj4, int i8, int i9) {
        this.f20134m = i9;
        this.f20135n = obj;
        this.f20136o = obj2;
        this.f20137p = obj3;
        this.f20138q = obj4;
    }
}

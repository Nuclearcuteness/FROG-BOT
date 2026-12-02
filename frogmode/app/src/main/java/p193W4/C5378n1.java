package p193W4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.C6077c;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.C0230g;
import p008B.C0253r0;
import p017C.C0396I;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p050F6.C1157z;
import p076I6.AbstractC1790a;
import p141Q4.C3679c;
import p150R4.AbstractC3780G1;
import p150R4.C3963v0;
import p150R4.C3968w0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p244c1.C6450e;
import p261e0.C6928a;
import p442z0.AbstractC12295c;

/* renamed from: W4.n1 */
/* loaded from: classes3.dex */
public final class C5378n1 implements InterfaceC5045f {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5040a f21826A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5042c f21827B;

    /* renamed from: C */
    public final /* synthetic */ boolean f21828C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC5122Z f21829D;

    /* renamed from: m */
    public final /* synthetic */ C3679c f21830m;

    /* renamed from: n */
    public final /* synthetic */ C0396I f21831n;

    /* renamed from: o */
    public final /* synthetic */ float f21832o;

    /* renamed from: p */
    public final /* synthetic */ List f21833p;

    /* renamed from: q */
    public final /* synthetic */ Map f21834q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5042c f21835r;

    /* renamed from: s */
    public final /* synthetic */ float f21836s;

    /* renamed from: t */
    public final /* synthetic */ Map f21837t;

    /* renamed from: u */
    public final /* synthetic */ String f21838u;

    /* renamed from: v */
    public final /* synthetic */ List f21839v;

    /* renamed from: w */
    public final /* synthetic */ Map f21840w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5040a f21841x;

    /* renamed from: y */
    public final /* synthetic */ int f21842y;

    /* renamed from: z */
    public final /* synthetic */ float f21843z;

    public C5378n1(C3679c c3679c, C0396I c0396i, float f8, List list, Map map, InterfaceC5042c interfaceC5042c, float f9, Map map2, String str, List list2, Map map3, InterfaceC5040a interfaceC5040a, int i8, float f10, InterfaceC5040a interfaceC5040a2, InterfaceC5042c interfaceC5042c2, boolean z8, InterfaceC5122Z interfaceC5122Z) {
        this.f21830m = c3679c;
        this.f21831n = c0396i;
        this.f21832o = f8;
        this.f21833p = list;
        this.f21834q = map;
        this.f21835r = interfaceC5042c;
        this.f21836s = f9;
        this.f21837t = map2;
        this.f21838u = str;
        this.f21839v = list2;
        this.f21840w = map3;
        this.f21841x = interfaceC5040a;
        this.f21842y = i8;
        this.f21843z = f10;
        this.f21826A = interfaceC5040a2;
        this.f21827B = interfaceC5042c2;
        this.f21828C = z8;
        this.f21829D = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C6077c c6077c = (C6077c) obj;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h(c6077c, "$this$BoxWithConstraints");
        if ((intValue & 6) == 0) {
            intValue |= c5155q.m8520g(c6077c) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            float m10204c = c6077c.m10204c();
            C3679c c3679c = this.f21830m;
            float m6842d = c3679c.m6847i() ? c3679c.m6842d() : ((C6450e) AbstractC1790a.m3865S(new C6450e(c3679c.m6842d()), new C6450e((m10204c - (c3679c.m6840b() * 2.0f)) / 2.2f))).f25985m;
            AbstractC3780G1.m7023g(48, 1, c5155q, null, true);
            C0253r0 m10192c = AbstractC6075a.m10192c(0.0f, 0.0f, 0.0f, AbstractC5343e2.m8831p(this.f21832o, c5155q, 0), 7);
            C0230g m577h = AbstractC0240l.m577h(14);
            c5155q.m8506Y(-1224400529);
            boolean m8524i = c5155q.m8524i(this.f21833p) | c5155q.m8524i(this.f21834q) | c5155q.m8520g(this.f21835r) | c5155q.m8514d(this.f21836s) | c5155q.m8524i(this.f21837t) | c5155q.m8520g(this.f21838u) | c5155q.m8524i(this.f21839v) | c5155q.m8524i(this.f21840w) | c5155q.m8514d(m6842d) | c5155q.m8520g(this.f21841x) | c5155q.m8516e(this.f21842y) | c5155q.m8514d(this.f21843z) | c5155q.m8520g(this.f21826A) | c5155q.m8520g(this.f21827B) | c5155q.m8522h(this.f21828C);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                final float f8 = this.f21843z;
                final InterfaceC5040a interfaceC5040a = this.f21826A;
                final String str = this.f21838u;
                final List list = this.f21839v;
                final boolean z8 = this.f21828C;
                final List list2 = this.f21833p;
                final Map map = this.f21834q;
                final InterfaceC5042c interfaceC5042c = this.f21835r;
                final float f9 = this.f21836s;
                final Map map2 = this.f21837t;
                final float f10 = m6842d;
                final Map map3 = this.f21840w;
                final InterfaceC5040a interfaceC5040a2 = this.f21841x;
                final int i8 = this.f21842y;
                final InterfaceC5042c interfaceC5042c2 = this.f21827B;
                final InterfaceC5122Z interfaceC5122Z = this.f21829D;
                InterfaceC5042c interfaceC5042c3 = new InterfaceC5042c() { // from class: W4.i1
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj4) {
                        InterfaceC5040a interfaceC5040a3;
                        Object obj5;
                        int i9;
                        InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj4;
                        AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                        float f11 = f9;
                        Map map4 = map2;
                        List list3 = list2;
                        Map map5 = map;
                        InterfaceC5042c interfaceC5042c4 = interfaceC5042c;
                        AbstractC0203L.m501b(interfaceC0425y, "manga-hero", new C6928a(new C5366k1(list3, map5, interfaceC5042c4, f11, map4), true, 788986390), 2);
                        String str2 = str;
                        if (str2 != null) {
                            AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C3968w0(str2, 3), true, -554347301), 3);
                        }
                        Iterator it = list.iterator();
                        while (true) {
                            boolean hasNext = it.hasNext();
                            interfaceC5040a3 = interfaceC5040a;
                            if (!hasNext) {
                                break;
                            }
                            String str3 = (String) it.next();
                            List list4 = (List) map3.get(str3);
                            if (list4 == null) {
                                list4 = C1157z.f3959m;
                            }
                            if (!list4.isEmpty()) {
                                AbstractC0203L.m501b(interfaceC0425y, AbstractC5147m.m8427F("manga-rail:", str3), new C6928a(new C5374m1(list4, str3, map5, interfaceC5042c4, f10, interfaceC5040a2, i8, f8, interfaceC5040a3, interfaceC5042c2, interfaceC5122Z), true, -2094403325), 2);
                            }
                        }
                        if (z8) {
                            obj5 = null;
                            i9 = 3;
                            AbstractC0203L.m501b(interfaceC0425y, null, AbstractC5396s.f21940b, 3);
                        } else {
                            obj5 = null;
                            i9 = 3;
                        }
                        AbstractC0203L.m501b(interfaceC0425y, obj5, new C6928a(new C3963v0(3, interfaceC5040a3), true, 1428719999), i9);
                        return C0900B.f3255a;
                    }
                };
                c5155q.m8525i0(interfaceC5042c3);
                m8497O = interfaceC5042c3;
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19526c(null, this.f21831n, m10192c, m577h, null, null, false, (InterfaceC5042c) m8497O, c5155q, 24576, 233);
        }
        return C0900B.f3255a;
    }
}

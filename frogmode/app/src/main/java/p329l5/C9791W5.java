package p329l5;

import java.util.List;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.C0230g;
import p008B.C0253r0;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p041E6.C0911j;
import p159S4.C4079I;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p261e0.C6928a;
import p295i0.InterfaceC7738q;
import p300i5.C8153l2;
import p302i7.C8382d;
import p320k5.C9132P2;
import p320k5.C9144Q5;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p442z0.AbstractC12295c;

/* renamed from: l5.W5 */
/* loaded from: classes3.dex */
public final class C9791W5 implements InterfaceC5045f {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f41536A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f41537B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5122Z f41538C;

    /* renamed from: m */
    public final /* synthetic */ C9132P2 f41539m;

    /* renamed from: n */
    public final /* synthetic */ String f41540n;

    /* renamed from: o */
    public final /* synthetic */ boolean f41541o;

    /* renamed from: p */
    public final /* synthetic */ C0911j f41542p;

    /* renamed from: q */
    public final /* synthetic */ Integer f41543q;

    /* renamed from: r */
    public final /* synthetic */ String f41544r;

    /* renamed from: s */
    public final /* synthetic */ C9181U7 f41545s;

    /* renamed from: t */
    public final /* synthetic */ int f41546t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f41547u;

    /* renamed from: v */
    public final /* synthetic */ int f41548v;

    /* renamed from: w */
    public final /* synthetic */ String f41549w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f41550x;

    /* renamed from: y */
    public final /* synthetic */ List f41551y;

    /* renamed from: z */
    public final /* synthetic */ C9180U6 f41552z;

    public C9791W5(int i8, int i9, C0911j c0911j, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, Integer num, String str, String str2, String str3, List list, C9132P2 c9132p2, C9180U6 c9180u6, C9181U7 c9181u7, boolean z8) {
        this.f41539m = c9132p2;
        this.f41540n = str;
        this.f41541o = z8;
        this.f41542p = c0911j;
        this.f41543q = num;
        this.f41544r = str2;
        this.f41545s = c9181u7;
        this.f41546t = i8;
        this.f41547u = interfaceC5122Z;
        this.f41548v = i9;
        this.f41549w = str3;
        this.f41550x = interfaceC5122Z2;
        this.f41551y = list;
        this.f41552z = c9180u6;
        this.f41536A = interfaceC5122Z3;
        this.f41537B = interfaceC5122Z4;
        this.f41538C = interfaceC5122Z5;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        InterfaceC7738q interfaceC7738q;
        InterfaceC7738q interfaceC7738q2 = (InterfaceC7738q) obj;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h(interfaceC7738q2, "pane");
        if ((intValue & 6) == 0) {
            intValue |= c5155q.m8520g(interfaceC7738q2) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            float f8 = 16;
            C0253r0 c0253r0 = new C0253r0(f8, f8, f8, f8);
            C0230g m577h = AbstractC0240l.m577h(10);
            c5155q.m8506Y(-1224400529);
            final C9132P2 c9132p2 = this.f41539m;
            boolean m8520g = c5155q.m8520g(c9132p2) | c5155q.m8520g(this.f41540n) | c5155q.m8522h(this.f41541o);
            final C0911j c0911j = this.f41542p;
            boolean m8520g2 = m8520g | c5155q.m8520g(c0911j) | c5155q.m8520g(this.f41543q) | c5155q.m8520g(this.f41544r) | c5155q.m8520g(this.f41545s) | c5155q.m8516e(this.f41546t);
            final InterfaceC5122Z interfaceC5122Z = this.f41547u;
            boolean m8520g3 = m8520g2 | c5155q.m8520g(interfaceC5122Z) | c5155q.m8516e(this.f41548v) | c5155q.m8520g(this.f41549w) | c5155q.m8520g(this.f41550x) | c5155q.m8524i(this.f41551y) | c5155q.m8520g(this.f41552z);
            final InterfaceC5122Z interfaceC5122Z2 = this.f41536A;
            boolean m8520g4 = m8520g3 | c5155q.m8520g(interfaceC5122Z2) | c5155q.m8520g(this.f41537B);
            final InterfaceC5122Z interfaceC5122Z3 = this.f41538C;
            boolean m8520g5 = m8520g4 | c5155q.m8520g(interfaceC5122Z3);
            Object m8497O = c5155q.m8497O();
            if (m8520g5 || m8497O == C5145l.f20694a) {
                final C9180U6 c9180u6 = this.f41552z;
                final List list = this.f41551y;
                final String str = this.f41540n;
                final boolean z8 = this.f41541o;
                interfaceC7738q = interfaceC7738q2;
                final Integer num = this.f41543q;
                final String str2 = this.f41544r;
                final C9181U7 c9181u7 = this.f41545s;
                final int i8 = this.f41546t;
                final int i9 = this.f41548v;
                final String str3 = this.f41549w;
                final InterfaceC5122Z interfaceC5122Z4 = this.f41550x;
                final InterfaceC5122Z interfaceC5122Z5 = this.f41537B;
                m8497O = new InterfaceC5042c() { // from class: l5.U5
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj4) {
                        InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj4;
                        AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                        C9132P2 c9132p22 = c9132p2;
                        C0911j c0911j2 = c0911j;
                        String str4 = str;
                        boolean z9 = z8;
                        Integer num2 = num;
                        String str5 = str2;
                        C9181U7 c9181u72 = c9181u7;
                        int i10 = i8;
                        C9782V5 c9782v5 = new C9782V5(c9132p22, str4, z9, c0911j2, num2, str5, c9181u72, i10);
                        C9181U7 c9181u73 = c9181u72;
                        AbstractC0203L.m501b(interfaceC0425y, "summary", new C6928a(c9782v5, true, 464179942), 2);
                        C9144Q5 c9144q5 = (C9144Q5) interfaceC5122Z.getValue();
                        if (c9144q5 != null) {
                            C9782V5 c9782v52 = new C9782V5(c9181u73, c9132p22, i9, z9, str3, str4, c9144q5, interfaceC5122Z4);
                            c9181u73 = c9181u73;
                            AbstractC0203L.m501b(interfaceC0425y, "download", new C6928a(c9782v52, true, -807957806), 2);
                        }
                        List list2 = list;
                        if (!list2.isEmpty()) {
                            AbstractC0203L.m501b(interfaceC0425y, "episodes-heading", new C6928a(new C4079I(list2, c9180u6, interfaceC5122Z2, 23), true, 1911231169), 2);
                            interfaceC0425y.mo988c(list2.size(), new C8382d(new C9894h5(3), 27, list2), new C9647G4(7, list2), new C6928a(new C8153l2(list2, c0911j2, interfaceC5122Z3, c9181u73, i10, interfaceC5122Z5), true, -632812321));
                        }
                        return C0900B.f3255a;
                    }
                };
                c5155q.m8525i0(m8497O);
            } else {
                interfaceC7738q = interfaceC7738q2;
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19526c(interfaceC7738q, null, c0253r0, m577h, null, null, false, (InterfaceC5042c) m8497O, c5155q, (intValue & 14) | 24960, 234);
        }
        return C0900B.f3255a;
    }
}

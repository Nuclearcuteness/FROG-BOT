package p159S4;

import java.util.List;
import p008B.AbstractC0203L;
import p017C.C0396I;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p129P.AbstractC3487a;
import p150R4.C3933p0;
import p150R4.C3969w1;
import p186V6.InterfaceC5042c;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p261e0.C6928a;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p320k5.C9132P2;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p329l5.C9701M4;
import p329l5.C9710N4;
import p329l5.C9749S;

/* renamed from: S4.m1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4168m1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f15570m = 0;

    /* renamed from: n */
    public final /* synthetic */ List f15571n;

    /* renamed from: o */
    public final /* synthetic */ int f15572o;

    /* renamed from: p */
    public final /* synthetic */ Object f15573p;

    /* renamed from: q */
    public final /* synthetic */ Object f15574q;

    /* renamed from: r */
    public final /* synthetic */ Object f15575r;

    /* renamed from: s */
    public final /* synthetic */ Object f15576s;

    public /* synthetic */ C4168m1(List list, InterfaceC7631D interfaceC7631D, C5130d0 c5130d0, C0396I c0396i, int i8, List list2) {
        this.f15571n = list;
        this.f15574q = interfaceC7631D;
        this.f15575r = c5130d0;
        this.f15576s = c0396i;
        this.f15572o = i8;
        this.f15573p = list2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f15570m) {
            case 0:
                int intValue = ((Integer) obj).intValue();
                List list = this.f15571n;
                boolean z8 = false;
                if (!list.isEmpty()) {
                    C5130d0 c5130d0 = (C5130d0) this.f15575r;
                    int m6301E = AbstractC3487a.m6301E(c5130d0.m8389f() + intValue, 0, AbstractC1148q.m2344g0(list));
                    if (m6301E != c5130d0.m8389f()) {
                        AbstractC7635F.m13243x((InterfaceC7631D) this.f15574q, null, null, new C4105Q1((C0396I) this.f15576s, m6301E, this.f15572o, (List) this.f15573p, null), 3);
                        z8 = true;
                    }
                }
                return Boolean.valueOf(z8);
            default:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                C9181U7 c9181u7 = (C9181U7) this.f15573p;
                C9132P2 c9132p2 = (C9132P2) this.f15574q;
                AbstractC0203L.m501b(interfaceC0425y, "hero", new C6928a(new C9749S(c9181u7, c9132p2, 4), true, -1147362494), 2);
                AbstractC0203L.m501b(interfaceC0425y, "metadata", new C6928a(new C3969w1(c9132p2, (C9180U6) this.f15575r, c9181u7, this.f15572o), true, 1353452793), 2);
                AbstractC0203L.m501b(interfaceC0425y, "about", new C6928a(new C9701M4(c9132p2, (InterfaceC5122Z) this.f15576s, 0), true, 1546383994), 2);
                List list2 = this.f15571n;
                if (!list2.isEmpty()) {
                    AbstractC0203L.m501b(interfaceC0425y, "related-title", new C6928a(new C3933p0(17, c9132p2), true, 1661500701), 2);
                    AbstractC0203L.m501b(interfaceC0425y, "related", new C6928a(new C9710N4(list2, c9181u7), true, 1847881236), 2);
                }
                return C0900B.f3255a;
        }
    }

    public /* synthetic */ C4168m1(List list, C9181U7 c9181u7, C9132P2 c9132p2, C9180U6 c9180u6, int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f15571n = list;
        this.f15573p = c9181u7;
        this.f15574q = c9132p2;
        this.f15575r = c9180u6;
        this.f15572o = i8;
        this.f15576s = interfaceC5122Z;
    }
}

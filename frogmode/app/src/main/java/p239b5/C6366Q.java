package p239b5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p059G6.C1325c;
import p141Q4.C3679c;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p202X4.C5664j;
import p266e7.AbstractC7049p;
import p277g0.C7362o;
import p277g0.C7365r;
import p277g0.C7373z;
import p320k5.AbstractC9375p0;
import p320k5.C9071I4;
import p320k5.C9132P2;
import p320k5.C9193W1;
import p329l5.C9661I0;
import p420w4.C11826u;
import p445z3.AbstractC12403y;
import p445z3.C12363D;
import p445z3.C12391m;

/* renamed from: b5.Q */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6366Q implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f25726m = 1;

    /* renamed from: n */
    public final /* synthetic */ int f25727n;

    /* renamed from: o */
    public final /* synthetic */ Object f25728o;

    /* renamed from: p */
    public final /* synthetic */ Object f25729p;

    /* renamed from: q */
    public final /* synthetic */ Object f25730q;

    public /* synthetic */ C6366Q(int i8, C9071I4 c9071i4, C9193W1 c9193w1, InterfaceC5122Z interfaceC5122Z) {
        this.f25727n = i8;
        this.f25729p = c9071i4;
        this.f25730q = c9193w1;
        this.f25728o = interfaceC5122Z;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo15a() {
        ArrayList arrayList;
        Iterable iterable;
        String obj;
        AbstractC12403y abstractC12403y;
        C0900B c0900b = C0900B.f3255a;
        int i8 = this.f25727n;
        Object obj2 = this.f25729p;
        Object obj3 = this.f25728o;
        Object obj4 = this.f25730q;
        switch (this.f25726m) {
            case 0:
                AbstractC6426z0.m10978d((String) obj2, i8, (InterfaceC5040a) obj4, (InterfaceC5122Z) obj3, null);
                return c0900b;
            case 1:
                C9071I4 c9071i4 = (C9071I4) obj2;
                C9193W1 c9193w1 = (C9193W1) obj4;
                if (i8 == 0) {
                    C7362o c7362o = c9071i4.f37998f.f30205n;
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = c7362o.iterator();
                    while (((C7373z) it).hasNext()) {
                        Object next = ((C7373z) it).next();
                        if (!c9071i4.f38000h.contains(((Map.Entry) next).getKey())) {
                            arrayList2.add(next);
                        }
                    }
                    List m2324j1 = AbstractC1147p.m2324j1(arrayList2, new C9661I0(16));
                    arrayList = new ArrayList();
                    Iterator it2 = m2324j1.iterator();
                    while (it2.hasNext()) {
                        C9132P2 m15345m = c9193w1.m15345m(((Number) ((Map.Entry) it2.next()).getKey()).intValue());
                        if (m15345m != null) {
                            arrayList.add(m15345m);
                        }
                    }
                } else if (i8 == 1) {
                    C7365r c7365r = c9071i4.f37997e;
                    arrayList = new ArrayList();
                    ListIterator listIterator = c7365r.listIterator();
                    while (true) {
                        C1325c c1325c = (C1325c) listIterator;
                        if (c1325c.hasNext()) {
                            C9132P2 m15345m2 = c9193w1.m15345m(((Number) c1325c.next()).intValue());
                            if (m15345m2 != null) {
                                arrayList.add(m15345m2);
                            }
                        }
                    }
                } else if (i8 == 2) {
                    C7365r c7365r2 = c9071i4.f38000h;
                    arrayList = new ArrayList();
                    ListIterator listIterator2 = c7365r2.listIterator();
                    while (true) {
                        C1325c c1325c2 = (C1325c) listIterator2;
                        if (c1325c2.hasNext()) {
                            C9132P2 m15345m3 = c9193w1.m15345m(((Number) c1325c2.next()).intValue());
                            if (m15345m3 != null) {
                                arrayList.add(m15345m3);
                            }
                        }
                    }
                } else {
                    if (i8 != 3) {
                        iterable = C1157z.f3959m;
                        obj = AbstractC7049p.m12333E1((String) ((InterfaceC5122Z) obj3).getValue()).toString();
                        if (obj.length() != 0) {
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj5 : iterable) {
                                C9132P2 c9132p2 = (C9132P2) obj5;
                                if (AbstractC7049p.m12340O0(c9132p2.f38352c, obj, true) || AbstractC7049p.m12340O0(c9132p2.f38367r, obj, true) || (AbstractC5444k.m9023c(c9132p2.f38354e, "MODEL_POST") && AbstractC7049p.m12340O0(AbstractC9375p0.m15591b(c9132p2), obj, true))) {
                                    arrayList3.add(obj5);
                                }
                            }
                            iterable = arrayList3;
                        }
                        if (((Boolean) c9071i4.f38003k.getValue()).booleanValue()) {
                            return iterable;
                        }
                        AbstractC5444k.m9027g(String.CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
                        return AbstractC1147p.m2324j1(iterable, new C9661I0(15));
                    }
                    List m2324j12 = AbstractC1147p.m2324j1(c9071i4.f37998f.f30205n, new C9661I0(17));
                    arrayList = new ArrayList();
                    Iterator it3 = m2324j12.iterator();
                    while (it3.hasNext()) {
                        C9132P2 m15345m4 = c9193w1.m15345m(((Number) ((Map.Entry) it3.next()).getKey()).intValue());
                        if (m15345m4 != null) {
                            arrayList.add(m15345m4);
                        }
                    }
                }
                iterable = arrayList;
                obj = AbstractC7049p.m12333E1((String) ((InterfaceC5122Z) obj3).getValue()).toString();
                if (obj.length() != 0) {
                }
                if (((Boolean) c9071i4.f38003k.getValue()).booleanValue()) {
                }
                break;
            default:
                Set set = C5664j.f22576a;
                C12363D c12363d = (C12363D) obj4;
                C12391m m19590k = c12363d.m19590k();
                String str = (m19590k == null || (abstractC12403y = m19590k.f52290n) == null) ? null : abstractC12403y.f52361s;
                String m12376y1 = str != null ? AbstractC7049p.m12376y1('?', str, str) : null;
                if (((C3679c) obj3).m6847i() && AbstractC1147p.m2294F0(C5664j.f22576a, m12376y1)) {
                    c12363d.m19593n(new C11826u(3), C5664j.m9465a(i8, (String) obj2));
                } else {
                    c12363d.m19595q();
                }
                return c0900b;
        }
    }

    public /* synthetic */ C6366Q(String str, int i8, InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z) {
        this.f25729p = str;
        this.f25727n = i8;
        this.f25730q = interfaceC5040a;
        this.f25728o = interfaceC5122Z;
    }

    public /* synthetic */ C6366Q(C12363D c12363d, C3679c c3679c, int i8, String str) {
        this.f25730q = c12363d;
        this.f25728o = c3679c;
        this.f25727n = i8;
        this.f25729p = str;
    }
}

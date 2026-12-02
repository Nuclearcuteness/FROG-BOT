package p329l5;

import java.util.Iterator;
import p008B.C0183B;
import p041E6.C0900B;
import p162T.AbstractC4389m;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p320k5.C9180U6;
import p320k5.C9402s0;
import p320k5.EnumC8999A4;

/* renamed from: l5.f0 */
/* loaded from: classes3.dex */
public final class C9871f0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f42032m;

    /* renamed from: n */
    public final /* synthetic */ C9402s0 f42033n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f42034o;

    /* renamed from: p */
    public final /* synthetic */ C9180U6 f42035p;

    public /* synthetic */ C9871f0(C9402s0 c9402s0, InterfaceC5122Z interfaceC5122Z, C9180U6 c9180u6, int i8) {
        this.f42032m = i8;
        this.f42033n = c9402s0;
        this.f42034o = interfaceC5122Z;
        this.f42035p = c9180u6;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f42032m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$DropdownMenu");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    c5155q.m8506Y(-23470585);
                    Iterator it = EnumC8999A4.f37680r.iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        C5112U c5112u = C5145l.f20694a;
                        final C9402s0 c9402s0 = this.f42033n;
                        if (hasNext) {
                            final EnumC8999A4 enumC8999A4 = (EnumC8999A4) it.next();
                            C6928a m12224b = AbstractC6929b.m12224b(2083087321, new C9862e0(enumC8999A4, c9402s0, this.f42035p, 0), c5155q);
                            c5155q.m8506Y(-1746271574);
                            boolean m8520g = c5155q.m8520g(c9402s0) | c5155q.m8516e(enumC8999A4.ordinal());
                            final InterfaceC5122Z interfaceC5122Z = this.f42034o;
                            boolean m8520g2 = m8520g | c5155q.m8520g(interfaceC5122Z);
                            Object m8497O = c5155q.m8497O();
                            if (m8520g2 || m8497O == c5112u) {
                                final int i8 = 0;
                                m8497O = new InterfaceC5040a() { // from class: l5.c0
                                    @Override // p186V6.InterfaceC5040a
                                    /* renamed from: a */
                                    public final Object mo15a() {
                                        switch (i8) {
                                            case 0:
                                                c9402s0.m15645o(enumC8999A4);
                                                interfaceC5122Z.setValue(Boolean.FALSE);
                                                break;
                                            default:
                                                c9402s0.m15645o(enumC8999A4);
                                                interfaceC5122Z.setValue(Boolean.FALSE);
                                                break;
                                        }
                                        return C0900B.f3255a;
                                    }
                                };
                                c5155q.m8525i0(m8497O);
                            }
                            c5155q.m8536q(false);
                            C5155q c5155q2 = c5155q;
                            AbstractC4389m.m7495b(m12224b, (InterfaceC5040a) m8497O, null, null, null, false, null, null, c5155q2, 6, 508);
                            c5155q = c5155q2;
                        } else {
                            C5155q c5155q3 = c5155q;
                            c5155q3.m8536q(false);
                            boolean m15635e = c9402s0.m15635e();
                            c5155q3.m8506Y(5004770);
                            boolean m8520g3 = c5155q3.m8520g(c9402s0);
                            Object m8497O2 = c5155q3.m8497O();
                            if (m8520g3 || m8497O2 == c5112u) {
                                m8497O2 = new C9852d0(c9402s0, 0);
                                c5155q3.m8525i0(m8497O2);
                            }
                            c5155q3.m8536q(false);
                            AbstractC9761T2.m15934w("Smooth scrolling", "Move continuously between pages", m15635e, (InterfaceC5042c) m8497O2, c5155q3, 54);
                        }
                    }
                }
                break;
            default:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$DropdownMenu");
                if ((intValue2 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    c5155q4.m8506Y(1974189762);
                    Iterator it2 = EnumC8999A4.f37680r.iterator();
                    while (true) {
                        boolean hasNext2 = it2.hasNext();
                        Object obj4 = C5145l.f20694a;
                        final C9402s0 c9402s02 = this.f42033n;
                        if (hasNext2) {
                            final EnumC8999A4 enumC8999A42 = (EnumC8999A4) it2.next();
                            C6928a m12224b2 = AbstractC6929b.m12224b(-1437030689, new C9862e0(enumC8999A42, c9402s02, this.f42035p, 1), c5155q4);
                            c5155q4.m8506Y(-1746271574);
                            boolean m8520g4 = c5155q4.m8520g(c9402s02) | c5155q4.m8516e(enumC8999A42.ordinal());
                            final InterfaceC5122Z interfaceC5122Z2 = this.f42034o;
                            boolean m8520g5 = m8520g4 | c5155q4.m8520g(interfaceC5122Z2);
                            Object m8497O3 = c5155q4.m8497O();
                            if (m8520g5 || m8497O3 == obj4) {
                                final int i9 = 1;
                                m8497O3 = new InterfaceC5040a() { // from class: l5.c0
                                    @Override // p186V6.InterfaceC5040a
                                    /* renamed from: a */
                                    public final Object mo15a() {
                                        switch (i9) {
                                            case 0:
                                                c9402s02.m15645o(enumC8999A42);
                                                interfaceC5122Z2.setValue(Boolean.FALSE);
                                                break;
                                            default:
                                                c9402s02.m15645o(enumC8999A42);
                                                interfaceC5122Z2.setValue(Boolean.FALSE);
                                                break;
                                        }
                                        return C0900B.f3255a;
                                    }
                                };
                                c5155q4.m8525i0(m8497O3);
                            }
                            c5155q4.m8536q(false);
                            C5155q c5155q5 = c5155q4;
                            AbstractC4389m.m7495b(m12224b2, (InterfaceC5040a) m8497O3, null, null, null, false, null, null, c5155q5, 6, 508);
                            c5155q4 = c5155q5;
                        } else {
                            C5155q c5155q6 = c5155q4;
                            c5155q6.m8536q(false);
                            boolean m15635e2 = c9402s02.m15635e();
                            c5155q6.m8506Y(5004770);
                            boolean m8520g6 = c5155q6.m8520g(c9402s02);
                            Object m8497O4 = c5155q6.m8497O();
                            if (m8520g6 || m8497O4 == obj4) {
                                m8497O4 = new C9852d0(c9402s02, 7);
                                c5155q6.m8525i0(m8497O4);
                            }
                            c5155q6.m8536q(false);
                            AbstractC9761T2.m15934w("Smooth scrolling", "Move continuously between pages", m15635e2, (InterfaceC5042c) m8497O4, c5155q6, 54);
                        }
                    }
                }
                break;
        }
        return C0900B.f3255a;
    }
}

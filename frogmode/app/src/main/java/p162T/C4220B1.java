package p162T;

import androidx.compose.p231ui.layout.AbstractC6100a;
import java.util.List;
import java.util.NoSuchElementException;
import p005A4.AbstractC0165m;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1038o;
import p050F6.C1119A;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p244c1.AbstractC6453h;
import p244c1.C6446a;
import p261e0.C6928a;

/* renamed from: T.B1 */
/* loaded from: classes3.dex */
public final class C4220B1 implements InterfaceC0997J {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC5040a f15811a;

    /* renamed from: b */
    public final /* synthetic */ C6928a f15812b;

    /* renamed from: c */
    public final /* synthetic */ boolean f15813c;

    public C4220B1(InterfaceC5040a interfaceC5040a, C6928a c6928a, boolean z8) {
        this.f15811a = interfaceC5040a;
        this.f15812b = c6928a;
        this.f15813c = z8;
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: a */
    public final /* synthetic */ int mo461a(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m390b(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: d */
    public final /* synthetic */ int mo464d(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m399k(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: f */
    public final /* synthetic */ int mo466f(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m393e(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: h */
    public final /* synthetic */ int mo468h(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m396h(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: i */
    public final InterfaceC0998K mo469i(InterfaceC0999L interfaceC0999L, List list, long j8) {
        Object obj;
        AbstractC1007U abstractC1007U;
        C4220B1 c4220b1 = this;
        float floatValue = ((Number) c4220b1.f15811a.mo15a()).floatValue();
        long m11054a = C6446a.m11054a(j8, 0, 0, 0, 0, 10);
        int size = list.size();
        int i8 = 0;
        while (i8 < size) {
            InterfaceC0996I interfaceC0996I = (InterfaceC0996I) list.get(i8);
            if (AbstractC5444k.m9023c(AbstractC6100a.m10272a(interfaceC0996I), "icon")) {
                AbstractC1007U mo2100d = interfaceC0996I.mo2100d(m11054a);
                float f8 = 2;
                int mo611N = interfaceC0999L.mo611N(AbstractC4240F1.f15939f * f8) + mo2100d.f3638m;
                int m9570M = AbstractC5779a.m9570M(mo611N * floatValue);
                C6928a c6928a = c4220b1.f15812b;
                int mo611N2 = interfaceC0999L.mo611N((c6928a == null ? AbstractC4240F1.f15941h : AbstractC4240F1.f15940g) * f8) + mo2100d.f3639n;
                int size2 = list.size();
                int i9 = 0;
                while (i9 < size2) {
                    int i10 = size2;
                    InterfaceC0996I interfaceC0996I2 = (InterfaceC0996I) list.get(i9);
                    int i11 = i9;
                    float f9 = f8;
                    if (AbstractC5444k.m9023c(AbstractC6100a.m10272a(interfaceC0996I2), "indicatorRipple")) {
                        AbstractC1007U abstractC1007U2 = null;
                        if (!(mo611N >= 0 && mo611N2 >= 0)) {
                            AbstractC6453h.m11077F("width(" + mo611N + ") and height(" + mo611N2 + ") must be >= 0");
                            throw null;
                        }
                        AbstractC1007U mo2100d2 = interfaceC0996I2.mo2100d(AbstractC3489c.m6434N(mo611N, mo611N, mo611N2, mo611N2));
                        int size3 = list.size();
                        int i12 = 0;
                        while (true) {
                            if (i12 >= size3) {
                                obj = null;
                                break;
                            }
                            obj = list.get(i12);
                            int i13 = size3;
                            int i14 = i12;
                            if (AbstractC5444k.m9023c(AbstractC6100a.m10272a((InterfaceC0996I) obj), "indicator")) {
                                break;
                            }
                            i12 = i14 + 1;
                            size3 = i13;
                        }
                        InterfaceC0996I interfaceC0996I3 = (InterfaceC0996I) obj;
                        if (interfaceC0996I3 == null) {
                            abstractC1007U = null;
                        } else {
                            if (m9570M < 0 || mo611N2 < 0) {
                                AbstractC6453h.m11077F("width(" + m9570M + ") and height(" + mo611N2 + ") must be >= 0");
                                throw null;
                            }
                            abstractC1007U = interfaceC0996I3.mo2100d(AbstractC3489c.m6434N(m9570M, m9570M, mo611N2, mo611N2));
                        }
                        if (c6928a != null) {
                            int size4 = list.size();
                            for (int i15 = 0; i15 < size4; i15++) {
                                InterfaceC0996I interfaceC0996I4 = (InterfaceC0996I) list.get(i15);
                                if (AbstractC5444k.m9023c(AbstractC6100a.m10272a(interfaceC0996I4), "label")) {
                                    abstractC1007U2 = interfaceC0996I4.mo2100d(m11054a);
                                }
                            }
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        AbstractC1007U abstractC1007U3 = abstractC1007U2;
                        C1119A c1119a = C1119A.f3913m;
                        if (c6928a == null) {
                            int m6433M = AbstractC3489c.m6433M(Math.max(mo2100d.f3638m, Math.max(mo2100d2.f3638m, abstractC1007U != null ? abstractC1007U.f3638m : 0)), j8);
                            int m6432L = AbstractC3489c.m6432L(interfaceC0999L.mo611N(AbstractC4240F1.f15937d), j8);
                            return interfaceC0999L.mo1534l0(m6433M, m6432L, c1119a, new C4230D1(abstractC1007U, mo2100d, (m6433M - mo2100d.f3638m) / 2, (m6432L - mo2100d.f3639n) / 2, mo2100d2, (m6433M - mo2100d2.f3638m) / 2, (m6432L - mo2100d2.f3639n) / 2, m6433M, m6432L));
                        }
                        AbstractC5444k.m9025e(abstractC1007U3);
                        float f10 = mo2100d.f3639n;
                        float f11 = AbstractC4240F1.f15940g;
                        float mo627y = interfaceC0999L.mo627y(f11) + f10;
                        float f12 = AbstractC4240F1.f15938e;
                        float mo627y2 = interfaceC0999L.mo627y(f12) + mo627y + abstractC1007U3.f3639n;
                        float m11062i = (C6446a.m11062i(j8) - mo627y2) / f9;
                        float mo627y3 = interfaceC0999L.mo627y(f11);
                        float f13 = m11062i < mo627y3 ? mo627y3 : m11062i;
                        float f14 = (f13 * f9) + mo627y2;
                        boolean z8 = this.f15813c;
                        float f15 = (1 - floatValue) * ((z8 ? f13 : (f14 - mo2100d.f3639n) / f9) - f13);
                        float mo627y4 = interfaceC0999L.mo627y(f12) + interfaceC0999L.mo627y(f11) + mo2100d.f3639n + f13;
                        int m6433M2 = AbstractC3489c.m6433M(Math.max(mo2100d.f3638m, Math.max(abstractC1007U3.f3638m, abstractC1007U != null ? abstractC1007U.f3638m : 0)), j8);
                        return interfaceC0999L.mo1534l0(m6433M2, AbstractC5779a.m9570M(f14), c1119a, new C4235E1(abstractC1007U, z8, floatValue, abstractC1007U3, (m6433M2 - abstractC1007U3.f3638m) / 2, mo627y4, f15, mo2100d, (m6433M2 - mo2100d.f3638m) / 2, f13, mo2100d2, (m6433M2 - mo2100d2.f3638m) / 2, f13 - interfaceC0999L.mo627y(f11), m6433M2, interfaceC0999L));
                    }
                    i9 = i11 + 1;
                    size2 = i10;
                    f8 = f9;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            i8++;
            c4220b1 = this;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}

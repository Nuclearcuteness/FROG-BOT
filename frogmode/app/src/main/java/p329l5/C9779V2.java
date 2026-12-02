package p329l5;

import java.util.List;
import p005A4.AbstractC0165m;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1038o;
import p050F6.AbstractC1147p;
import p050F6.C1119A;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p141Q4.C3664E;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p244c1.AbstractC6453h;
import p244c1.C6446a;

/* renamed from: l5.V2 */
/* loaded from: classes3.dex */
public final class C9779V2 implements InterfaceC0997J {

    /* renamed from: a */
    public final /* synthetic */ boolean f41433a;

    /* renamed from: b */
    public final /* synthetic */ float f41434b;

    /* renamed from: c */
    public final /* synthetic */ float f41435c;

    /* renamed from: d */
    public final /* synthetic */ Float f41436d;

    /* renamed from: e */
    public final /* synthetic */ boolean f41437e;

    public C9779V2(boolean z8, float f8, float f9, Float f10, boolean z9) {
        this.f41433a = z8;
        this.f41434b = f8;
        this.f41435c = f9;
        this.f41436d = f10;
        this.f41437e = z9;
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
        int i8;
        AbstractC1007U abstractC1007U;
        int min;
        AbstractC5444k.m9028h(interfaceC0999L, "$this$Layout");
        AbstractC5444k.m9028h(list, "children");
        int m11061h = C6446a.m11061h(j8);
        float f8 = m11061h;
        int m9570M = AbstractC5779a.m9570M(f8 / (this.f41433a ? this.f41434b : this.f41435c));
        Float f9 = this.f41436d;
        int mo611N = f9 != null ? interfaceC0999L.mo611N(16) : 0;
        int min2 = f9 != null ? Math.min(AbstractC5779a.m9570M(f9.floatValue() * (interfaceC0999L.mo611N(100) + m9570M)), AbstractC5779a.m9570M(f8 * 0.6f)) : m11061h;
        if (f9 == null) {
            i8 = m11061h;
        } else {
            i8 = (m11061h - min2) - mo611N;
            if (i8 < 0) {
                i8 = 0;
            }
        }
        InterfaceC0996I interfaceC0996I = (InterfaceC0996I) list.get(1);
        if (i8 < 0) {
            AbstractC6453h.m11077F("width(" + i8 + ") must be >= 0");
            throw null;
        }
        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(AbstractC3489c.m6434N(i8, i8, 0, Integer.MAX_VALUE));
        int m6301E = AbstractC3487a.m6301E(m9570M + mo2100d.f3639n, C6446a.m11062i(j8), C6446a.m11060g(j8));
        InterfaceC0996I interfaceC0996I2 = (InterfaceC0996I) AbstractC1147p.m2302N0(2, list);
        if (interfaceC0996I2 != null) {
            int i9 = m6301E - mo2100d.f3639n;
            if (i9 < 0) {
                i9 = 0;
            }
            abstractC1007U = interfaceC0996I2.mo2100d(AbstractC3489c.m6451c(i8, i8, i9, 4));
        } else {
            abstractC1007U = null;
        }
        if (f9 == null) {
            min = m6301E - mo2100d.f3639n;
            if (min < 0) {
                min = 0;
            }
        } else {
            min = Math.min(AbstractC5779a.m9570M(min2 / f9.floatValue()), m6301E);
        }
        int i10 = min;
        InterfaceC0996I interfaceC0996I3 = (InterfaceC0996I) list.get(0);
        if (min2 >= 0 && i10 >= 0) {
            return interfaceC0999L.mo1534l0(m11061h, m6301E, C1119A.f3913m, new C3664E(this.f41437e, this.f41436d, interfaceC0996I3.mo2100d(AbstractC3489c.m6434N(min2, min2, i10, i10)), mo2100d, i10, m6301E, abstractC1007U, mo611N));
        }
        AbstractC6453h.m11077F("width(" + min2 + ") and height(" + i10 + ") must be >= 0");
        throw null;
    }
}

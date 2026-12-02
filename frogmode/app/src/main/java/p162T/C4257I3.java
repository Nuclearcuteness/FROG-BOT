package p162T;

import androidx.compose.material3.AbstractC6090a;
import p000A.C0013n;
import p005A4.AbstractC0165m;
import p035E.C0689k;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p050F6.C1119A;
import p062H0.AbstractC1364U;
import p062H0.InterfaceC1418y;
import p129P.AbstractC3489c;
import p179V.AbstractC4843x;
import p244c1.AbstractC6453h;
import p244c1.C6446a;
import p293h7.AbstractC7635F;
import p295i0.AbstractC7737p;
import p407v.C11363c;

/* renamed from: T.I3 */
/* loaded from: classes3.dex */
public final class C4257I3 extends AbstractC7737p implements InterfaceC1418y {

    /* renamed from: A */
    public boolean f16025A;

    /* renamed from: B */
    public boolean f16026B;

    /* renamed from: C */
    public C11363c f16027C;

    /* renamed from: D */
    public C11363c f16028D;

    /* renamed from: E */
    public float f16029E;

    /* renamed from: F */
    public float f16030F;

    /* renamed from: z */
    public C0013n f16031z;

    @Override // p062H0.InterfaceC1418y
    /* renamed from: a */
    public final /* synthetic */ int mo471a(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m400l(this, abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: e */
    public final /* synthetic */ int mo472e(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m391c(this, abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: f */
    public final /* synthetic */ int mo473f(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m397i(this, abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: g */
    public final InterfaceC0998K mo474g(InterfaceC0999L interfaceC0999L, InterfaceC0996I interfaceC0996I, long j8) {
        boolean z8 = false;
        float mo627y = interfaceC0999L.mo627y(this.f16026B ? AbstractC4843x.f19412a : ((interfaceC0996I.mo2101e(C6446a.m11061h(j8)) != 0 && interfaceC0996I.mo2098U(C6446a.m11060g(j8)) != 0) || this.f16025A) ? AbstractC6090a.f24485a : AbstractC6090a.f24486b);
        C11363c c11363c = this.f16028D;
        int floatValue = (int) (c11363c != null ? ((Number) c11363c.m18567d()).floatValue() : mo627y);
        if (floatValue >= 0 && floatValue >= 0) {
            z8 = true;
        }
        if (!z8) {
            AbstractC6453h.m11077F("width(" + floatValue + ") and height(" + floatValue + ") must be >= 0");
            throw null;
        }
        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(AbstractC3489c.m6434N(floatValue, floatValue, floatValue, floatValue));
        float mo627y2 = interfaceC0999L.mo627y((AbstractC6090a.f24488d - interfaceC0999L.mo624k0(mo627y)) / 2.0f);
        float mo627y3 = interfaceC0999L.mo627y((AbstractC6090a.f24487c - AbstractC6090a.f24485a) - AbstractC6090a.f24489e);
        boolean z9 = this.f16026B;
        if (z9 && this.f16025A) {
            mo627y2 = mo627y3 - interfaceC0999L.mo627y(AbstractC4843x.f19416e);
        } else if (z9 && !this.f16025A) {
            mo627y2 = interfaceC0999L.mo627y(AbstractC4843x.f19416e);
        } else if (this.f16025A) {
            mo627y2 = mo627y3;
        }
        C11363c c11363c2 = this.f16028D;
        Float f8 = c11363c2 != null ? (Float) c11363c2.f48222e.getValue() : null;
        if (f8 == null || f8.floatValue() != mo627y) {
            AbstractC7635F.m13243x(m13357m0(), null, null, new C4242F3(this, mo627y, null), 3);
        }
        C11363c c11363c3 = this.f16027C;
        Float f9 = c11363c3 != null ? (Float) c11363c3.f48222e.getValue() : null;
        if (f9 == null || f9.floatValue() != mo627y2) {
            AbstractC7635F.m13243x(m13357m0(), null, null, new C4247G3(this, mo627y2, null), 3);
        }
        if (Float.isNaN(this.f16030F) && Float.isNaN(this.f16029E)) {
            this.f16030F = mo627y;
            this.f16029E = mo627y2;
        }
        return interfaceC0999L.mo1534l0(floatValue, floatValue, C1119A.f3913m, new C0689k(mo2100d, this, mo627y2));
    }

    @Override // p062H0.InterfaceC1418y
    /* renamed from: h */
    public final /* synthetic */ int mo475h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m394f(this, abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: n0 */
    public final boolean mo881n0() {
        return false;
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: q0 */
    public final void mo20q0() {
        AbstractC7635F.m13243x(m13357m0(), null, null, new C4252H3(this, null), 3);
    }
}

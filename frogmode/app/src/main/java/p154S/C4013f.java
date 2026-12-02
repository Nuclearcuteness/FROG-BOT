package p154S;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import p000A.InterfaceC0012m;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p244c1.C6450e;
import p359p0.C10548x;
import p395t2.AbstractC10980c;
import p415w.InterfaceC11657a0;
import p415w.InterfaceC11659b0;

/* renamed from: S.f */
/* loaded from: classes3.dex */
public final class C4013f implements InterfaceC11657a0 {

    /* renamed from: a */
    public final boolean f14740a;

    /* renamed from: b */
    public final float f14741b;

    /* renamed from: c */
    public final InterfaceC5122Z f14742c;

    public C4013f(boolean z8, float f8, InterfaceC5122Z interfaceC5122Z) {
        this.f14740a = z8;
        this.f14741b = f8;
        this.f14742c = interfaceC5122Z;
    }

    @Override // p415w.InterfaceC11657a0
    /* renamed from: a */
    public final InterfaceC11659b0 mo7196a(InterfaceC0012m interfaceC0012m, C5155q c5155q) {
        long mo7194a;
        c5155q.m8506Y(988743187);
        InterfaceC4031x interfaceC4031x = (InterfaceC4031x) c5155q.m8530l(AbstractC4033z.f14806a);
        InterfaceC5122Z interfaceC5122Z = this.f14742c;
        if (((C10548x) interfaceC5122Z.getValue()).f44723a != 16) {
            c5155q.m8506Y(-303571590);
            c5155q.m8536q(false);
            mo7194a = ((C10548x) interfaceC5122Z.getValue()).f44723a;
        } else {
            c5155q.m8506Y(-303521246);
            mo7194a = interfaceC4031x.mo7194a(c5155q);
            c5155q.m8536q(false);
        }
        InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(new C10548x(mo7194a), c5155q);
        InterfaceC5122Z m8571Z2 = AbstractC5157r.m8571Z(interfaceC4031x.mo7195b(c5155q), c5155q);
        c5155q.m8506Y(331259447);
        ViewGroup m7187b = AbstractC4003A.m7187b((View) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24552f));
        boolean m8520g = c5155q.m8520g(interfaceC0012m) | c5155q.m8520g(this) | c5155q.m8520g(m7187b);
        Object m8497O = c5155q.m8497O();
        Object obj = C5145l.f20694a;
        if (m8520g || m8497O == obj) {
            Object c4008a = new C4008a(this.f14740a, this.f14741b, m8571Z, m8571Z2, m7187b);
            c5155q.m8525i0(c4008a);
            m8497O = c4008a;
        }
        C4008a c4008a2 = (C4008a) m8497O;
        c5155q.m8536q(false);
        boolean m8520g2 = c5155q.m8520g(interfaceC0012m) | c5155q.m8524i(c4008a2);
        Object m8497O2 = c5155q.m8497O();
        if (m8520g2 || m8497O2 == obj) {
            m8497O2 = new C4014g(interfaceC0012m, c4008a2, null);
            c5155q.m8525i0(m8497O2);
        }
        AbstractC5157r.m8586h(c4008a2, interfaceC0012m, (InterfaceC5044e) m8497O2, c5155q);
        c5155q.m8536q(false);
        return c4008a2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4013f)) {
            return false;
        }
        C4013f c4013f = (C4013f) obj;
        return this.f14740a == c4013f.f14740a && C6450e.m11067b(this.f14741b, c4013f.f14741b) && this.f14742c.equals(c4013f.f14742c);
    }

    public final int hashCode() {
        return this.f14742c.hashCode() + AbstractC10980c.m17928j(this.f14741b, (this.f14740a ? 1231 : 1237) * 31, 31);
    }
}

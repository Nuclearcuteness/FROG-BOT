package p003A2;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p037E2.C0723e;
import p070I0.C1557L0;
import p101L5.C2967i;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4644B;
import p172U1.C4648D;
import p172U1.C4650E;
import p172U1.C4652F;
import p172U1.C4654G;
import p172U1.C4656H;
import p172U1.C4658I;
import p172U1.C4661L;
import p172U1.C4662M;
import p172U1.C4665P;
import p172U1.C4709r;
import p172U1.C4711s;
import p225a2.C5889m;
import p225a2.InterfaceC5874I;
import p225a2.InterfaceC5883g;
import p301i6.AbstractC8318Q;
import p301i6.C8354n0;

/* renamed from: A2.x0 */
/* loaded from: classes3.dex */
public final class C0104x0 extends AbstractC0057a {

    /* renamed from: A */
    public final C4662M f397A;

    /* renamed from: B */
    public InterfaceC5874I f398B;

    /* renamed from: t */
    public final C5889m f399t;

    /* renamed from: u */
    public final InterfaceC5883g f400u;

    /* renamed from: v */
    public final C4711s f401v;

    /* renamed from: x */
    public final C2967i f403x;

    /* renamed from: z */
    public final C0096t0 f405z;

    /* renamed from: w */
    public final long f402w = -9223372036854775807L;

    /* renamed from: y */
    public final boolean f404y = true;

    public C0104x0(C4661L c4661l, InterfaceC5883g interfaceC5883g, C2967i c2967i) {
        C4652F c4652f;
        C4656H c4656h;
        this.f400u = interfaceC5883g;
        this.f403x = c2967i;
        boolean z8 = true;
        C4644B c4644b = new C4644B();
        C1557L0 c1557l0 = new C1557L0();
        List list = Collections.EMPTY_LIST;
        C8354n0 c8354n0 = C8354n0.f35980q;
        C4652F c4652f2 = new C4652F();
        C4658I c4658i = C4658I.f18085d;
        Uri uri = Uri.EMPTY;
        String uri2 = c4661l.f18106a.toString();
        uri2.getClass();
        AbstractC8318Q m13922p = AbstractC8318Q.m13922p(AbstractC8318Q.m13924t(c4661l));
        if (((Uri) c1557l0.f5498e) != null && ((UUID) c1557l0.f5497d) == null) {
            z8 = false;
        }
        AbstractC3489c.m6426F(z8);
        if (uri != null) {
            C4650E c4650e = ((UUID) c1557l0.f5497d) != null ? new C4650E(c1557l0) : null;
            c4652f = c4652f2;
            c4656h = new C4656H(uri, null, c4650e, null, list, null, m13922p, -9223372036854775807L);
        } else {
            c4652f = c4652f2;
            c4656h = null;
        }
        C4662M c4662m = new C4662M(uri2, new C4648D(c4644b), c4656h, new C4654G(c4652f), C4665P.f18163K, c4658i);
        this.f397A = c4662m;
        C4709r c4709r = new C4709r();
        String str = c4661l.f18107b;
        c4709r.f18480m = AbstractC4668T.m7742q(str == null ? "text/x-unknown" : str);
        c4709r.f18471d = c4661l.f18108c;
        c4709r.f18472e = c4661l.f18109d;
        c4709r.f18473f = c4661l.f18110e;
        c4709r.f18469b = c4661l.f18111f;
        String str2 = c4661l.f18112g;
        c4709r.f18468a = str2 != null ? str2 : null;
        this.f401v = new C4711s(c4709r);
        Map map = Collections.EMPTY_MAP;
        Uri uri3 = c4661l.f18106a;
        AbstractC3489c.m6428H(uri3, "The uri must be set.");
        this.f399t = new C5889m(uri3, 0L, 1, null, map, 0L, -1L, null, 1);
        this.f405z = new C0096t0(-9223372036854775807L, true, false, c4662m);
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: c */
    public final InterfaceC0037F mo51c(C0039H c0039h, C0723e c0723e, long j8) {
        InterfaceC5874I interfaceC5874I = this.f398B;
        C0047P m164b = m164b(c0039h);
        return new C0102w0(this.f399t, this.f400u, interfaceC5874I, this.f401v, this.f402w, this.f403x, m164b, this.f404y, null);
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: i */
    public final C4662M mo63i() {
        return this.f397A;
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: o */
    public final void mo65o(InterfaceC5874I interfaceC5874I) {
        this.f398B = interfaceC5874I;
        m170p(this.f405z);
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: r */
    public final void mo52r(InterfaceC0037F interfaceC0037F) {
        ((C0102w0) interfaceC0037F).f386u.m1598e(null);
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: l */
    public final void mo162l() {
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: t */
    public final void mo53t() {
    }
}

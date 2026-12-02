package p187V7;

import p178U7.C4806a;

/* renamed from: V7.f */
/* loaded from: classes3.dex */
public final class C5054f extends AbstractC5064p {
    @Override // p187V7.AbstractC5065q
    /* renamed from: D */
    public final void mo8239D(C4806a c4806a, C5055g c5055g) {
        String m8279Q = m8279Q();
        if (c5055g.f20469r != 2 || m8279Q.contains("<![CDATA[")) {
            c4806a.m7965b(m8279Q);
            return;
        }
        C5060l c5060l = this.f20497m;
        if (c5060l != null && c5060l.f20478p.f22193o.equals("script")) {
            c4806a.m7965b("//<![CDATA[\n").m7965b(m8279Q).m7965b("\n//]]>");
            return;
        }
        C5060l c5060l2 = this.f20497m;
        if (c5060l2 == null || !c5060l2.f20478p.f22193o.equals("style")) {
            c4806a.m7965b("<![CDATA[").m7965b(m8279Q).m7965b("]]>");
        } else {
            c4806a.m7965b("/*<![CDATA[*/\n").m7965b(m8279Q).m7965b("\n/*]]>*/");
        }
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: clone */
    public final Object mo8241n() {
        return (C5054f) super.mo8241n();
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: n */
    public final AbstractC5065q mo8241n() {
        return (C5054f) super.mo8241n();
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: y */
    public final String mo8242y() {
        return "#data";
    }
}

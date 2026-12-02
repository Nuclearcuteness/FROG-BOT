package p187V7;

import p178U7.AbstractC4814i;
import p178U7.C4806a;

/* renamed from: V7.i */
/* loaded from: classes3.dex */
public final class C5057i extends AbstractC5064p {
    @Override // p187V7.AbstractC5065q
    /* renamed from: D */
    public final void mo8239D(C4806a c4806a, C5055g c5055g) {
        if (c5055g.f20469r != 1 || m8249T("publicId") || m8249T("systemId")) {
            c4806a.m7965b("<!DOCTYPE");
        } else {
            c4806a.m7965b("<!doctype");
        }
        if (m8249T("name")) {
            c4806a.m7965b(" ").m7965b(mo8283h("name"));
        }
        if (m8249T("pubSysKey")) {
            c4806a.m7965b(" ").m7965b(mo8283h("pubSysKey"));
        }
        if (m8249T("publicId")) {
            c4806a.m7965b(" \"").m7965b(mo8283h("publicId")).m7964a('\"');
        }
        if (m8249T("systemId")) {
            c4806a.m7965b(" \"").m7965b(mo8283h("systemId")).m7964a('\"');
        }
        c4806a.m7964a('>');
    }

    /* renamed from: T */
    public final boolean m8249T(String str) {
        return !AbstractC4814i.m7974g(mo8283h(str));
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: y */
    public final String mo8242y() {
        return "#doctype";
    }
}

package p436y3;

import android.os.Bundle;
import p271f3.AbstractC7166j;

/* renamed from: y3.j */
/* loaded from: classes3.dex */
public final class C12098j {

    /* renamed from: a */
    public final Bundle f51034a;

    /* renamed from: b */
    public C12104p f51035b;

    public C12098j(C12104p c12104p, boolean z8) {
        if (c12104p == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        Bundle bundle = new Bundle();
        this.f51034a = bundle;
        this.f51035b = c12104p;
        bundle.putBundle("selector", c12104p.f51060a);
        bundle.putBoolean("activeScan", z8);
    }

    /* renamed from: a */
    public final void m19324a() {
        if (this.f51035b == null) {
            C12104p m19329b = C12104p.m19329b(this.f51034a.getBundle("selector"));
            this.f51035b = m19329b;
            if (m19329b == null) {
                this.f51035b = C12104p.f51059c;
            }
        }
    }

    /* renamed from: b */
    public final boolean m19325b() {
        return this.f51034a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C12098j) {
            C12098j c12098j = (C12098j) obj;
            m19324a();
            C12104p c12104p = this.f51035b;
            c12098j.m19324a();
            if (c12104p.equals(c12098j.f51035b) && m19325b() == c12098j.m19325b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        m19324a();
        return this.f51035b.hashCode() ^ (m19325b() ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiscoveryRequest{ selector=");
        m19324a();
        sb.append(this.f51035b);
        sb.append(", activeScan=");
        sb.append(m19325b());
        sb.append(", isValid=");
        m19324a();
        this.f51035b.m19330a();
        return AbstractC7166j.m12520n(" }", sb, !r1.f51061b.contains(null));
    }
}

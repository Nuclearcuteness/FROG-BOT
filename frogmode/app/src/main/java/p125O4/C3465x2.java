package p125O4;

import p008B.AbstractC0203L;
import p059G6.C1326d;
import p195W6.AbstractC5444k;

/* renamed from: O4.x2 */
/* loaded from: classes3.dex */
public final class C3465x2 {

    /* renamed from: a */
    public final String f12530a;

    /* renamed from: b */
    public final String f12531b;

    /* renamed from: c */
    public final C1326d f12532c;

    public C3465x2(String str, String str2, C1326d c1326d) {
        AbstractC5444k.m9028h(c1326d, "forwardable");
        this.f12530a = str;
        this.f12531b = str2;
        this.f12532c = c1326d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3465x2)) {
            return false;
        }
        C3465x2 c3465x2 = (C3465x2) obj;
        return this.f12530a.equals(c3465x2.f12530a) && this.f12531b.equals(c3465x2.f12531b) && AbstractC5444k.m9023c(this.f12532c, c3465x2.f12532c);
    }

    public final int hashCode() {
        return this.f12532c.hashCode() + AbstractC0203L.m503d(this.f12530a.hashCode() * 31, 31, this.f12531b);
    }

    public final String toString() {
        return "ProxyRequest(method=" + this.f12530a + ", token=" + this.f12531b + ", forwardable=" + this.f12532c + ")";
    }
}

package p150R4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p408v0.C11428g;

/* renamed from: R4.H1 */
/* loaded from: classes.dex */
public final class C3784H1 {

    /* renamed from: a */
    public final String f13693a;

    /* renamed from: b */
    public final String f13694b;

    /* renamed from: c */
    public final C11428g f13695c;

    public C3784H1(String str, String str2, C11428g c11428g) {
        AbstractC5444k.m9028h(str2, "label");
        this.f13693a = str;
        this.f13694b = str2;
        this.f13695c = c11428g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3784H1)) {
            return false;
        }
        C3784H1 c3784h1 = (C3784H1) obj;
        return AbstractC5444k.m9023c(this.f13693a, c3784h1.f13693a) && AbstractC5444k.m9023c(this.f13694b, c3784h1.f13694b) && AbstractC5444k.m9023c(this.f13695c, c3784h1.f13695c);
    }

    public final int hashCode() {
        return this.f13695c.hashCode() + AbstractC0203L.m503d(this.f13693a.hashCode() * 31, 31, this.f13694b);
    }

    public final String toString() {
        return "FloatingNavItem(route=" + this.f13693a + ", label=" + this.f13694b + ", icon=" + this.f13695c + ")";
    }
}

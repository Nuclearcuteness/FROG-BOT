package p125O4;

import java.util.List;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: O4.j */
/* loaded from: classes3.dex */
public final class C3398j implements InterfaceC3408l {

    /* renamed from: a */
    public final String f12281a;

    /* renamed from: b */
    public final String f12282b;

    /* renamed from: c */
    public final List f12283c;

    /* renamed from: d */
    public final int f12284d;

    /* renamed from: e */
    public final boolean f12285e;

    /* renamed from: f */
    public final C3473z2 f12286f;

    public C3398j(String str, String str2, List list, int i8, boolean z8, C3473z2 c3473z2) {
        AbstractC5444k.m9028h(str, "provider");
        AbstractC5444k.m9028h(str2, "episodeLabel");
        AbstractC5444k.m9028h(list, "offered");
        this.f12281a = str;
        this.f12282b = str2;
        this.f12283c = list;
        this.f12284d = i8;
        this.f12285e = z8;
        this.f12286f = c3473z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3398j)) {
            return false;
        }
        C3398j c3398j = (C3398j) obj;
        return AbstractC5444k.m9023c(this.f12281a, c3398j.f12281a) && AbstractC5444k.m9023c(this.f12282b, c3398j.f12282b) && AbstractC5444k.m9023c(this.f12283c, c3398j.f12283c) && this.f12284d == c3398j.f12284d && this.f12285e == c3398j.f12285e && AbstractC5444k.m9023c(this.f12286f, c3398j.f12286f);
    }

    public final int hashCode() {
        int m16462p = (((AbstractC10303E.m16462p(AbstractC0203L.m503d(this.f12281a.hashCode() * 31, 31, this.f12282b), 31, this.f12283c) + this.f12284d) * 31) + (this.f12285e ? 1231 : 1237)) * 31;
        C3473z2 c3473z2 = this.f12286f;
        return m16462p + (c3473z2 == null ? 0 : c3473z2.hashCode());
    }

    public final String toString() {
        return "Misses(provider=" + this.f12281a + ", episodeLabel=" + this.f12282b + ", offered=" + this.f12283c + ", delivered=" + this.f12284d + ", searching=" + this.f12285e + ", alternative=" + this.f12286f + ")";
    }
}

package p320k5;

import java.util.List;
import p015B6.C0374l;
import p041E6.C0917p;
import p041E6.EnumC0909h;
import p193W4.C5359i2;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: k5.s4 */
/* loaded from: classes3.dex */
public final class C9406s4 {

    /* renamed from: a */
    public final C5359i2 f39729a;

    /* renamed from: b */
    public final List f39730b;

    /* renamed from: c */
    public final int f39731c;

    /* renamed from: d */
    public final long f39732d;

    /* renamed from: e */
    public final int f39733e;

    /* renamed from: f */
    public final boolean f39734f;

    /* renamed from: g */
    public final Object f39735g;

    public C9406s4(C5359i2 c5359i2, List list, int i8, long j8, int i9, boolean z8) {
        AbstractC5444k.m9028h(c5359i2, "source");
        AbstractC5444k.m9028h(list, "chapters");
        this.f39729a = c5359i2;
        this.f39730b = list;
        this.f39731c = i8;
        this.f39732d = j8;
        this.f39733e = i9;
        this.f39734f = z8;
        this.f39735g = AbstractC12295c.m19506A(EnumC0909h.f3266o, new C0374l(23, this));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [E6.g, java.lang.Object] */
    /* renamed from: a */
    public final C0917p m15647a() {
        ?? r12 = this.f39735g;
        return new C0917p(Integer.valueOf(((C9415t4) r12.getValue()).f39759a), Integer.valueOf(((C9415t4) r12.getValue()).f39760b), ((C9415t4) r12.getValue()).f39761c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9406s4)) {
            return false;
        }
        C9406s4 c9406s4 = (C9406s4) obj;
        return AbstractC5444k.m9023c(this.f39729a, c9406s4.f39729a) && AbstractC5444k.m9023c(this.f39730b, c9406s4.f39730b) && this.f39731c == c9406s4.f39731c && this.f39732d == c9406s4.f39732d && this.f39733e == c9406s4.f39733e && this.f39734f == c9406s4.f39734f;
    }

    public final int hashCode() {
        int m16462p = (AbstractC10303E.m16462p(this.f39729a.hashCode() * 31, 31, this.f39730b) + this.f39731c) * 31;
        long j8 = this.f39732d;
        return ((((((m16462p + ((int) (j8 ^ (j8 >>> 32)))) * 31) + 1231) * 31) + this.f39733e) * 31) + (this.f39734f ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MangaCatalogCandidate(source=");
        sb.append(this.f39729a);
        sb.append(", chapters=");
        sb.append(this.f39730b);
        sb.append(", priority=");
        sb.append(this.f39731c);
        sb.append(", elapsedMs=");
        sb.append(this.f39732d);
        sb.append(", readerVerified=true, verifiedPageCount=");
        sb.append(this.f39733e);
        sb.append(", openingChapterVerified=");
        return AbstractC7166j.m12520n(")", sb, this.f39734f);
    }
}

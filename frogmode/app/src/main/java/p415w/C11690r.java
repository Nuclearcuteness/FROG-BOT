package p415w;

import p195W6.AbstractC5444k;
import p359p0.C10524d;
import p359p0.C10532h;
import p359p0.C10535k;
import p377r0.C10740b;

/* renamed from: w.r */
/* loaded from: classes.dex */
public final class C11690r {

    /* renamed from: a */
    public C10532h f49501a = null;

    /* renamed from: b */
    public C10524d f49502b = null;

    /* renamed from: c */
    public C10740b f49503c = null;

    /* renamed from: d */
    public C10535k f49504d = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11690r)) {
            return false;
        }
        C11690r c11690r = (C11690r) obj;
        return AbstractC5444k.m9023c(this.f49501a, c11690r.f49501a) && AbstractC5444k.m9023c(this.f49502b, c11690r.f49502b) && AbstractC5444k.m9023c(this.f49503c, c11690r.f49503c) && AbstractC5444k.m9023c(this.f49504d, c11690r.f49504d);
    }

    public final int hashCode() {
        C10532h c10532h = this.f49501a;
        int hashCode = (c10532h == null ? 0 : c10532h.hashCode()) * 31;
        C10524d c10524d = this.f49502b;
        int hashCode2 = (hashCode + (c10524d == null ? 0 : c10524d.hashCode())) * 31;
        C10740b c10740b = this.f49503c;
        int hashCode3 = (hashCode2 + (c10740b == null ? 0 : c10740b.hashCode())) * 31;
        C10535k c10535k = this.f49504d;
        return hashCode3 + (c10535k != null ? c10535k.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.f49501a + ", canvas=" + this.f49502b + ", canvasDrawScope=" + this.f49503c + ", borderPath=" + this.f49504d + ')';
    }
}

package p125O4;

import p117N4.C3172c;
import p195W6.AbstractC5444k;

/* renamed from: O4.c1 */
/* loaded from: classes3.dex */
public final class C3365c1 {

    /* renamed from: a */
    public final String f12129a;

    /* renamed from: b */
    public final EnumC3360b1 f12130b;

    /* renamed from: c */
    public final Integer f12131c;

    /* renamed from: d */
    public final String f12132d;

    /* renamed from: e */
    public final C3172c f12133e;

    public C3365c1(String str, EnumC3360b1 enumC3360b1, Integer num, String str2, C3172c c3172c, int i8) {
        num = (i8 & 4) != 0 ? null : num;
        str2 = (i8 & 8) != 0 ? null : str2;
        c3172c = (i8 & 16) != 0 ? null : c3172c;
        AbstractC5444k.m9028h(str, "downloadId");
        this.f12129a = str;
        this.f12130b = enumC3360b1;
        this.f12131c = num;
        this.f12132d = str2;
        this.f12133e = c3172c;
    }

    /* renamed from: a */
    public final String m6010a() {
        return this.f12129a;
    }

    /* renamed from: b */
    public final Integer m6011b() {
        return this.f12131c;
    }

    /* renamed from: c */
    public final EnumC3360b1 m6012c() {
        return this.f12130b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3365c1)) {
            return false;
        }
        C3365c1 c3365c1 = (C3365c1) obj;
        return AbstractC5444k.m9023c(this.f12129a, c3365c1.f12129a) && this.f12130b == c3365c1.f12130b && AbstractC5444k.m9023c(this.f12131c, c3365c1.f12131c) && AbstractC5444k.m9023c(this.f12132d, c3365c1.f12132d) && AbstractC5444k.m9023c(this.f12133e, c3365c1.f12133e);
    }

    public final int hashCode() {
        int hashCode = (this.f12130b.hashCode() + (this.f12129a.hashCode() * 31)) * 31;
        Integer num = this.f12131c;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f12132d;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        C3172c c3172c = this.f12133e;
        return hashCode3 + (c3172c != null ? c3172c.hashCode() : 0);
    }

    public final String toString() {
        return "EpisodeExportStatus(downloadId=" + this.f12129a + ", state=" + this.f12130b + ", percent=" + this.f12131c + ", fileName=" + this.f12132d + ", failure=" + this.f12133e + ")";
    }
}

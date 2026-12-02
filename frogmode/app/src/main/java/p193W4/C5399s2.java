package p193W4;

import p195W6.AbstractC5444k;

/* renamed from: W4.s2 */
/* loaded from: classes3.dex */
public final class C5399s2 {

    /* renamed from: a */
    public final C5379n2 f21973a;

    /* renamed from: b */
    public final C5359i2 f21974b;

    /* renamed from: c */
    public final C5411w f21975c;

    public C5399s2(C5379n2 c5379n2, C5359i2 c5359i2, C5411w c5411w) {
        AbstractC5444k.m9028h(c5379n2, "title");
        AbstractC5444k.m9028h(c5359i2, "source");
        AbstractC5444k.m9028h(c5411w, "chapter");
        this.f21973a = c5379n2;
        this.f21974b = c5359i2;
        this.f21975c = c5411w;
    }

    /* renamed from: a */
    public final C5411w m8874a() {
        return this.f21975c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5399s2)) {
            return false;
        }
        C5399s2 c5399s2 = (C5399s2) obj;
        return AbstractC5444k.m9023c(this.f21973a, c5399s2.f21973a) && AbstractC5444k.m9023c(this.f21974b, c5399s2.f21974b) && AbstractC5444k.m9023c(this.f21975c, c5399s2.f21975c);
    }

    public final int hashCode() {
        return this.f21975c.hashCode() + ((this.f21974b.hashCode() + (this.f21973a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ReadingEntry(title=" + this.f21973a + ", source=" + this.f21974b + ", chapter=" + this.f21975c + ")";
    }
}

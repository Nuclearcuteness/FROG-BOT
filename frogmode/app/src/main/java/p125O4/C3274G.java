package p125O4;

import p195W6.AbstractC5444k;

/* renamed from: O4.G */
/* loaded from: classes3.dex */
public final class C3274G {

    /* renamed from: a */
    public final String f11807a;

    /* renamed from: b */
    public final boolean f11808b;

    public C3274G(String str, boolean z8) {
        this.f11807a = str;
        this.f11808b = z8;
    }

    /* renamed from: a */
    public final boolean m5842a() {
        return this.f11808b;
    }

    /* renamed from: b */
    public final String m5843b() {
        return this.f11807a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3274G)) {
            return false;
        }
        C3274G c3274g = (C3274G) obj;
        return AbstractC5444k.m9023c(this.f11807a, c3274g.f11807a) && this.f11808b == c3274g.f11808b;
    }

    public final int hashCode() {
        return (this.f11807a.hashCode() * 31) + (this.f11808b ? 1231 : 1237);
    }

    public final String toString() {
        return "DownloadBatchNotice(label=" + this.f11807a + ", failed=" + this.f11808b + ")";
    }
}

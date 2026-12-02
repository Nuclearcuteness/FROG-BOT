package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.n */
/* loaded from: classes3.dex */
public final class C2531n {

    /* renamed from: a */
    public final String f9130a;

    /* renamed from: b */
    public final String f9131b;

    public C2531n(String str, String str2) {
        this.f9130a = str;
        this.f9131b = str2;
    }

    /* renamed from: a */
    public final String m4753a() {
        return this.f9131b;
    }

    /* renamed from: b */
    public final String m4754b() {
        return this.f9130a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2531n)) {
            return false;
        }
        C2531n c2531n = (C2531n) obj;
        return AbstractC5444k.m9023c(this.f9130a, c2531n.f9130a) && AbstractC5444k.m9023c(this.f9131b, c2531n.f9131b);
    }

    public final int hashCode() {
        return this.f9131b.hashCode() + (this.f9130a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AllAnimeCaptchaSolution(token=");
        sb.append(this.f9130a);
        sb.append(", provider=");
        return AbstractC5147m.m8448s(sb, this.f9131b, ")");
    }
}

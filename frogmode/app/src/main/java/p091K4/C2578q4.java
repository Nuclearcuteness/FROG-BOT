package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.q4 */
/* loaded from: classes3.dex */
public final class C2578q4 {

    /* renamed from: a */
    public final String f9278a;

    /* renamed from: b */
    public final String f9279b;

    public C2578q4(String str, String str2) {
        this.f9278a = str;
        this.f9279b = str2;
    }

    /* renamed from: a */
    public final String m4809a() {
        return this.f9278a;
    }

    /* renamed from: b */
    public final String m4810b() {
        return this.f9279b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2578q4)) {
            return false;
        }
        C2578q4 c2578q4 = (C2578q4) obj;
        return AbstractC5444k.m9023c(this.f9278a, c2578q4.f9278a) && AbstractC5444k.m9023c(this.f9279b, c2578q4.f9279b);
    }

    public final int hashCode() {
        String str = this.f9278a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f9279b;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BabaStreamRoutes(resolve=");
        sb.append(this.f9278a);
        sb.append(", verify=");
        return AbstractC5147m.m8448s(sb, this.f9279b, ")");
    }
}

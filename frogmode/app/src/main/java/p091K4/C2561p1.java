package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.p1 */
/* loaded from: classes3.dex */
public final class C2561p1 {
    public static final C2547o1 Companion = new C2547o1();

    /* renamed from: a */
    public final String f9229a;

    /* renamed from: b */
    public final String f9230b;

    public /* synthetic */ C2561p1(String str, int i8, String str2) {
        if ((i8 & 1) == 0) {
            this.f9229a = null;
        } else {
            this.f9229a = str;
        }
        if ((i8 & 2) == 0) {
            this.f9230b = null;
        } else {
            this.f9230b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2561p1)) {
            return false;
        }
        C2561p1 c2561p1 = (C2561p1) obj;
        return AbstractC5444k.m9023c(this.f9229a, c2561p1.f9229a) && AbstractC5444k.m9023c(this.f9230b, c2561p1.f9230b);
    }

    public final int hashCode() {
        String str = this.f9229a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f9230b;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AniZipImage(coverType=");
        sb.append(this.f9229a);
        sb.append(", url=");
        return AbstractC5147m.m8448s(sb, this.f9230b, ")");
    }
}

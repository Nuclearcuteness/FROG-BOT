package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.b8 */
/* loaded from: classes.dex */
public final class C2372b8 {
    public static final C2358a8 Companion = new C2358a8();

    /* renamed from: a */
    public final String f8551a;

    /* renamed from: b */
    public final String f8552b;

    /* renamed from: c */
    public final String f8553c;

    /* renamed from: d */
    public final String f8554d;

    public /* synthetic */ C2372b8(String str, int i8, String str2, String str3, String str4) {
        if ((i8 & 1) == 0) {
            this.f8551a = null;
        } else {
            this.f8551a = str;
        }
        if ((i8 & 2) == 0) {
            this.f8552b = null;
        } else {
            this.f8552b = str2;
        }
        if ((i8 & 4) == 0) {
            this.f8553c = null;
        } else {
            this.f8553c = str3;
        }
        if ((i8 & 8) == 0) {
            this.f8554d = null;
        } else {
            this.f8554d = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2372b8)) {
            return false;
        }
        C2372b8 c2372b8 = (C2372b8) obj;
        return AbstractC5444k.m9023c(this.f8551a, c2372b8.f8551a) && AbstractC5444k.m9023c(this.f8552b, c2372b8.f8552b) && AbstractC5444k.m9023c(this.f8553c, c2372b8.f8553c) && AbstractC5444k.m9023c(this.f8554d, c2372b8.f8554d);
    }

    public final int hashCode() {
        String str = this.f8551a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f8552b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f8553c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f8554d;
        return hashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KonohaImages(poster=");
        sb.append(this.f8551a);
        sb.append(", poster_color=");
        sb.append(this.f8552b);
        sb.append(", banner=");
        sb.append(this.f8553c);
        sb.append(", logo=");
        return AbstractC5147m.m8448s(sb, this.f8554d, ")");
    }

    public C2372b8() {
        this.f8551a = null;
        this.f8552b = null;
        this.f8553c = null;
        this.f8554d = null;
    }
}

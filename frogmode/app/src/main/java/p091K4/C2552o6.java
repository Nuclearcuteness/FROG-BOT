package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.o6 */
/* loaded from: classes3.dex */
public final class C2552o6 {
    public static final C2538n6 Companion = new C2538n6();

    /* renamed from: a */
    public final String f9203a;

    /* renamed from: b */
    public final String f9204b;

    /* renamed from: c */
    public final int f9205c;

    /* renamed from: d */
    public final String f9206d;

    public /* synthetic */ C2552o6(int i8, int i9, String str, String str2, String str3) {
        this.f9203a = (i8 & 1) == 0 ? "" : str;
        if ((i8 & 2) == 0) {
            this.f9204b = null;
        } else {
            this.f9204b = str2;
        }
        this.f9205c = (i8 & 4) == 0 ? 0 : i9;
        if ((i8 & 8) == 0) {
            this.f9206d = null;
        } else {
            this.f9206d = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2552o6)) {
            return false;
        }
        C2552o6 c2552o6 = (C2552o6) obj;
        return AbstractC5444k.m9023c(this.f9203a, c2552o6.f9203a) && AbstractC5444k.m9023c(this.f9204b, c2552o6.f9204b) && this.f9205c == c2552o6.f9205c && AbstractC5444k.m9023c(this.f9206d, c2552o6.f9206d);
    }

    public final int hashCode() {
        int hashCode = this.f9203a.hashCode() * 31;
        String str = this.f9204b;
        int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f9205c) * 31;
        String str2 = this.f9206d;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Episode(_id=");
        sb.append(this.f9203a);
        sb.append(", seasonId=");
        sb.append(this.f9204b);
        sb.append(", episodeNumber=");
        sb.append(this.f9205c);
        sb.append(", title=");
        return AbstractC5147m.m8448s(sb, this.f9206d, ")");
    }
}

package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.n8 */
/* loaded from: classes.dex */
public final class C2540n8 {
    public static final C2526m8 Companion = new C2526m8();

    /* renamed from: a */
    public final String f9157a;

    /* renamed from: b */
    public final String f9158b;

    /* renamed from: c */
    public final String f9159c;

    public /* synthetic */ C2540n8(int i8, String str, String str2, String str3) {
        if ((i8 & 1) == 0) {
            this.f9157a = null;
        } else {
            this.f9157a = str;
        }
        if ((i8 & 2) == 0) {
            this.f9158b = null;
        } else {
            this.f9158b = str2;
        }
        if ((i8 & 4) == 0) {
            this.f9159c = null;
        } else {
            this.f9159c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2540n8)) {
            return false;
        }
        C2540n8 c2540n8 = (C2540n8) obj;
        return AbstractC5444k.m9023c(this.f9157a, c2540n8.f9157a) && AbstractC5444k.m9023c(this.f9158b, c2540n8.f9158b) && AbstractC5444k.m9023c(this.f9159c, c2540n8.f9159c);
    }

    public final int hashCode() {
        String str = this.f9157a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f9158b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f9159c;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KonohaTitles(romaji=");
        sb.append(this.f9157a);
        sb.append(", english=");
        sb.append(this.f9158b);
        sb.append(", native=");
        return AbstractC5147m.m8448s(sb, this.f9159c, ")");
    }

    public C2540n8() {
        this.f9157a = null;
        this.f9158b = null;
        this.f9159c = null;
    }
}

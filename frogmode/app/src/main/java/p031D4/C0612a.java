package p031D4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: D4.a */
/* loaded from: classes3.dex */
public final class C0612a {

    /* renamed from: a */
    public final String f2174a;

    /* renamed from: b */
    public final String f2175b;

    /* renamed from: c */
    public final String f2176c;

    public C0612a(String str, String str2, String str3) {
        this.f2174a = str;
        this.f2175b = str2;
        this.f2176c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0612a)) {
            return false;
        }
        C0612a c0612a = (C0612a) obj;
        return AbstractC5444k.m9023c(this.f2174a, c0612a.f2174a) && AbstractC5444k.m9023c(this.f2175b, c0612a.f2175b) && AbstractC5444k.m9023c(this.f2176c, c0612a.f2176c);
    }

    public final int hashCode() {
        return this.f2176c.hashCode() + AbstractC0203L.m503d(this.f2174a.hashCode() * 31, 31, this.f2175b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiscordAccount(id=");
        sb.append(this.f2174a);
        sb.append(", username=");
        sb.append(this.f2175b);
        sb.append(", displayName=");
        return AbstractC5147m.m8448s(sb, this.f2176c, ")");
    }
}

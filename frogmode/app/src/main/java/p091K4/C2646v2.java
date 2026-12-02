package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.v2 */
/* loaded from: classes3.dex */
public final class C2646v2 {

    /* renamed from: a */
    public final String f9490a;

    /* renamed from: b */
    public final String f9491b;

    public C2646v2(String str, String str2) {
        AbstractC5444k.m9028h(str, "url");
        this.f9490a = str;
        this.f9491b = str2;
    }

    /* renamed from: a */
    public final String m4884a() {
        return this.f9491b;
    }

    /* renamed from: b */
    public final String m4885b() {
        return this.f9490a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2646v2)) {
            return false;
        }
        C2646v2 c2646v2 = (C2646v2) obj;
        return AbstractC5444k.m9023c(this.f9490a, c2646v2.f9490a) && AbstractC5444k.m9023c(this.f9491b, c2646v2.f9491b);
    }

    public final int hashCode() {
        return this.f9491b.hashCode() + (this.f9490a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReanimeEmbed(url=");
        sb.append(this.f9490a);
        sb.append(", name=");
        return AbstractC5147m.m8448s(sb, this.f9491b, ")");
    }
}

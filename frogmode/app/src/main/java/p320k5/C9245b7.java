package p320k5;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.b7 */
/* loaded from: classes3.dex */
public final class C9245b7 {

    /* renamed from: a */
    public final EnumC9062H4 f38979a;

    /* renamed from: b */
    public final String f38980b;

    /* renamed from: c */
    public final String f38981c;

    public C9245b7(EnumC9062H4 enumC9062H4, String str, String str2) {
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        AbstractC5444k.m9028h(str, "itemId");
        AbstractC5444k.m9028h(str2, "entryId");
        this.f38979a = enumC9062H4;
        this.f38980b = str;
        this.f38981c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9245b7)) {
            return false;
        }
        C9245b7 c9245b7 = (C9245b7) obj;
        return this.f38979a == c9245b7.f38979a && AbstractC5444k.m9023c(this.f38980b, c9245b7.f38980b) && AbstractC5444k.m9023c(this.f38981c, c9245b7.f38981c);
    }

    public final int hashCode() {
        return this.f38981c.hashCode() + AbstractC0203L.m503d(this.f38979a.hashCode() * 31, 31, this.f38980b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Entry(mode=");
        sb.append(this.f38979a);
        sb.append(", itemId=");
        sb.append(this.f38980b);
        sb.append(", entryId=");
        return AbstractC5147m.m8448s(sb, this.f38981c, ")");
    }
}

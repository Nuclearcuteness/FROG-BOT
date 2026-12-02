package p320k5;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.F7 */
/* loaded from: classes3.dex */
public final class C9047F7 implements InterfaceC9110M7 {

    /* renamed from: a */
    public final String f37878a;

    /* renamed from: b */
    public final String f37879b;

    /* renamed from: c */
    public final String f37880c;

    public C9047F7(String str, String str2, String str3) {
        AbstractC5444k.m9028h(str3, "title");
        this.f37878a = str;
        this.f37879b = str2;
        this.f37880c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9047F7)) {
            return false;
        }
        C9047F7 c9047f7 = (C9047F7) obj;
        return AbstractC5444k.m9023c(this.f37878a, c9047f7.f37878a) && AbstractC5444k.m9023c(this.f37879b, c9047f7.f37879b) && AbstractC5444k.m9023c(this.f37880c, c9047f7.f37880c);
    }

    public final int hashCode() {
        int hashCode = this.f37878a.hashCode() * 31;
        String str = this.f37879b;
        return this.f37880c.hashCode() + ((hashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PersonalLibrary(server=");
        sb.append(this.f37878a);
        sb.append(", parent=");
        sb.append(this.f37879b);
        sb.append(", title=");
        return AbstractC5147m.m8448s(sb, this.f37880c, ")");
    }
}

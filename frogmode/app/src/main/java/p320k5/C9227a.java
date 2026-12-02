package p320k5;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.a */
/* loaded from: classes3.dex */
public final class C9227a {

    /* renamed from: a */
    public final String f38887a;

    /* renamed from: b */
    public final String f38888b;

    /* renamed from: c */
    public final String f38889c;

    public C9227a(String str, String str2, String str3) {
        AbstractC5444k.m9028h(str, "service");
        AbstractC5444k.m9028h(str2, "user");
        AbstractC5444k.m9028h(str3, "provider");
        this.f38887a = str;
        this.f38888b = str2;
        this.f38889c = str3;
    }

    /* renamed from: a */
    public final String m15384a() {
        int i8 = 0;
        while (true) {
            String str = this.f38888b;
            if (i8 >= str.length()) {
                return AbstractC5147m.m8442m(AbstractC9375p0.m15595f(this.f38887a), " creator");
            }
            if (!Character.isDigit(str.charAt(i8))) {
                return AbstractC5147m.m8427F("@", str);
            }
            i8++;
        }
    }

    /* renamed from: b */
    public final String m15385b() {
        return this.f38889c + "|" + this.f38887a + "|" + this.f38888b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9227a)) {
            return false;
        }
        C9227a c9227a = (C9227a) obj;
        return AbstractC5444k.m9023c(this.f38887a, c9227a.f38887a) && AbstractC5444k.m9023c(this.f38888b, c9227a.f38888b) && AbstractC5444k.m9023c(this.f38889c, c9227a.f38889c);
    }

    public final int hashCode() {
        return this.f38889c.hashCode() + AbstractC0203L.m503d(this.f38887a.hashCode() * 31, 31, this.f38888b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdultCreatorIdentity(service=");
        sb.append(this.f38887a);
        sb.append(", user=");
        sb.append(this.f38888b);
        sb.append(", provider=");
        return AbstractC5147m.m8448s(sb, this.f38889c, ")");
    }
}

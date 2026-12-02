package p320k5;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.C7 */
/* loaded from: classes3.dex */
public final class C9020C7 implements InterfaceC9110M7 {

    /* renamed from: a */
    public final String f37754a;

    /* renamed from: b */
    public final String f37755b;

    /* renamed from: c */
    public final String f37756c;

    public C9020C7(String str, String str2, String str3) {
        AbstractC5444k.m9028h(str2, "url");
        this.f37754a = str;
        this.f37755b = str2;
        this.f37756c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9020C7)) {
            return false;
        }
        C9020C7 c9020c7 = (C9020C7) obj;
        return AbstractC5444k.m9023c(this.f37754a, c9020c7.f37754a) && AbstractC5444k.m9023c(this.f37755b, c9020c7.f37755b) && AbstractC5444k.m9023c(this.f37756c, c9020c7.f37756c);
    }

    public final int hashCode() {
        return this.f37756c.hashCode() + AbstractC0203L.m503d(this.f37754a.hashCode() * 31, 31, this.f37755b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryVideo(server=");
        sb.append(this.f37754a);
        sb.append(", url=");
        sb.append(this.f37755b);
        sb.append(", title=");
        return AbstractC5147m.m8448s(sb, this.f37756c, ")");
    }
}

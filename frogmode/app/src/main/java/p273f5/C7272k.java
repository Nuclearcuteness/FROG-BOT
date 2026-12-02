package p273f5;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: f5.k */
/* loaded from: classes3.dex */
public final class C7272k {

    /* renamed from: a */
    public final int f29558a;

    /* renamed from: b */
    public final String f29559b;

    /* renamed from: c */
    public final String f29560c;

    public C7272k(String str, int i8, String str2) {
        AbstractC5444k.m9028h(str, "title");
        this.f29558a = i8;
        this.f29559b = str;
        this.f29560c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7272k)) {
            return false;
        }
        C7272k c7272k = (C7272k) obj;
        return this.f29558a == c7272k.f29558a && AbstractC5444k.m9023c(this.f29559b, c7272k.f29559b) && AbstractC5444k.m9023c(this.f29560c, c7272k.f29560c);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f29558a * 31, 31, this.f29559b);
        String str = this.f29560c;
        return m503d + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackdropTitle(id=");
        sb.append(this.f29558a);
        sb.append(", title=");
        sb.append(this.f29559b);
        sb.append(", cover=");
        return AbstractC5147m.m8448s(sb, this.f29560c, ")");
    }
}

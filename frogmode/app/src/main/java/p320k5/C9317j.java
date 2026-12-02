package p320k5;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.j */
/* loaded from: classes3.dex */
public final class C9317j {

    /* renamed from: a */
    public final String f39260a;

    /* renamed from: b */
    public final String f39261b;

    /* renamed from: c */
    public final String f39262c;

    public C9317j(String str, String str2, String str3) {
        AbstractC5444k.m9028h(str, "label");
        this.f39260a = str;
        this.f39261b = str2;
        this.f39262c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9317j)) {
            return false;
        }
        C9317j c9317j = (C9317j) obj;
        return AbstractC5444k.m9023c(this.f39260a, c9317j.f39260a) && AbstractC5444k.m9023c(this.f39261b, c9317j.f39261b) && AbstractC5444k.m9023c(this.f39262c, c9317j.f39262c);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f39260a.hashCode() * 31, 31, this.f39261b);
        String str = this.f39262c;
        return m503d + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoStream(label=");
        sb.append(this.f39260a);
        sb.append(", url=");
        sb.append(this.f39261b);
        sb.append(", audio=");
        return AbstractC5147m.m8448s(sb, this.f39262c, ")");
    }
}

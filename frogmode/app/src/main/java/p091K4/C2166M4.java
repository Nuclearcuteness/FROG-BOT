package p091K4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: K4.M4 */
/* loaded from: classes.dex */
public final class C2166M4 {

    /* renamed from: a */
    public final long f7885a;

    /* renamed from: b */
    public final String f7886b;

    /* renamed from: c */
    public final String f7887c;

    public C2166M4(long j8, String str, String str2) {
        this.f7885a = j8;
        this.f7886b = str;
        this.f7887c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2166M4)) {
            return false;
        }
        C2166M4 c2166m4 = (C2166M4) obj;
        return this.f7885a == c2166m4.f7885a && AbstractC5444k.m9023c(this.f7886b, c2166m4.f7886b) && AbstractC5444k.m9023c(this.f7887c, c2166m4.f7887c);
    }

    public final int hashCode() {
        return this.f7887c.hashCode() + AbstractC0203L.m503d(AbstractC7166j.m12518l(this.f7885a) * 31, 31, this.f7886b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Challenge(id=");
        sb.append(this.f7885a);
        sb.append(", host=");
        sb.append(this.f7886b);
        sb.append(", url=");
        return AbstractC5147m.m8448s(sb, this.f7887c, ")");
    }
}

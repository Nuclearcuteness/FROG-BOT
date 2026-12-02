package p005A4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: A4.s */
/* loaded from: classes3.dex */
public final class C0171s {

    /* renamed from: a */
    public final String f611a;

    /* renamed from: b */
    public final String f612b;

    public C0171s(String str, String str2) {
        AbstractC5444k.m9028h(str, "code");
        this.f611a = str;
        this.f612b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0171s)) {
            return false;
        }
        C0171s c0171s = (C0171s) obj;
        return AbstractC5444k.m9023c(this.f611a, c0171s.f611a) && AbstractC5444k.m9023c(this.f612b, c0171s.f612b);
    }

    public final int hashCode() {
        return this.f612b.hashCode() + (this.f611a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MalHandoff(code=");
        sb.append(this.f611a);
        sb.append(", verifier=");
        return AbstractC5147m.m8448s(sb, this.f612b, ")");
    }
}

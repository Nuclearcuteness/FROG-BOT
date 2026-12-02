package p291h5;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: h5.a */
/* loaded from: classes3.dex */
public final class C7596a {

    /* renamed from: a */
    public final EnumC7597b f31354a;

    /* renamed from: b */
    public final String f31355b;

    /* renamed from: c */
    public final String f31356c;

    /* renamed from: d */
    public final String f31357d;

    public C7596a(EnumC7597b enumC7597b, String str, String str2, String str3) {
        this.f31354a = enumC7597b;
        this.f31355b = str;
        this.f31356c = str2;
        this.f31357d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7596a)) {
            return false;
        }
        C7596a c7596a = (C7596a) obj;
        return this.f31354a == c7596a.f31354a && AbstractC5444k.m9023c(this.f31355b, c7596a.f31355b) && AbstractC5444k.m9023c(this.f31356c, c7596a.f31356c) && AbstractC5444k.m9023c(this.f31357d, c7596a.f31357d);
    }

    public final int hashCode() {
        EnumC7597b enumC7597b = this.f31354a;
        int m503d = AbstractC0203L.m503d(AbstractC0203L.m503d((enumC7597b == null ? 0 : enumC7597b.hashCode()) * 31, 31, this.f31355b), 31, this.f31356c);
        String str = this.f31357d;
        return m503d + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TourStep(target=");
        sb.append(this.f31354a);
        sb.append(", title=");
        sb.append(this.f31355b);
        sb.append(", body=");
        sb.append(this.f31356c);
        sb.append(", whenMissing=");
        return AbstractC5147m.m8448s(sb, this.f31357d, ")");
    }
}

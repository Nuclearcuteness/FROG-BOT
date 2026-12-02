package p328l4;

import p195W6.AbstractC5444k;
import p299i4.AbstractC7791n;
import p299i4.EnumC7783f;

/* renamed from: l4.m */
/* loaded from: classes.dex */
public final class C9587m extends AbstractC9579e {

    /* renamed from: a */
    public final AbstractC7791n f40407a;

    /* renamed from: b */
    public final String f40408b;

    /* renamed from: c */
    public final EnumC7783f f40409c;

    public C9587m(AbstractC7791n abstractC7791n, String str, EnumC7783f enumC7783f) {
        this.f40407a = abstractC7791n;
        this.f40408b = str;
        this.f40409c = enumC7783f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9587m)) {
            return false;
        }
        C9587m c9587m = (C9587m) obj;
        return AbstractC5444k.m9023c(this.f40407a, c9587m.f40407a) && AbstractC5444k.m9023c(this.f40408b, c9587m.f40408b) && this.f40409c == c9587m.f40409c;
    }

    public final int hashCode() {
        int hashCode = this.f40407a.hashCode() * 31;
        String str = this.f40408b;
        return this.f40409c.hashCode() + ((hashCode + (str != null ? str.hashCode() : 0)) * 31);
    }
}

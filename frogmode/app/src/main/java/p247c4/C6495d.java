package p247c4;

import p195W6.AbstractC5444k;

/* renamed from: c4.d */
/* loaded from: classes.dex */
public final class C6495d {

    /* renamed from: a */
    public final String f26222a;

    /* renamed from: b */
    public final Long f26223b;

    public C6495d(String str, Long l8) {
        this.f26222a = str;
        this.f26223b = l8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6495d)) {
            return false;
        }
        C6495d c6495d = (C6495d) obj;
        return AbstractC5444k.m9023c(this.f26222a, c6495d.f26222a) && AbstractC5444k.m9023c(this.f26223b, c6495d.f26223b);
    }

    public final int hashCode() {
        int hashCode = this.f26222a.hashCode() * 31;
        Long l8 = this.f26223b;
        return hashCode + (l8 == null ? 0 : l8.hashCode());
    }

    public final String toString() {
        return "Preference(key=" + this.f26222a + ", value=" + this.f26223b + ')';
    }
}

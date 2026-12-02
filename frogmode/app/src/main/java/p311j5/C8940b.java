package p311j5;

import java.util.Set;
import p195W6.AbstractC5444k;

/* renamed from: j5.b */
/* loaded from: classes.dex */
public final class C8940b {

    /* renamed from: a */
    public final String f37466a;

    /* renamed from: b */
    public final Set f37467b;

    public C8940b(String str, Set set) {
        AbstractC5444k.m9028h(set, "options");
        this.f37466a = str;
        this.f37467b = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8940b)) {
            return false;
        }
        C8940b c8940b = (C8940b) obj;
        return AbstractC5444k.m9023c(this.f37466a, c8940b.f37466a) && AbstractC5444k.m9023c(this.f37467b, c8940b.f37467b);
    }

    public final int hashCode() {
        return this.f37467b.hashCode() + (this.f37466a.hashCode() * 31);
    }

    public final String toString() {
        return "Key(pattern=" + this.f37466a + ", options=" + this.f37467b + ")";
    }
}

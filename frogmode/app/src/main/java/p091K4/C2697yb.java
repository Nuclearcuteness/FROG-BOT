package p091K4;

import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: K4.yb */
/* loaded from: classes3.dex */
public final class C2697yb {

    /* renamed from: a */
    public final boolean f9641a;

    /* renamed from: b */
    public final String f9642b;

    /* renamed from: c */
    public final boolean f9643c;

    public C2697yb(String str, boolean z8, boolean z9) {
        this.f9641a = z8;
        this.f9642b = str;
        this.f9643c = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2697yb)) {
            return false;
        }
        C2697yb c2697yb = (C2697yb) obj;
        return this.f9641a == c2697yb.f9641a && AbstractC5444k.m9023c(this.f9642b, c2697yb.f9642b) && this.f9643c == c2697yb.f9643c;
    }

    public final int hashCode() {
        int i8 = (this.f9641a ? 1231 : 1237) * 31;
        String str = this.f9642b;
        return ((i8 + (str == null ? 0 : str.hashCode())) * 31) + (this.f9643c ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimklWatchState(found=");
        sb.append(this.f9641a);
        sb.append(", list=");
        sb.append(this.f9642b);
        sb.append(", watchedBefore=");
        return AbstractC7166j.m12520n(")", sb, this.f9643c);
    }
}

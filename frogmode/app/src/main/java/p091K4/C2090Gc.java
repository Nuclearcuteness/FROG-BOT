package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.Gc */
/* loaded from: classes.dex */
public final class C2090Gc {

    /* renamed from: a */
    public final int f7583a;

    /* renamed from: b */
    public final Integer f7584b;

    public C2090Gc(int i8, Integer num) {
        this.f7583a = i8;
        this.f7584b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2090Gc)) {
            return false;
        }
        C2090Gc c2090Gc = (C2090Gc) obj;
        return this.f7583a == c2090Gc.f7583a && AbstractC5444k.m9023c(this.f7584b, c2090Gc.f7584b);
    }

    public final int hashCode() {
        int i8 = this.f7583a * 31;
        Integer num = this.f7584b;
        return i8 + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "TvdbRef(id=" + this.f7583a + ", season=" + this.f7584b + ")";
    }
}

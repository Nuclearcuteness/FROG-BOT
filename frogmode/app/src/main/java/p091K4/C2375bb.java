package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.bb */
/* loaded from: classes3.dex */
public final class C2375bb {

    /* renamed from: a */
    public final boolean f8558a;

    /* renamed from: b */
    public final Integer f8559b;

    public C2375bb(int i8, Integer num) {
        boolean z8 = (i8 & 1) == 0;
        num = (i8 & 2) != 0 ? null : num;
        this.f8558a = z8;
        this.f8559b = num;
    }

    /* renamed from: a */
    public final Integer m4503a() {
        return this.f8559b;
    }

    /* renamed from: b */
    public final boolean m4504b() {
        return this.f8558a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2375bb)) {
            return false;
        }
        C2375bb c2375bb = (C2375bb) obj;
        return this.f8558a == c2375bb.f8558a && AbstractC5444k.m9023c(this.f8559b, c2375bb.f8559b);
    }

    public final int hashCode() {
        int i8 = (this.f8558a ? 1231 : 1237) * 31;
        Integer num = this.f8559b;
        return i8 + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "RewatchMove(resetProgress=" + this.f8558a + ", repeat=" + this.f8559b + ")";
    }
}

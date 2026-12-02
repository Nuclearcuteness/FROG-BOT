package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.U1 */
/* loaded from: classes3.dex */
public final class C2273U1 {

    /* renamed from: a */
    public final Integer f8237a;

    /* renamed from: b */
    public final int f8238b;

    public C2273U1(int i8, Integer num) {
        this.f8237a = num;
        this.f8238b = i8;
    }

    /* renamed from: a */
    public final int m4429a() {
        return this.f8238b;
    }

    /* renamed from: b */
    public final Integer m4430b() {
        return this.f8237a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2273U1)) {
            return false;
        }
        C2273U1 c2273u1 = (C2273U1) obj;
        return AbstractC5444k.m9023c(this.f8237a, c2273u1.f8237a) && this.f8238b == c2273u1.f8238b;
    }

    public final int hashCode() {
        Integer num = this.f8237a;
        return ((num == null ? 0 : num.hashCode()) * 31) + this.f8238b;
    }

    public final String toString() {
        return "Detail(malId=" + this.f8237a + ", episodes=" + this.f8238b + ")";
    }
}

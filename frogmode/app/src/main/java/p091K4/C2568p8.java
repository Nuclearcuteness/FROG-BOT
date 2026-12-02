package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.p8 */
/* loaded from: classes3.dex */
public final class C2568p8 {

    /* renamed from: a */
    public final int f9252a;

    /* renamed from: b */
    public final Integer f9253b;

    /* renamed from: c */
    public final Integer f9254c;

    public C2568p8(int i8, Integer num, Integer num2) {
        this.f9252a = i8;
        this.f9253b = num;
        this.f9254c = num2;
    }

    /* renamed from: a */
    public final Integer m4799a() {
        return this.f9254c;
    }

    /* renamed from: b */
    public final Integer m4800b() {
        return this.f9253b;
    }

    /* renamed from: c */
    public final int m4801c() {
        return this.f9252a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2568p8)) {
            return false;
        }
        C2568p8 c2568p8 = (C2568p8) obj;
        return this.f9252a == c2568p8.f9252a && AbstractC5444k.m9023c(this.f9253b, c2568p8.f9253b) && AbstractC5444k.m9023c(this.f9254c, c2568p8.f9254c);
    }

    public final int hashCode() {
        int i8 = this.f9252a * 31;
        Integer num = this.f9253b;
        int hashCode = (i8 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f9254c;
        return hashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "ListDate(year=" + this.f9252a + ", month=" + this.f9253b + ", day=" + this.f9254c + ")";
    }
}

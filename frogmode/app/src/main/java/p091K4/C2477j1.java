package p091K4;

import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: K4.j1 */
/* loaded from: classes3.dex */
public final class C2477j1 {
    public static final C2463i1 Companion = new C2463i1();

    /* renamed from: a */
    public final int f8957a;

    /* renamed from: b */
    public final Integer f8958b;

    /* renamed from: c */
    public final int f8959c;

    /* renamed from: d */
    public final int f8960d;

    /* renamed from: e */
    public final Integer f8961e;

    public /* synthetic */ C2477j1(int i8, int i9, Integer num, int i10, int i11, Integer num2) {
        if (31 != (i8 & 31)) {
            AbstractC11572P.m18854e(i8, 31, C2449h1.INSTANCE.getDescriptor());
            throw null;
        }
        this.f8957a = i9;
        this.f8958b = num;
        this.f8959c = i10;
        this.f8960d = i11;
        this.f8961e = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2477j1)) {
            return false;
        }
        C2477j1 c2477j1 = (C2477j1) obj;
        return this.f8957a == c2477j1.f8957a && AbstractC5444k.m9023c(this.f8958b, c2477j1.f8958b) && this.f8959c == c2477j1.f8959c && this.f8960d == c2477j1.f8960d && AbstractC5444k.m9023c(this.f8961e, c2477j1.f8961e);
    }

    public final int hashCode() {
        int i8 = this.f8957a * 31;
        Integer num = this.f8958b;
        int hashCode = (((((i8 + (num == null ? 0 : num.hashCode())) * 31) + this.f8959c) * 31) + this.f8960d) * 31;
        Integer num2 = this.f8961e;
        return hashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "AniSkipRelationRule(fromStart=" + this.f8957a + ", fromEnd=" + this.f8958b + ", toMalId=" + this.f8959c + ", toStart=" + this.f8960d + ", toEnd=" + this.f8961e + ")";
    }

    public C2477j1(int i8, Integer num, int i9, int i10, Integer num2) {
        this.f8957a = i8;
        this.f8958b = num;
        this.f8959c = i9;
        this.f8960d = i10;
        this.f8961e = num2;
    }
}

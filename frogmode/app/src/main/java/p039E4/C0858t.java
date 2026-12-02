package p039E4;

import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: E4.t */
/* loaded from: classes3.dex */
public final class C0858t {
    public static final C0857s Companion = new C0857s();

    /* renamed from: a */
    public final int f3052a;

    /* renamed from: b */
    public final Integer f3053b;

    public /* synthetic */ C0858t(int i8, int i9, Integer num) {
        if (1 != (i8 & 1)) {
            AbstractC11572P.m18854e(i8, 1, C0856r.INSTANCE.getDescriptor());
            throw null;
        }
        this.f3052a = i9;
        if ((i8 & 2) == 0) {
            this.f3053b = null;
        } else {
            this.f3053b = num;
        }
    }

    /* renamed from: a */
    public static C0858t m1926a(C0858t c0858t, Integer num) {
        return new C0858t(c0858t.f3052a, num);
    }

    /* renamed from: b */
    public final int m1927b() {
        return this.f3052a;
    }

    /* renamed from: c */
    public final Integer m1928c() {
        return this.f3053b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0858t)) {
            return false;
        }
        C0858t c0858t = (C0858t) obj;
        return this.f3052a == c0858t.f3052a && AbstractC5444k.m9023c(this.f3053b, c0858t.f3053b);
    }

    public final int hashCode() {
        int i8 = this.f3052a * 31;
        Integer num = this.f3053b;
        return i8 + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "DismissedRemoteRow(anilistId=" + this.f3052a + ", progressAtDismissal=" + this.f3053b + ")";
    }

    public /* synthetic */ C0858t(int i8) {
        this(i8, null);
    }

    public C0858t(int i8, Integer num) {
        this.f3052a = i8;
        this.f3053b = num;
    }
}

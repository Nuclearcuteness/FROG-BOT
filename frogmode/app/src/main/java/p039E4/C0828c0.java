package p039E4;

import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: E4.c0 */
/* loaded from: classes.dex */
public final class C0828c0 {
    public static final C0826b0 Companion = new C0826b0();

    /* renamed from: a */
    public final int f2974a;

    /* renamed from: b */
    public final String f2975b;

    public /* synthetic */ C0828c0(int i8, int i9, String str) {
        if (3 != (i8 & 3)) {
            AbstractC11572P.m18854e(i8, 3, C0824a0.INSTANCE.getDescriptor());
            throw null;
        }
        this.f2974a = i9;
        this.f2975b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0828c0)) {
            return false;
        }
        C0828c0 c0828c0 = (C0828c0) obj;
        return this.f2974a == c0828c0.f2974a && AbstractC5444k.m9023c(this.f2975b, c0828c0.f2975b);
    }

    public final int hashCode() {
        return this.f2975b.hashCode() + (this.f2974a * 31);
    }

    public final String toString() {
        return "RemoteListStatus(anilistId=" + this.f2974a + ", status=" + this.f2975b + ")";
    }

    public C0828c0(int i8, String str) {
        AbstractC5444k.m9028h(str, "status");
        this.f2974a = i8;
        this.f2975b = str;
    }
}

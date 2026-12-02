package p320k5;

import p195W6.AbstractC5444k;

/* renamed from: k5.E0 */
/* loaded from: classes3.dex */
public final class C9031E0 {

    /* renamed from: a */
    public final boolean f37782a;

    /* renamed from: b */
    public final boolean f37783b;

    /* renamed from: c */
    public final boolean f37784c;

    /* renamed from: d */
    public final C9384q0 f37785d;

    public /* synthetic */ C9031E0(C9384q0 c9384q0, int i8) {
        this(false, (i8 & 2) == 0, false, (i8 & 8) != 0 ? null : c9384q0);
    }

    /* renamed from: a */
    public static C9031E0 m15131a(C9031E0 c9031e0, boolean z8, boolean z9) {
        boolean z10 = c9031e0.f37783b;
        C9384q0 c9384q0 = c9031e0.f37785d;
        c9031e0.getClass();
        return new C9031E0(z8, z10, z9, c9384q0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9031E0)) {
            return false;
        }
        C9031E0 c9031e0 = (C9031E0) obj;
        return this.f37782a == c9031e0.f37782a && this.f37783b == c9031e0.f37783b && this.f37784c == c9031e0.f37784c && AbstractC5444k.m9023c(this.f37785d, c9031e0.f37785d);
    }

    public final int hashCode() {
        int i8 = (((((this.f37782a ? 1231 : 1237) * 31) + (this.f37783b ? 1231 : 1237)) * 31) + (this.f37784c ? 1231 : 1237)) * 31;
        C9384q0 c9384q0 = this.f37785d;
        return i8 + (c9384q0 == null ? 0 : c9384q0.hashCode());
    }

    public final String toString() {
        return "AppUpdateStatus(checking=" + this.f37782a + ", checked=" + this.f37783b + ", failed=" + this.f37784c + ", available=" + this.f37785d + ")";
    }

    public C9031E0(boolean z8, boolean z9, boolean z10, C9384q0 c9384q0) {
        this.f37782a = z8;
        this.f37783b = z9;
        this.f37784c = z10;
        this.f37785d = c9384q0;
    }
}

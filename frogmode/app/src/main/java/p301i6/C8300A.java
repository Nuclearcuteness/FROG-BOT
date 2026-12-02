package p301i6;

import java.util.Comparator;

/* renamed from: i6.A */
/* loaded from: classes3.dex */
public final class C8300A extends AbstractC8304C {
    /* renamed from: g */
    public static AbstractC8304C m13888g(int i8) {
        return i8 < 0 ? AbstractC8304C.f35888b : i8 > 0 ? AbstractC8304C.f35889c : AbstractC8304C.f35887a;
    }

    @Override // p301i6.AbstractC8304C
    /* renamed from: a */
    public final AbstractC8304C mo13889a(int i8, int i9) {
        return m13888g(Integer.compare(i8, i9));
    }

    @Override // p301i6.AbstractC8304C
    /* renamed from: b */
    public final AbstractC8304C mo13890b(long j8, long j9) {
        return m13888g(Long.compare(j8, j9));
    }

    @Override // p301i6.AbstractC8304C
    /* renamed from: c */
    public final AbstractC8304C mo13891c(Object obj, Object obj2, Comparator comparator) {
        return m13888g(comparator.compare(obj, obj2));
    }

    @Override // p301i6.AbstractC8304C
    /* renamed from: d */
    public final AbstractC8304C mo13892d(boolean z8, boolean z9) {
        return m13888g(Boolean.compare(z8, z9));
    }

    @Override // p301i6.AbstractC8304C
    /* renamed from: e */
    public final AbstractC8304C mo13893e(boolean z8, boolean z9) {
        return m13888g(Boolean.compare(z9, z8));
    }

    @Override // p301i6.AbstractC8304C
    /* renamed from: f */
    public final int mo13894f() {
        return 0;
    }
}

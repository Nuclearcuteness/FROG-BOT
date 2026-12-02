package p301i6;

import p129P.AbstractC3487a;
import p304j$.util.Objects;

/* renamed from: i6.n0 */
/* loaded from: classes.dex */
public final class C8354n0 extends AbstractC8318Q {

    /* renamed from: q */
    public static final C8354n0 f35980q = new C8354n0(0, new Object[0]);

    /* renamed from: o */
    public final transient Object[] f35981o;

    /* renamed from: p */
    public final transient int f35982p;

    public C8354n0(int i8, Object[] objArr) {
        this.f35981o = objArr;
        this.f35982p = i8;
    }

    @Override // p301i6.AbstractC8318Q, p301i6.AbstractC8313L
    /* renamed from: b */
    public final int mo13911b(int i8, Object[] objArr) {
        Object[] objArr2 = this.f35981o;
        int i9 = this.f35982p;
        System.arraycopy(objArr2, 0, objArr, i8, i9);
        return i8 + i9;
    }

    @Override // java.util.List
    public final Object get(int i8) {
        AbstractC3487a.m6350q(i8, this.f35982p);
        Object obj = this.f35981o[i8];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: h */
    public final Object[] mo13912h() {
        return this.f35981o;
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: j */
    public final int mo13913j() {
        return this.f35982p;
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: k */
    public final int mo13914k() {
        return 0;
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: l */
    public final boolean mo13915l() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f35982p;
    }
}

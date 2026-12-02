package p301i6;

import p129P.AbstractC3487a;
import p304j$.util.Objects;

/* renamed from: i6.r0 */
/* loaded from: classes3.dex */
public final class C8362r0 extends AbstractC8318Q {

    /* renamed from: o */
    public final transient Object[] f35996o;

    /* renamed from: p */
    public final transient int f35997p;

    /* renamed from: q */
    public final transient int f35998q;

    public C8362r0(Object[] objArr, int i8, int i9) {
        this.f35996o = objArr;
        this.f35997p = i8;
        this.f35998q = i9;
    }

    @Override // java.util.List
    public final Object get(int i8) {
        AbstractC3487a.m6350q(i8, this.f35998q);
        Object obj = this.f35996o[(i8 * 2) + this.f35997p];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: l */
    public final boolean mo13915l() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f35998q;
    }
}

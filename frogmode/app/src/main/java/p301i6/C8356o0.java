package p301i6;

import java.util.AbstractMap;
import p129P.AbstractC3487a;
import p304j$.util.Objects;

/* renamed from: i6.o0 */
/* loaded from: classes3.dex */
public final class C8356o0 extends AbstractC8318Q {

    /* renamed from: o */
    public final /* synthetic */ C8358p0 f35983o;

    public C8356o0(C8358p0 c8358p0) {
        this.f35983o = c8358p0;
    }

    @Override // java.util.List
    public final Object get(int i8) {
        C8358p0 c8358p0 = this.f35983o;
        AbstractC3487a.m6350q(i8, c8358p0.f35989s);
        int i9 = i8 * 2;
        int i10 = c8358p0.f35988r;
        Object[] objArr = c8358p0.f35987q;
        Object obj = objArr[i9 + i10];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i9 + (i10 ^ 1)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: l */
    public final boolean mo13915l() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f35983o.f35989s;
    }
}

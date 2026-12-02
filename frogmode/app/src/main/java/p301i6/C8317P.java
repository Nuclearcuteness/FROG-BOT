package p301i6;

import java.util.Iterator;
import java.util.ListIterator;
import p129P.AbstractC3487a;

/* renamed from: i6.P */
/* loaded from: classes3.dex */
public final class C8317P extends AbstractC8318Q {

    /* renamed from: o */
    public final transient int f35901o;

    /* renamed from: p */
    public final transient int f35902p;

    /* renamed from: q */
    public final /* synthetic */ AbstractC8318Q f35903q;

    public C8317P(AbstractC8318Q abstractC8318Q, int i8, int i9) {
        this.f35903q = abstractC8318Q;
        this.f35901o = i8;
        this.f35902p = i9;
    }

    @Override // java.util.List
    public final Object get(int i8) {
        AbstractC3487a.m6350q(i8, this.f35902p);
        return this.f35903q.get(i8 + this.f35901o);
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: h */
    public final Object[] mo13912h() {
        return this.f35903q.mo13912h();
    }

    @Override // p301i6.AbstractC8318Q, p301i6.AbstractC8313L, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: j */
    public final int mo13913j() {
        return this.f35903q.mo13914k() + this.f35901o + this.f35902p;
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: k */
    public final int mo13914k() {
        return this.f35903q.mo13914k() + this.f35901o;
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: l */
    public final boolean mo13915l() {
        return true;
    }

    @Override // p301i6.AbstractC8318Q, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f35902p;
    }

    @Override // p301i6.AbstractC8318Q, java.util.List
    /* renamed from: x */
    public final AbstractC8318Q subList(int i8, int i9) {
        AbstractC3487a.m6355v(i8, i9, this.f35902p);
        int i10 = this.f35901o;
        return this.f35903q.subList(i8 + i10, i9 + i10);
    }

    @Override // p301i6.AbstractC8318Q, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i8) {
        return listIterator(i8);
    }
}

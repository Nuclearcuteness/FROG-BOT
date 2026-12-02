package p301i6;

/* renamed from: i6.q0 */
/* loaded from: classes3.dex */
public final class C8360q0 extends AbstractC8323W {

    /* renamed from: p */
    public final transient AbstractC8321U f35993p;

    /* renamed from: q */
    public final transient C8362r0 f35994q;

    public C8360q0(AbstractC8321U abstractC8321U, C8362r0 c8362r0) {
        this.f35993p = abstractC8321U;
        this.f35994q = c8362r0;
    }

    @Override // p301i6.AbstractC8323W, p301i6.AbstractC8313L
    /* renamed from: a */
    public final AbstractC8318Q mo13910a() {
        return this.f35994q;
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: b */
    public final int mo13911b(int i8, Object[] objArr) {
        return this.f35994q.mo13911b(i8, objArr);
    }

    @Override // p301i6.AbstractC8313L, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f35993p.get(obj) != null;
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: l */
    public final boolean mo13915l() {
        return true;
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: m */
    public final AbstractC8303B0 iterator() {
        return this.f35994q.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f35993p.size();
    }
}

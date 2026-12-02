package p301i6;

/* renamed from: i6.z0 */
/* loaded from: classes3.dex */
public final class C8378z0 extends AbstractC8323W {

    /* renamed from: p */
    public final transient Object f36040p;

    public C8378z0(Object obj) {
        obj.getClass();
        this.f36040p = obj;
    }

    @Override // p301i6.AbstractC8323W, p301i6.AbstractC8313L
    /* renamed from: a */
    public final AbstractC8318Q mo13910a() {
        return AbstractC8318Q.m13924t(this.f36040p);
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: b */
    public final int mo13911b(int i8, Object[] objArr) {
        objArr[i8] = this.f36040p;
        return i8 + 1;
    }

    @Override // p301i6.AbstractC8313L, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f36040p.equals(obj);
    }

    @Override // p301i6.AbstractC8323W, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f36040p.hashCode();
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: l */
    public final boolean mo13915l() {
        return false;
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: m */
    public final AbstractC8303B0 iterator() {
        return new C8332c0(this.f36040p);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.f36040p.toString() + ']';
    }
}

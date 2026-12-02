package p301i6;

import java.util.Map;

/* renamed from: i6.p0 */
/* loaded from: classes3.dex */
public final class C8358p0 extends AbstractC8323W {

    /* renamed from: p */
    public final transient AbstractC8321U f35986p;

    /* renamed from: q */
    public final transient Object[] f35987q;

    /* renamed from: r */
    public final transient int f35988r;

    /* renamed from: s */
    public final transient int f35989s;

    public C8358p0(AbstractC8321U abstractC8321U, Object[] objArr, int i8, int i9) {
        this.f35986p = abstractC8321U;
        this.f35987q = objArr;
        this.f35988r = i8;
        this.f35989s = i9;
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: b */
    public final int mo13911b(int i8, Object[] objArr) {
        return mo13910a().mo13911b(i8, objArr);
    }

    @Override // p301i6.AbstractC8313L, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f35986p.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: l */
    public final boolean mo13915l() {
        return true;
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: m */
    public final AbstractC8303B0 iterator() {
        return mo13910a().listIterator(0);
    }

    @Override // p301i6.AbstractC8323W
    /* renamed from: q */
    public final AbstractC8318Q mo13943q() {
        return new C8356o0(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f35989s;
    }
}

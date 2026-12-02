package p301i6;

/* renamed from: i6.t0 */
/* loaded from: classes.dex */
public final class C8366t0 extends AbstractC8323W {

    /* renamed from: u */
    public static final Object[] f36005u;

    /* renamed from: v */
    public static final C8366t0 f36006v;

    /* renamed from: p */
    public final transient Object[] f36007p;

    /* renamed from: q */
    public final transient int f36008q;

    /* renamed from: r */
    public final transient Object[] f36009r;

    /* renamed from: s */
    public final transient int f36010s;

    /* renamed from: t */
    public final transient int f36011t;

    static {
        Object[] objArr = new Object[0];
        f36005u = objArr;
        f36006v = new C8366t0(0, 0, 0, objArr, objArr);
    }

    public C8366t0(int i8, int i9, int i10, Object[] objArr, Object[] objArr2) {
        this.f36007p = objArr;
        this.f36008q = i8;
        this.f36009r = objArr2;
        this.f36010s = i9;
        this.f36011t = i10;
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: b */
    public final int mo13911b(int i8, Object[] objArr) {
        Object[] objArr2 = this.f36007p;
        int i9 = this.f36011t;
        System.arraycopy(objArr2, 0, objArr, i8, i9);
        return i8 + i9;
    }

    @Override // p301i6.AbstractC8313L, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f36009r;
            if (objArr.length != 0) {
                int m13969A = AbstractC8367u.m13969A(obj);
                while (true) {
                    int i8 = m13969A & this.f36010s;
                    Object obj2 = objArr[i8];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    m13969A = i8 + 1;
                }
            }
        }
        return false;
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: h */
    public final Object[] mo13912h() {
        return this.f36007p;
    }

    @Override // p301i6.AbstractC8323W, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f36008q;
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: j */
    public final int mo13913j() {
        return this.f36011t;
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

    @Override // p301i6.AbstractC8313L
    /* renamed from: m */
    public final AbstractC8303B0 iterator() {
        return mo13910a().listIterator(0);
    }

    @Override // p301i6.AbstractC8323W
    /* renamed from: q */
    public final AbstractC8318Q mo13943q() {
        return AbstractC8318Q.m13920n(this.f36011t, this.f36007p);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f36011t;
    }
}

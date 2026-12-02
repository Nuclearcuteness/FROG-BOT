package p301i6;

/* renamed from: i6.m0 */
/* loaded from: classes3.dex */
public final class C8352m0 extends AbstractC8311J {

    /* renamed from: u */
    public static final C8352m0 f35968u = new C8352m0();

    /* renamed from: p */
    public final transient Object f35969p;

    /* renamed from: q */
    public final transient Object[] f35970q;

    /* renamed from: r */
    public final transient int f35971r;

    /* renamed from: s */
    public final transient int f35972s;

    /* renamed from: t */
    public final transient C8352m0 f35973t;

    public C8352m0() {
        this.f35969p = null;
        this.f35970q = new Object[0];
        this.f35971r = 0;
        this.f35972s = 0;
        this.f35973t = this;
    }

    @Override // p301i6.AbstractC8321U
    /* renamed from: c */
    public final AbstractC8323W mo13933c() {
        return new C8358p0(this, this.f35970q, this.f35971r, this.f35972s);
    }

    @Override // p301i6.AbstractC8321U
    /* renamed from: d */
    public final AbstractC8323W mo13934d() {
        return new C8360q0(this, new C8362r0(this.f35970q, this.f35971r, this.f35972s));
    }

    @Override // p301i6.AbstractC8321U
    /* renamed from: g */
    public final boolean mo13936g() {
        return false;
    }

    @Override // p301i6.AbstractC8321U, java.util.Map
    public final Object get(Object obj) {
        Object m13968m = C8364s0.m13968m(this.f35969p, this.f35970q, this.f35972s, this.f35971r, obj);
        if (m13968m == null) {
            return null;
        }
        return m13968m;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f35972s;
    }

    public C8352m0(int i8, Object[] objArr) {
        this.f35970q = objArr;
        this.f35972s = i8;
        this.f35971r = 0;
        int m13940n = i8 >= 2 ? AbstractC8323W.m13940n(i8) : 0;
        Object m13967l = C8364s0.m13967l(objArr, i8, m13940n, 0);
        if (!(m13967l instanceof Object[])) {
            this.f35969p = m13967l;
            Object m13967l2 = C8364s0.m13967l(objArr, i8, m13940n, 1);
            if (!(m13967l2 instanceof Object[])) {
                this.f35973t = new C8352m0(m13967l2, objArr, i8, this);
                return;
            }
            throw ((C8320T) ((Object[]) m13967l2)[2]).m13931a();
        }
        throw ((C8320T) ((Object[]) m13967l)[2]).m13931a();
    }

    public C8352m0(Object obj, Object[] objArr, int i8, C8352m0 c8352m0) {
        this.f35969p = obj;
        this.f35970q = objArr;
        this.f35971r = 1;
        this.f35972s = i8;
        this.f35973t = c8352m0;
    }
}

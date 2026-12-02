package p407v;

import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5128c0;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.InterfaceC5113U0;
import p195W6.AbstractC5444k;
import p277g0.C7365r;

/* renamed from: v.r0 */
/* loaded from: classes.dex */
public final class C11394r0 implements InterfaceC5113U0 {

    /* renamed from: A */
    public final /* synthetic */ C11400u0 f48332A;

    /* renamed from: m */
    public final C11328C0 f48333m;

    /* renamed from: n */
    public final C5136g0 f48334n;

    /* renamed from: o */
    public final C5136g0 f48335o;

    /* renamed from: p */
    public final C5136g0 f48336p;

    /* renamed from: q */
    public C11351S f48337q;

    /* renamed from: r */
    public C11384m0 f48338r;

    /* renamed from: s */
    public final C5136g0 f48339s;

    /* renamed from: t */
    public final C5128c0 f48340t;

    /* renamed from: u */
    public boolean f48341u;

    /* renamed from: v */
    public final C5136g0 f48342v;

    /* renamed from: w */
    public AbstractC11393r f48343w;

    /* renamed from: x */
    public final C5132e0 f48344x;

    /* renamed from: y */
    public boolean f48345y;

    /* renamed from: z */
    public final C11368e0 f48346z;

    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, java.util.Map] */
    public C11394r0(C11400u0 c11400u0, Object obj, AbstractC11393r abstractC11393r, C11328C0 c11328c0) {
        this.f48332A = c11400u0;
        this.f48333m = c11328c0;
        C5112U c5112u = C5112U.f20651r;
        C5136g0 m8564S = AbstractC5157r.m8564S(obj, c5112u);
        this.f48334n = m8564S;
        Object obj2 = null;
        this.f48335o = AbstractC5157r.m8564S(AbstractC11365d.m18586q(0.0f, 0.0f, 7, null), c5112u);
        this.f48336p = AbstractC5157r.m8564S(new C11384m0(m18616d(), c11328c0, obj, m8564S.getValue(), abstractC11393r), c5112u);
        this.f48339s = AbstractC5157r.m8564S(Boolean.TRUE, c5112u);
        this.f48340t = AbstractC5157r.m8561P(-1.0f);
        this.f48342v = AbstractC5157r.m8564S(obj, c5112u);
        this.f48343w = abstractC11393r;
        this.f48344x = AbstractC5157r.m8563R(m18615a().mo18595d());
        Float f8 = (Float) AbstractC11344K0.f48129a.get(c11328c0);
        if (f8 != null) {
            float floatValue = f8.floatValue();
            AbstractC11393r abstractC11393r2 = (AbstractC11393r) c11328c0.f48066a.mo350c(obj);
            int mo18609b = abstractC11393r2.mo18609b();
            for (int i8 = 0; i8 < mo18609b; i8++) {
                abstractC11393r2.mo18612e(i8, floatValue);
            }
            obj2 = this.f48333m.f48067b.mo350c(abstractC11393r2);
        }
        this.f48346z = AbstractC11365d.m18586q(0.0f, 0.0f, 3, obj2);
    }

    /* renamed from: a */
    public final C11384m0 m18615a() {
        return (C11384m0) this.f48336p.getValue();
    }

    /* renamed from: d */
    public final InterfaceC11325B m18616d() {
        return (InterfaceC11325B) this.f48335o.getValue();
    }

    /* renamed from: e */
    public final void m18617e(long j8) {
        if (this.f48340t.m8386f() == -1.0f) {
            this.f48345y = true;
            if (AbstractC5444k.m9023c(m18615a().f48306c, m18615a().f48307d)) {
                m18618f(m18615a().f48306c);
            } else {
                m18618f(m18615a().mo18594c(j8));
                this.f48343w = m18615a().mo18598g(j8);
            }
        }
    }

    /* renamed from: f */
    public final void m18618f(Object obj) {
        this.f48342v.setValue(obj);
    }

    /* renamed from: g */
    public final void m18619g(Object obj, boolean z8) {
        C11384m0 c11384m0 = this.f48338r;
        Object obj2 = c11384m0 != null ? c11384m0.f48306c : null;
        C5136g0 c5136g0 = this.f48334n;
        boolean m9023c = AbstractC5444k.m9023c(obj2, c5136g0.getValue());
        C5132e0 c5132e0 = this.f48344x;
        C5136g0 c5136g02 = this.f48336p;
        if (m9023c) {
            c5136g02.setValue(new C11384m0(this.f48346z, this.f48333m, obj, obj, this.f48343w.mo18610c()));
            this.f48341u = true;
            c5132e0.m8392g(m18615a().mo18595d());
            return;
        }
        InterfaceC11325B m18616d = (!z8 || this.f48345y) ? m18616d() : m18616d() instanceof C11368e0 ? m18616d() : this.f48346z;
        C11400u0 c11400u0 = this.f48332A;
        c5136g02.setValue(new C11384m0(c11400u0.m18629e() <= 0 ? m18616d : new C11370f0(m18616d, c11400u0.m18629e()), this.f48333m, obj, c5136g0.getValue(), this.f48343w));
        c5132e0.m8392g(m18615a().mo18595d());
        this.f48341u = false;
        Boolean bool = Boolean.TRUE;
        C5136g0 c5136g03 = c11400u0.f48381h;
        c5136g03.setValue(bool);
        if (c11400u0.m18631g()) {
            C7365r c7365r = c11400u0.f48382i;
            int size = c7365r.size();
            long j8 = 0;
            for (int i8 = 0; i8 < size; i8++) {
                C11394r0 c11394r0 = (C11394r0) c7365r.get(i8);
                j8 = Math.max(j8, c11394r0.f48344x.m8391f());
                c11394r0.m18617e(0L);
            }
            c5136g03.setValue(Boolean.FALSE);
        }
    }

    @Override // p188W.InterfaceC5113U0
    public final Object getValue() {
        return this.f48342v.getValue();
    }

    /* renamed from: h */
    public final void m18620h(Object obj, Object obj2, InterfaceC11325B interfaceC11325B) {
        this.f48334n.setValue(obj2);
        this.f48335o.setValue(interfaceC11325B);
        if (AbstractC5444k.m9023c(m18615a().f48307d, obj) && AbstractC5444k.m9023c(m18615a().f48306c, obj2)) {
            return;
        }
        m18619g(obj, false);
    }

    /* renamed from: i */
    public final void m18621i(Object obj, InterfaceC11325B interfaceC11325B) {
        if (this.f48341u) {
            C11384m0 c11384m0 = this.f48338r;
            if (AbstractC5444k.m9023c(obj, c11384m0 != null ? c11384m0.f48306c : null)) {
                return;
            }
        }
        C5136g0 c5136g0 = this.f48334n;
        boolean m9023c = AbstractC5444k.m9023c(c5136g0.getValue(), obj);
        C5128c0 c5128c0 = this.f48340t;
        if (m9023c && c5128c0.m8386f() == -1.0f) {
            return;
        }
        c5136g0.setValue(obj);
        this.f48335o.setValue(interfaceC11325B);
        Object value = c5128c0.m8386f() == -3.0f ? obj : this.f48342v.getValue();
        C5136g0 c5136g02 = this.f48339s;
        m18619g(value, !((Boolean) c5136g02.getValue()).booleanValue());
        c5136g02.setValue(Boolean.valueOf(c5128c0.m8386f() == -3.0f));
        if (c5128c0.m8386f() >= 0.0f) {
            m18618f(m18615a().mo18594c((long) (c5128c0.m8386f() * m18615a().mo18595d())));
        } else if (c5128c0.m8386f() == -3.0f) {
            m18618f(obj);
        }
        this.f48341u = false;
        c5128c0.m8387g(-1.0f);
    }

    public final String toString() {
        return "current value: " + this.f48342v.getValue() + ", target: " + this.f48334n.getValue() + ", spec: " + m18616d();
    }
}

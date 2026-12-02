package p407v;

import p004A3.C0113E;
import p004A3.C0151y;
import p106M1.AbstractC2997b;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5083F;
import p188W.C5112U;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p277g0.C7365r;
import p340m7.C10207e;
import p399u.C11194q;

/* renamed from: v.u0 */
/* loaded from: classes.dex */
public final class C11400u0 {

    /* renamed from: a */
    public final AbstractC2997b f48374a;

    /* renamed from: b */
    public final C11400u0 f48375b;

    /* renamed from: c */
    public final String f48376c;

    /* renamed from: d */
    public final C5136g0 f48377d;

    /* renamed from: e */
    public final C5136g0 f48378e;

    /* renamed from: f */
    public final C5132e0 f48379f;

    /* renamed from: g */
    public final C5132e0 f48380g;

    /* renamed from: h */
    public final C5136g0 f48381h;

    /* renamed from: i */
    public final C7365r f48382i;

    /* renamed from: j */
    public final C7365r f48383j;

    /* renamed from: k */
    public final C5136g0 f48384k;

    /* renamed from: l */
    public final C5083F f48385l;

    public C11400u0(AbstractC2997b abstractC2997b, C11400u0 c11400u0, String str) {
        this.f48374a = abstractC2997b;
        this.f48375b = c11400u0;
        this.f48376c = str;
        Object mo5284c = abstractC2997b.mo5284c();
        C5112U c5112u = C5112U.f20651r;
        this.f48377d = AbstractC5157r.m8564S(mo5284c, c5112u);
        this.f48378e = AbstractC5157r.m8564S(new C11392q0(abstractC2997b.mo5284c(), abstractC2997b.mo5284c()), c5112u);
        this.f48379f = AbstractC5157r.m8563R(0L);
        this.f48380g = AbstractC5157r.m8563R(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        this.f48381h = AbstractC5157r.m8564S(bool, c5112u);
        this.f48382i = new C7365r();
        this.f48383j = new C7365r();
        this.f48384k = AbstractC5157r.m8564S(bool, c5112u);
        this.f48385l = AbstractC5157r.m8552G(new C11194q(this, 1));
        abstractC2997b.mo5288g(this);
    }

    /* renamed from: a */
    public final void m18625a(Object obj, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(-1493585151);
        if ((i8 & 6) == 0) {
            i9 = ((i8 & 8) == 0 ? c5155q.m8520g(obj) : c5155q.m8524i(obj) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g(this) ? 32 : 16;
        }
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else if (m18631g()) {
            c5155q.m8506Y(1823992347);
            c5155q.m8536q(false);
        } else {
            c5155q.m8506Y(1822507602);
            m18641q(obj);
            if (AbstractC5444k.m9023c(obj, this.f48374a.mo5284c())) {
                if (!(this.f48380g.m8391f() != Long.MIN_VALUE) && !((Boolean) this.f48381h.getValue()).booleanValue()) {
                    c5155q.m8506Y(1823982427);
                    c5155q.m8536q(false);
                    c5155q.m8536q(false);
                }
            }
            c5155q.m8506Y(1822738893);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
            }
            C10207e c10207e = ((C5171y) m8497O).f20858m;
            boolean m8524i = c5155q.m8524i(c10207e) | ((i9 & 112) == 32);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i || m8497O2 == c5112u) {
                m8497O2 = new C0113E(c10207e, 23, this);
                c5155q.m8525i0(m8497O2);
            }
            AbstractC5157r.m8578d(c10207e, this, (InterfaceC5042c) m8497O2, c5155q);
            c5155q.m8536q(false);
            c5155q.m8536q(false);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0151y(this, obj, i8, 3);
        }
    }

    /* renamed from: b */
    public final long m18626b() {
        C7365r c7365r = this.f48382i;
        int size = c7365r.size();
        long j8 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            j8 = Math.max(j8, ((C11394r0) c7365r.get(i8)).f48344x.m8391f());
        }
        C7365r c7365r2 = this.f48383j;
        int size2 = c7365r2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            j8 = Math.max(j8, ((C11400u0) c7365r2.get(i9)).m18626b());
        }
        return j8;
    }

    /* renamed from: c */
    public final void m18627c() {
        C7365r c7365r = this.f48382i;
        int size = c7365r.size();
        for (int i8 = 0; i8 < size; i8++) {
            C11394r0 c11394r0 = (C11394r0) c7365r.get(i8);
            c11394r0.f48338r = null;
            c11394r0.f48337q = null;
            c11394r0.f48341u = false;
        }
        C7365r c7365r2 = this.f48383j;
        int size2 = c7365r2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            ((C11400u0) c7365r2.get(i9)).m18627c();
        }
    }

    /* renamed from: d */
    public final boolean m18628d() {
        C7365r c7365r = this.f48382i;
        int size = c7365r.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (((C11394r0) c7365r.get(i8)).f48337q != null) {
                return true;
            }
        }
        C7365r c7365r2 = this.f48383j;
        int size2 = c7365r2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            if (((C11400u0) c7365r2.get(i9)).m18628d()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public final long m18629e() {
        C11400u0 c11400u0 = this.f48375b;
        return c11400u0 != null ? c11400u0.m18629e() : this.f48379f.m8391f();
    }

    /* renamed from: f */
    public final InterfaceC11390p0 m18630f() {
        return (InterfaceC11390p0) this.f48378e.getValue();
    }

    /* renamed from: g */
    public final boolean m18631g() {
        return ((Boolean) this.f48384k.getValue()).booleanValue();
    }

    /* renamed from: h */
    public final void m18632h(long j8, boolean z8) {
        C5132e0 c5132e0 = this.f48380g;
        long m8391f = c5132e0.m8391f();
        AbstractC2997b abstractC2997b = this.f48374a;
        if (m8391f == Long.MIN_VALUE) {
            c5132e0.m8392g(j8);
            ((C5136g0) abstractC2997b.f10826a).setValue(Boolean.TRUE);
        } else if (!((Boolean) ((C5136g0) abstractC2997b.f10826a).getValue()).booleanValue()) {
            ((C5136g0) abstractC2997b.f10826a).setValue(Boolean.TRUE);
        }
        this.f48381h.setValue(Boolean.FALSE);
        C7365r c7365r = this.f48382i;
        int size = c7365r.size();
        boolean z9 = true;
        for (int i8 = 0; i8 < size; i8++) {
            C11394r0 c11394r0 = (C11394r0) c7365r.get(i8);
            boolean booleanValue = ((Boolean) c11394r0.f48339s.getValue()).booleanValue();
            C5136g0 c5136g0 = c11394r0.f48339s;
            if (!booleanValue) {
                long mo18595d = z8 ? c11394r0.m18615a().mo18595d() : j8;
                c11394r0.m18618f(c11394r0.m18615a().mo18594c(mo18595d));
                c11394r0.f48343w = c11394r0.m18615a().mo18598g(mo18595d);
                C11384m0 m18615a = c11394r0.m18615a();
                m18615a.getClass();
                if (AbstractC11375i.m18600a(m18615a, mo18595d)) {
                    c5136g0.setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) c5136g0.getValue()).booleanValue()) {
                z9 = false;
            }
        }
        C7365r c7365r2 = this.f48383j;
        int size2 = c7365r2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            C11400u0 c11400u0 = (C11400u0) c7365r2.get(i9);
            Object value = c11400u0.f48377d.getValue();
            AbstractC2997b abstractC2997b2 = c11400u0.f48374a;
            if (!AbstractC5444k.m9023c(value, abstractC2997b2.mo5284c())) {
                c11400u0.m18632h(j8, z8);
            }
            if (!AbstractC5444k.m9023c(c11400u0.f48377d.getValue(), abstractC2997b2.mo5284c())) {
                z9 = false;
            }
        }
        if (z9) {
            m18633i();
        }
    }

    /* renamed from: i */
    public final void m18633i() {
        this.f48380g.m8392g(Long.MIN_VALUE);
        AbstractC2997b abstractC2997b = this.f48374a;
        if (abstractC2997b instanceof C11347N) {
            abstractC2997b.mo5287f(this.f48377d.getValue());
        }
        m18639o(0L);
        ((C5136g0) abstractC2997b.f10826a).setValue(Boolean.FALSE);
        C7365r c7365r = this.f48383j;
        int size = c7365r.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((C11400u0) c7365r.get(i8)).m18633i();
        }
    }

    /* renamed from: j */
    public final void m18634j(float f8) {
        C7365r c7365r = this.f48382i;
        int size = c7365r.size();
        for (int i8 = 0; i8 < size; i8++) {
            C11394r0 c11394r0 = (C11394r0) c7365r.get(i8);
            c11394r0.getClass();
            if (f8 == -4.0f || f8 == -5.0f) {
                C11384m0 c11384m0 = c11394r0.f48338r;
                if (c11384m0 != null) {
                    c11394r0.m18615a().m18606a(c11384m0.f48306c);
                    c11394r0.f48337q = null;
                    c11394r0.f48338r = null;
                }
                Object obj = f8 == -4.0f ? c11394r0.m18615a().f48307d : c11394r0.m18615a().f48306c;
                c11394r0.m18615a().m18606a(obj);
                c11394r0.m18615a().m18607i(obj);
                c11394r0.m18618f(obj);
                c11394r0.f48344x.m8392g(c11394r0.m18615a().mo18595d());
            } else {
                c11394r0.f48340t.m8387g(f8);
            }
        }
        C7365r c7365r2 = this.f48383j;
        int size2 = c7365r2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            ((C11400u0) c7365r2.get(i9)).m18634j(f8);
        }
    }

    /* renamed from: k */
    public final void m18635k() {
        C7365r c7365r = this.f48382i;
        int size = c7365r.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((C11394r0) c7365r.get(i8)).f48340t.m8387g(-2.0f);
        }
        C7365r c7365r2 = this.f48383j;
        int size2 = c7365r2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            ((C11400u0) c7365r2.get(i9)).m18635k();
        }
    }

    /* renamed from: l */
    public final void m18636l(Object obj, Object obj2) {
        this.f48380g.m8392g(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        AbstractC2997b abstractC2997b = this.f48374a;
        ((C5136g0) abstractC2997b.f10826a).setValue(bool);
        boolean m18631g = m18631g();
        C5136g0 c5136g0 = this.f48377d;
        if (!m18631g || !AbstractC5444k.m9023c(abstractC2997b.mo5284c(), obj) || !AbstractC5444k.m9023c(c5136g0.getValue(), obj2)) {
            if (!AbstractC5444k.m9023c(abstractC2997b.mo5284c(), obj) && (abstractC2997b instanceof C11347N)) {
                abstractC2997b.mo5287f(obj);
            }
            c5136g0.setValue(obj2);
            this.f48384k.setValue(Boolean.TRUE);
            this.f48378e.setValue(new C11392q0(obj, obj2));
        }
        C7365r c7365r = this.f48383j;
        int size = c7365r.size();
        for (int i8 = 0; i8 < size; i8++) {
            C11400u0 c11400u0 = (C11400u0) c7365r.get(i8);
            AbstractC5444k.m9026f(c11400u0, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>");
            if (c11400u0.m18631g()) {
                c11400u0.m18636l(c11400u0.f48374a.mo5284c(), c11400u0.f48377d.getValue());
            }
        }
        C7365r c7365r2 = this.f48382i;
        int size2 = c7365r2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            ((C11394r0) c7365r2.get(i9)).m18617e(0L);
        }
    }

    /* renamed from: m */
    public final void m18637m(long j8) {
        C5132e0 c5132e0 = this.f48380g;
        if (c5132e0.m8391f() == Long.MIN_VALUE) {
            c5132e0.m8392g(j8);
        }
        m18639o(j8);
        this.f48381h.setValue(Boolean.FALSE);
        C7365r c7365r = this.f48382i;
        int size = c7365r.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((C11394r0) c7365r.get(i8)).m18617e(j8);
        }
        C7365r c7365r2 = this.f48383j;
        int size2 = c7365r2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            C11400u0 c11400u0 = (C11400u0) c7365r2.get(i9);
            if (!AbstractC5444k.m9023c(c11400u0.f48377d.getValue(), c11400u0.f48374a.mo5284c())) {
                c11400u0.m18637m(j8);
            }
        }
    }

    /* renamed from: n */
    public final void m18638n(C11351S c11351s) {
        C7365r c7365r = this.f48382i;
        int size = c7365r.size();
        for (int i8 = 0; i8 < size; i8++) {
            C11394r0 c11394r0 = (C11394r0) c7365r.get(i8);
            if (!AbstractC5444k.m9023c(c11394r0.m18615a().f48306c, c11394r0.m18615a().f48307d)) {
                c11394r0.f48338r = c11394r0.m18615a();
                c11394r0.f48337q = c11351s;
            }
            C5136g0 c5136g0 = c11394r0.f48342v;
            Object value = c5136g0.getValue();
            Object value2 = c5136g0.getValue();
            AbstractC11393r mo18610c = c11394r0.f48343w.mo18610c();
            c11394r0.f48336p.setValue(new C11384m0(c11394r0.f48346z, c11394r0.f48333m, value, value2, mo18610c));
            c11394r0.f48344x.m8392g(c11394r0.m18615a().mo18595d());
            c11394r0.f48341u = true;
        }
        C7365r c7365r2 = this.f48383j;
        int size2 = c7365r2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            ((C11400u0) c7365r2.get(i9)).m18638n(c11351s);
        }
    }

    /* renamed from: o */
    public final void m18639o(long j8) {
        if (this.f48375b == null) {
            this.f48379f.m8392g(j8);
        }
    }

    /* renamed from: p */
    public final void m18640p() {
        C11384m0 c11384m0;
        C7365r c7365r = this.f48382i;
        int size = c7365r.size();
        for (int i8 = 0; i8 < size; i8++) {
            C11394r0 c11394r0 = (C11394r0) c7365r.get(i8);
            C11351S c11351s = c11394r0.f48337q;
            if (c11351s != null && (c11384m0 = c11394r0.f48338r) != null) {
                long m9571N = AbstractC5779a.m9571N(c11351s.f48151g * c11351s.f48148d);
                Object mo18594c = c11384m0.mo18594c(m9571N);
                if (c11394r0.f48341u) {
                    c11394r0.m18615a().m18607i(mo18594c);
                }
                c11394r0.m18615a().m18606a(mo18594c);
                c11394r0.f48344x.m8392g(c11394r0.m18615a().mo18595d());
                if (c11394r0.f48340t.m8386f() == -2.0f || c11394r0.f48341u) {
                    c11394r0.m18618f(mo18594c);
                } else {
                    c11394r0.m18617e(c11394r0.f48332A.m18629e());
                }
                if (m9571N >= c11351s.f48151g) {
                    c11394r0.f48337q = null;
                    c11394r0.f48338r = null;
                } else {
                    c11351s.f48147c = false;
                }
            }
        }
        C7365r c7365r2 = this.f48383j;
        int size2 = c7365r2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            ((C11400u0) c7365r2.get(i9)).m18640p();
        }
    }

    /* renamed from: q */
    public final void m18641q(Object obj) {
        C5136g0 c5136g0 = this.f48377d;
        if (AbstractC5444k.m9023c(c5136g0.getValue(), obj)) {
            return;
        }
        this.f48378e.setValue(new C11392q0(c5136g0.getValue(), obj));
        AbstractC2997b abstractC2997b = this.f48374a;
        if (!AbstractC5444k.m9023c(abstractC2997b.mo5284c(), c5136g0.getValue())) {
            abstractC2997b.mo5287f(c5136g0.getValue());
        }
        c5136g0.setValue(obj);
        if (this.f48380g.m8391f() == Long.MIN_VALUE) {
            this.f48381h.setValue(Boolean.TRUE);
        }
        m18635k();
    }

    public final String toString() {
        C7365r c7365r = this.f48382i;
        int size = c7365r.size();
        String str = "Transition animation values: ";
        for (int i8 = 0; i8 < size; i8++) {
            str = str + ((C11394r0) c7365r.get(i8)) + ", ";
        }
        return str;
    }
}

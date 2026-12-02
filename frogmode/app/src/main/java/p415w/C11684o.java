package p415w;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.p231ui.input.pointer.SuspendPointerInputElement;
import com.google.android.gms.internal.cast.AbstractC6569A;
import p009B0.C0304u;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p213Y6.AbstractC5779a;
import p244c1.AbstractC6463r;
import p244c1.C6462q;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p350o0.C10333c;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p408v0.C11424c;
import p432y.C11955I0;
import p432y.C11959K0;

/* renamed from: w.o */
/* loaded from: classes.dex */
public final class C11684o implements InterfaceC11693s0 {

    /* renamed from: m */
    public C10333c f49478m;

    /* renamed from: n */
    public final C11639I f49479n;

    /* renamed from: o */
    public final C5136g0 f49480o;

    /* renamed from: p */
    public final boolean f49481p;

    /* renamed from: q */
    public boolean f49482q;

    /* renamed from: r */
    public long f49483r;

    /* renamed from: s */
    public C0304u f49484s;

    /* renamed from: t */
    public final InterfaceC7738q f49485t;

    public C11684o(Context context, C11689q0 c11689q0) {
        C11639I c11639i = new C11639I(context, AbstractC10513V.m16884E(c11689q0.f49499a));
        this.f49479n = c11639i;
        C0900B c0900b = C0900B.f3255a;
        this.f49480o = AbstractC5157r.m8564S(c0900b, C5112U.f20648o);
        this.f49481p = true;
        this.f49483r = 0L;
        this.f49485t = AbstractC5147m.m8434e(new SuspendPointerInputElement(c0900b, null, null, new C11682n(this, null), 6), Build.VERSION.SDK_INT >= 31 ? new C11638H(this, c11639i) : new C11637G(this, c11639i, c11689q0));
    }

    /* renamed from: a */
    public final void m18897a() {
        boolean z8;
        C11639I c11639i = this.f49479n;
        EdgeEffect edgeEffect = c11639i.f49325d;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z8 = edgeEffect.isFinished();
        } else {
            z8 = false;
        }
        EdgeEffect edgeEffect2 = c11639i.f49326e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z8 = edgeEffect2.isFinished() || z8;
        }
        EdgeEffect edgeEffect3 = c11639i.f49327f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z8 = edgeEffect3.isFinished() || z8;
        }
        EdgeEffect edgeEffect4 = c11639i.f49328g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z8 = edgeEffect4.isFinished() || z8;
        }
        if (z8) {
            m18903g();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // p415w.InterfaceC11693s0
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo18898b(long j8, C11955I0 c11955i0, InterfaceC2717d interfaceC2717d) {
        C11678l c11678l;
        int i8;
        float f8;
        float f9;
        long m11162f;
        C11684o c11684o;
        long m11162f2;
        float m11160d;
        if (interfaceC2717d instanceof C11678l) {
            c11678l = (C11678l) interfaceC2717d;
            int i9 = c11678l.f49451t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c11678l.f49451t = i9 - Integer.MIN_VALUE;
                Object obj = c11678l.f49449r;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c11678l.f49451t;
                C0900B c0900b = C0900B.f3255a;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (C10336f.m16556f(this.f49483r)) {
                        Object m11157a = C6462q.m11157a(j8);
                        c11678l.f49451t = 1;
                        if (c11955i0.mo3i(m11157a, c11678l) != obj2) {
                            return c0900b;
                        }
                    } else {
                        float m11160d2 = C6462q.m11160d(j8);
                        C11639I c11639i = this.f49479n;
                        if (m11160d2 > 0.0f && C11639I.m18874g(c11639i.f49327f)) {
                            AbstractC6569A.m11641T(c11639i.m18877c(), AbstractC5779a.m9570M(C6462q.m11160d(j8)));
                            f8 = C6462q.m11160d(j8);
                        } else if (C6462q.m11160d(j8) >= 0.0f || !C11639I.m18874g(c11639i.f49328g)) {
                            f8 = 0.0f;
                        } else {
                            AbstractC6569A.m11641T(c11639i.m18878d(), -AbstractC5779a.m9570M(C6462q.m11160d(j8)));
                            f8 = C6462q.m11160d(j8);
                        }
                        if (C6462q.m11161e(j8) > 0.0f && C11639I.m18874g(c11639i.f49325d)) {
                            AbstractC6569A.m11641T(c11639i.m18879e(), AbstractC5779a.m9570M(C6462q.m11161e(j8)));
                            f9 = C6462q.m11161e(j8);
                        } else if (C6462q.m11161e(j8) >= 0.0f || !C11639I.m18874g(c11639i.f49326e)) {
                            f9 = 0.0f;
                        } else {
                            AbstractC6569A.m11641T(c11639i.m18876b(), -AbstractC5779a.m9570M(C6462q.m11161e(j8)));
                            f9 = C6462q.m11161e(j8);
                        }
                        long m11197q = AbstractC6463r.m11197q(f8, f9);
                        if (!C6462q.m11159c(m11197q)) {
                            m18903g();
                        }
                        m11162f = C6462q.m11162f(j8, m11197q);
                        Object m11157a2 = C6462q.m11157a(m11162f);
                        c11678l.f49447p = this;
                        c11678l.f49448q = m11162f;
                        c11678l.f49451t = 2;
                        obj = c11955i0.mo3i(m11157a2, c11678l);
                        if (obj != obj2) {
                            c11684o = this;
                        }
                    }
                    return obj2;
                }
                if (i8 == 1) {
                    AbstractC4759u.m7881Y(obj);
                    return c0900b;
                }
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                m11162f = c11678l.f49448q;
                c11684o = c11678l.f49447p;
                AbstractC4759u.m7881Y(obj);
                m11162f2 = C6462q.m11162f(m11162f, ((C6462q) obj).m11166j());
                c11684o.f49482q = false;
                m11160d = C6462q.m11160d(m11162f2);
                C11639I c11639i2 = c11684o.f49479n;
                if (m11160d <= 0.0f) {
                    AbstractC6569A.m11641T(c11639i2.m18877c(), AbstractC5779a.m9570M(C6462q.m11160d(m11162f2)));
                } else if (C6462q.m11160d(m11162f2) < 0.0f) {
                    AbstractC6569A.m11641T(c11639i2.m18878d(), -AbstractC5779a.m9570M(C6462q.m11160d(m11162f2)));
                }
                if (C6462q.m11161e(m11162f2) <= 0.0f) {
                    AbstractC6569A.m11641T(c11639i2.m18879e(), AbstractC5779a.m9570M(C6462q.m11161e(m11162f2)));
                } else if (C6462q.m11161e(m11162f2) < 0.0f) {
                    AbstractC6569A.m11641T(c11639i2.m18876b(), -AbstractC5779a.m9570M(C6462q.m11161e(m11162f2)));
                }
                if (!C6462q.m11159c(m11162f2)) {
                    c11684o.m18903g();
                }
                c11684o.m18897a();
                return c0900b;
            }
        }
        c11678l = new C11678l(this, (AbstractC3097c) interfaceC2717d);
        Object obj3 = c11678l.f49449r;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c11678l.f49451t;
        C0900B c0900b2 = C0900B.f3255a;
        if (i8 != 0) {
        }
        m11162f2 = C6462q.m11162f(m11162f, ((C6462q) obj3).m11166j());
        c11684o.f49482q = false;
        m11160d = C6462q.m11160d(m11162f2);
        C11639I c11639i22 = c11684o.f49479n;
        if (m11160d <= 0.0f) {
        }
        if (C6462q.m11161e(m11162f2) <= 0.0f) {
        }
        if (!C6462q.m11159c(m11162f2)) {
        }
        c11684o.m18897a();
        return c0900b2;
    }

    @Override // p415w.InterfaceC11693s0
    /* renamed from: c */
    public final boolean mo18899c() {
        C11639I c11639i = this.f49479n;
        EdgeEffect edgeEffect = c11639i.f49325d;
        if (edgeEffect != null && AbstractC6569A.m11635N(edgeEffect) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect2 = c11639i.f49326e;
        if (edgeEffect2 != null && AbstractC6569A.m11635N(edgeEffect2) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect3 = c11639i.f49327f;
        if (edgeEffect3 != null && AbstractC6569A.m11635N(edgeEffect3) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect4 = c11639i.f49328g;
        return (edgeEffect4 == null || AbstractC6569A.m11635N(edgeEffect4) == 0.0f) ? false : true;
    }

    @Override // p415w.InterfaceC11693s0
    /* renamed from: d */
    public final InterfaceC7738q mo18900d() {
        return this.f49485t;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0149 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ef A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00a8  */
    @Override // p415w.InterfaceC11693s0
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo18901e(long j8, int i8, C11424c c11424c) {
        float m18904h;
        float m18906j;
        long m16042I;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        if (C10336f.m16556f(this.f49483r)) {
            c11424c.getClass();
            C11959K0 c11959k0 = (C11959K0) c11424c.f48490o;
            return new C10333c(C11959K0.m19190a(c11959k0, c11959k0.f50533h, j8, c11959k0.f50532g)).f44133a;
        }
        boolean z12 = this.f49482q;
        boolean z13 = true;
        C11639I c11639i = this.f49479n;
        if (!z12) {
            if (C11639I.m18874g(c11639i.f49327f)) {
                m18905i(0L);
            }
            if (C11639I.m18874g(c11639i.f49328g)) {
                m18906j(0L);
            }
            if (C11639I.m18874g(c11639i.f49325d)) {
                m18907k(0L);
            }
            if (C11639I.m18874g(c11639i.f49326e)) {
                m18904h(0L);
            }
            this.f49482q = true;
        }
        if (C10333c.m16534g(j8) != 0.0f) {
            if (C11639I.m18874g(c11639i.f49325d)) {
                m18904h = m18907k(j8);
                if (!C11639I.m18874g(c11639i.f49325d)) {
                    c11639i.m18879e().onRelease();
                }
            } else if (C11639I.m18874g(c11639i.f49326e)) {
                m18904h = m18904h(j8);
                if (!C11639I.m18874g(c11639i.f49326e)) {
                    c11639i.m18876b().onRelease();
                }
            }
            if (C10333c.m16533f(j8) != 0.0f) {
                if (C11639I.m18874g(c11639i.f49327f)) {
                    m18906j = m18905i(j8);
                    if (!C11639I.m18874g(c11639i.f49327f)) {
                        c11639i.m18877c().onRelease();
                    }
                } else if (C11639I.m18874g(c11639i.f49328g)) {
                    m18906j = m18906j(j8);
                    if (!C11639I.m18874g(c11639i.f49328g)) {
                        c11639i.m18878d().onRelease();
                    }
                }
                m16042I = AbstractC10102f.m16042I(m18906j, m18904h);
                if (!C10333c.m16530c(m16042I, 0L)) {
                    m18903g();
                }
                long m16536i = C10333c.m16536i(j8, m16042I);
                c11424c.getClass();
                C11959K0 c11959k02 = (C11959K0) c11424c.f48490o;
                long j9 = new C10333c(C11959K0.m19190a(c11959k02, c11959k02.f50533h, m16536i, c11959k02.f50532g)).f44133a;
                long m16536i2 = C10333c.m16536i(m16536i, j9);
                if (i8 == 1) {
                    if (C10333c.m16533f(m16536i2) > 0.5f) {
                        m18905i(m16536i2);
                    } else {
                        if (C10333c.m16533f(m16536i2) >= -0.5f) {
                            z10 = false;
                            if (C10333c.m16534g(m16536i2) <= 0.5f) {
                                m18907k(m16536i2);
                            } else if (C10333c.m16534g(m16536i2) < -0.5f) {
                                m18904h(m16536i2);
                            } else {
                                z11 = false;
                                if (!z10 || z11) {
                                    z8 = true;
                                    if (C11639I.m18873f(c11639i.f49327f) || C10333c.m16533f(j8) >= 0.0f) {
                                        z9 = false;
                                    } else {
                                        AbstractC6569A.m11643V(c11639i.m18877c(), C10333c.m16533f(j8));
                                        z9 = !C11639I.m18873f(c11639i.f49327f);
                                    }
                                    if (C11639I.m18873f(c11639i.f49328g) && C10333c.m16533f(j8) > 0.0f) {
                                        AbstractC6569A.m11643V(c11639i.m18878d(), C10333c.m16533f(j8));
                                        z9 = (z9 && C11639I.m18873f(c11639i.f49328g)) ? false : true;
                                    }
                                    if (C11639I.m18873f(c11639i.f49325d) && C10333c.m16534g(j8) < 0.0f) {
                                        AbstractC6569A.m11643V(c11639i.m18879e(), C10333c.m16534g(j8));
                                        z9 = (z9 && C11639I.m18873f(c11639i.f49325d)) ? false : true;
                                    }
                                    if (C11639I.m18873f(c11639i.f49326e) && C10333c.m16534g(j8) > 0.0f) {
                                        AbstractC6569A.m11643V(c11639i.m18876b(), C10333c.m16534g(j8));
                                        z9 = (z9 && C11639I.m18873f(c11639i.f49326e)) ? false : true;
                                    }
                                    if (!z9 && !z8) {
                                        z13 = false;
                                    }
                                    if (z13) {
                                        m18903g();
                                    }
                                    return C10333c.m16537j(m16042I, j9);
                                }
                            }
                            z11 = true;
                            if (!z10) {
                            }
                            z8 = true;
                            if (C11639I.m18873f(c11639i.f49327f)) {
                            }
                            z9 = false;
                            if (C11639I.m18873f(c11639i.f49328g)) {
                                AbstractC6569A.m11643V(c11639i.m18878d(), C10333c.m16533f(j8));
                                if (z9) {
                                }
                            }
                            if (C11639I.m18873f(c11639i.f49325d)) {
                                AbstractC6569A.m11643V(c11639i.m18879e(), C10333c.m16534g(j8));
                                if (z9) {
                                }
                            }
                            if (C11639I.m18873f(c11639i.f49326e)) {
                                AbstractC6569A.m11643V(c11639i.m18876b(), C10333c.m16534g(j8));
                                if (z9) {
                                }
                            }
                            if (!z9) {
                                z13 = false;
                            }
                            if (z13) {
                            }
                            return C10333c.m16537j(m16042I, j9);
                        }
                        m18906j(m16536i2);
                    }
                    z10 = true;
                    if (C10333c.m16534g(m16536i2) <= 0.5f) {
                    }
                    z11 = true;
                    if (!z10) {
                    }
                    z8 = true;
                    if (C11639I.m18873f(c11639i.f49327f)) {
                    }
                    z9 = false;
                    if (C11639I.m18873f(c11639i.f49328g)) {
                    }
                    if (C11639I.m18873f(c11639i.f49325d)) {
                    }
                    if (C11639I.m18873f(c11639i.f49326e)) {
                    }
                    if (!z9) {
                    }
                    if (z13) {
                    }
                    return C10333c.m16537j(m16042I, j9);
                }
                z8 = false;
                if (C11639I.m18873f(c11639i.f49327f)) {
                }
                z9 = false;
                if (C11639I.m18873f(c11639i.f49328g)) {
                }
                if (C11639I.m18873f(c11639i.f49325d)) {
                }
                if (C11639I.m18873f(c11639i.f49326e)) {
                }
                if (!z9) {
                }
                if (z13) {
                }
                return C10333c.m16537j(m16042I, j9);
            }
            m18906j = 0.0f;
            m16042I = AbstractC10102f.m16042I(m18906j, m18904h);
            if (!C10333c.m16530c(m16042I, 0L)) {
            }
            long m16536i3 = C10333c.m16536i(j8, m16042I);
            c11424c.getClass();
            C11959K0 c11959k022 = (C11959K0) c11424c.f48490o;
            long j92 = new C10333c(C11959K0.m19190a(c11959k022, c11959k022.f50533h, m16536i3, c11959k022.f50532g)).f44133a;
            long m16536i22 = C10333c.m16536i(m16536i3, j92);
            if (i8 == 1) {
            }
            z8 = false;
            if (C11639I.m18873f(c11639i.f49327f)) {
            }
            z9 = false;
            if (C11639I.m18873f(c11639i.f49328g)) {
            }
            if (C11639I.m18873f(c11639i.f49325d)) {
            }
            if (C11639I.m18873f(c11639i.f49326e)) {
            }
            if (!z9) {
            }
            if (z13) {
            }
            return C10333c.m16537j(m16042I, j92);
        }
        m18904h = 0.0f;
        if (C10333c.m16533f(j8) != 0.0f) {
        }
        m18906j = 0.0f;
        m16042I = AbstractC10102f.m16042I(m18906j, m18904h);
        if (!C10333c.m16530c(m16042I, 0L)) {
        }
        long m16536i32 = C10333c.m16536i(j8, m16042I);
        c11424c.getClass();
        C11959K0 c11959k0222 = (C11959K0) c11424c.f48490o;
        long j922 = new C10333c(C11959K0.m19190a(c11959k0222, c11959k0222.f50533h, m16536i32, c11959k0222.f50532g)).f44133a;
        long m16536i222 = C10333c.m16536i(m16536i32, j922);
        if (i8 == 1) {
        }
        z8 = false;
        if (C11639I.m18873f(c11639i.f49327f)) {
        }
        z9 = false;
        if (C11639I.m18873f(c11639i.f49328g)) {
        }
        if (C11639I.m18873f(c11639i.f49325d)) {
        }
        if (C11639I.m18873f(c11639i.f49326e)) {
        }
        if (!z9) {
        }
        if (z13) {
        }
        return C10333c.m16537j(m16042I, j922);
    }

    /* renamed from: f */
    public final long m18902f() {
        C10333c c10333c = this.f49478m;
        long m16054b0 = c10333c != null ? c10333c.f44133a : AbstractC10102f.m16054b0(this.f49483r);
        return AbstractC10102f.m16042I(C10333c.m16533f(m16054b0) / C10336f.m16555e(this.f49483r), C10333c.m16534g(m16054b0) / C10336f.m16552b(this.f49483r));
    }

    /* renamed from: g */
    public final void m18903g() {
        if (this.f49481p) {
            this.f49480o.setValue(C0900B.f3255a);
        }
    }

    /* renamed from: h */
    public final float m18904h(long j8) {
        float m16533f = C10333c.m16533f(m18902f());
        float m16534g = C10333c.m16534g(j8) / C10336f.m16552b(this.f49483r);
        EdgeEffect m18876b = this.f49479n.m18876b();
        return AbstractC6569A.m11635N(m18876b) == 0.0f ? C10336f.m16552b(this.f49483r) * (-AbstractC6569A.m11642U(m18876b, -m16534g, 1 - m16533f)) : C10333c.m16534g(j8);
    }

    /* renamed from: i */
    public final float m18905i(long j8) {
        float m16534g = C10333c.m16534g(m18902f());
        float m16533f = C10333c.m16533f(j8) / C10336f.m16555e(this.f49483r);
        EdgeEffect m18877c = this.f49479n.m18877c();
        return AbstractC6569A.m11635N(m18877c) == 0.0f ? C10336f.m16555e(this.f49483r) * AbstractC6569A.m11642U(m18877c, m16533f, 1 - m16534g) : C10333c.m16533f(j8);
    }

    /* renamed from: j */
    public final float m18906j(long j8) {
        float m16534g = C10333c.m16534g(m18902f());
        float m16533f = C10333c.m16533f(j8) / C10336f.m16555e(this.f49483r);
        EdgeEffect m18878d = this.f49479n.m18878d();
        return AbstractC6569A.m11635N(m18878d) == 0.0f ? C10336f.m16555e(this.f49483r) * (-AbstractC6569A.m11642U(m18878d, -m16533f, m16534g)) : C10333c.m16533f(j8);
    }

    /* renamed from: k */
    public final float m18907k(long j8) {
        float m16533f = C10333c.m16533f(m18902f());
        float m16534g = C10333c.m16534g(j8) / C10336f.m16552b(this.f49483r);
        EdgeEffect m18879e = this.f49479n.m18879e();
        return AbstractC6569A.m11635N(m18879e) == 0.0f ? C10336f.m16552b(this.f49483r) * AbstractC6569A.m11642U(m18879e, m16534g, m16533f) : C10333c.m16534g(j8);
    }

    /* renamed from: l */
    public final void m18908l(long j8) {
        boolean m16551a = C10336f.m16551a(this.f49483r, 0L);
        boolean m16551a2 = C10336f.m16551a(j8, this.f49483r);
        this.f49483r = j8;
        if (!m16551a2) {
            long m6332g = AbstractC3487a.m6332g(AbstractC5779a.m9570M(C10336f.m16555e(j8)), AbstractC5779a.m9570M(C10336f.m16552b(j8)));
            C11639I c11639i = this.f49479n;
            c11639i.f49324c = m6332g;
            EdgeEffect edgeEffect = c11639i.f49325d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (m6332g >> 32), (int) (m6332g & 4294967295L));
            }
            EdgeEffect edgeEffect2 = c11639i.f49326e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (m6332g >> 32), (int) (m6332g & 4294967295L));
            }
            EdgeEffect edgeEffect3 = c11639i.f49327f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (m6332g & 4294967295L), (int) (m6332g >> 32));
            }
            EdgeEffect edgeEffect4 = c11639i.f49328g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (m6332g & 4294967295L), (int) (m6332g >> 32));
            }
            EdgeEffect edgeEffect5 = c11639i.f49329h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (m6332g >> 32), (int) (m6332g & 4294967295L));
            }
            EdgeEffect edgeEffect6 = c11639i.f49330i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (m6332g >> 32), (int) (m6332g & 4294967295L));
            }
            EdgeEffect edgeEffect7 = c11639i.f49331j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (m6332g & 4294967295L), (int) (m6332g >> 32));
            }
            EdgeEffect edgeEffect8 = c11639i.f49332k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (4294967295L & m6332g), (int) (m6332g >> 32));
            }
        }
        if (m16551a || m16551a2) {
            return;
        }
        m18903g();
        m18897a();
    }
}

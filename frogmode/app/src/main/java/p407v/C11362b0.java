package p407v;

import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p050F6.AbstractC1145n;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p106M1.AbstractC2997b;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5128c0;
import p188W.C5136g0;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p277g0.C7371x;
import p290h4.C7572c;
import p293h7.C7691l;
import p375q7.C10725c;
import p384s.C10844x;
import p445z3.C12391m;

/* renamed from: v.b0 */
/* loaded from: classes.dex */
public final class C11362b0 extends AbstractC2997b {

    /* renamed from: r */
    public static final C11385n f48200r = new C11385n(0.0f);

    /* renamed from: s */
    public static final C11385n f48201s = new C11385n(1.0f);

    /* renamed from: b */
    public final C5136g0 f48202b;

    /* renamed from: c */
    public final C5136g0 f48203c;

    /* renamed from: d */
    public Object f48204d;

    /* renamed from: e */
    public C11400u0 f48205e;

    /* renamed from: f */
    public long f48206f;

    /* renamed from: g */
    public final C7572c f48207g;

    /* renamed from: h */
    public final C5128c0 f48208h;

    /* renamed from: i */
    public C7691l f48209i;

    /* renamed from: j */
    public final C10725c f48210j;

    /* renamed from: k */
    public final C11350Q f48211k;

    /* renamed from: l */
    public long f48212l;

    /* renamed from: m */
    public final C10844x f48213m;

    /* renamed from: n */
    public C11351S f48214n;

    /* renamed from: o */
    public final C11352T f48215o;

    /* renamed from: p */
    public float f48216p;

    /* renamed from: q */
    public final C11352T f48217q;

    public C11362b0(C12391m c12391m) {
        super(2);
        C5112U c5112u = C5112U.f20651r;
        this.f48202b = AbstractC5157r.m8564S(c12391m, c5112u);
        this.f48203c = AbstractC5157r.m8564S(c12391m, c5112u);
        this.f48204d = c12391m;
        this.f48207g = new C7572c(1, this);
        this.f48208h = AbstractC5157r.m8561P(0.0f);
        this.f48210j = new C10725c();
        this.f48211k = new C11350Q();
        this.f48212l = Long.MIN_VALUE;
        this.f48213m = new C10844x();
        this.f48215o = new C11352T(this, 1);
        this.f48217q = new C11352T(this, 0);
    }

    /* renamed from: i */
    public static final void m18554i(C11362b0 c11362b0) {
        C11400u0 c11400u0 = c11362b0.f48205e;
        if (c11400u0 == null) {
            return;
        }
        C11351S c11351s = c11362b0.f48214n;
        if (c11351s == null) {
            if (c11362b0.f48206f > 0) {
                C5128c0 c5128c0 = c11362b0.f48208h;
                if (c5128c0.m8386f() != 1.0f && !AbstractC5444k.m9023c(c11362b0.f48203c.getValue(), c11362b0.f48202b.getValue())) {
                    C11351S c11351s2 = new C11351S();
                    c11351s2.f48148d = c5128c0.m8386f();
                    long j8 = c11362b0.f48206f;
                    c11351s2.f48151g = j8;
                    c11351s2.f48152h = AbstractC5779a.m9571N((1.0d - c5128c0.m8386f()) * j8);
                    c11351s2.f48149e.mo18612e(0, c5128c0.m8386f());
                    c11351s = c11351s2;
                }
            }
            c11351s = null;
        }
        if (c11351s != null) {
            c11351s.f48151g = c11362b0.f48206f;
            c11362b0.f48213m.m17454a(c11351s);
            c11400u0.m18638n(c11351s);
        }
        c11362b0.f48214n = null;
    }

    /* renamed from: j */
    public static final void m18555j(C11362b0 c11362b0, C11351S c11351s, long j8) {
        c11362b0.getClass();
        long j9 = c11351s.f48145a + j8;
        c11351s.f48145a = j9;
        long j10 = c11351s.f48152h;
        if (j9 >= j10) {
            c11351s.f48148d = 1.0f;
            return;
        }
        InterfaceC11336G0 interfaceC11336G0 = c11351s.f48146b;
        if (interfaceC11336G0 == null) {
            float mo18608a = c11351s.f48149e.mo18608a(0);
            float f8 = j9 / j10;
            C11328C0 c11328c0 = AbstractC11330D0.f48070a;
            c11351s.f48148d = (1.0f * f8) + ((1 - f8) * mo18608a);
            return;
        }
        C11385n c11385n = f48201s;
        C11385n c11385n2 = c11351s.f48150f;
        if (c11385n2 == null) {
            c11385n2 = f48200r;
        }
        c11351s.f48148d = AbstractC3487a.m6300D(((C11385n) interfaceC11336G0.mo736n(j9, c11351s.f48149e, c11385n, c11385n2)).mo18608a(0), 0.0f, 1.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0075, code lost:
    
        if (p188W.AbstractC5157r.m8557L(r11).mo3548O(r10.f48215o, r0) == r1) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m18556k(C11362b0 c11362b0, AbstractC3097c abstractC3097c) {
        C11354V c11354v;
        EnumC2975a enumC2975a;
        int i8;
        C0900B c0900b;
        c11362b0.getClass();
        if (abstractC3097c instanceof C11354V) {
            c11354v = (C11354V) abstractC3097c;
            int i9 = c11354v.f48164s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c11354v.f48164s = i9 - Integer.MIN_VALUE;
                Object obj = c11354v.f48162q;
                enumC2975a = EnumC2975a.f10724m;
                i8 = c11354v.f48164s;
                c0900b = C0900B.f3255a;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (c11362b0.f48213m.f46111b == 0 && c11362b0.f48214n == null) {
                        return c0900b;
                    }
                    InterfaceC2723j interfaceC2723j = c11354v.f11112n;
                    AbstractC5444k.m9025e(interfaceC2723j);
                    if (AbstractC11365d.m18583n(interfaceC2723j) == 0.0f) {
                        c11362b0.m18560o();
                        c11362b0.f48212l = Long.MIN_VALUE;
                        return c0900b;
                    }
                    if (c11362b0.f48212l == Long.MIN_VALUE) {
                        c11354v.f48161p = c11362b0;
                        c11354v.f48164s = 1;
                        AbstractC5444k.m9025e(interfaceC2723j);
                    }
                } else {
                    if (i8 != 1 && i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c11362b0 = c11354v.f48161p;
                    AbstractC4759u.m7881Y(obj);
                }
                do {
                    if (c11362b0.f48213m.f46111b == 0 && c11362b0.f48214n == null) {
                        c11362b0.f48212l = Long.MIN_VALUE;
                        return c0900b;
                    }
                    c11354v.f48161p = c11362b0;
                    c11354v.f48164s = 2;
                } while (c11362b0.m18559n(c11354v) != enumC2975a);
                return enumC2975a;
            }
        }
        c11354v = new C11354V(c11362b0, abstractC3097c);
        Object obj2 = c11354v.f48162q;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c11354v.f48164s;
        c0900b = C0900B.f3255a;
        if (i8 != 0) {
        }
        do {
            if (c11362b0.f48213m.f46111b == 0) {
                c11362b0.f48212l = Long.MIN_VALUE;
                return c0900b;
            }
            c11354v.f48161p = c11362b0;
            c11354v.f48164s = 2;
        } while (c11362b0.m18559n(c11354v) != enumC2975a);
        return enumC2975a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
    
        if (r6.f48210j.m17199d(r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m18557l(C11362b0 c11362b0, AbstractC3097c abstractC3097c) {
        C11358Z c11358z;
        EnumC2975a enumC2975a;
        int i8;
        Object value;
        Object m13309t;
        C11362b0 c11362b02;
        Object obj;
        c11362b0.getClass();
        if (abstractC3097c instanceof C11358Z) {
            c11358z = (C11358Z) abstractC3097c;
            int i9 = c11358z.f48184t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c11358z.f48184t = i9 - Integer.MIN_VALUE;
                Object obj2 = c11358z.f48182r;
                enumC2975a = EnumC2975a.f10724m;
                i8 = c11358z.f48184t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    value = c11362b0.f48202b.getValue();
                    c11358z.f48180p = c11362b0;
                    c11358z.f48181q = value;
                    c11358z.f48184t = 1;
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        obj = c11358z.f48181q;
                        c11362b02 = c11358z.f48180p;
                        AbstractC4759u.m7881Y(obj2);
                        if (!AbstractC5444k.m9023c(obj2, obj)) {
                            return C0900B.f3255a;
                        }
                        c11362b02.f48212l = Long.MIN_VALUE;
                        throw new CancellationException("targetState while waiting for composition");
                    }
                    Object obj3 = c11358z.f48181q;
                    C11362b0 c11362b03 = c11358z.f48180p;
                    AbstractC4759u.m7881Y(obj2);
                    value = obj3;
                    c11362b0 = c11362b03;
                }
                c11358z.f48180p = c11362b0;
                c11358z.f48181q = value;
                c11358z.f48184t = 2;
                C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(c11358z));
                c7691l.m13310u();
                c11362b0.f48209i = c7691l;
                c11362b0.f48210j.m17201f(null);
                m13309t = c7691l.m13309t();
                if (m13309t != enumC2975a) {
                    c11362b02 = c11362b0;
                    obj = value;
                    obj2 = m13309t;
                    if (!AbstractC5444k.m9023c(obj2, obj)) {
                    }
                }
                return enumC2975a;
            }
        }
        c11358z = new C11358Z(c11362b0, abstractC3097c);
        Object obj22 = c11358z.f48182r;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c11358z.f48184t;
        if (i8 != 0) {
        }
        c11358z.f48180p = c11362b0;
        c11358z.f48181q = value;
        c11358z.f48184t = 2;
        C7691l c7691l2 = new C7691l(1, AbstractC4759u.m7870L(c11358z));
        c7691l2.m13310u();
        c11362b0.f48209i = c7691l2;
        c11362b0.f48210j.m17201f(null);
        m13309t = c7691l2.m13309t();
        if (m13309t != enumC2975a) {
        }
        return enumC2975a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m18558m(C11362b0 c11362b0, AbstractC3097c abstractC3097c) {
        C11360a0 c11360a0;
        int i8;
        C11362b0 c11362b02;
        Object obj;
        boolean m9023c;
        C11362b0 c11362b03;
        c11362b0.getClass();
        if (abstractC3097c instanceof C11360a0) {
            c11360a0 = (C11360a0) abstractC3097c;
            int i9 = c11360a0.f48197t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c11360a0.f48197t = i9 - Integer.MIN_VALUE;
                Object obj2 = c11360a0.f48195r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c11360a0.f48197t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    Object value = c11362b0.f48202b.getValue();
                    c11360a0.f48193p = c11362b0;
                    c11360a0.f48194q = value;
                    c11360a0.f48197t = 1;
                    if (c11362b0.f48210j.m17199d(c11360a0) != enumC2975a) {
                        c11362b02 = c11362b0;
                        obj = value;
                    }
                    return enumC2975a;
                }
                if (i8 != 1) {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = c11360a0.f48194q;
                    c11362b03 = c11360a0.f48193p;
                    AbstractC4759u.m7881Y(obj2);
                    if (!AbstractC5444k.m9023c(obj2, obj)) {
                        c11362b03.f48212l = Long.MIN_VALUE;
                        throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
                    }
                    return C0900B.f3255a;
                }
                obj = c11360a0.f48194q;
                c11362b02 = c11360a0.f48193p;
                AbstractC4759u.m7881Y(obj2);
                m9023c = AbstractC5444k.m9023c(obj, c11362b02.f48204d);
                C10725c c10725c = c11362b02.f48210j;
                if (!m9023c) {
                    c10725c.m17201f(null);
                    return C0900B.f3255a;
                }
                c11360a0.f48193p = c11362b02;
                c11360a0.f48194q = obj;
                c11360a0.f48197t = 2;
                C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(c11360a0));
                c7691l.m13310u();
                c11362b02.f48209i = c7691l;
                c10725c.m17201f(null);
                obj2 = c7691l.m13309t();
                if (obj2 != enumC2975a) {
                    c11362b03 = c11362b02;
                    if (!AbstractC5444k.m9023c(obj2, obj)) {
                    }
                    return C0900B.f3255a;
                }
                return enumC2975a;
            }
        }
        c11360a0 = new C11360a0(c11362b0, abstractC3097c);
        Object obj22 = c11360a0.f48195r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c11360a0.f48197t;
        if (i8 != 0) {
        }
        m9023c = AbstractC5444k.m9023c(obj, c11362b02.f48204d);
        C10725c c10725c2 = c11362b02.f48210j;
        if (!m9023c) {
        }
    }

    @Override // p106M1.AbstractC2997b
    /* renamed from: c */
    public final Object mo5284c() {
        return this.f48203c.getValue();
    }

    @Override // p106M1.AbstractC2997b
    /* renamed from: d */
    public final Object mo5285d() {
        return this.f48202b.getValue();
    }

    @Override // p106M1.AbstractC2997b
    /* renamed from: f */
    public final void mo5287f(Object obj) {
        this.f48203c.setValue(obj);
    }

    @Override // p106M1.AbstractC2997b
    /* renamed from: g */
    public final void mo5288g(C11400u0 c11400u0) {
        C11400u0 c11400u02 = this.f48205e;
        if (c11400u02 == null || AbstractC5444k.m9023c(c11400u0, c11400u02)) {
            this.f48205e = c11400u0;
            return;
        }
        AbstractC6577C.m11702O("An instance of SeekableTransitionState has been used in different Transitions. Previous instance: " + this.f48205e + ", new instance: " + c11400u0);
        throw null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [E6.g, java.lang.Object] */
    @Override // p106M1.AbstractC2997b
    /* renamed from: h */
    public final void mo5289h() {
        this.f48205e = null;
        ((C7371x) AbstractC11324A0.f48062a.getValue()).m12757c(this);
    }

    /* renamed from: n */
    public final Object m18559n(AbstractC3097c abstractC3097c) {
        float m18583n = AbstractC11365d.m18583n(abstractC3097c.mo620h());
        C0900B c0900b = C0900B.f3255a;
        if (m18583n <= 0.0f) {
            m18560o();
            return c0900b;
        }
        this.f48216p = m18583n;
        Object mo3548O = AbstractC5157r.m8557L(abstractC3097c.mo620h()).mo3548O(this.f48217q, abstractC3097c);
        return mo3548O == EnumC2975a.f10724m ? mo3548O : c0900b;
    }

    /* renamed from: o */
    public final void m18560o() {
        C11400u0 c11400u0 = this.f48205e;
        if (c11400u0 != null) {
            c11400u0.m18627c();
        }
        C10844x c10844x = this.f48213m;
        AbstractC1145n.m2273g0(c10844x.f46110a, null, 0, c10844x.f46111b);
        c10844x.f46111b = 0;
        if (this.f48214n != null) {
            this.f48214n = null;
            m18563r(1.0f);
            m18562q();
        }
    }

    /* renamed from: p */
    public final Object m18561p(float f8, Object obj, AbstractC3103i abstractC3103i) {
        if (0.0f > f8 || f8 > 1.0f) {
            AbstractC6577C.m11700M("Expecting fraction between 0 and 1. Got " + f8);
            throw null;
        }
        C11400u0 c11400u0 = this.f48205e;
        C0900B c0900b = C0900B.f3255a;
        if (c11400u0 != null) {
            Object m18553a = C11350Q.m18553a(this.f48211k, new C11357Y(obj, this.f48202b.getValue(), this, c11400u0, f8, null), abstractC3103i);
            if (m18553a == EnumC2975a.f10724m) {
                return m18553a;
            }
        }
        return c0900b;
    }

    /* renamed from: q */
    public final void m18562q() {
        C11400u0 c11400u0 = this.f48205e;
        if (c11400u0 == null) {
            return;
        }
        c11400u0.m18637m(AbstractC5779a.m9571N(this.f48208h.m8386f() * ((Number) c11400u0.f48385l.getValue()).longValue()));
    }

    /* renamed from: r */
    public final void m18563r(float f8) {
        this.f48208h.m8387g(f8);
    }
}

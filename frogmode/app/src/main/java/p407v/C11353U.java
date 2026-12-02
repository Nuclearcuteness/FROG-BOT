package p407v;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5128c0;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p293h7.InterfaceC7631D;
import p375q7.C10725c;

/* renamed from: v.U */
/* loaded from: classes.dex */
public final class C11353U extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C10725c f48155q;

    /* renamed from: r */
    public C11362b0 f48156r;

    /* renamed from: s */
    public int f48157s;

    /* renamed from: t */
    public final /* synthetic */ C11362b0 f48158t;

    /* renamed from: u */
    public final /* synthetic */ Object f48159u;

    /* renamed from: v */
    public final /* synthetic */ C11400u0 f48160v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11353U(C11362b0 c11362b0, Object obj, C11400u0 c11400u0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f48158t = c11362b0;
        this.f48159u = obj;
        this.f48160v = c11400u0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11353U) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11353U(this.f48158t, this.f48159u, this.f48160v, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0176, code lost:
    
        if (p407v.C11362b0.m18557l(r15, r24) == r0) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0169, code lost:
    
        if (p407v.C11362b0.m18556k(r15, r24) == r0) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b7, code lost:
    
        if (p407v.C11362b0.m18558m(r15, r24) == r0) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ad, code lost:
    
        if (r2 == r0) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c7  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C10725c c10725c;
        C11362b0 c11362b0;
        C11351S c11351s;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f48157s;
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = this.f48159u;
        C11362b0 c11362b02 = this.f48158t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                Object value = c11362b02.f48202b.getValue();
                if (!obj2.equals(value)) {
                    C11362b0.m18554i(c11362b02);
                    c11362b02.m18563r(0.0f);
                    C11400u0 c11400u0 = this.f48160v;
                    c11400u0.m18641q(obj2);
                    c11400u0.m18639o(0L);
                    c11362b02.mo5287f(value);
                    c11362b02.f48202b.setValue(obj2);
                }
                c10725c = c11362b02.f48210j;
                this.f48155q = c10725c;
                this.f48156r = c11362b02;
                this.f48157s = 1;
                if (c10725c.m17199d(this) != enumC2975a) {
                    c11362b0 = c11362b02;
                }
                return enumC2975a;
            }
            if (i8 == 1) {
                c11362b0 = this.f48156r;
                c10725c = this.f48155q;
                AbstractC4759u.m7881Y(obj);
            } else if (i8 == 2) {
                AbstractC4759u.m7881Y(obj);
                this.f48157s = 3;
            } else {
                if (i8 == 3) {
                    AbstractC4759u.m7881Y(obj);
                    if (!AbstractC5444k.m9023c(c11362b02.f48203c.getValue(), obj2)) {
                        C5128c0 c5128c0 = c11362b02.f48208h;
                        if (c5128c0.m8386f() < 1.0f && ((c11351s = c11362b02.f48214n) == null || !AbstractC5444k.m9023c(null, c11351s.f48146b))) {
                            InterfaceC11336G0 interfaceC11336G0 = c11351s != null ? c11351s.f48146b : null;
                            C11385n c11385n = C11362b0.f48201s;
                            C11385n c11385n2 = C11362b0.f48200r;
                            if (interfaceC11336G0 != null) {
                                long j8 = c11351s.f48145a;
                                C11385n c11385n3 = c11351s.f48150f;
                                c11385n2 = (C11385n) interfaceC11336G0.mo716H(j8, c11351s.f48149e, c11385n, c11385n3 == null ? c11385n2 : c11385n3);
                            } else if (c11351s != null && c11351s.f48145a != 0) {
                                long j9 = c11351s.f48151g;
                                if (j9 == Long.MIN_VALUE) {
                                    j9 = c11362b02.f48206f;
                                }
                                float f8 = j9 / 1.0E9f;
                                if (f8 > 0.0f) {
                                    c11385n2 = new C11385n(1.0f / f8);
                                }
                            }
                            if (c11351s == null) {
                                c11351s = new C11351S();
                            }
                            c11351s.f48146b = null;
                            c11351s.f48147c = false;
                            c11351s.f48148d = c5128c0.m8386f();
                            c11351s.f48149e.mo18612e(0, c5128c0.m8386f());
                            long j10 = c11362b02.f48206f;
                            c11351s.f48151g = j10;
                            c11351s.f48145a = 0L;
                            c11351s.f48150f = c11385n2;
                            c11351s.f48152h = AbstractC5779a.m9571N((1.0d - c5128c0.m8386f()) * j10);
                            c11362b02.f48214n = c11351s;
                        }
                        this.f48155q = null;
                        this.f48156r = null;
                        this.f48157s = 4;
                    }
                    return c0900b;
                }
                if (i8 != 4) {
                    if (i8 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    c11362b02.m18563r(0.0f);
                    return c0900b;
                }
                AbstractC4759u.m7881Y(obj);
                c11362b02.mo5287f(obj2);
                this.f48157s = 5;
            }
            Object obj3 = c11362b0.f48204d;
            c10725c.m17201f(null);
            if (!obj2.equals(obj3)) {
                this.f48155q = null;
                this.f48156r = null;
                this.f48157s = 2;
                if (c11362b02.f48212l != Long.MIN_VALUE ? (r2 = c11362b02.m18559n(this)) != enumC2975a : (r2 = AbstractC5157r.m8557L(mo620h()).mo3548O(c11362b02.f48215o, this)) != enumC2975a) {
                    Object m18559n = c0900b;
                }
            }
            if (!AbstractC5444k.m9023c(c11362b02.f48203c.getValue(), obj2)) {
            }
            return c0900b;
        } catch (Throwable th) {
            c10725c.m17201f(null);
            throw th;
        }
    }
}

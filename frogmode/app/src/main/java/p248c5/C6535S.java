package p248c5;

import p041E6.C0900B;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p244c1.AbstractC6463r;
import p244c1.C6457l;
import p244c1.C6462q;
import p333m0.AbstractC10102f;
import p350o0.C10333c;
import p407v.AbstractC11323A;
import p407v.AbstractC11330D0;
import p407v.AbstractC11365d;
import p407v.C11326B0;
import p407v.C11363c;

/* renamed from: c5.S */
/* loaded from: classes3.dex */
public final class C6535S {

    /* renamed from: a */
    public final C11363c f26396a = new C11363c(new C10333c(0), AbstractC11330D0.f48075f, null, 12);

    /* renamed from: b */
    public final C5136g0 f26397b = AbstractC5157r.m8564S(new C6457l(0), C5112U.f20651r);

    /* renamed from: c */
    public boolean f26398c = true;

    /* renamed from: d */
    public boolean f26399d;

    /* renamed from: e */
    public boolean f26400e;

    /* renamed from: a */
    public final float m11477a() {
        return AbstractC3487a.m6300D(C10333c.m16533f(((C10333c) this.f26396a.m18567d()).f44133a) / (m11478b() * 0.38f), -1.0f, 1.0f);
    }

    /* renamed from: b */
    public final float m11478b() {
        int i8 = (int) (((C6457l) this.f26397b.getValue()).f25998a >> 32);
        if (i8 < 1) {
            i8 = 1;
        }
        return i8;
    }

    /* renamed from: c */
    public final Object m11479c(AbstractC3103i abstractC3103i) {
        this.f26400e = false;
        Object m18566c = C11363c.m18566c(this.f26396a, new C10333c(0L), AbstractC6526I.f26363h, null, abstractC3103i, 12);
        return m18566c == EnumC2975a.f10724m ? m18566c : C0900B.f3255a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0092, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(120, r5) != r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0083, code lost:
    
        if (p407v.C11363c.m18566c(r12.f26396a, r2, r3, null, r5, 12) == r0) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m11480d(int i8, InterfaceC5040a interfaceC5040a, AbstractC3097c abstractC3097c) {
        C6533P c6533p;
        int i9;
        if (abstractC3097c instanceof C6533P) {
            c6533p = (C6533P) abstractC3097c;
            int i10 = c6533p.f26391t;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6533p.f26391t = i10 - Integer.MIN_VALUE;
                C6533P c6533p2 = c6533p;
                Object obj = c6533p2.f26389r;
                Object obj2 = EnumC2975a.f10724m;
                i9 = c6533p2.f26391t;
                C0900B c0900b = C0900B.f3255a;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (!this.f26399d) {
                        this.f26398c = true;
                        C10333c c10333c = new C10333c(AbstractC10102f.m16042I(m11478b() * i8 * 0.38f, 0.0f));
                        C11326B0 m18587r = AbstractC11365d.m18587r(170, 0, null, 6);
                        c6533p2.f26388q = interfaceC5040a;
                        c6533p2.f26387p = i8;
                        c6533p2.f26391t = 1;
                    }
                }
                if (i9 != 1) {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        return c0900b;
                    }
                    i8 = c6533p2.f26387p;
                    interfaceC5040a = c6533p2.f26388q;
                    AbstractC4759u.m7881Y(obj);
                    int i11 = i8;
                    long m11197q = AbstractC6463r.m11197q(i11 * 2400.0f, 0.0f);
                    c6533p2.f26388q = null;
                    c6533p2.f26391t = 3;
                    return m11481e(i11, m11197q, interfaceC5040a, c6533p2) == obj2 ? obj2 : c0900b;
                }
                i8 = c6533p2.f26387p;
                interfaceC5040a = c6533p2.f26388q;
                AbstractC4759u.m7881Y(obj);
                c6533p2.f26388q = interfaceC5040a;
                c6533p2.f26387p = i8;
                c6533p2.f26391t = 2;
            }
        }
        c6533p = new C6533P(this, abstractC3097c);
        C6533P c6533p22 = c6533p;
        Object obj3 = c6533p22.f26389r;
        Object obj22 = EnumC2975a.f10724m;
        i9 = c6533p22.f26391t;
        C0900B c0900b2 = C0900B.f3255a;
        if (i9 != 0) {
        }
        c6533p22.f26388q = interfaceC5040a;
        c6533p22.f26387p = i8;
        c6533p22.f26391t = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m11481e(int i8, long j8, InterfaceC5040a interfaceC5040a, AbstractC3097c abstractC3097c) {
        C6534Q c6534q;
        int i9;
        float f8;
        float m16534g;
        float m16533f;
        C10333c c10333c;
        C11326B0 m18587r;
        if (abstractC3097c instanceof C6534Q) {
            c6534q = (C6534Q) abstractC3097c;
            int i10 = c6534q.f26395s;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6534q.f26395s = i10 - Integer.MIN_VALUE;
                C6534Q c6534q2 = c6534q;
                Object obj = c6534q2.f26393q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c6534q2.f26395s;
                C0900B c0900b = C0900B.f3255a;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (this.f26399d) {
                        return c0900b;
                    }
                    this.f26399d = true;
                    long j9 = ((C10333c) this.f26396a.m18567d()).f44133a;
                    float m11478b = m11478b() * i8 * 1.9f;
                    if (Math.abs(C6462q.m11160d(j8)) > 300.0f) {
                        m16534g = C6462q.m11161e(j8);
                        m16533f = C6462q.m11160d(j8);
                    } else if (Math.abs(C10333c.m16533f(j9)) > 1.0f) {
                        m16534g = C10333c.m16534g(j9);
                        m16533f = C10333c.m16533f(j9);
                    } else {
                        f8 = 0.0f;
                        long m16042I = AbstractC10102f.m16042I(m11478b, ((m11478b - C10333c.m16533f(j9)) * AbstractC3487a.m6300D(f8, -1.2f, 1.2f)) + C10333c.m16534g(j9));
                        int m6301E = AbstractC3487a.m6301E((int) ((Math.abs(m11478b - C10333c.m16533f(j9)) / Math.max(Math.abs(C6462q.m11160d(j8)), 2400.0f)) * 1000.0f), 140, 340);
                        c10333c = new C10333c(m16042I);
                        m18587r = AbstractC11365d.m18587r(m6301E, 0, AbstractC11323A.f48061d, 2);
                        c6534q2.f26392p = interfaceC5040a;
                        c6534q2.f26395s = 1;
                        if (C11363c.m18566c(this.f26396a, c10333c, m18587r, null, c6534q2, 12) == enumC2975a) {
                            return enumC2975a;
                        }
                    }
                    f8 = m16534g / m16533f;
                    long m16042I2 = AbstractC10102f.m16042I(m11478b, ((m11478b - C10333c.m16533f(j9)) * AbstractC3487a.m6300D(f8, -1.2f, 1.2f)) + C10333c.m16534g(j9));
                    int m6301E2 = AbstractC3487a.m6301E((int) ((Math.abs(m11478b - C10333c.m16533f(j9)) / Math.max(Math.abs(C6462q.m11160d(j8)), 2400.0f)) * 1000.0f), 140, 340);
                    c10333c = new C10333c(m16042I2);
                    m18587r = AbstractC11365d.m18587r(m6301E2, 0, AbstractC11323A.f48061d, 2);
                    c6534q2.f26392p = interfaceC5040a;
                    c6534q2.f26395s = 1;
                    if (C11363c.m18566c(this.f26396a, c10333c, m18587r, null, c6534q2, 12) == enumC2975a) {
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC5040a = c6534q2.f26392p;
                    AbstractC4759u.m7881Y(obj);
                }
                interfaceC5040a.mo15a();
                return c0900b;
            }
        }
        c6534q = new C6534Q(this, abstractC3097c);
        C6534Q c6534q22 = c6534q;
        Object obj2 = c6534q22.f26393q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c6534q22.f26395s;
        C0900B c0900b2 = C0900B.f3255a;
        if (i9 != 0) {
        }
        interfaceC5040a.mo15a();
        return c0900b2;
    }
}

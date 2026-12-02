package p044F0;

import p062H0.InterfaceC1369Z;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5042c;
import p244c1.C6454i;
import p244c1.EnumC6458m;

/* renamed from: F0.T */
/* loaded from: classes.dex */
public abstract class AbstractC1006T {

    /* renamed from: a */
    public boolean f3637a;

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static final void m2107a(AbstractC1006T abstractC1006T, AbstractC1007U abstractC1007U) {
        abstractC1006T.getClass();
        if (abstractC1007U instanceof InterfaceC1369Z) {
            ((InterfaceC1369Z) abstractC1007U).mo2909I(abstractC1006T.f3637a);
        }
    }

    /* renamed from: d */
    public static void m2108d(int i8, int i9, AbstractC1006T abstractC1006T, AbstractC1007U abstractC1007U) {
        abstractC1006T.getClass();
        long m6465j = AbstractC3489c.m6465j(i8, i9);
        m2107a(abstractC1006T, abstractC1007U);
        abstractC1007U.mo2119e0(C6454i.m11110d(m6465j, abstractC1007U.f3642q), 0.0f, null);
    }

    /* renamed from: e */
    public static void m2109e(AbstractC1006T abstractC1006T, AbstractC1007U abstractC1007U, long j8) {
        abstractC1006T.getClass();
        m2107a(abstractC1006T, abstractC1007U);
        abstractC1007U.mo2119e0(C6454i.m11110d(j8, abstractC1007U.f3642q), 0.0f, null);
    }

    /* renamed from: f */
    public static void m2110f(int i8, int i9, AbstractC1006T abstractC1006T, AbstractC1007U abstractC1007U) {
        long m6465j = AbstractC3489c.m6465j(i8, i9);
        if (abstractC1006T.mo2080b() == EnumC6458m.f25999m || abstractC1006T.mo2081c() == 0) {
            m2107a(abstractC1006T, abstractC1007U);
            abstractC1007U.mo2119e0(C6454i.m11110d(m6465j, abstractC1007U.f3642q), 0.0f, null);
        } else {
            long m6465j2 = AbstractC3489c.m6465j((abstractC1006T.mo2081c() - abstractC1007U.f3638m) - ((int) (m6465j >> 32)), (int) (m6465j & 4294967295L));
            m2107a(abstractC1006T, abstractC1007U);
            abstractC1007U.mo2119e0(C6454i.m11110d(m6465j2, abstractC1007U.f3642q), 0.0f, null);
        }
    }

    /* renamed from: g */
    public static void m2111g(int i8, int i9, AbstractC1006T abstractC1006T, AbstractC1007U abstractC1007U) {
        int i10 = AbstractC1009W.f3645b;
        C1008V c1008v = C1008V.f3643n;
        long m6465j = AbstractC3489c.m6465j(i8, i9);
        if (abstractC1006T.mo2080b() == EnumC6458m.f25999m || abstractC1006T.mo2081c() == 0) {
            m2107a(abstractC1006T, abstractC1007U);
            abstractC1007U.mo2119e0(C6454i.m11110d(m6465j, abstractC1007U.f3642q), 0.0f, c1008v);
        } else {
            long m6465j2 = AbstractC3489c.m6465j((abstractC1006T.mo2081c() - abstractC1007U.f3638m) - ((int) (m6465j >> 32)), (int) (m6465j & 4294967295L));
            m2107a(abstractC1006T, abstractC1007U);
            abstractC1007U.mo2119e0(C6454i.m11110d(m6465j2, abstractC1007U.f3642q), 0.0f, c1008v);
        }
    }

    /* renamed from: h */
    public static void m2112h(AbstractC1006T abstractC1006T, AbstractC1007U abstractC1007U, long j8) {
        int i8 = AbstractC1009W.f3645b;
        C1008V c1008v = C1008V.f3643n;
        if (abstractC1006T.mo2080b() == EnumC6458m.f25999m || abstractC1006T.mo2081c() == 0) {
            m2107a(abstractC1006T, abstractC1007U);
            abstractC1007U.mo2119e0(C6454i.m11110d(j8, abstractC1007U.f3642q), 0.0f, c1008v);
        } else {
            long m6465j = AbstractC3489c.m6465j((abstractC1006T.mo2081c() - abstractC1007U.f3638m) - ((int) (j8 >> 32)), (int) (j8 & 4294967295L));
            m2107a(abstractC1006T, abstractC1007U);
            abstractC1007U.mo2119e0(C6454i.m11110d(m6465j, abstractC1007U.f3642q), 0.0f, c1008v);
        }
    }

    /* renamed from: i */
    public static void m2113i(AbstractC1006T abstractC1006T, AbstractC1007U abstractC1007U, int i8, int i9, InterfaceC5042c interfaceC5042c, int i10) {
        if ((i10 & 8) != 0) {
            int i11 = AbstractC1009W.f3645b;
            interfaceC5042c = C1008V.f3643n;
        }
        abstractC1006T.getClass();
        long m6465j = AbstractC3489c.m6465j(i8, i9);
        m2107a(abstractC1006T, abstractC1007U);
        abstractC1007U.mo2119e0(C6454i.m11110d(m6465j, abstractC1007U.f3642q), 0.0f, interfaceC5042c);
    }

    /* renamed from: j */
    public static void m2114j(AbstractC1006T abstractC1006T, AbstractC1007U abstractC1007U, long j8) {
        int i8 = AbstractC1009W.f3645b;
        C1008V c1008v = C1008V.f3643n;
        abstractC1006T.getClass();
        m2107a(abstractC1006T, abstractC1007U);
        abstractC1007U.mo2119e0(C6454i.m11110d(j8, abstractC1007U.f3642q), 0.0f, c1008v);
    }

    /* renamed from: b */
    public abstract EnumC6458m mo2080b();

    /* renamed from: c */
    public abstract int mo2081c();
}

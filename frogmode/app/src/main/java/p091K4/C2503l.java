package p091K4;

import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import p050F6.AbstractC1130L;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p174U3.AbstractC4759u;
import p293h7.AbstractC7635F;
import p293h7.C7703r;
import p293h7.InterfaceC7701q;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;

/* renamed from: K4.l */
/* loaded from: classes.dex */
public final class C2503l {

    /* renamed from: a */
    public static final C2503l f9042a = new C2503l();

    /* renamed from: b */
    public static final C10725c f9043b = new C10725c();

    /* renamed from: c */
    public static final AtomicLong f9044c = new AtomicLong(0);

    /* renamed from: d */
    public static final C9528m0 f9045d;

    /* renamed from: e */
    public static final C9497U f9046e;

    /* renamed from: f */
    public static volatile C2475j f9047f;

    /* renamed from: g */
    public static final Set f9048g;

    static {
        C9528m0 m15748b = AbstractC9502Z.m15748b(null);
        f9045d = m15748b;
        f9046e = new C9497U(m15748b);
        f9048g = AbstractC1130L.m2244W("turnstile", "google", "turnstile1");
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x005b, code lost:
    
        if (r2 == r1) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v13, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v2, types: [K4.k, K6.d] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object, q7.c] */
    /* JADX WARN: Type inference failed for: r2v5, types: [h7.r, h7.x0] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4737a(String str, InterfaceC2717d interfaceC2717d) {
        ?? r02;
        int i8;
        InterfaceC10723a interfaceC10723a;
        C2475j c2475j;
        Throwable th;
        try {
            try {
                if (interfaceC2717d instanceof C2489k) {
                    C2489k c2489k = (C2489k) interfaceC2717d;
                    int i9 = c2489k.f8992t;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        c2489k.f8992t = i9 - Integer.MIN_VALUE;
                        r02 = c2489k;
                        Object obj = r02.f8990r;
                        EnumC2975a enumC2975a = EnumC2975a.f10724m;
                        i8 = r02.f8992t;
                        try {
                            if (i8 != 0) {
                                AbstractC4759u.m7881Y(obj);
                                ?? r11 = f9043b;
                                r02.f8988p = str;
                                r02.f8989q = r11;
                                r02.f8992t = 1;
                                Object m17199d = r11.m17199d(r02);
                                interfaceC10723a = r11;
                            } else if (i8 == 1) {
                                InterfaceC10723a interfaceC10723a2 = (InterfaceC10723a) r02.f8989q;
                                String str2 = (String) r02.f8988p;
                                AbstractC4759u.m7881Y(obj);
                                interfaceC10723a = interfaceC10723a2;
                                str = str2;
                            } else {
                                if (i8 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                c2475j = (C2475j) r02.f8989q;
                                r02 = (InterfaceC10723a) r02.f8988p;
                                try {
                                    AbstractC4759u.m7881Y(obj);
                                    r02 = r02;
                                    C2531n c2531n = (C2531n) obj;
                                    synchronized (f9042a) {
                                        if (f9047f == c2475j) {
                                            f9047f = null;
                                            f9045d.m15772i(null);
                                        }
                                    }
                                    ((C10725c) r02).m17201f(null);
                                    return c2531n;
                                } catch (Throwable th2) {
                                    th = th2;
                                    synchronized (f9042a) {
                                    }
                                }
                            }
                            InterfaceC7701q m4692b = c2475j.m4692b();
                            r02.f8988p = interfaceC10723a;
                            r02.f8989q = c2475j;
                            r02.f8992t = 2;
                            Object m13329C = ((C7703r) m4692b).m13329C(r02);
                            if (m13329C != enumC2975a) {
                                r02 = interfaceC10723a;
                                obj = m13329C;
                                C2531n c2531n2 = (C2531n) obj;
                                synchronized (f9042a) {
                                }
                            }
                            return enumC2975a;
                        } catch (Throwable th3) {
                            r02 = interfaceC10723a;
                            th = th3;
                            synchronized (f9042a) {
                                if (f9047f == c2475j) {
                                    f9047f = null;
                                    f9045d.m15772i(null);
                                }
                            }
                            throw th;
                        }
                        C2461i c2461i = new C2461i(f9044c.incrementAndGet(), str);
                        c2475j = new C2475j(c2461i, AbstractC7635F.m13220a());
                        synchronized (f9042a) {
                            f9047f = c2475j;
                            C9528m0 c9528m0 = f9045d;
                            c9528m0.getClass();
                            c9528m0.m15773k(null, c2461i);
                        }
                        C3057n0.f11008a.m5415e("AllAnime CAPTCHA requested");
                    }
                }
                C2461i c2461i2 = new C2461i(f9044c.incrementAndGet(), str);
                c2475j = new C2475j(c2461i2, AbstractC7635F.m13220a());
                synchronized (f9042a) {
                }
            } catch (Throwable th4) {
                th = th4;
                ((C10725c) interfaceC10723a).m17201f(null);
                throw th;
            }
            if (i8 != 0) {
            }
        } catch (Throwable th5) {
            th = th5;
            interfaceC10723a = r02;
            ((C10725c) interfaceC10723a).m17201f(null);
            throw th;
        }
        r02 = new C2489k(this, interfaceC2717d);
        Object obj2 = r02.f8990r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = r02.f8992t;
    }
}

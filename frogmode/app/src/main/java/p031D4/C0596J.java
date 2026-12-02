package p031D4;

import android.os.SystemClock;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;

/* renamed from: D4.J */
/* loaded from: classes3.dex */
public final class C0596J extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC10723a f2122q;

    /* renamed from: r */
    public int f2123r;

    /* renamed from: s */
    public final /* synthetic */ long f2124s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0596J(long j8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f2124s = j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0596J) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0596J(this.f2124s, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0055, code lost:
    
        if (r13.m17199d(r12) == r0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0042, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(r7, r12) == r0) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v11, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r1v5, types: [q7.a] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C10725c c10725c;
        ?? r02;
        Throwable th;
        C10725c c10725c2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f2123r;
        boolean z8 = true;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                long j8 = this.f2124s;
                if (j8 > 0) {
                    this.f2123r = 1;
                }
            } else if (i8 == 1) {
                AbstractC4759u.m7881Y(obj);
            } else {
                if (i8 != 2) {
                    if (i8 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r02 = this.f2122q;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        c10725c2 = r02;
                        c10725c = c10725c2;
                        c10725c.m17201f(null);
                        synchronized (C0598L.f2128a) {
                            C0598L.f2143p = false;
                        }
                        return C0900B.f3255a;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C10725c) r02).m17201f(null);
                        throw th;
                    }
                }
                ?? r12 = this.f2122q;
                AbstractC4759u.m7881Y(obj);
                c10725c = r12;
                try {
                    C0610Y c0610y = C0598L.f2133f;
                    if (c0610y != null) {
                        C0598L c0598l = C0598L.f2128a;
                        if (!c0610y.f2171i) {
                            if (!(SystemClock.elapsedRealtime() - C0598L.f2134g > 4000)) {
                                z8 = false;
                            }
                        }
                        C0610Y m1462a = C0610Y.m1462a(c0610y, z8);
                        this.f2122q = c10725c;
                        this.f2123r = 3;
                        if (C0598L.m1449a(m1462a, this) != enumC2975a) {
                            c10725c2 = c10725c;
                            c10725c = c10725c2;
                            c10725c.m17201f(null);
                            synchronized (C0598L.f2128a) {
                            }
                        }
                        return enumC2975a;
                    }
                    c10725c.m17201f(null);
                    synchronized (C0598L.f2128a) {
                    }
                } catch (Throwable th3) {
                    r02 = c10725c;
                    th = th3;
                    ((C10725c) r02).m17201f(null);
                    throw th;
                }
            }
            synchronized (C0598L.f2128a) {
                C0598L.f2143p = true;
            }
            c10725c = C0598L.f2130c;
            this.f2122q = c10725c;
            this.f2123r = 2;
        } catch (Throwable th4) {
            synchronized (C0598L.f2128a) {
                C0598L.f2143p = false;
                throw th4;
            }
        }
    }
}

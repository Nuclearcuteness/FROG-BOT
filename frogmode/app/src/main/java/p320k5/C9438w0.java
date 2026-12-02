package p320k5;

import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p239b5.C6365P;
import p273f5.C7200F0;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p357o7.ExecutorC10362d;
import p375q7.C10725c;

/* renamed from: k5.w0 */
/* loaded from: classes3.dex */
public final class C9438w0 {

    /* renamed from: a */
    public final String f39846a;

    /* renamed from: b */
    public final String f39847b;

    /* renamed from: c */
    public final String f39848c;

    /* renamed from: d */
    public final int f39849d;

    /* renamed from: e */
    public final InterfaceC5042c f39850e;

    /* renamed from: f */
    public final InterfaceC5040a f39851f;

    /* renamed from: g */
    public final InterfaceC5042c f39852g;

    /* renamed from: h */
    public final C10725c f39853h;

    /* renamed from: i */
    public Long f39854i;

    /* renamed from: j */
    public final C9528m0 f39855j;

    /* renamed from: k */
    public final C9497U f39856k;

    public C9438w0(C7200F0 c7200f0) {
        C9411t0 c9411t0 = new C9411t0(1, null);
        C6365P c6365p = new C6365P(21);
        this.f39846a = "https://frogmode.finalant8.chatgpt.site";
        this.f39847b = "android";
        this.f39848c = "1.0.30";
        this.f39849d = 85;
        this.f39850e = c9411t0;
        this.f39851f = c6365p;
        this.f39852g = c7200f0;
        this.f39853h = new C10725c();
        C9528m0 m15748b = AbstractC9502Z.m15748b(new C9031E0(null, 15));
        this.f39855j = m15748b;
        this.f39856k = new C9497U(m15748b);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15660a(boolean z8, AbstractC3097c abstractC3097c) {
        C9420u0 c9420u0;
        int i8;
        C10725c c10725c;
        C9031E0 c9031e0;
        Long l8;
        try {
            if (abstractC3097c instanceof C9420u0) {
                c9420u0 = (C9420u0) abstractC3097c;
                int i9 = c9420u0.f39775s;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c9420u0.f39775s = i9 - Integer.MIN_VALUE;
                    Object obj = c9420u0.f39773q;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c9420u0.f39775s;
                    C0900B c0900b = C0900B.f3255a;
                    C9528m0 c9528m0 = this.f39855j;
                    c10725c = this.f39853h;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        if (c10725c.m17200e()) {
                            C9031E0 c9031e02 = (C9031E0) c9528m0.getValue();
                            try {
                                long longValue = ((Number) this.f39851f.mo15a()).longValue();
                                long j8 = c9031e02.f37784c ? 60000L : 900000L;
                                if (!z8 && (l8 = this.f39854i) != null) {
                                    long longValue2 = longValue - l8.longValue();
                                    if (0 <= longValue2 && longValue2 < j8) {
                                        return c0900b;
                                    }
                                }
                                this.f39854i = new Long(longValue);
                                C9031E0 m15131a = C9031E0.m15131a(c9031e02, true, false);
                                c9528m0.getClass();
                                c9528m0.m15773k(null, m15131a);
                                ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                                C9429v0 c9429v0 = new C9429v0(this, null);
                                c9420u0.f39772p = c9031e02;
                                c9420u0.f39775s = 1;
                                obj = AbstractC7635F.m13216H(executorC10362d, c9429v0, c9420u0);
                                if (obj == enumC2975a) {
                                    return enumC2975a;
                                }
                                c9031e0 = c9031e02;
                            } catch (CancellationException e3) {
                                e = e3;
                                c9031e0 = c9031e02;
                                c9528m0.m15772i(c9031e0);
                                this.f39854i = null;
                                throw e;
                            } catch (Exception unused) {
                                c9031e0 = c9031e02;
                                C9031E0 m15131a2 = C9031E0.m15131a(c9031e0, false, true);
                                c9528m0.getClass();
                                c9528m0.m15773k(null, m15131a2);
                                return c0900b;
                            }
                        }
                        return c0900b;
                    }
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c9031e0 = c9420u0.f39772p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                    } catch (CancellationException e8) {
                        e = e8;
                        c9528m0.m15772i(c9031e0);
                        this.f39854i = null;
                        throw e;
                    } catch (Exception unused2) {
                        C9031E0 m15131a22 = C9031E0.m15131a(c9031e0, false, true);
                        c9528m0.getClass();
                        c9528m0.m15773k(null, m15131a22);
                        return c0900b;
                    }
                    C9031E0 c9031e03 = new C9031E0((C9384q0) obj, 5);
                    c9528m0.getClass();
                    c9528m0.m15773k(null, c9031e03);
                    return c0900b;
                }
            }
            if (i8 != 0) {
            }
            C9031E0 c9031e032 = new C9031E0((C9384q0) obj, 5);
            c9528m0.getClass();
            c9528m0.m15773k(null, c9031e032);
            return c0900b;
        } finally {
            c10725c.m17201f(null);
        }
        c9420u0 = new C9420u0(this, abstractC3097c);
        Object obj2 = c9420u0.f39773q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9420u0.f39775s;
        C0900B c0900b2 = C0900B.f3255a;
        C9528m0 c9528m02 = this.f39855j;
        c10725c = this.f39853h;
    }
}

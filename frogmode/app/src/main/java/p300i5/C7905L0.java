package p300i5;

import android.os.Handler;
import android.os.SystemClock;
import java.io.Serializable;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import p041E6.C0900B;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5045f;
import p186V6.InterfaceC5047h;
import p188W.C5128c0;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;

/* renamed from: i5.L0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7905L0 implements InterfaceC5047h {

    /* renamed from: m */
    public final /* synthetic */ AtomicLong f32721m;

    /* renamed from: n */
    public final /* synthetic */ Handler f32722n;

    /* renamed from: o */
    public final /* synthetic */ C7935O1 f32723o;

    /* renamed from: p */
    public final /* synthetic */ C5132e0 f32724p;

    /* renamed from: q */
    public final /* synthetic */ C5132e0 f32725q;

    /* renamed from: r */
    public final /* synthetic */ C5136g0 f32726r;

    /* renamed from: s */
    public final /* synthetic */ C5136g0 f32727s;

    /* renamed from: t */
    public final /* synthetic */ C5128c0 f32728t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f32729u;

    public /* synthetic */ C7905L0(AtomicLong atomicLong, Handler handler, C7935O1 c7935o1, C5132e0 c5132e0, C5132e0 c5132e02, C5136g0 c5136g0, C5136g0 c5136g02, C5128c0 c5128c0, InterfaceC5122Z interfaceC5122Z) {
        this.f32721m = atomicLong;
        this.f32722n = handler;
        this.f32723o = c7935o1;
        this.f32724p = c5132e0;
        this.f32725q = c5132e02;
        this.f32726r = c5136g0;
        this.f32727s = c5136g02;
        this.f32728t = c5128c0;
        this.f32729u = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5047h
    /* renamed from: b */
    public final Object mo8180b(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable) {
        double doubleValue = ((Double) obj).doubleValue();
        double doubleValue2 = ((Double) obj2).doubleValue();
        final boolean booleanValue = ((Boolean) obj3).booleanValue();
        final boolean booleanValue2 = ((Boolean) obj4).booleanValue();
        final double doubleValue3 = ((Double) serializable).doubleValue();
        if (doubleValue > 0.0d && doubleValue2 > 0.0d) {
            this.f32721m.set(SystemClock.elapsedRealtime());
            double d8 = 1000;
            final long j8 = (long) (doubleValue * d8);
            final long j9 = (long) (doubleValue2 * d8);
            final InterfaceC5122Z interfaceC5122Z = this.f32729u;
            final C7935O1 c7935o1 = this.f32723o;
            final C5132e0 c5132e0 = this.f32724p;
            final C5132e0 c5132e02 = this.f32725q;
            final C5136g0 c5136g0 = this.f32726r;
            final C5136g0 c5136g02 = this.f32727s;
            final C5128c0 c5128c0 = this.f32728t;
            this.f32722n.post(new Runnable() { // from class: i5.P0
                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    InterfaceC5045f interfaceC5045f;
                    Set set = AbstractC7979T1.f33363a;
                    C5132e0 c5132e03 = c5132e0;
                    long j10 = j8;
                    c5132e03.m8392g(j10);
                    C5132e0 c5132e04 = c5132e02;
                    long j11 = j9;
                    c5132e04.m8392g(j11);
                    C5136g0 c5136g03 = c5136g0;
                    boolean z8 = booleanValue;
                    AbstractC7979T1.m13641u(c5136g03, z8);
                    c5136g02.setValue(Boolean.valueOf(z8));
                    c5128c0.m8387g(booleanValue2 ? 0.0f : AbstractC3487a.m6300D((float) doubleValue3, 0.0f, 1.0f));
                    if (!z8 || (str = c7935o1.f33119a) == null || (interfaceC5045f = (InterfaceC5045f) interfaceC5122Z.getValue()) == null) {
                        return;
                    }
                    interfaceC5045f.mo360e(str, Long.valueOf(j10), Long.valueOf(j11));
                }
            });
        }
        return C0900B.f3255a;
    }
}

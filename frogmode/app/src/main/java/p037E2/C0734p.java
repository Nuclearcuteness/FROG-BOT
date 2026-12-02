package p037E2;

import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.Executors;
import p003A2.C0061c;
import p046F2.ExecutorC1060a;
import p129P.AbstractC3489c;
import p188W.AbstractC5147m;
import p199X1.AbstractC5617G;
import p199X1.ThreadFactoryC5616F;

/* renamed from: E2.p */
/* loaded from: classes3.dex */
public final class C0734p implements InterfaceC0735q {

    /* renamed from: p */
    public static final C0727i f2566p = new C0727i(0, -9223372036854775807L, false);

    /* renamed from: q */
    public static final C0727i f2567q = new C0727i(2, -9223372036854775807L, false);

    /* renamed from: r */
    public static final C0727i f2568r = new C0727i(3, -9223372036854775807L, false);

    /* renamed from: m */
    public final ExecutorC1060a f2569m;

    /* renamed from: n */
    public HandlerC0729k f2570n;

    /* renamed from: o */
    public IOException f2571o;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0734p(String str) {
        this(new ExecutorC1060a(Executors.newSingleThreadExecutor(new ThreadFactoryC5616F(r3, 1)), new C0061c(7)));
        String m8427F = AbstractC5147m.m8427F("ExoPlayer:Loader:", str);
        String str2 = AbstractC5617G.f22445a;
    }

    /* renamed from: a */
    public final void m1594a() {
        HandlerC0729k handlerC0729k = this.f2570n;
        AbstractC3489c.m6427G(handlerC0729k);
        handlerC0729k.m1592a(false);
    }

    /* renamed from: b */
    public final boolean m1595b() {
        return this.f2571o != null;
    }

    @Override // p037E2.InterfaceC0735q
    /* renamed from: c */
    public final void mo1596c() {
        IOException iOException;
        IOException iOException2 = this.f2571o;
        if (iOException2 != null) {
            throw iOException2;
        }
        HandlerC0729k handlerC0729k = this.f2570n;
        if (handlerC0729k != null && (iOException = handlerC0729k.f2558q) != null && handlerC0729k.f2559r > handlerC0729k.f2554m) {
            throw iOException;
        }
    }

    /* renamed from: d */
    public final boolean m1597d() {
        return this.f2570n != null;
    }

    /* renamed from: e */
    public final void m1598e(InterfaceC0731m interfaceC0731m) {
        HandlerC0729k handlerC0729k = this.f2570n;
        if (handlerC0729k != null) {
            handlerC0729k.m1592a(true);
        }
        ExecutorC1060a executorC1060a = this.f2569m;
        if (interfaceC0731m != null) {
            executorC1060a.execute(new RunnableC0732n(0, interfaceC0731m));
        }
        C0061c c0061c = executorC1060a.f3740n;
        executorC1060a.f3739m.shutdown();
    }

    /* renamed from: f */
    public final void m1599f(InterfaceC0730l interfaceC0730l, InterfaceC0728j interfaceC0728j, int i8) {
        Looper myLooper = Looper.myLooper();
        AbstractC3489c.m6427G(myLooper);
        this.f2571o = null;
        HandlerC0729k handlerC0729k = new HandlerC0729k(this, myLooper, interfaceC0730l, interfaceC0728j, i8, SystemClock.elapsedRealtime());
        AbstractC3489c.m6426F(this.f2570n == null);
        this.f2570n = handlerC0729k;
        handlerC0729k.m1593b();
    }

    public C0734p(ExecutorC1060a executorC1060a) {
        this.f2569m = executorC1060a;
    }
}

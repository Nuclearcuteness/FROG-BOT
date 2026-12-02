package p279g2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import p003A2.InterfaceC0038G;
import p129P.AbstractC3489c;
import p172U1.C4662M;
import p199X1.C5614D;

/* renamed from: g2.k0 */
/* loaded from: classes3.dex */
public final class C7445k0 {

    /* renamed from: f */
    public static final C7447l0 f30661f = new C7447l0();

    /* renamed from: a */
    public final InterfaceC0038G f30662a;

    /* renamed from: b */
    public final C4662M f30663b;

    /* renamed from: c */
    public final C5614D f30664c;

    /* renamed from: d */
    public final C7437g0 f30665d;

    /* renamed from: e */
    public final C7437g0 f30666e;

    public C7445k0(InterfaceC0038G interfaceC0038G, C4662M c4662m, C7437g0 c7437g0, C7437g0 c7437g02) {
        Looper looper;
        this.f30662a = interfaceC0038G;
        this.f30663b = c4662m;
        this.f30665d = c7437g0;
        this.f30666e = c7437g02;
        C7447l0 c7447l0 = f30661f;
        synchronized (c7447l0) {
            try {
                if (c7447l0.f30670b == null) {
                    AbstractC3489c.m6426F(c7447l0.f30671c == 0);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:MetadataRetriever");
                    c7447l0.f30670b = handlerThread;
                    handlerThread.start();
                }
                c7447l0.f30671c++;
                HandlerThread handlerThread2 = c7447l0.f30670b;
                handlerThread2.getClass();
                looper = handlerThread2.getLooper();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f30664c = new C5614D(new Handler(looper, new C7443j0(this)));
    }
}

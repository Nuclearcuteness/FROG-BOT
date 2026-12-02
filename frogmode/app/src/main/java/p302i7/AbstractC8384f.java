package p302i7;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import p037E2.RunnableC0732n;
import p041E6.C0913l;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p174U3.AbstractC4759u;
import p189W0.ChoreographerFrameCallbackC5182H;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7655P;
import p293h7.C7691l;
import p340m7.AbstractC10217o;
import p357o7.C10363e;

/* renamed from: i7.f */
/* loaded from: classes.dex */
public abstract class AbstractC8384f {

    /* renamed from: a */
    public static final /* synthetic */ int f36050a = 0;
    private static volatile Choreographer choreographer;

    static {
        Object m7903z;
        try {
            m7903z = new C8383e(m14013b(Looper.getMainLooper()));
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
    }

    /* renamed from: a */
    public static final void m14012a(C7691l c7691l) {
        Choreographer choreographer2 = choreographer;
        if (choreographer2 == null) {
            choreographer2 = Choreographer.getInstance();
            AbstractC5444k.m9025e(choreographer2);
            choreographer = choreographer2;
        }
        choreographer2.postFrameCallback(new ChoreographerFrameCallbackC5182H(c7691l, 1));
    }

    /* renamed from: b */
    public static final Handler m14013b(Looper looper) {
        if (Build.VERSION.SDK_INT < 28) {
            try {
                return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
                return new Handler(looper);
            }
        }
        Object invoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        AbstractC5444k.m9026f(invoke, "null cannot be cast to non-null type android.os.Handler");
        return (Handler) invoke;
    }

    /* renamed from: c */
    public static final Object m14014c(InterfaceC2717d interfaceC2717d) {
        Choreographer choreographer2 = choreographer;
        if (choreographer2 != null) {
            C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(interfaceC2717d));
            c7691l.m13310u();
            choreographer2.postFrameCallback(new ChoreographerFrameCallbackC5182H(c7691l, 1));
            Object m13309t = c7691l.m13309t();
            EnumC2975a enumC2975a = EnumC2975a.f10724m;
            return m13309t;
        }
        C7691l c7691l2 = new C7691l(1, AbstractC4759u.m7870L(interfaceC2717d));
        c7691l2.m13310u();
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m14012a(c7691l2);
        } else {
            C10363e c10363e = AbstractC7655P.f31475a;
            AbstractC10217o.f43607a.mo3539Q(c7691l2.f31525q, new RunnableC0732n(13, c7691l2));
        }
        Object m13309t2 = c7691l2.m13309t();
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        return m13309t2;
    }
}

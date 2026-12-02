package p113N0;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import android.view.Surface;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.function.Consumer;
import p008B.AbstractC0203L;
import p008B.C0208P;
import p015B6.AbstractC0382t;
import p041E6.C0900B;
import p062H0.AbstractC1383g0;
import p093K6.InterfaceC2723j;
import p095L.C2766s;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p121O0.C3228p;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p188W.AbstractC5157r;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p244c1.C6455j;
import p293h7.AbstractC7635F;
import p293h7.C7628B0;
import p293h7.C7636F0;
import p340m7.C10207e;
import p359p0.AbstractC10526e;
import p359p0.C10524d;

/* renamed from: N0.f */
/* loaded from: classes3.dex */
public final class ScrollCaptureCallbackC3158f implements ScrollCaptureCallback {

    /* renamed from: a */
    public final C3228p f11320a;

    /* renamed from: b */
    public final C6455j f11321b;

    /* renamed from: c */
    public final C3163k f11322c;

    /* renamed from: d */
    public final C10207e f11323d;

    /* renamed from: e */
    public final C3161i f11324e;

    public ScrollCaptureCallbackC3158f(C3228p c3228p, C6455j c6455j, C10207e c10207e, C3163k c3163k) {
        this.f11320a = c3228p;
        this.f11321b = c6455j;
        this.f11322c = c3163k;
        this.f11323d = new C10207e(c10207e.f43580m.mo3362t(C3159g.f11325m));
        this.f11324e = new C3161i(c6455j.m11112a(), new C3157e(this, null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x009a, code lost:
    
        if (r8 == r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m5535a(ScrollCaptureCallbackC3158f scrollCaptureCallbackC3158f, ScrollCaptureSession scrollCaptureSession, C6455j c6455j, AbstractC3097c abstractC3097c) {
        C3155c c3155c;
        EnumC2975a enumC2975a;
        int i8;
        int i9;
        int i10;
        C3156d c3156d;
        InterfaceC2723j interfaceC2723j;
        ScrollCaptureCallbackC3158f scrollCaptureCallbackC3158f2;
        ScrollCaptureSession scrollCaptureSession2;
        int i11;
        int i12;
        int m6301E;
        int m6301E2;
        Surface surface;
        Canvas lockHardwareCanvas;
        Surface surface2;
        Surface surface3;
        BlendMode unused;
        if (abstractC3097c instanceof C3155c) {
            c3155c = (C3155c) abstractC3097c;
            int i13 = c3155c.f11311w;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c3155c.f11311w = i13 - Integer.MIN_VALUE;
                Object obj = c3155c.f11309u;
                enumC2975a = EnumC2975a.f10724m;
                i8 = c3155c.f11311w;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    i9 = c6455j.f25995b;
                    C3161i c3161i = scrollCaptureCallbackC3158f.f11324e;
                    c3155c.f11304p = scrollCaptureCallbackC3158f;
                    c3155c.f11305q = scrollCaptureSession;
                    c3155c.f11306r = c6455j;
                    c3155c.f11307s = i9;
                    i10 = c6455j.f25997d;
                    c3155c.f11308t = i10;
                    c3155c.f11311w = 1;
                    if (i9 > i10) {
                        c3161i.getClass();
                        throw new IllegalArgumentException(("Expected min=" + i9 + " ≤ max=" + i10).toString());
                    }
                    int i14 = i10 - i9;
                    int i15 = c3161i.f11330a;
                    if (i14 > i15) {
                        throw new IllegalArgumentException(AbstractC0203L.m509j(i14, i15, "Expected range (", ") to be ≤ viewportSize=").toString());
                    }
                    float f8 = i9;
                    float f9 = c3161i.f11331b;
                    Object obj2 = C0900B.f3255a;
                    if (f8 < f9 || i10 > i15 + f9) {
                        Object m5537b = c3161i.m5537b((f8 < f9 ? i9 : i10 - i15) - f9, c3155c);
                        if (m5537b != enumC2975a) {
                            m5537b = obj2;
                        }
                        if (m5537b == enumC2975a) {
                            obj2 = m5537b;
                        }
                    }
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i12 = c3155c.f11308t;
                        i11 = c3155c.f11307s;
                        c6455j = c3155c.f11306r;
                        scrollCaptureSession2 = AbstractC0382t.m908l(c3155c.f11305q);
                        scrollCaptureCallbackC3158f2 = c3155c.f11304p;
                        AbstractC4759u.m7881Y(obj);
                        C3161i c3161i2 = scrollCaptureCallbackC3158f2.f11324e;
                        m6301E = AbstractC3487a.m6301E(i11 - AbstractC5779a.m9570M(c3161i2.f11331b), 0, c3161i2.f11330a);
                        C3161i c3161i3 = scrollCaptureCallbackC3158f2.f11324e;
                        m6301E2 = AbstractC3487a.m6301E(i12 - AbstractC5779a.m9570M(c3161i3.f11331b), 0, c3161i3.f11330a);
                        int i16 = c6455j.f25994a;
                        if (m6301E != m6301E2) {
                            return C6455j.f25993e;
                        }
                        AbstractC1383g0 m5617c = scrollCaptureCallbackC3158f2.f11320a.m5617c();
                        if (m5617c == null) {
                            throw new IllegalStateException("Could not find coordinator for semantics node.");
                        }
                        surface = scrollCaptureSession2.getSurface();
                        lockHardwareCanvas = surface.lockHardwareCanvas();
                        try {
                            unused = BlendMode.CLEAR;
                            lockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
                            C10524d m17020a = AbstractC10526e.m17020a(lockHardwareCanvas);
                            m17020a.mo17008j(-i16, -m6301E);
                            m5617c.m3024C0(m17020a, null);
                            surface3 = scrollCaptureSession2.getSurface();
                            surface3.unlockCanvasAndPost(lockHardwareCanvas);
                            int m9570M = AbstractC5779a.m9570M(scrollCaptureCallbackC3158f2.f11324e.f11331b);
                            return new C6455j(i16, m6301E + m9570M, c6455j.f25996c, m6301E2 + m9570M);
                        } catch (Throwable th) {
                            surface2 = scrollCaptureSession2.getSurface();
                            surface2.unlockCanvasAndPost(lockHardwareCanvas);
                            throw th;
                        }
                    }
                    int i17 = c3155c.f11308t;
                    int i18 = c3155c.f11307s;
                    c6455j = c3155c.f11306r;
                    ScrollCaptureSession m908l = AbstractC0382t.m908l(c3155c.f11305q);
                    ScrollCaptureCallbackC3158f scrollCaptureCallbackC3158f3 = c3155c.f11304p;
                    AbstractC4759u.m7881Y(obj);
                    i10 = i17;
                    i9 = i18;
                    scrollCaptureSession = m908l;
                    scrollCaptureCallbackC3158f = scrollCaptureCallbackC3158f3;
                }
                c3156d = C3156d.f11312o;
                c3155c.f11304p = scrollCaptureCallbackC3158f;
                c3155c.f11305q = scrollCaptureSession;
                c3155c.f11306r = c6455j;
                c3155c.f11307s = i9;
                c3155c.f11308t = i10;
                c3155c.f11311w = 2;
                interfaceC2723j = c3155c.f11112n;
                AbstractC5444k.m9025e(interfaceC2723j);
                if (AbstractC5157r.m8557L(interfaceC2723j).mo3548O(c3156d, c3155c) != enumC2975a) {
                    scrollCaptureCallbackC3158f2 = scrollCaptureCallbackC3158f;
                    scrollCaptureSession2 = scrollCaptureSession;
                    i11 = i9;
                    i12 = i10;
                    C3161i c3161i22 = scrollCaptureCallbackC3158f2.f11324e;
                    m6301E = AbstractC3487a.m6301E(i11 - AbstractC5779a.m9570M(c3161i22.f11331b), 0, c3161i22.f11330a);
                    C3161i c3161i32 = scrollCaptureCallbackC3158f2.f11324e;
                    m6301E2 = AbstractC3487a.m6301E(i12 - AbstractC5779a.m9570M(c3161i32.f11331b), 0, c3161i32.f11330a);
                    int i162 = c6455j.f25994a;
                    if (m6301E != m6301E2) {
                    }
                }
                return enumC2975a;
            }
        }
        c3155c = new C3155c(scrollCaptureCallbackC3158f, abstractC3097c);
        Object obj3 = c3155c.f11309u;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c3155c.f11311w;
        if (i8 != 0) {
        }
        c3156d = C3156d.f11312o;
        c3155c.f11304p = scrollCaptureCallbackC3158f;
        c3155c.f11305q = scrollCaptureSession;
        c3155c.f11306r = c6455j;
        c3155c.f11307s = i9;
        c3155c.f11308t = i10;
        c3155c.f11311w = 2;
        interfaceC2723j = c3155c.f11112n;
        AbstractC5444k.m9025e(interfaceC2723j);
        if (AbstractC5157r.m8557L(interfaceC2723j).mo3548O(c3156d, c3155c) != enumC2975a) {
        }
        return enumC2975a;
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        AbstractC7635F.m13243x(this.f11323d, C7628B0.f31440n, null, new C3153a(this, runnable, null), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        C7636F0 m13243x = AbstractC7635F.m13243x(this.f11323d, null, null, new C3154b(this, scrollCaptureSession, rect, consumer, null), 3);
        m13243x.mo13205q(new C0208P(15, cancellationSignal));
        cancellationSignal.setOnCancelListener(new C2766s(1, m13243x));
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.m14499q(AbstractC6577C.m11703P(this.f11321b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f11324e.f11331b = 0.0f;
        C3163k c3163k = this.f11322c;
        c3163k.f11333a.setValue(Boolean.TRUE);
        runnable.run();
    }
}

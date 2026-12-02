package p385s0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.os.Looper;
import android.view.Surface;
import com.google.android.gms.internal.cast.AbstractC6569A;
import java.lang.reflect.Method;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p293h7.C7691l;
import p333m0.AbstractC10102f;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10526e;
import p359p0.C10548x;

/* renamed from: s0.e */
/* loaded from: classes3.dex */
public final class C10851e implements InterfaceC10859m {

    /* renamed from: b */
    public static final /* synthetic */ C10851e f46153b = new C10851e(0);

    /* renamed from: c */
    public static final C10851e f46154c = new C10851e(1);

    /* renamed from: d */
    public static final C10851e f46155d = new C10851e(2);

    /* renamed from: e */
    public static final C10851e f46156e = new C10851e(3);

    /* renamed from: f */
    public static Method f46157f;

    /* renamed from: g */
    public static boolean f46158g;

    /* renamed from: a */
    public final /* synthetic */ int f46159a;

    public /* synthetic */ C10851e(int i8) {
        this.f46159a = i8;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003d  */
    @Override // p385s0.InterfaceC10859m
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo17481a(C10849c c10849c, InterfaceC2717d interfaceC2717d) {
        C10860n c10860n;
        int i8;
        ImageReader imageReader;
        Canvas lockCanvas;
        switch (this.f46159a) {
            case 1:
                long j8 = c10849c.f46148t;
                Bitmap createBitmap = Bitmap.createBitmap((int) (j8 >> 32), (int) (j8 & 4294967295L), Bitmap.Config.ARGB_8888);
                c10849c.m17473c(AbstractC10526e.m17020a(new Canvas(createBitmap)), null);
                return createBitmap;
            default:
                if (interfaceC2717d instanceof C10860n) {
                    c10860n = (C10860n) interfaceC2717d;
                    int i9 = c10860n.f46247s;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        c10860n.f46247s = i9 - Integer.MIN_VALUE;
                        Object obj = c10860n.f46245q;
                        Object obj2 = EnumC2975a.f10724m;
                        i8 = c10860n.f46247s;
                        if (i8 != 0) {
                            AbstractC4759u.m7881Y(obj);
                            long j9 = c10849c.f46148t;
                            Looper myLooper = Looper.myLooper();
                            if (myLooper == null) {
                                myLooper = Looper.getMainLooper();
                            }
                            ImageReader newInstance = ImageReader.newInstance((int) (j9 >> 32), (int) (j9 & 4294967295L), 1, 1);
                            try {
                                c10860n.f46244p = newInstance;
                                c10860n.f46247s = 1;
                                C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(c10860n));
                                c7691l.m13310u();
                                newInstance.setOnImageAvailableListener(new C10861o(c7691l), AbstractC10102f.m16049P(myLooper));
                                Surface surface = newInstance.getSurface();
                                C10851e c10851e = f46156e;
                                try {
                                    if (Build.VERSION.SDK_INT >= 23) {
                                        lockCanvas = C10869w.f46256a.m17553a(surface);
                                    } else {
                                        Method m17483c = c10851e.m17483c();
                                        if (m17483c != null) {
                                            Object invoke = m17483c.invoke(surface, null);
                                            AbstractC5444k.m9026f(invoke, "null cannot be cast to non-null type android.graphics.Canvas");
                                            lockCanvas = (Canvas) invoke;
                                        } else {
                                            lockCanvas = surface.lockCanvas(null);
                                        }
                                    }
                                    try {
                                        lockCanvas.drawColor(AbstractC10513V.m16884E(C10548x.f44714b), PorterDuff.Mode.CLEAR);
                                        c10849c.m17473c(AbstractC10526e.m17020a(lockCanvas), null);
                                        surface.unlockCanvasAndPost(lockCanvas);
                                        obj = c7691l.m13309t();
                                        if (obj != obj2) {
                                            imageReader = newInstance;
                                        }
                                        return obj2;
                                    } catch (Throwable th) {
                                        surface.unlockCanvasAndPost(lockCanvas);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    imageReader = newInstance;
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            if (i8 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            imageReader = c10860n.f46244p;
                            try {
                                AbstractC4759u.m7881Y(obj);
                            } catch (Throwable th4) {
                                th = th4;
                                try {
                                    throw th;
                                } catch (Throwable th5) {
                                    AbstractC3487a.m6359z(imageReader, th);
                                    throw th5;
                                }
                            }
                        }
                        obj2 = AbstractC6569A.m11624B((Image) obj);
                        AbstractC3487a.m6359z(imageReader, null);
                        return obj2;
                    }
                }
                c10860n = new C10860n(this, (AbstractC3097c) interfaceC2717d);
                Object obj3 = c10860n.f46245q;
                Object obj22 = EnumC2975a.f10724m;
                i8 = c10860n.f46247s;
                if (i8 != 0) {
                }
                obj22 = AbstractC6569A.m11624B((Image) obj3);
                AbstractC3487a.m6359z(imageReader, null);
                return obj22;
        }
    }

    /* renamed from: b */
    public boolean m17482b() {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 23) {
            return true;
        }
        return i8 == 22 && m17483c() != null;
    }

    /* renamed from: c */
    public Method m17483c() {
        Method method;
        synchronized (this) {
            method = null;
            try {
                Method method2 = f46157f;
                if (f46158g) {
                    method = method2;
                } else {
                    f46158g = true;
                    Method declaredMethod = Surface.class.getDeclaredMethod("lockHardwareCanvas", null);
                    declaredMethod.setAccessible(true);
                    f46157f = declaredMethod;
                    method = declaredMethod;
                }
            } catch (Throwable unused) {
                f46157f = null;
            }
        }
        return method;
    }
}

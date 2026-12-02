package p412v4;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import java.io.File;
import p100L4.C2792A;
import p136P7.C3565A;
import p152R6.AbstractC4000l;
import p310j4.C8931a;
import p310j4.C8938h;
import p333m0.AbstractC10102f;
import p389s4.C10879a;
import p389s4.C10886h;

/* renamed from: v4.j */
/* loaded from: classes3.dex */
public final class C11544j implements InterfaceC11541g {

    /* renamed from: a */
    public static final C11544j f49138a = new C11544j();

    /* renamed from: b */
    public static C8938h f49139b;

    @Override // p412v4.InterfaceC11541g
    /* renamed from: a */
    public boolean mo18817a(C10886h c10886h) {
        AbstractC10102f abstractC10102f = c10886h.f46293a;
        if ((abstractC10102f instanceof C10879a ? ((C10879a) abstractC10102f).f46281j : Integer.MAX_VALUE) <= 100) {
            return false;
        }
        AbstractC10102f abstractC10102f2 = c10886h.f46294b;
        return (abstractC10102f2 instanceof C10879a ? ((C10879a) abstractC10102f2).f46281j : Integer.MAX_VALUE) > 100;
    }

    @Override // p412v4.InterfaceC11541g
    /* renamed from: b */
    public boolean mo18818b() {
        boolean z8;
        synchronized (C11540f.f49127a) {
            try {
                int i8 = C11540f.f49129c;
                C11540f.f49129c = i8 + 1;
                if (i8 >= 30 || SystemClock.uptimeMillis() > C11540f.f49130d + 30000) {
                    C11540f.f49129c = 0;
                    C11540f.f49130d = SystemClock.uptimeMillis();
                    String[] list = C11540f.f49128b.list();
                    if (list == null) {
                        list = new String[0];
                    }
                    C11540f.f49131e = list.length < 800;
                }
                z8 = C11540f.f49131e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z8;
    }

    /* renamed from: c */
    public synchronized C8938h m18819c(Context context) {
        C8938h c8938h;
        try {
            c8938h = f49139b;
            if (c8938h == null) {
                C8931a c8931a = new C8931a();
                Bitmap.Config[] configArr = AbstractC11539e.f49124a;
                File cacheDir = context.getCacheDir();
                if (cacheDir == null) {
                    throw new IllegalStateException("cacheDir == null");
                }
                cacheDir.mkdirs();
                File m7149z0 = AbstractC4000l.m7149z0(cacheDir, "image_cache");
                String str = C3565A.f12929n;
                c8931a.f37423a = C2792A.m5112r(m7149z0);
                c8938h = c8931a.m14890a();
                f49139b = c8938h;
            }
        } catch (Throwable th) {
            throw th;
        }
        return c8938h;
    }
}

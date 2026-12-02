package p335m2;

import android.graphics.Bitmap;
import android.os.Looper;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.util.LinkedHashMap;
import java.util.Locale;
import org.chromium.net.UrlRequest;
import p008B.AbstractC0203L;
import p029D2.C0585z;
import p159S4.C4115U0;
import p189W0.C5179E;
import p270f2.AbstractC7128h;
import p300i5.C8213r2;
import p301i6.C8354n0;
import p317k2.C8991t;
import p379r2.C10754f;
import p395t2.C10983f;
import p396t3.AbstractServiceC11034O0;
import p396t3.C11053Y0;
import p396t3.C11122w;
import p411v3.C11478N;
import p411v3.C11495c0;
import p411v3.C11497d0;
import p411v3.C11499e0;
import p411v3.C11507i0;
import p411v3.C11515m0;
import p411v3.C11534z;
import p419w3.C11746e;
import p419w3.C11760s;
import p427x2.C11889c;
import p429x5.C11898h;
import p436y3.C12090b;
import p436y3.C12113y;
import p438y5.C12270g;
import p442z0.AbstractC12295c;

/* renamed from: m2.e */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC10124e implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f43344m;

    /* renamed from: n */
    public final /* synthetic */ Object f43345n;

    public /* synthetic */ RunnableC10124e(int i8, Object obj) {
        this.f43344m = i8;
        this.f43345n = obj;
    }

    /* renamed from: a */
    private final void m16210a() {
        synchronized (((AbstractServiceC11034O0) this.f43345n).f46905m) {
        }
    }

    /* renamed from: b */
    private final void m16211b() {
        C11507i0 c11507i0 = (C11507i0) ((C11053Y0) this.f43345n).f46982n;
        c11507i0.getClass();
        long j8 = c11507i0.f48925e;
        LinkedHashMap linkedHashMap = AbstractC7128h.f28685a;
        synchronized (AbstractC7128h.class) {
        }
        Locale locale = Locale.US;
        C11478N c11478n = new C11478N(7002, "Muxer error", new IllegalStateException(AbstractC0203L.m512m(j8, "Abort: no output sample written in the last ", " milliseconds. DebugTrace: \"Tracing disabled\"")));
        C11515m0 c11515m0 = c11507i0.f48940t;
        c11515m0.getClass();
        c11515m0.m18779d(c11478n);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f43344m) {
            case 0:
                C10125f c10125f = (C10125f) this.f43345n;
                if (c10125f.f43348o) {
                    return;
                }
                InterfaceC10129j interfaceC10129j = c10125f.f43347n;
                if (interfaceC10129j != null) {
                    interfaceC10129j.mo16198e(c10125f.f43346m);
                }
                c10125f.f43349p.f43371y.remove(c10125f);
                c10125f.f43348o = true;
                return;
            case 1:
                ((C10121b) this.f43345n).mo16198e(null);
                return;
            case 2:
                ((C5179E) this.f43345n).m8668w();
                return;
            case 3:
                C10754f c10754f = (C10754f) this.f43345n;
                synchronized (c10754f.f45732a) {
                    try {
                        if (c10754f.f45744m) {
                            return;
                        }
                        long j8 = c10754f.f45743l - 1;
                        c10754f.f45743l = j8;
                        if (j8 > 0) {
                            return;
                        }
                        if (j8 < 0) {
                            c10754f.m17250b(new IllegalStateException());
                            return;
                        } else {
                            c10754f.m17249a();
                            return;
                        }
                    } finally {
                    }
                }
            case 4:
                View view = (View) this.f43345n;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case 5:
                C10983f c10983f = (C10983f) this.f43345n;
                C0585z c0585z = c10983f.f46666j;
                c0585z.getClass();
                c0585z.m1440g(c10983f);
                return;
            case 6:
                ((C8213r2) this.f43345n).m13792a();
                return;
            case 7:
                ((C11122w) this.f43345n).m18387X0();
                return;
            case 8:
                m16210a();
                return;
            case 9:
                ((C4115U0) this.f43345n).mo7301a();
                return;
            case 10:
                ((C11499e0) this.f43345n).m18749j(Bitmap.createBitmap(new int[]{-16777216}, 1, 1, Bitmap.Config.ARGB_8888));
                return;
            case 11:
                ((C11495c0) this.f43345n).m18747b();
                return;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C11497d0 c11497d0 = (C11497d0) this.f43345n;
                c11497d0.getClass();
                try {
                    if (c11497d0.f48842d.f48851G) {
                        return;
                    }
                    c11497d0.f48842d.m18748f();
                    c11497d0.f48841c += c11497d0.f48842d.f48853I;
                    c11497d0.f48842d.f48868y.mo4582a();
                    C11499e0 c11499e0 = c11497d0.f48842d;
                    c11499e0.f48866w = false;
                    int i8 = c11499e0.f48867x + 1;
                    c11499e0.f48867x = i8;
                    C8354n0 c8354n0 = c11499e0.f48856m;
                    if (i8 == c8354n0.f35982p) {
                        c11499e0.f48867x = 0;
                        c11499e0.f48847C++;
                    }
                    C11534z c11534z = (C11534z) c8354n0.get(c11499e0.f48867x);
                    C11499e0 c11499e02 = c11497d0.f48842d;
                    C8991t c8991t = c11499e02.f48857n;
                    Looper myLooper = Looper.myLooper();
                    myLooper.getClass();
                    C11499e0 c11499e03 = c11497d0.f48842d;
                    c11499e02.f48868y = c8991t.mo322u(c11534z, myLooper, c11499e03, c11499e03.f48858o);
                    c11497d0.f48842d.f48868y.start();
                    return;
                } catch (RuntimeException e3) {
                    c11497d0.f48842d.mo10100i(C11478N.m18732a(1000, e3));
                    return;
                }
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                m16211b();
                return;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                ((C11746e) this.f43345n).m18963d(false);
                return;
            case AbstractC12295c.f51960e /* 15 */:
                ((C11760s) this.f43345n).m18994s();
                return;
            case 16:
                ((C11889c) this.f43345n).m19067z();
                return;
            case 17:
                C11898h c11898h = (C11898h) this.f43345n;
                c11898h.getClass();
                ((C12270g) c11898h.f50300d).m19491l(new C11053Y0(10, c11898h));
                return;
            case 18:
                ((C12090b) this.f43345n).f51011n = -1;
                return;
            default:
                ((C12113y) this.f43345n).m19353b();
                return;
        }
    }

    public /* synthetic */ RunnableC10124e(C10983f c10983f, boolean z8) {
        this.f43344m = 5;
        this.f43345n = c10983f;
    }
}

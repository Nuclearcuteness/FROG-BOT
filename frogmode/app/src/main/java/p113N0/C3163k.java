package p113N0;

import android.graphics.Point;
import android.view.ScrollCaptureTarget;
import android.view.View;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.function.Consumer;
import p015B6.AbstractC0382t;
import p044F0.AbstractC1022e0;
import p044F0.InterfaceC1041r;
import p085J7.AbstractC1957d;
import p093K6.InterfaceC2723j;
import p121O0.C3229q;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p206Y.C5707d;
import p244c1.AbstractC6456k;
import p293h7.AbstractC7635F;
import p350o0.C10334d;
import p442z0.AbstractC12295c;

/* renamed from: N0.k */
/* loaded from: classes.dex */
public final class C3163k {

    /* renamed from: a */
    public final C5136g0 f11333a = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);

    /* renamed from: a */
    public final void m5538a(View view, C3229q c3229q, InterfaceC2723j interfaceC2723j, Consumer<ScrollCaptureTarget> consumer) {
        C5707d c5707d = new C5707d(new C3164l[16]);
        AbstractC1957d.m4049J(c3229q.m5629a(), 0, new C3162j(c5707d));
        c5707d.m9516p(AbstractC12295c.m19534k(C3156d.f11313p, C3156d.f11314q));
        C3164l c3164l = (C3164l) (c5707d.m9511k() ? null : c5707d.f22630m[c5707d.f22632o - 1]);
        if (c3164l == null) {
            return;
        }
        ScrollCaptureCallbackC3158f scrollCaptureCallbackC3158f = new ScrollCaptureCallbackC3158f(c3164l.m5540b(), c3164l.m5541c(), AbstractC7635F.m13221b(interfaceC2723j), this);
        InterfaceC1041r m5539a = c3164l.m5539a();
        C10334d mo2082A = AbstractC1022e0.m2128f(m5539a).mo2082A(m5539a, true);
        long m11113b = c3164l.m5541c().m11113b();
        ScrollCaptureTarget m909m = AbstractC0382t.m909m(view, AbstractC6577C.m11703P(AbstractC6456k.m11137u(mo2082A)), new Point((int) (m11113b >> 32), (int) (m11113b & 4294967295L)), scrollCaptureCallbackC3158f);
        m909m.setScrollBounds(AbstractC6577C.m11703P(c3164l.m5541c()));
        consumer.m14499q(m909m);
    }
}

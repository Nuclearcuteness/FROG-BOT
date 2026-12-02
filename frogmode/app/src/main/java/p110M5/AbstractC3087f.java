package p110M5;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.support.v4.media.session.C6062z;
import java.util.Collections;
import java.util.Set;
import p026D.C0478A;
import p083J5.InterfaceC1936h;
import p118N5.C3180C;
import p118N5.C3181a;
import p118N5.C3182b;
import p118N5.C3185e;
import p118N5.C3188h;
import p118N5.C3189i;
import p118N5.C3192l;
import p118N5.C3204x;
import p134P5.AbstractC3556s;
import p220Z5.HandlerC5847e;
import p283g6.C7516d;
import p384s.C10826f;
import p403u3.C11272S;

/* renamed from: M5.f */
/* loaded from: classes3.dex */
public abstract class AbstractC3087f {

    /* renamed from: a */
    public final Context f11100a;

    /* renamed from: b */
    public final String f11101b;

    /* renamed from: c */
    public final C11272S f11102c;

    /* renamed from: d */
    public final InterfaceC3083b f11103d;

    /* renamed from: e */
    public final C3182b f11104e;

    /* renamed from: f */
    public final Looper f11105f;

    /* renamed from: g */
    public final int f11106g;

    /* renamed from: h */
    public final C3181a f11107h;

    /* renamed from: i */
    public final C3185e f11108i;

    public AbstractC3087f(Context context, C11272S c11272s, InterfaceC3083b interfaceC3083b, C3086e c3086e) {
        AbstractC3556s.m6545f(context, "Null context is not permitted.");
        AbstractC3556s.m6545f(c11272s, "Api must not be null.");
        AbstractC3556s.m6545f(c3086e, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        AbstractC3556s.m6545f(applicationContext, "The provided context did not have an application context.");
        this.f11100a = applicationContext;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : null;
        this.f11101b = attributionTag;
        this.f11102c = c11272s;
        this.f11103d = interfaceC3083b;
        this.f11105f = c3086e.f11099b;
        this.f11104e = new C3182b(c11272s, interfaceC3083b, attributionTag);
        C3185e m5569f = C3185e.m5569f(applicationContext);
        this.f11108i = m5569f;
        this.f11106g = m5569f.f11519t.getAndIncrement();
        this.f11107h = c3086e.f11098a;
        HandlerC5847e handlerC5847e = m5569f.f11524y;
        handlerC5847e.sendMessage(handlerC5847e.obtainMessage(7, this));
    }

    /* renamed from: a */
    public final C6062z m5470a() {
        C6062z c6062z = new C6062z(12, false);
        Set set = Collections.EMPTY_SET;
        if (((C10826f) c6062z.f24121n) == null) {
            c6062z.f24121n = new C10826f(0);
        }
        ((C10826f) c6062z.f24121n).addAll(set);
        Context context = this.f11100a;
        c6062z.f24123p = context.getClass().getName();
        c6062z.f24122o = context.getPackageName();
        return c6062z;
    }

    /* renamed from: b */
    public final C3189i m5471b(InterfaceC1936h interfaceC1936h) {
        Looper looper = this.f11105f;
        AbstractC3556s.m6545f(interfaceC1936h, "Listener must not be null");
        AbstractC3556s.m6545f(looper, "Looper must not be null");
        C3189i c3189i = new C3189i();
        new HandlerC5847e(looper, 1);
        AbstractC3556s.m6542c("castDeviceControllerListenerKey");
        c3189i.f11527a = new C3188h(interfaceC1936h);
        return c3189i;
    }

    /* renamed from: c */
    public final C0478A m5472c(int i8, C3192l c3192l) {
        C7516d c7516d = new C7516d();
        C3185e c3185e = this.f11108i;
        c3185e.getClass();
        c3185e.m5573e(c7516d, c3192l.f11530c, this);
        C3204x c3204x = new C3204x(new C3180C(i8, c3192l, c7516d, this.f11107h), c3185e.f11520u.get(), this);
        HandlerC5847e handlerC5847e = c3185e.f11524y;
        handlerC5847e.sendMessage(handlerC5847e.obtainMessage(4, c3204x));
        return c7516d.f30983a;
    }
}

package p040E5;

import android.content.Context;
import android.os.Handler;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import p026D.C0478A;
import p049F5.C1092H;
import p083J5.AbstractC1938j;
import p083J5.C1930b;
import p083J5.InterfaceC1936h;
import p110M5.AbstractC3087f;
import p110M5.C3085d;
import p110M5.C3086e;
import p118N5.C3179B;
import p118N5.C3185e;
import p118N5.C3188h;
import p118N5.C3204x;
import p134P5.AbstractC3556s;
import p220Z5.HandlerC5847e;
import p283g6.C7516d;
import p403u3.C11272S;

/* renamed from: E5.H */
/* loaded from: classes3.dex */
public final class C0872H extends AbstractC3087f {

    /* renamed from: F */
    public static final C1930b f3077F = new C1930b("CastClient", null);

    /* renamed from: G */
    public static final C11272S f3078G = new C11272S("Cast.API_CXLESS", new C0868D(0), AbstractC1938j.f6978a);

    /* renamed from: A */
    public final HashMap f3079A;

    /* renamed from: B */
    public final HashMap f3080B;

    /* renamed from: C */
    public final C1092H f3081C;

    /* renamed from: D */
    public final List f3082D;

    /* renamed from: E */
    public int f3083E;

    /* renamed from: j */
    public final BinderC0871G f3084j;

    /* renamed from: k */
    public HandlerC5847e f3085k;

    /* renamed from: l */
    public boolean f3086l;

    /* renamed from: m */
    public boolean f3087m;

    /* renamed from: n */
    public C7516d f3088n;

    /* renamed from: o */
    public C7516d f3089o;

    /* renamed from: p */
    public final AtomicLong f3090p;

    /* renamed from: q */
    public final Object f3091q;

    /* renamed from: r */
    public final Object f3092r;

    /* renamed from: s */
    public C0876d f3093s;

    /* renamed from: t */
    public String f3094t;

    /* renamed from: u */
    public double f3095u;

    /* renamed from: v */
    public boolean f3096v;

    /* renamed from: w */
    public int f3097w;

    /* renamed from: x */
    public int f3098x;

    /* renamed from: y */
    public C0897y f3099y;

    /* renamed from: z */
    public final CastDevice f3100z;

    public C0872H(Context context, C0877e c0877e) {
        super(context, f3078G, c0877e, C3086e.f11097c);
        this.f3084j = new BinderC0871G(this);
        this.f3091q = new Object();
        this.f3092r = new Object();
        this.f3082D = Collections.synchronizedList(new ArrayList());
        this.f3081C = c0877e.f3137c;
        this.f3100z = c0877e.f3136b;
        this.f3079A = new HashMap();
        this.f3080B = new HashMap();
        this.f3090p = new AtomicLong(0L);
        this.f3083E = 1;
        m1961k();
    }

    /* renamed from: d */
    public static void m1953d(C0872H c0872h, long j8, int i8) {
        C7516d c7516d;
        synchronized (c0872h.f3079A) {
            HashMap hashMap = c0872h.f3079A;
            Long valueOf = Long.valueOf(j8);
            c7516d = (C7516d) hashMap.get(valueOf);
            c0872h.f3079A.remove(valueOf);
        }
        if (c7516d != null) {
            if (i8 == 0) {
                c7516d.m13036b(null);
            } else {
                c7516d.m13035a(new C3085d(new Status(i8, null, null, null)));
            }
        }
    }

    /* renamed from: e */
    public static void m1954e(C0872H c0872h, int i8) {
        synchronized (c0872h.f3092r) {
            try {
                C7516d c7516d = c0872h.f3089o;
                if (c7516d == null) {
                    return;
                }
                if (i8 == 0) {
                    c7516d.m13036b(new Status(0, null, null, null));
                } else {
                    c7516d.m13035a(new C3085d(new Status(i8, null, null, null)));
                }
                c0872h.f3089o = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: l */
    public static Handler m1955l(C0872H c0872h) {
        if (c0872h.f3085k == null) {
            c0872h.f3085k = new HandlerC5847e(c0872h.f11105f, 3);
        }
        return c0872h.f3085k;
    }

    /* renamed from: f */
    public final C0478A m1956f(InterfaceC1936h interfaceC1936h) {
        C3188h c3188h = m5471b(interfaceC1936h).f11527a;
        AbstractC3556s.m6545f(c3188h, "Key must not be null");
        C3185e c3185e = this.f11108i;
        c3185e.getClass();
        C7516d c7516d = new C7516d();
        c3185e.m5573e(c7516d, 8415, this);
        C3204x c3204x = new C3204x(new C3179B(c3188h, c7516d), c3185e.f11520u.get(), this);
        HandlerC5847e handlerC5847e = c3185e.f11524y;
        handlerC5847e.sendMessage(handlerC5847e.obtainMessage(13, c3204x));
        return c7516d.f30983a;
    }

    /* renamed from: g */
    public final void m1957g() {
        AbstractC3556s.m6546g("Not connected to device", m1960j());
    }

    /* renamed from: h */
    public final void m1958h() {
        f3077F.m3977b("removing all MessageReceivedCallbacks", new Object[0]);
        synchronized (this.f3080B) {
            this.f3080B.clear();
        }
    }

    /* renamed from: i */
    public final void m1959i(int i8) {
        synchronized (this.f3091q) {
            try {
                C7516d c7516d = this.f3088n;
                if (c7516d != null) {
                    c7516d.m13035a(new C3085d(new Status(i8, null, null, null)));
                }
                this.f3088n = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: j */
    public final boolean m1960j() {
        return this.f3083E == 2;
    }

    /* renamed from: k */
    public final void m1961k() {
        CastDevice castDevice = this.f3100z;
        if (castDevice.m11602c(2048) || !castDevice.m11602c(4) || castDevice.m11602c(1)) {
            return;
        }
        "Chromecast Audio".equals(castDevice.f26628q);
    }
}

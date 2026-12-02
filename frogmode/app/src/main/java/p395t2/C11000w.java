package p395t2;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import p003A2.C0070g0;
import p129P.AbstractC3489c;
import p172U1.C4656H;
import p172U1.C4662M;
import p199X1.AbstractC5617G;
import p225a2.C5889m;
import p236b2.C6319e;
import p236b2.C6320f;
import p236b2.C6327m;
import p236b2.C6336v;

/* renamed from: t2.w */
/* loaded from: classes3.dex */
public final class C11000w implements InterfaceC10997t {

    /* renamed from: a */
    public final Executor f46747a;

    /* renamed from: b */
    public final C5889m f46748b;

    /* renamed from: c */
    public final C6320f f46749c;

    /* renamed from: d */
    public final C6327m f46750d;

    /* renamed from: e */
    public C10988k f46751e;

    /* renamed from: f */
    public volatile C10999v f46752f;

    /* renamed from: g */
    public volatile boolean f46753g;

    public C11000w(C4662M c4662m, C6319e c6319e, Executor executor, long j8, long j9) {
        this.f46747a = executor;
        C4656H c4656h = c4662m.f18121b;
        c4656h.getClass();
        Map map = Collections.EMPTY_MAP;
        Uri uri = c4656h.f18070a;
        AbstractC3489c.m6428H(uri, "The uri must be set.");
        C5889m c5889m = new C5889m(uri, 0L, 1, null, map, j8, j9, c4656h.f18075f, 4);
        this.f46748b = c5889m;
        C6320f m10884b = c6319e.m10884b();
        this.f46749c = m10884b;
        this.f46750d = new C6327m(m10884b, c5889m, null, new C0070g0(24, this));
    }

    @Override // p395t2.InterfaceC10997t
    /* renamed from: a */
    public final void mo17899a(C10988k c10988k) {
        this.f46751e = c10988k;
        try {
            if (!this.f46753g) {
                this.f46752f = new C10999v(this);
                this.f46747a.execute(this.f46752f);
                try {
                    this.f46752f.get();
                } catch (ExecutionException e3) {
                    Throwable cause = e3.getCause();
                    cause.getClass();
                    if (cause instanceof IOException) {
                        throw ((IOException) cause);
                    }
                    String str = AbstractC5617G.f22445a;
                    throw cause;
                }
            }
        } finally {
            C10999v c10999v = this.f46752f;
            c10999v.getClass();
            c10999v.m9433a();
        }
    }

    @Override // p395t2.InterfaceC10997t
    public final void cancel() {
        this.f46753g = true;
        C10999v c10999v = this.f46752f;
        if (c10999v != null) {
            c10999v.cancel(true);
        }
    }

    @Override // p395t2.InterfaceC10997t
    public final void remove() {
        C6320f c6320f = this.f46749c;
        ((C6336v) c6320f.f25526m).m10927n(c6320f.f25530q.m10892a(this.f46748b));
    }
}

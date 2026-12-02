package p395t2;

import android.net.Uri;
import p003A2.C0105y;
import p037E2.InterfaceC0736r;
import p199X1.AbstractC5617G;
import p199X1.AbstractRunnableFutureC5643z;
import p225a2.C5872G;
import p225a2.C5887k;
import p225a2.C5889m;
import p236b2.C6320f;

/* renamed from: t2.x */
/* loaded from: classes3.dex */
public final class C11001x extends AbstractRunnableFutureC5643z {

    /* renamed from: t */
    public final /* synthetic */ C6320f f46754t;

    /* renamed from: u */
    public final /* synthetic */ C5889m f46755u;

    /* renamed from: v */
    public final /* synthetic */ AbstractC10977C f46756v;

    public C11001x(AbstractC10977C abstractC10977C, C6320f c6320f, C5889m c5889m) {
        this.f46756v = abstractC10977C;
        this.f46754t = c6320f;
        this.f46755u = c5889m;
    }

    @Override // p199X1.AbstractRunnableFutureC5643z
    /* renamed from: d */
    public final Object mo9435d() {
        InterfaceC0736r interfaceC0736r = this.f46756v.f46623d;
        C6320f c6320f = this.f46754t;
        C5872G c5872g = new C5872G(c6320f);
        C0105y.f406d.getAndIncrement();
        c5872g.f23124n = 0L;
        C5887k c5887k = new C5887k(c5872g, this.f46755u);
        try {
            c5887k.m9747b();
            Uri uri = c6320f.f25534u;
            uri.getClass();
            Object mo1600X = interfaceC0736r.mo1600X(uri, c5887k);
            AbstractC5617G.m9294g(c5887k);
            mo1600X.getClass();
            return (InterfaceC10998u) mo1600X;
        } catch (Throwable th) {
            AbstractC5617G.m9294g(c5887k);
            throw th;
        }
    }
}

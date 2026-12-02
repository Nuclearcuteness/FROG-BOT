package p090K3;

import android.content.Context;
import p001A0.C0020b;
import p035E.C0698o0;
import p041E6.C0916o;
import p041E6.C0925x;
import p081J3.InterfaceC1904c;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: K3.g */
/* loaded from: classes.dex */
public final class C1990g implements InterfaceC1904c, AutoCloseable {

    /* renamed from: m */
    public final Context f7187m;

    /* renamed from: n */
    public final String f7188n;

    /* renamed from: o */
    public final C0698o0 f7189o;

    /* renamed from: p */
    public final boolean f7190p;

    /* renamed from: q */
    public final boolean f7191q;

    /* renamed from: r */
    public final C0916o f7192r;

    /* renamed from: s */
    public boolean f7193s;

    public C1990g(Context context, String str, C0698o0 c0698o0, boolean z8, boolean z9) {
        AbstractC5444k.m9028h(c0698o0, "callback");
        this.f7187m = context;
        this.f7188n = str;
        this.f7189o = c0698o0;
        this.f7190p = z8;
        this.f7191q = z9;
        this.f7192r = AbstractC12295c.m19507B(new C0020b(14, this));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f7192r.f3276n != C0925x.f3290a) {
            ((C1989f) this.f7192r.getValue()).close();
        }
    }

    @Override // p081J3.InterfaceC1904c
    public final C1985b getWritableDatabase() {
        return ((C1989f) this.f7192r.getValue()).m4149b(true);
    }

    @Override // p081J3.InterfaceC1904c
    public final void setWriteAheadLoggingEnabled(boolean z8) {
        if (this.f7192r.f3276n != C0925x.f3290a) {
            C1989f c1989f = (C1989f) this.f7192r.getValue();
            AbstractC5444k.m9028h(c1989f, "sQLiteOpenHelper");
            c1989f.setWriteAheadLoggingEnabled(z8);
        }
        this.f7193s = z8;
    }
}

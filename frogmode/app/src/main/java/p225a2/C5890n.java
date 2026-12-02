package p225a2;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p304j$.util.Objects;

/* renamed from: a2.n */
/* loaded from: classes3.dex */
public final class C5890n implements InterfaceC5884h {

    /* renamed from: m */
    public final Context f23188m;

    /* renamed from: n */
    public final ArrayList f23189n;

    /* renamed from: o */
    public final InterfaceC5884h f23190o;

    /* renamed from: p */
    public C5896t f23191p;

    /* renamed from: q */
    public C5878b f23192q;

    /* renamed from: r */
    public C5881e f23193r;

    /* renamed from: s */
    public InterfaceC5884h f23194s;

    /* renamed from: t */
    public C5876K f23195t;

    /* renamed from: u */
    public C5882f f23196u;

    /* renamed from: v */
    public C5869D f23197v;

    /* renamed from: w */
    public InterfaceC5884h f23198w;

    public C5890n(Context context, InterfaceC5884h interfaceC5884h) {
        this.f23188m = context.getApplicationContext();
        interfaceC5884h.getClass();
        this.f23190o = interfaceC5884h;
        this.f23189n = new ArrayList();
    }

    /* renamed from: b */
    public static void m9754b(InterfaceC5884h interfaceC5884h, InterfaceC5874I interfaceC5874I) {
        if (interfaceC5884h != null) {
            interfaceC5884h.mo345s(interfaceC5874I);
        }
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: D */
    public final Uri mo342D() {
        InterfaceC5884h interfaceC5884h = this.f23198w;
        if (interfaceC5884h == null) {
            return null;
        }
        return interfaceC5884h.mo342D();
    }

    @Override // p172U1.InterfaceC4691i
    /* renamed from: N */
    public final int mo343N(byte[] bArr, int i8, int i9) {
        InterfaceC5884h interfaceC5884h = this.f23198w;
        interfaceC5884h.getClass();
        return interfaceC5884h.mo343N(bArr, i8, i9);
    }

    /* renamed from: a */
    public final void m9755a(InterfaceC5884h interfaceC5884h) {
        int i8 = 0;
        while (true) {
            ArrayList arrayList = this.f23189n;
            if (i8 >= arrayList.size()) {
                return;
            }
            interfaceC5884h.mo345s((InterfaceC5874I) arrayList.get(i8));
            i8++;
        }
    }

    @Override // p225a2.InterfaceC5884h
    public final void close() {
        InterfaceC5884h interfaceC5884h = this.f23198w;
        if (interfaceC5884h != null) {
            try {
                interfaceC5884h.close();
            } finally {
                this.f23198w = null;
            }
        }
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: r */
    public final Map mo344r() {
        InterfaceC5884h interfaceC5884h = this.f23198w;
        return interfaceC5884h == null ? Collections.EMPTY_MAP : interfaceC5884h.mo344r();
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: s */
    public final void mo345s(InterfaceC5874I interfaceC5874I) {
        interfaceC5874I.getClass();
        this.f23190o.mo345s(interfaceC5874I);
        this.f23189n.add(interfaceC5874I);
        m9754b(this.f23191p, interfaceC5874I);
        m9754b(this.f23192q, interfaceC5874I);
        m9754b(this.f23193r, interfaceC5874I);
        m9754b(this.f23194s, interfaceC5874I);
        m9754b(this.f23195t, interfaceC5874I);
        m9754b(this.f23196u, interfaceC5874I);
        m9754b(this.f23197v, interfaceC5874I);
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: w */
    public final long mo346w(C5889m c5889m) {
        AbstractC3489c.m6426F(this.f23198w == null);
        String scheme = c5889m.f23179a.getScheme();
        String str = AbstractC5617G.f22445a;
        Uri uri = c5889m.f23179a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.f23188m;
        if (isEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.f23191p == null) {
                    C5896t c5896t = new C5896t(false);
                    this.f23191p = c5896t;
                    m9755a(c5896t);
                }
                this.f23198w = this.f23191p;
            } else {
                if (this.f23192q == null) {
                    C5878b c5878b = new C5878b(context);
                    this.f23192q = c5878b;
                    m9755a(c5878b);
                }
                this.f23198w = this.f23192q;
            }
        } else if ("asset".equals(scheme)) {
            if (this.f23192q == null) {
                C5878b c5878b2 = new C5878b(context);
                this.f23192q = c5878b2;
                m9755a(c5878b2);
            }
            this.f23198w = this.f23192q;
        } else if ("content".equals(scheme)) {
            if (this.f23193r == null) {
                C5881e c5881e = new C5881e(context);
                this.f23193r = c5881e;
                m9755a(c5881e);
            }
            this.f23198w = this.f23193r;
        } else {
            boolean equals = "rtmp".equals(scheme);
            InterfaceC5884h interfaceC5884h = this.f23190o;
            if (equals) {
                if (this.f23194s == null) {
                    try {
                        InterfaceC5884h interfaceC5884h2 = (InterfaceC5884h) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.f23194s = interfaceC5884h2;
                        m9755a(interfaceC5884h2);
                    } catch (ClassNotFoundException unused) {
                        AbstractC5622e.m9364k("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e3) {
                        throw new RuntimeException("Error instantiating RTMP extension", e3);
                    }
                    if (this.f23194s == null) {
                        this.f23194s = interfaceC5884h;
                    }
                }
                this.f23198w = this.f23194s;
            } else if ("udp".equals(scheme)) {
                if (this.f23195t == null) {
                    C5876K c5876k = new C5876K(8000);
                    this.f23195t = c5876k;
                    m9755a(c5876k);
                }
                this.f23198w = this.f23195t;
            } else if ("data".equals(scheme)) {
                if (this.f23196u == null) {
                    C5882f c5882f = new C5882f(false);
                    this.f23196u = c5882f;
                    m9755a(c5882f);
                }
                this.f23198w = this.f23196u;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.f23197v == null) {
                    C5869D c5869d = new C5869D(context);
                    this.f23197v = c5869d;
                    m9755a(c5869d);
                }
                this.f23198w = this.f23197v;
            } else {
                this.f23198w = interfaceC5884h;
            }
        }
        return this.f23198w.mo346w(c5889m);
    }
}

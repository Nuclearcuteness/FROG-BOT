package p060G7;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Handler;
import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import p016B7.AbstractC0387c;
import p035E.C0698o0;
import p042E7.C0940m;
import p051F7.AbstractC1163f;
import p051F7.InterfaceC1162e;
import p068H7.C1497g;
import p125O4.C3424o0;
import p136P7.C3567C;
import p136P7.C3569E;
import p136P7.InterfaceC3573I;
import p136P7.InterfaceC3575K;
import p188W.C5144k0;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p227a4.C5911d;
import p395t2.C10989l;
import p418w2.C11723c;
import p418w2.C11725e;
import p442z0.AbstractC12295c;
import p449z7.C12470D;
import p449z7.C12475I;
import p449z7.C12476J;
import p449z7.C12503x;
import p449z7.C12505z;
import p449z7.EnumC12471E;

/* renamed from: G7.h */
/* loaded from: classes.dex */
public final class C1340h implements InterfaceC1162e {

    /* renamed from: a */
    public int f4618a;

    /* renamed from: b */
    public final Object f4619b;

    /* renamed from: c */
    public final Object f4620c;

    /* renamed from: d */
    public final Object f4621d;

    /* renamed from: e */
    public final Object f4622e;

    /* renamed from: f */
    public Object f4623f;

    /* renamed from: g */
    public Object f4624g;

    public C1340h(C12470D c12470d, C0940m c0940m, C3569E c3569e, C3567C c3567c) {
        AbstractC5444k.m9028h(c0940m, "connection");
        AbstractC5444k.m9028h(c3569e, "source");
        AbstractC5444k.m9028h(c3567c, "sink");
        this.f4619b = c12470d;
        this.f4620c = c0940m;
        this.f4621d = c3569e;
        this.f4622e = c3567c;
        this.f4623f = new C1333a(c3569e);
    }

    @Override // p051F7.InterfaceC1162e
    /* renamed from: a */
    public InterfaceC3575K mo2370a(C12476J c12476j) {
        if (!AbstractC1163f.m2378a(c12476j)) {
            return m2819j(0L);
        }
        if ("chunked".equalsIgnoreCase(C12476J.m19737c("Transfer-Encoding", c12476j))) {
            C12505z c12505z = (C12505z) c12476j.f52600m.f5254b;
            if (this.f4618a == 4) {
                this.f4618a = 5;
                return new C1336d(this, c12505z);
            }
            throw new IllegalStateException(("state: " + this.f4618a).toString());
        }
        long m942l = AbstractC0387c.m942l(c12476j);
        if (m942l != -1) {
            return m2819j(m942l);
        }
        if (this.f4618a == 4) {
            this.f4618a = 5;
            ((C0940m) this.f4620c).m2027l();
            return new C1339g(this);
        }
        throw new IllegalStateException(("state: " + this.f4618a).toString());
    }

    @Override // p051F7.InterfaceC1162e
    /* renamed from: b */
    public InterfaceC3573I mo2371b(C1497g c1497g, long j8) {
        AbstractC5444k.m9028h(c1497g, "request");
        if ("chunked".equalsIgnoreCase(((C12503x) c1497g.f5255c).m19768a("Transfer-Encoding"))) {
            if (this.f4618a == 1) {
                this.f4618a = 2;
                return new C1335c(this);
            }
            throw new IllegalStateException(("state: " + this.f4618a).toString());
        }
        if (j8 == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.f4618a == 1) {
            this.f4618a = 2;
            return new C1338f(this);
        }
        throw new IllegalStateException(("state: " + this.f4618a).toString());
    }

    @Override // p051F7.InterfaceC1162e
    /* renamed from: c */
    public long mo2372c(C12476J c12476j) {
        if (!AbstractC1163f.m2378a(c12476j)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(C12476J.m19737c("Transfer-Encoding", c12476j))) {
            return -1L;
        }
        return AbstractC0387c.m942l(c12476j);
    }

    @Override // p051F7.InterfaceC1162e
    public void cancel() {
        Socket socket = ((C0940m) this.f4620c).f3353c;
        if (socket != null) {
            AbstractC0387c.m935e(socket);
        }
    }

    @Override // p051F7.InterfaceC1162e
    /* renamed from: d */
    public void mo2373d() {
        ((C3567C) this.f4622e).flush();
    }

    @Override // p051F7.InterfaceC1162e
    /* renamed from: e */
    public void mo2374e() {
        ((C3567C) this.f4622e).flush();
    }

    @Override // p051F7.InterfaceC1162e
    /* renamed from: f */
    public void mo2375f(C1497g c1497g) {
        AbstractC5444k.m9028h(c1497g, "request");
        Proxy.Type type = ((C0940m) this.f4620c).f3352b.f52615b.type();
        AbstractC5444k.m9027g(type, "connection.route().proxy.type()");
        StringBuilder sb = new StringBuilder();
        sb.append((String) c1497g.f5256d);
        sb.append(' ');
        C12505z c12505z = (C12505z) c1497g.f5254b;
        if (c12505z.f52741j || type != Proxy.Type.HTTP) {
            String m19787b = c12505z.m19787b();
            String m19789d = c12505z.m19789d();
            if (m19789d != null) {
                m19787b = m19787b + '?' + m19789d;
            }
            sb.append(m19787b);
        } else {
            sb.append(c12505z);
        }
        sb.append(" HTTP/1.1");
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "StringBuilder().apply(builderAction).toString()");
        m2821l((C12503x) c1497g.f5255c, sb2);
    }

    @Override // p051F7.InterfaceC1162e
    /* renamed from: g */
    public C12475I mo2376g(boolean z8) {
        C1333a c1333a = (C1333a) this.f4623f;
        int i8 = this.f4618a;
        if (i8 != 1 && i8 != 2 && i8 != 3) {
            throw new IllegalStateException(("state: " + this.f4618a).toString());
        }
        try {
            String m6562B = c1333a.f4599a.m6562B(c1333a.f4600b);
            c1333a.f4600b -= m6562B.length();
            C0698o0 m19514I = AbstractC12295c.m19514I(m6562B);
            int i9 = m19514I.f2457n;
            C12475I c12475i = new C12475I();
            c12475i.f52588b = (EnumC12471E) m19514I.f2458o;
            c12475i.f52589c = i9;
            c12475i.f52590d = (String) m19514I.f2459p;
            C5144k0 c5144k0 = new C5144k0(4);
            while (true) {
                String m6562B2 = c1333a.f4599a.m6562B(c1333a.f4600b);
                c1333a.f4600b -= m6562B2.length();
                if (m6562B2.length() == 0) {
                    break;
                }
                c5144k0.m8399c(m6562B2);
            }
            c12475i.m19736c(c5144k0.m8404h());
            if (z8 && i9 == 100) {
                return null;
            }
            if (i9 == 100) {
                this.f4618a = 3;
                return c12475i;
            }
            if (102 > i9 || i9 >= 200) {
                this.f4618a = 4;
                return c12475i;
            }
            this.f4618a = 3;
            return c12475i;
        } catch (EOFException e3) {
            throw new IOException("unexpected end of stream on ".concat(((C0940m) this.f4620c).f3352b.f52614a.f52631h.m19795j()), e3);
        }
    }

    @Override // p051F7.InterfaceC1162e
    /* renamed from: h */
    public C0940m mo2377h() {
        return (C0940m) this.f4620c;
    }

    /* renamed from: i */
    public void m2818i() {
        int m18937a = ((C11723c) this.f4621d).m18937a((Context) this.f4619b);
        if (this.f4618a != m18937a) {
            this.f4618a = m18937a;
            ((C10989l) ((C3424o0) this.f4620c).f12383n).m17964b(this, m18937a);
        }
    }

    /* renamed from: j */
    public C1337e m2819j(long j8) {
        if (this.f4618a == 4) {
            this.f4618a = 5;
            return new C1337e(this, j8);
        }
        throw new IllegalStateException(("state: " + this.f4618a).toString());
    }

    /* renamed from: k */
    public int m2820k() {
        C11723c c11723c = (C11723c) this.f4621d;
        Context context = (Context) this.f4619b;
        this.f4618a = c11723c.m18937a(context);
        IntentFilter intentFilter = new IntentFilter();
        int i8 = c11723c.f49590m;
        if ((i8 & 1) != 0) {
            if (Build.VERSION.SDK_INT >= 24) {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                connectivityManager.getClass();
                C11725e c11725e = new C11725e(this);
                this.f4624g = c11725e;
                connectivityManager.registerDefaultNetworkCallback(c11725e);
            } else {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
        }
        if ((i8 & 8) != 0) {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        if ((i8 & 4) != 0) {
            if (Build.VERSION.SDK_INT >= 23) {
                intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
            } else {
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
            }
        }
        if ((i8 & 16) != 0) {
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        }
        C5911d c5911d = new C5911d(1, this);
        this.f4623f = c5911d;
        context.registerReceiver(c5911d, intentFilter, null, (Handler) this.f4622e);
        return this.f4618a;
    }

    /* renamed from: l */
    public void m2821l(C12503x c12503x, String str) {
        AbstractC5444k.m9028h(str, "requestLine");
        if (this.f4618a != 0) {
            throw new IllegalStateException(("state: " + this.f4618a).toString());
        }
        C3567C c3567c = (C3567C) this.f4622e;
        c3567c.mo6556K(str);
        c3567c.mo6556K("\r\n");
        int size = c12503x.size();
        for (int i8 = 0; i8 < size; i8++) {
            c3567c.mo6556K(c12503x.m19769h(i8));
            c3567c.mo6556K(": ");
            c3567c.mo6556K(c12503x.m19772l(i8));
            c3567c.mo6556K("\r\n");
        }
        c3567c.mo6556K("\r\n");
        this.f4618a = 1;
    }

    public C1340h(Context context, C3424o0 c3424o0, C11723c c11723c) {
        this.f4619b = context.getApplicationContext();
        this.f4620c = c3424o0;
        this.f4621d = c11723c;
        this.f4622e = AbstractC5617G.m9309o(null);
    }
}

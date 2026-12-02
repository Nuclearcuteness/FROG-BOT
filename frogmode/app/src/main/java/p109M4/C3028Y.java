package p109M4;

import android.os.SystemClock;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import p041E6.C0911j;
import p042E7.C0937j;
import p050F6.AbstractC1125G;
import p068H7.C1497g;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p304j$.util.concurrent.ConcurrentHashMap;
import p449z7.AbstractC12500u;
import p449z7.C12476J;
import p449z7.C12505z;

/* renamed from: M4.Y */
/* loaded from: classes.dex */
public final class C3028Y extends AbstractC12500u {

    /* renamed from: b */
    public final long f10912b;

    /* renamed from: c */
    public long f10913c;

    /* renamed from: d */
    public long f10914d;

    /* renamed from: f */
    public long f10916f;

    /* renamed from: h */
    public long f10918h;

    /* renamed from: e */
    public long f10915e = -1;

    /* renamed from: g */
    public long f10917g = -1;

    /* renamed from: i */
    public long f10919i = -1;

    /* renamed from: j */
    public long f10920j = -1;

    /* renamed from: k */
    public int f10921k = -1;

    /* renamed from: l */
    public String f10922l = "unknown";

    /* renamed from: m */
    public String f10923m = "unknown";

    /* renamed from: n */
    public long f10924n = -1;

    /* renamed from: o */
    public String f10925o = "unknown";

    /* renamed from: p */
    public String f10926p = "unknown";

    /* renamed from: q */
    public String f10927q = "none";

    /* renamed from: r */
    public String f10928r = "none";

    /* renamed from: s */
    public String f10929s = "none";

    /* renamed from: t */
    public volatile String f10930t = "queued";

    public C3028Y(long j8) {
        this.f10912b = j8;
    }

    /* renamed from: l */
    public static long m5316l(long j8) {
        if (j8 <= 0) {
            return -1L;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() - j8;
        if (elapsedRealtime < 0) {
            return 0L;
        }
        return elapsedRealtime;
    }

    @Override // p449z7.AbstractC12500u
    /* renamed from: a */
    public final void mo5317a(C0937j c0937j) {
        ConcurrentHashMap concurrentHashMap = AbstractC3027X.f10911a;
        AbstractC3027X.f10911a.remove(Long.valueOf(this.f10912b));
        m5328m("http.call.complete", null);
    }

    @Override // p449z7.AbstractC12500u
    /* renamed from: b */
    public final void mo5318b(C0937j c0937j, IOException iOException) {
        ConcurrentHashMap concurrentHashMap = AbstractC3027X.f10911a;
        AbstractC3027X.f10911a.remove(Long.valueOf(this.f10912b));
        m5328m((c0937j.f3331B || AbstractC7056w.m12384B0(iOException.getMessage(), "Canceled", true)) ? "http.call.canceled" : "http.call.failed", iOException);
    }

    @Override // p449z7.AbstractC12500u
    /* renamed from: c */
    public final void mo5319c(C0937j c0937j) {
        this.f10913c = SystemClock.elapsedRealtime();
        C1497g c1497g = c0937j.f3335n;
        this.f10925o = ((C12505z) c1497g.f5254b).f52735d;
        this.f10926p = (String) c1497g.f5256d;
        this.f10930t = "started";
        ConcurrentHashMap concurrentHashMap = AbstractC3027X.f10911a;
        AbstractC3027X.f10911a.put(Long.valueOf(this.f10912b), this);
        C3057n0.m5402f(C3057n0.f11008a, "network", "http.call.started", AbstractC1125G.m2226e0(new C0911j("callId", Long.valueOf(this.f10912b)), new C0911j("method", this.f10926p), new C0911j("host", this.f10925o)), 8);
    }

    @Override // p449z7.AbstractC12500u
    /* renamed from: d */
    public final void mo5320d(C0937j c0937j, InetSocketAddress inetSocketAddress, Proxy proxy) {
        AbstractC5444k.m9028h(c0937j, "call");
        AbstractC5444k.m9028h(inetSocketAddress, "inetSocketAddress");
        this.f10917g = m5316l(this.f10916f);
        this.f10930t = "connected";
    }

    @Override // p449z7.AbstractC12500u
    /* renamed from: e */
    public final void mo5321e(C0937j c0937j, InetSocketAddress inetSocketAddress, Proxy proxy) {
        AbstractC5444k.m9028h(c0937j, "call");
        AbstractC5444k.m9028h(inetSocketAddress, "inetSocketAddress");
        this.f10916f = SystemClock.elapsedRealtime();
        this.f10930t = "connect";
    }

    @Override // p449z7.AbstractC12500u
    /* renamed from: f */
    public final void mo5322f(C0937j c0937j, String str, List list) {
        AbstractC5444k.m9028h(c0937j, "call");
        this.f10915e = m5316l(this.f10914d);
        this.f10930t = "dns-done";
    }

    @Override // p449z7.AbstractC12500u
    /* renamed from: g */
    public final void mo5323g(C0937j c0937j, String str) {
        AbstractC5444k.m9028h(c0937j, "call");
        this.f10914d = SystemClock.elapsedRealtime();
        this.f10930t = "dns";
    }

    @Override // p449z7.AbstractC12500u
    /* renamed from: h */
    public final void mo5324h(C0937j c0937j, long j8) {
        AbstractC5444k.m9028h(c0937j, "call");
        this.f10924n = j8;
    }

    @Override // p449z7.AbstractC12500u
    /* renamed from: i */
    public final void mo5325i(C0937j c0937j, C12476J c12476j) {
        AbstractC5444k.m9028h(c0937j, "call");
        this.f10920j = m5316l(this.f10913c);
        this.f10930t = "headers";
        this.f10921k = c12476j.f52603p;
        this.f10922l = c12476j.f52601n.f52578m;
        String m19737c = C12476J.m19737c("Server-Timing", c12476j);
        this.f10927q = m19737c != null ? AbstractC7049p.m12332D1(240, m19737c) : "none";
        String m19737c2 = C12476J.m19737c("X-Anilili-Instance-Age", c12476j);
        this.f10928r = m19737c2 != null ? AbstractC7049p.m12332D1(40, m19737c2) : "none";
        String m19737c3 = C12476J.m19737c("X-Anilili-Cold-Start", c12476j);
        this.f10929s = m19737c3 != null ? AbstractC7049p.m12332D1(20, m19737c3) : "none";
        C12476J c12476j2 = c12476j.f52608u;
        this.f10923m = (c12476j2 == null || c12476j.f52607t == null) ? c12476j2 != null ? "hit" : "miss" : "conditional";
    }

    @Override // p449z7.AbstractC12500u
    /* renamed from: j */
    public final void mo5326j(C0937j c0937j) {
        AbstractC5444k.m9028h(c0937j, "call");
        this.f10919i = m5316l(this.f10918h);
        this.f10930t = "tls-done";
    }

    @Override // p449z7.AbstractC12500u
    /* renamed from: k */
    public final void mo5327k(C0937j c0937j) {
        AbstractC5444k.m9028h(c0937j, "call");
        this.f10918h = SystemClock.elapsedRealtime();
        this.f10930t = "tls";
    }

    /* renamed from: m */
    public final void m5328m(String str, IOException iOException) {
        String str2;
        String str3;
        String str4;
        C3057n0 c3057n0 = C3057n0.f11008a;
        C0911j c0911j = new C0911j("callId", Long.valueOf(this.f10912b));
        C0911j c0911j2 = new C0911j("method", this.f10926p);
        C0911j c0911j3 = new C0911j("host", this.f10925o);
        C0911j c0911j4 = new C0911j("totalMs", Long.valueOf(m5316l(this.f10913c)));
        C0911j c0911j5 = new C0911j("dnsMs", Long.valueOf(this.f10915e));
        C0911j c0911j6 = new C0911j("connectMs", Long.valueOf(this.f10917g));
        C0911j c0911j7 = new C0911j("tlsMs", Long.valueOf(this.f10919i));
        C0911j c0911j8 = new C0911j("timeToHeadersMs", Long.valueOf(this.f10920j));
        C0911j c0911j9 = new C0911j("status", Integer.valueOf(this.f10921k));
        C0911j c0911j10 = new C0911j("protocol", this.f10922l);
        C0911j c0911j11 = new C0911j("cache", this.f10923m);
        C0911j c0911j12 = new C0911j("responseBytes", Long.valueOf(this.f10924n));
        C0911j c0911j13 = new C0911j("serverTiming", this.f10927q);
        C0911j c0911j14 = new C0911j("serverInstanceAge", this.f10928r);
        C0911j c0911j15 = new C0911j("serverColdStart", this.f10929s);
        if (iOException != null) {
            str2 = iOException.getClass().getSimpleName();
            str3 = "none";
        } else {
            str2 = "none";
            str3 = str2;
        }
        C0911j c0911j16 = new C0911j("failureType", str2);
        if (iOException == null || (str4 = iOException.getMessage()) == null) {
            str4 = str3;
        }
        C3057n0.m5402f(c3057n0, "network", str, AbstractC1125G.m2226e0(c0911j, c0911j2, c0911j3, c0911j4, c0911j5, c0911j6, c0911j7, c0911j8, c0911j9, c0911j10, c0911j11, c0911j12, c0911j13, c0911j14, c0911j15, c0911j16, new C0911j("failureMessage", str4)), 8);
    }
}

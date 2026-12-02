package p125O4;

import android.net.Uri;
import android.support.v4.media.session.C6062z;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Map;
import p093K6.C2715b;
import p109M4.C3057n0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p225a2.C5889m;
import p225a2.InterfaceC5874I;
import p225a2.InterfaceC5884h;
import p254d2.C6823b;
import p304j$.util.concurrent.ConcurrentHashMap;
import p304j$.util.concurrent.ConcurrentMap$EL;

/* renamed from: O4.B2 */
/* loaded from: classes3.dex */
public final class C3257B2 implements InterfaceC5884h {

    /* renamed from: m */
    public final C6823b f11758m;

    /* renamed from: n */
    public final C6062z f11759n;

    public C3257B2(C6823b c6823b, C6062z c6062z) {
        AbstractC5444k.m9028h(c6062z, "cooldowns");
        this.f11758m = c6823b;
        this.f11759n = c6062z;
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: D */
    public final Uri mo342D() {
        return this.f11758m.mo342D();
    }

    @Override // p172U1.InterfaceC4691i
    /* renamed from: N */
    public final int mo343N(byte[] bArr, int i8, int i9) {
        AbstractC5444k.m9028h(bArr, "buffer");
        return this.f11758m.mo343N(bArr, i8, i9);
    }

    @Override // p225a2.InterfaceC5884h
    public final void close() {
        this.f11758m.close();
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: r */
    public final Map mo344r() {
        Map mo344r = this.f11758m.mo344r();
        AbstractC5444k.m9027g(mo344r, "getResponseHeaders(...)");
        return mo344r;
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: s */
    public final void mo345s(InterfaceC5874I interfaceC5874I) {
        AbstractC5444k.m9028h(interfaceC5874I, "transferListener");
        this.f11758m.mo345s(interfaceC5874I);
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: w */
    public final long mo346w(C5889m c5889m) {
        C6823b c6823b = this.f11758m;
        AbstractC5444k.m9028h(c5889m, "dataSpec");
        String host = c5889m.f23179a.getHost();
        if (host == null) {
            host = "";
        }
        C3253A2 c3253a2 = C3253A2.f11749u;
        C3261C2 c3261c2 = C3261C2.f11769u;
        C6062z c6062z = this.f11759n;
        AbstractC5444k.m9028h(c6062z, "cooldowns");
        int i8 = 0;
        while (true) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c6062z.f24123p;
            Long l8 = (Long) concurrentHashMap.get(host);
            InterfaceC5040a interfaceC5040a = (InterfaceC5040a) c6062z.f24121n;
            if (l8 != null) {
                long longValue = l8.longValue() - ((Number) interfaceC5040a.mo15a()).longValue();
                if (longValue <= 0) {
                    concurrentHashMap.remove(host);
                } else {
                    try {
                        ((InterfaceC5042c) c6062z.f24122o).mo350c(Long.valueOf(longValue));
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException("Cancelled while waiting out a rate limit");
                    }
                }
            }
            try {
                try {
                    c6823b.close();
                } finally {
                    return c6823b.mo346w(c5889m);
                }
                return c6823b.mo346w(c5889m);
            } catch (IOException e3) {
                C3269E2 c3269e2 = (C3269E2) c3253a2.mo350c(e3);
                if (c3269e2 != null && i8 < 4) {
                    long longValue2 = ((Number) c3261c2.mo15a()).longValue();
                    String str = c3269e2.f11795a;
                    long m5793X = AbstractC3265D2.m5793X(str, longValue2, i8);
                    ConcurrentMap$EL.merge(concurrentHashMap, host, Long.valueOf(((Number) interfaceC5040a.mo15a()).longValue() + m5793X), new C3284I1(new C2715b(1), 0));
                    i8++;
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    if (str == null) {
                        str = "none";
                    }
                    StringBuilder m8450u = AbstractC5147m.m8450u("Download rate-limited host=", i8, host, " attempt=", " waitMs=");
                    m8450u.append(m5793X);
                    m8450u.append(" retryAfter=");
                    m8450u.append(str);
                    c3057n0.m5415e(m8450u.toString());
                }
            }
        }
    }
}

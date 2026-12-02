package p091K4;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p015B6.C0367e;
import p041E6.C0913l;
import p048F4.C1084a;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1154w;
import p058G5.AbstractC1302e;
import p078J.C1799C0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p304j$.util.concurrent.ConcurrentHashMap;
import p449z7.InterfaceC12497r;

/* renamed from: K4.k4 */
/* loaded from: classes3.dex */
public final class C2494k4 implements InterfaceC12497r {

    /* renamed from: b */
    public final C2452h4 f9009b;

    /* renamed from: c */
    public final C1084a f9010c;

    /* renamed from: d */
    public final C0367e f9011d;

    /* renamed from: e */
    public final C1799C0 f9012e;

    /* renamed from: f */
    public final InterfaceC5040a f9013f;

    /* renamed from: g */
    public final InterfaceC5045f f9014g;

    /* renamed from: h */
    public final ConcurrentHashMap f9015h;

    /* renamed from: i */
    public final ConcurrentHashMap f9016i;

    public C2494k4(C2452h4 c2452h4, C1084a c1084a, C0367e c0367e, C1799C0 c1799c0, C2424f4 c2424f4, Map map) {
        C2480j4 c2480j4 = C2480j4.f8969u;
        this.f9009b = c2452h4;
        this.f9010c = c1084a;
        this.f9011d = c0367e;
        this.f9012e = c1799c0;
        this.f9013f = c2480j4;
        this.f9014g = c2424f4;
        this.f9015h = new ConcurrentHashMap(map);
        this.f9016i = new ConcurrentHashMap();
    }

    @Override // p449z7.InterfaceC12497r
    /* renamed from: a */
    public final List mo426a(String str) {
        AbstractC5444k.m9028h(str, "hostname");
        boolean m2704L = AbstractC1302e.m2704L(str);
        C2452h4 c2452h4 = this.f9009b;
        if (m2704L) {
            return c2452h4.mo426a(str);
        }
        ConcurrentHashMap concurrentHashMap = this.f9016i;
        Long l8 = (Long) concurrentHashMap.get(str);
        InterfaceC5040a interfaceC5040a = this.f9013f;
        if (l8 != null) {
            if (((Number) interfaceC5040a.mo15a()).longValue() < l8.longValue()) {
                throw new UnknownHostException(str.concat(": unresolvable (remembered)"));
            }
        }
        String str2 = (String) this.f9011d.mo15a();
        ConcurrentHashMap concurrentHashMap2 = this.f9015h;
        if (concurrentHashMap2.containsKey(str2)) {
            List m4714c = m4714c(str);
            return m4714c == null ? c2452h4.mo426a(str) : m4714c;
        }
        List list = null;
        try {
            list = c2452h4.mo426a(str);
            e = null;
        } catch (UnknownHostException e3) {
            e = e3;
        }
        if (list != null && !AbstractC1302e.m2706N(list)) {
            return list;
        }
        List m4714c2 = m4714c(str);
        if (m4714c2 != null && !AbstractC1302e.m2706N(m4714c2)) {
            String m8427F = list == null ? "no answer" : AbstractC5147m.m8427F("sinkhole ", ((InetAddress) AbstractC1147p.m2299K0(list)).getHostAddress());
            if (concurrentHashMap2.putIfAbsent(str2, interfaceC5040a.mo15a()) == null) {
                this.f9014g.mo360e(str2, str, m8427F);
            }
            return m4714c2;
        }
        if (list != null) {
            return list;
        }
        concurrentHashMap.put(str, Long.valueOf(((Number) interfaceC5040a.mo15a()).longValue() + 120000));
        if (e != null) {
            throw e;
        }
        throw new UnknownHostException(str);
    }

    /* renamed from: b */
    public final boolean m4713b(String str) {
        Object m7903z;
        List m4714c;
        AbstractC5444k.m9028h(str, "hostname");
        if (AbstractC1302e.m2704L(str)) {
            return false;
        }
        String str2 = (String) this.f9011d.mo15a();
        ConcurrentHashMap concurrentHashMap = this.f9015h;
        if (concurrentHashMap.containsKey(str2)) {
            return false;
        }
        try {
            m7903z = this.f9009b.mo426a(str);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        List list = (List) m7903z;
        if (list == null || (m4714c = m4714c(str)) == null || AbstractC1302e.m2706N(m4714c)) {
            return false;
        }
        Set m2337w1 = AbstractC1147p.m2337w1(m4714c);
        Set m2337w12 = AbstractC1147p.m2337w1(list);
        Set m2336v1 = AbstractC1147p.m2336v1(m2337w1);
        m2336v1.retainAll(AbstractC1154w.m2362w0(m2337w12));
        if (!m2336v1.isEmpty()) {
            return false;
        }
        String m8427F = AbstractC5147m.m8427F("certificate for another site at ", ((InetAddress) AbstractC1147p.m2299K0(list)).getHostAddress());
        if (concurrentHashMap.putIfAbsent(str2, this.f9013f.mo15a()) != null) {
            return true;
        }
        this.f9014g.mo360e(str2, str, m8427F);
        return true;
    }

    /* renamed from: c */
    public final List m4714c(String str) {
        Iterator it = ((List) this.f9010c.mo15a()).iterator();
        while (it.hasNext()) {
            try {
                List mo426a = ((InterfaceC12497r) it.next()).mo426a(str);
                if (mo426a.isEmpty()) {
                    return null;
                }
                return mo426a;
            } catch (UnknownHostException e3) {
                if (((Boolean) this.f9012e.mo350c(e3)).booleanValue()) {
                    break;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}

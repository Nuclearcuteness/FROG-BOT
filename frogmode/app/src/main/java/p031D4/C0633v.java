package p031D4;

import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import org.json.JSONObject;
import p005A4.C0158f;
import p016B7.C0385a;
import p034D7.C0643d;
import p041E6.C0900B;
import p041E6.C0913l;
import p042E7.C0937j;
import p050F6.AbstractC1147p;
import p068H7.C1497g;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p128O7.C3483h;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p247c4.C6494c;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7636F0;
import p293h7.C7640H0;
import p293h7.C7703r;
import p313j7.C8947e;
import p340m7.C10207e;
import p357o7.ExecutorC10362d;
import p449z7.C12469C;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12503x;
import p449z7.EnumC12471E;

/* renamed from: D4.v */
/* loaded from: classes3.dex */
public final class C0633v {

    /* renamed from: a */
    public final C12470D f2244a;

    /* renamed from: b */
    public final C10207e f2245b;

    /* renamed from: c */
    public final C8947e f2246c;

    /* renamed from: d */
    public volatile C3483h f2247d;

    /* renamed from: e */
    public volatile boolean f2248e;

    /* renamed from: f */
    public volatile boolean f2249f;

    /* renamed from: g */
    public C7636F0 f2250g;

    /* renamed from: h */
    public C7636F0 f2251h;

    /* renamed from: i */
    public Integer f2252i;

    /* renamed from: j */
    public boolean f2253j;

    /* renamed from: k */
    public C0158f f2254k;

    public C0633v(C12470D c12470d) {
        AbstractC5444k.m9028h(c12470d, "httpClient");
        this.f2244a = c12470d;
        ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
        C7640H0 m13223d = AbstractC7635F.m13223d();
        executorC10362d.getClass();
        this.f2245b = AbstractC7635F.m13221b(AbstractC4759u.m7874R(executorC10362d, m13223d));
        this.f2246c = AbstractC3488b.m6384a(Integer.MAX_VALUE, 6, null);
    }

    /* renamed from: a */
    public static final void m1486a(C0633v c0633v, String str, String str2, C7703r c7703r) {
        Object m7903z;
        c0633v.getClass();
        try {
            m7903z = new JSONObject(str);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        JSONObject jSONObject = (JSONObject) m7903z;
        if (jSONObject == null) {
            return;
        }
        if (!jSONObject.isNull("s")) {
            c0633v.f2252i = Integer.valueOf(jSONObject.optInt("s"));
        }
        int optInt = jSONObject.optInt("op", -1);
        if (optInt == 0) {
            if (AbstractC5444k.m9023c(jSONObject.optString("t"), "READY")) {
                c0633v.f2248e = true;
                C3057n0.m5402f(C3057n0.f11008a, "discord", "gateway.ready", null, 12);
                c7703r.m13344c0(C0900B.f3255a);
                return;
            }
            return;
        }
        if (optInt == 1) {
            c0633v.m1491f(true);
            return;
        }
        if (optInt != 7) {
            switch (optInt) {
                case 10:
                    JSONObject optJSONObject = jSONObject.optJSONObject("d");
                    if (optJSONObject != null) {
                        long optLong = optJSONObject.optLong("heartbeat_interval");
                        C7636F0 c7636f0 = c0633v.f2251h;
                        if (c7636f0 != null) {
                            c7636f0.mo13203c(null);
                        }
                        c0633v.f2253j = false;
                        c0633v.f2251h = AbstractC7635F.m13243x(c0633v.f2245b, null, null, new C0632u(optLong, c0633v, null), 3);
                        c0633v.m1490e(2, new JSONObject().put("token", "Bearer " + str2).put("capabilities", 69680).put("intents", 952897536).put("properties", new JSONObject().put("os", "Android").put("browser", "Frog Anime").put("device", "Android").put("browser_user_agent", "Frog Anime").put("browser_version", "1.0").put("client_version", "1.0").put("client_build_number", 1).put("native_build_number", 1).put("release_channel", "unknown")));
                        break;
                    }
                    break;
                case 11:
                    c0633v.f2253j = false;
                    break;
            }
            return;
        }
        c0633v.f2246c.mo14943s(new C0625n(4000, "server asked to reconnect"));
    }

    /* renamed from: b */
    public final void m1487b() {
        C3483h c3483h = this.f2247d;
        m1494i(true);
        if (c3483h != null) {
            try {
                c3483h.m6284b(1000, "client closed");
            } catch (Throwable th) {
                AbstractC4759u.m7903z(th);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m1488c(String str, AbstractC3097c abstractC3097c) {
        C0628q c0628q;
        int i8;
        try {
            if (abstractC3097c instanceof C0628q) {
                c0628q = (C0628q) abstractC3097c;
                int i9 = c0628q.f2231r;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c0628q.f2231r = i9 - Integer.MIN_VALUE;
                    Object obj = c0628q.f2229p;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c0628q.f2231r;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        if (this.f2247d != null) {
                            throw new IllegalStateException("Gateway already connected");
                        }
                        C7703r m13220a = AbstractC7635F.m13220a();
                        C12472F c12472f = new C12472F();
                        c12472f.m19719i("wss://gateway.discord.gg/?v=9&encoding=json");
                        C1497g m19712b = c12472f.m19712b();
                        C12470D c12470d = this.f2244a;
                        C0629r c0629r = new C0629r(this);
                        c12470d.getClass();
                        C3483h c3483h = new C3483h(C0643d.f2275h, m19712b, c0629r, new Random(), 0, c12470d.f52555M);
                        if (((C12503x) m19712b.f5255c).m19768a("Sec-WebSocket-Extensions") != null) {
                            c3483h.m6285c(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
                        } else {
                            C12469C m19709a = c12470d.m19709a();
                            m19709a.f52519e = new C0385a(0);
                            List list = C3483h.f12606w;
                            AbstractC5444k.m9028h(list, "protocols");
                            ArrayList m2334t1 = AbstractC1147p.m2334t1(list);
                            EnumC12471E enumC12471E = EnumC12471E.H2_PRIOR_KNOWLEDGE;
                            if (!m2334t1.contains(enumC12471E) && !m2334t1.contains(EnumC12471E.HTTP_1_1)) {
                                throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + m2334t1).toString());
                            }
                            if (m2334t1.contains(enumC12471E) && m2334t1.size() > 1) {
                                throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + m2334t1).toString());
                            }
                            if (m2334t1.contains(EnumC12471E.HTTP_1_0)) {
                                throw new IllegalArgumentException(("protocols must not contain http/1.0: " + m2334t1).toString());
                            }
                            if (m2334t1.contains(null)) {
                                throw new IllegalArgumentException("protocols must not contain null");
                            }
                            m2334t1.remove(EnumC12471E.SPDY_3);
                            if (!m2334t1.equals(m19709a.f52533s)) {
                                m19709a.f52514B = null;
                            }
                            List unmodifiableList = Collections.unmodifiableList(m2334t1);
                            AbstractC5444k.m9027g(unmodifiableList, "unmodifiableList(protocolsCopy)");
                            m19709a.f52533s = unmodifiableList;
                            C12470D c12470d2 = new C12470D(m19709a);
                            C12472F m3225k = m19712b.m3225k();
                            m3225k.m19715e("Upgrade", "websocket");
                            m3225k.m19715e("Connection", "Upgrade");
                            m3225k.m19715e("Sec-WebSocket-Key", c3483h.f12612f);
                            m3225k.m19715e("Sec-WebSocket-Version", "13");
                            m3225k.m19715e("Sec-WebSocket-Extensions", "permessage-deflate");
                            C1497g m19712b2 = m3225k.m19712b();
                            C0937j c0937j = new C0937j(c12470d2, m19712b2, true);
                            c3483h.f12613g = c0937j;
                            c0937j.m2009e(new C6494c(c3483h, m19712b2));
                        }
                        this.f2247d = c3483h;
                        this.f2250g = AbstractC7635F.m13243x(this.f2245b, null, null, new C0630s(this, str, m13220a, null), 3);
                        C0631t c0631t = new C0631t(m13220a, null);
                        c0628q.f2231r = 1;
                        if (AbstractC7635F.m13217I(20000L, c0631t, c0628q) == enumC2975a) {
                            return enumC2975a;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                    }
                    return C0900B.f3255a;
                }
            }
            if (i8 != 0) {
            }
            return C0900B.f3255a;
        } catch (Throwable th) {
            m1487b();
            throw th;
        }
        c0628q = new C0628q(this, abstractC3097c);
        Object obj2 = c0628q.f2229p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c0628q.f2231r;
    }

    /* renamed from: d */
    public final boolean m1489d() {
        return (!this.f2248e || this.f2249f || this.f2247d == null) ? false : true;
    }

    /* renamed from: e */
    public final boolean m1490e(int i8, Object obj) {
        Object m7903z;
        C3483h c3483h = this.f2247d;
        if (c3483h == null) {
            return false;
        }
        JSONObject put = new JSONObject().put("op", i8);
        if (obj == null) {
            put.put("d", JSONObject.NULL);
        } else if (obj instanceof JSONObject) {
            put.put("d", obj);
        } else {
            put.put("d", obj);
        }
        try {
            String jSONObject = put.toString();
            AbstractC5444k.m9027g(jSONObject, "toString(...)");
            m7903z = Boolean.valueOf(c3483h.m6291i(jSONObject));
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Object obj2 = Boolean.FALSE;
        if (m7903z instanceof C0913l) {
            m7903z = obj2;
        }
        return ((Boolean) m7903z).booleanValue();
    }

    /* renamed from: f */
    public final void m1491f(boolean z8) {
        if (!z8 && this.f2253j) {
            this.f2246c.mo14943s(new C0625n(4009, "heartbeat not acknowledged"));
        } else {
            this.f2253j = true;
            m1490e(1, this.f2252i);
        }
    }

    /* renamed from: g */
    public final boolean m1492g(JSONObject jSONObject) {
        AbstractC5444k.m9028h(jSONObject, "presence");
        if (m1489d()) {
            return m1490e(3, jSONObject);
        }
        return false;
    }

    /* renamed from: h */
    public final void m1493h(C0158f c0158f) {
        this.f2254k = c0158f;
    }

    /* renamed from: i */
    public final void m1494i(boolean z8) {
        this.f2249f = true;
        this.f2248e = false;
        this.f2247d = null;
        C7636F0 c7636f0 = this.f2251h;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        this.f2251h = null;
        if (z8) {
            C7636F0 c7636f02 = this.f2250g;
            if (c7636f02 != null) {
                c7636f02.mo13203c(null);
            }
            this.f2250g = null;
        }
    }
}

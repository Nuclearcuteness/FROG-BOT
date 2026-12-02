package p449z7;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import p016B7.AbstractC0387c;
import p050F6.C1119A;
import p068H7.C1497g;
import p188W.AbstractC5147m;
import p188W.C5144k0;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p266e7.AbstractC7056w;

/* renamed from: z7.F */
/* loaded from: classes.dex */
public final class C12472F {

    /* renamed from: a */
    public C12505z f52579a;

    /* renamed from: d */
    public AbstractC12474H f52582d;

    /* renamed from: e */
    public LinkedHashMap f52583e = new LinkedHashMap();

    /* renamed from: b */
    public String f52580b = "GET";

    /* renamed from: c */
    public C5144k0 f52581c = new C5144k0(4);

    /* renamed from: a */
    public final void m19711a(String str, String str2) {
        AbstractC5444k.m9028h(str2, "value");
        this.f52581c.m8398b(str, str2);
    }

    /* renamed from: b */
    public final C1497g m19712b() {
        Map unmodifiableMap;
        C12505z c12505z = this.f52579a;
        if (c12505z == null) {
            throw new IllegalStateException("url == null");
        }
        String str = this.f52580b;
        C12503x m8404h = this.f52581c.m8404h();
        AbstractC12474H abstractC12474H = this.f52582d;
        LinkedHashMap linkedHashMap = this.f52583e;
        byte[] bArr = AbstractC0387c.f1313a;
        AbstractC5444k.m9028h(linkedHashMap, "<this>");
        if (linkedHashMap.isEmpty()) {
            unmodifiableMap = C1119A.f3913m;
        } else {
            unmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            AbstractC5444k.m9027g(unmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        }
        return new C1497g(c12505z, str, m8404h, abstractC12474H, unmodifiableMap);
    }

    /* renamed from: c */
    public final void m19713c(C12487h c12487h) {
        AbstractC5444k.m9028h(c12487h, "cacheControl");
        String c12487h2 = c12487h.toString();
        if (c12487h2.length() == 0) {
            this.f52581c.m8416t("Cache-Control");
        } else {
            m19715e("Cache-Control", c12487h2);
        }
    }

    /* renamed from: d */
    public final void m19714d() {
        m19717g("GET", null);
    }

    /* renamed from: e */
    public final void m19715e(String str, String str2) {
        AbstractC5444k.m9028h(str, "name");
        AbstractC5444k.m9028h(str2, "value");
        this.f52581c.m8417u(str, str2);
    }

    /* renamed from: f */
    public final void m19716f(C12503x c12503x) {
        AbstractC5444k.m9028h(c12503x, "headers");
        this.f52581c = c12503x.m19770j();
    }

    /* renamed from: g */
    public final void m19717g(String str, AbstractC12474H abstractC12474H) {
        AbstractC5444k.m9028h(str, "method");
        if (str.length() <= 0) {
            throw new IllegalArgumentException("method.isEmpty() == true");
        }
        if (abstractC12474H == null) {
            if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT")) {
                throw new IllegalArgumentException(AbstractC5147m.m8443n("method ", str, " must have a request body.").toString());
            }
        } else if (!AbstractC5779a.m9567J(str)) {
            throw new IllegalArgumentException(AbstractC5147m.m8443n("method ", str, " must not have a request body.").toString());
        }
        this.f52580b = str;
        this.f52582d = abstractC12474H;
    }

    /* renamed from: h */
    public final void m19718h(Class cls, Object obj) {
        if (obj == null) {
            this.f52583e.remove(cls);
            return;
        }
        if (this.f52583e.isEmpty()) {
            this.f52583e = new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = this.f52583e;
        Object cast = cls.cast(obj);
        AbstractC5444k.m9025e(cast);
        linkedHashMap.put(cls, cast);
    }

    /* renamed from: i */
    public final void m19719i(String str) {
        AbstractC5444k.m9028h(str, "url");
        if (AbstractC7056w.m12391I0(str, "ws:", true)) {
            String substring = str.substring(3);
            AbstractC5444k.m9027g(substring, "this as java.lang.String).substring(startIndex)");
            str = "http:".concat(substring);
        } else if (AbstractC7056w.m12391I0(str, "wss:", true)) {
            String substring2 = str.substring(4);
            AbstractC5444k.m9027g(substring2, "this as java.lang.String).substring(startIndex)");
            str = "https:".concat(substring2);
        }
        AbstractC5444k.m9028h(str, "<this>");
        C12504y c12504y = new C12504y();
        c12504y.m19782i(null, str);
        this.f52579a = c12504y.m19777d();
    }
}

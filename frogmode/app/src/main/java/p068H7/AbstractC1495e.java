package p068H7;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import p136P7.C3591m;
import p195W6.AbstractC5444k;

/* renamed from: H7.e */
/* loaded from: classes.dex */
public abstract class AbstractC1495e {

    /* renamed from: a */
    public static final C1492b[] f5247a;

    /* renamed from: b */
    public static final Map f5248b;

    static {
        C1492b c1492b = new C1492b(C1492b.f5227i, "");
        C3591m c3591m = C1492b.f5224f;
        C1492b c1492b2 = new C1492b(c3591m, "GET");
        C1492b c1492b3 = new C1492b(c3591m, "POST");
        C3591m c3591m2 = C1492b.f5225g;
        C1492b c1492b4 = new C1492b(c3591m2, "/");
        C1492b c1492b5 = new C1492b(c3591m2, "/index.html");
        C3591m c3591m3 = C1492b.f5226h;
        C1492b c1492b6 = new C1492b(c3591m3, "http");
        C1492b c1492b7 = new C1492b(c3591m3, "https");
        C3591m c3591m4 = C1492b.f5223e;
        C1492b[] c1492bArr = {c1492b, c1492b2, c1492b3, c1492b4, c1492b5, c1492b6, c1492b7, new C1492b(c3591m4, "200"), new C1492b(c3591m4, "204"), new C1492b(c3591m4, "206"), new C1492b(c3591m4, "304"), new C1492b(c3591m4, "400"), new C1492b(c3591m4, "404"), new C1492b(c3591m4, "500"), new C1492b("accept-charset", ""), new C1492b("accept-encoding", "gzip, deflate"), new C1492b("accept-language", ""), new C1492b("accept-ranges", ""), new C1492b("accept", ""), new C1492b("access-control-allow-origin", ""), new C1492b("age", ""), new C1492b("allow", ""), new C1492b("authorization", ""), new C1492b("cache-control", ""), new C1492b("content-disposition", ""), new C1492b("content-encoding", ""), new C1492b("content-language", ""), new C1492b("content-length", ""), new C1492b("content-location", ""), new C1492b("content-range", ""), new C1492b("content-type", ""), new C1492b("cookie", ""), new C1492b("date", ""), new C1492b("etag", ""), new C1492b("expect", ""), new C1492b("expires", ""), new C1492b("from", ""), new C1492b("host", ""), new C1492b("if-match", ""), new C1492b("if-modified-since", ""), new C1492b("if-none-match", ""), new C1492b("if-range", ""), new C1492b("if-unmodified-since", ""), new C1492b("last-modified", ""), new C1492b("link", ""), new C1492b("location", ""), new C1492b("max-forwards", ""), new C1492b("proxy-authenticate", ""), new C1492b("proxy-authorization", ""), new C1492b("range", ""), new C1492b("referer", ""), new C1492b("refresh", ""), new C1492b("retry-after", ""), new C1492b("server", ""), new C1492b("set-cookie", ""), new C1492b("strict-transport-security", ""), new C1492b("transfer-encoding", ""), new C1492b("user-agent", ""), new C1492b("vary", ""), new C1492b("via", ""), new C1492b("www-authenticate", "")};
        f5247a = c1492bArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i8 = 0; i8 < 61; i8++) {
            if (!linkedHashMap.containsKey(c1492bArr[i8].f5228a)) {
                linkedHashMap.put(c1492bArr[i8].f5228a, Integer.valueOf(i8));
            }
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        AbstractC5444k.m9027g(unmodifiableMap, "unmodifiableMap(result)");
        f5248b = unmodifiableMap;
    }

    /* renamed from: a */
    public static void m3213a(C3591m c3591m) {
        AbstractC5444k.m9028h(c3591m, "name");
        int mo6594e = c3591m.mo6594e();
        for (int i8 = 0; i8 < mo6594e; i8++) {
            byte mo6598j = c3591m.mo6598j(i8);
            if (65 <= mo6598j && mo6598j < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(c3591m.m6679s()));
            }
        }
    }
}

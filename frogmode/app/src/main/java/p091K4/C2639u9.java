package p091K4;

import java.io.ByteArrayInputStream;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import p041E6.C0916o;
import p050F6.C1119A;
import p050F6.C1127I;
import p068H7.C1497g;
import p109M4.C3026W;
import p111M6.AbstractC3097c;
import p129P.AbstractC3488b;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.C7045l;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p449z7.AbstractC12477K;
import p449z7.C12469C;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: K4.u9 */
/* loaded from: classes3.dex */
public final class C2639u9 {

    /* renamed from: a */
    public static final C12470D f9460a;

    /* renamed from: b */
    public static final byte[] f9461b;

    /* renamed from: c */
    public static volatile String f9462c;

    static {
        C0916o c0916o = AbstractC2554o8.f9208a;
        C12469C m4783b = AbstractC2554o8.m4783b(new C12469C());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        m4783b.m19705a(20L, timeUnit);
        m4783b.m19706b(10L, timeUnit);
        m4783b.m19708d(20L, timeUnit);
        m4783b.f52519e = C3026W.f10909m;
        f9460a = new C12470D(m4783b);
        byte[] bytes = "miruro/catalog".getBytes(AbstractC7034a.f28353b);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        f9461b = bytes;
    }

    /* renamed from: a */
    public static final String m4881a(String str, String str2, Map map, long j8) {
        String str3;
        String str4 = str + "/api/" + str2;
        AbstractC5444k.m9028h(str4, "<this>");
        C12504y c12504y = new C12504y();
        c12504y.m19782i(null, str4);
        C12504y m19791f = c12504y.m19777d().m19791f();
        for (Map.Entry entry : map.entrySet()) {
            m19791f.m19776c((String) entry.getKey(), (String) entry.getValue());
        }
        C12505z m19777d = m19791f.m19777d();
        C12472F c12472f = new C12472F();
        c12472f.f52579a = m19777d;
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 10; K) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Mobile Safari/537.36");
        c12472f.m19715e("Referer", str + "/");
        c12472f.m19715e("Sec-Fetch-Site", "same-origin");
        c12472f.m19715e("Sec-Fetch-Mode", "cors");
        c12472f.m19715e("Sec-Fetch-Dest", "empty");
        c12472f.m19715e("Accept", "application/json, application/octet-stream;q=0.9, */*;q=0.8");
        C1497g m19712b = c12472f.m19712b();
        C12469C m19709a = f9460a.m19709a();
        m19709a.m19705a(j8, TimeUnit.MILLISECONDS);
        C12476J m2010f = new C12470D(m19709a).m19710b(m19712b).m2010f();
        try {
            String m19737c = C12476J.m19737c("Content-Type", m2010f);
            if (m19737c == null) {
                m19737c = "";
            }
            String obj = AbstractC7049p.m12333E1(AbstractC7049p.m12376y1(';', m19737c, m19737c)).toString();
            AbstractC12477K abstractC12477K = m2010f.f52606s;
            byte[] m19743c = abstractC12477K != null ? abstractC12477K.m19743c() : new byte[0];
            if (m2010f.m19739e()) {
                String m4882b = AbstractC5444k.m9023c(obj, "application/octet-stream") ? m4882b(m19743c) : new String(m19743c, AbstractC7034a.f28352a);
                m2010f.close();
                return m4882b;
            }
            String str5 = new String(m19743c, AbstractC7034a.f28352a);
            Pattern compile = Pattern.compile("\"detail\"\\s*:\\s*\"([^\"]*)\"");
            AbstractC5444k.m9027g(compile, "compile(...)");
            Matcher matcher = compile.matcher(str5);
            AbstractC5444k.m9027g(matcher, "matcher(...)");
            C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, str5);
            if (m6403k == null || (str3 = (String) ((C1127I) m6403k.m12317a()).get(1)) == null) {
                String m12332D1 = AbstractC7049p.m12332D1(120, str5);
                if (AbstractC7049p.m12354c1(m12332D1)) {
                    m12332D1 = "no body";
                }
                str3 = m12332D1;
            }
            throw new C2611s9(m2010f.f52603p, str3);
        } finally {
        }
    }

    /* renamed from: b */
    public static String m4882b(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        for (int i8 = 0; i8 < length; i8++) {
            byte b8 = bArr[i8];
            byte[] bArr3 = f9461b;
            bArr2[i8] = (byte) (b8 ^ bArr3[i8 % bArr3.length]);
        }
        GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr2));
        try {
            String str = new String(AbstractC5852a.m9651N(gZIPInputStream), AbstractC7034a.f28352a);
            gZIPInputStream.close();
            return str;
        } finally {
        }
    }

    /* renamed from: c */
    public static Object m4883c(String str, Map map, AbstractC3097c abstractC3097c, int i8) {
        if ((i8 & 2) != 0) {
            map = C1119A.f3913m;
        }
        return AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2625t9((i8 & 4) != 0 ? 25000L : 8000L, str, map, null), abstractC3097c);
    }
}

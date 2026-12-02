package p120N7;

import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import p008B.AbstractC0203L;
import p016B7.AbstractC0387c;
import p050F6.C1157z;
import p136P7.AbstractC3580b;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;

/* renamed from: N7.c */
/* loaded from: classes.dex */
public final class C3211c implements HostnameVerifier {

    /* renamed from: a */
    public static final C3211c f11577a = new C3211c();

    /* renamed from: a */
    public static List m5604a(X509Certificate x509Certificate, int i8) {
        Collection<List<?>> subjectAlternativeNames;
        Object obj;
        C1157z c1157z = C1157z.f3959m;
        try {
            subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
        } catch (CertificateParsingException unused) {
        }
        if (subjectAlternativeNames == null) {
            return c1157z;
        }
        ArrayList arrayList = new ArrayList();
        for (List<?> list : subjectAlternativeNames) {
            if (list != null && list.size() >= 2 && AbstractC5444k.m9023c(list.get(0), Integer.valueOf(i8)) && (obj = list.get(1)) != null) {
                arrayList.add((String) obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0134 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[LOOP:1: B:26:0x0076->B:56:?, LOOP_END, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m5605b(String str, X509Certificate x509Certificate) {
        boolean z8;
        int length;
        AbstractC5444k.m9028h(str, "host");
        byte[] bArr = AbstractC0387c.f1313a;
        if (AbstractC0387c.f1319g.m12325e(str)) {
            String m9580X = AbstractC5779a.m9580X(str);
            List m5604a = m5604a(x509Certificate, 7);
            if (!(m5604a instanceof Collection) || !m5604a.isEmpty()) {
                Iterator it = m5604a.iterator();
                while (it.hasNext()) {
                    if (AbstractC5444k.m9023c(m9580X, AbstractC5779a.m9580X((String) it.next()))) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (str.length() == ((int) AbstractC3580b.m6631i(str))) {
            Locale locale = Locale.US;
            str = AbstractC0203L.m516q(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)");
        }
        List<String> m5604a2 = m5604a(x509Certificate, 2);
        if (!(m5604a2 instanceof Collection) || !m5604a2.isEmpty()) {
            for (String str2 : m5604a2) {
                if (str.length() != 0 && !AbstractC7056w.m12391I0(str, ".", false) && !AbstractC7056w.m12383A0(str, "..", false) && str2 != null && str2.length() != 0 && !AbstractC7056w.m12391I0(str2, ".", false) && !AbstractC7056w.m12383A0(str2, "..", false)) {
                    String concat = !AbstractC7056w.m12383A0(str, ".", false) ? str.concat(".") : str;
                    if (!AbstractC7056w.m12383A0(str2, ".", false)) {
                        str2 = str2.concat(".");
                    }
                    if (str2.length() == ((int) AbstractC3580b.m6631i(str2))) {
                        Locale locale2 = Locale.US;
                        str2 = AbstractC0203L.m516q(locale2, "US", str2, locale2, "this as java.lang.String).toLowerCase(locale)");
                    }
                    if (!AbstractC7049p.m12340O0(str2, "*", false)) {
                        z8 = AbstractC5444k.m9023c(concat, str2);
                    } else if (AbstractC7056w.m12391I0(str2, "*.", false) && AbstractC7049p.m12351Z0(str2, '*', 1, 4) == -1 && concat.length() >= str2.length() && !"*.".equals(str2)) {
                        String substring = str2.substring(1);
                        AbstractC5444k.m9027g(substring, "this as java.lang.String).substring(startIndex)");
                        if (AbstractC7056w.m12383A0(concat, substring, false) && ((length = concat.length() - substring.length()) <= 0 || AbstractC7049p.m12357f1(concat, '.', length - 1, 4) == -1)) {
                            z8 = true;
                        }
                    }
                    if (!z8) {
                        return true;
                    }
                }
                z8 = false;
                if (!z8) {
                }
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        AbstractC5444k.m9028h(str, "host");
        AbstractC5444k.m9028h(sSLSession, "session");
        if (str.length() == ((int) AbstractC3580b.m6631i(str))) {
            try {
                Certificate certificate = sSLSession.getPeerCertificates()[0];
                AbstractC5444k.m9026f(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                return m5605b(str, (X509Certificate) certificate);
            } catch (SSLException unused) {
            }
        }
        return false;
    }
}

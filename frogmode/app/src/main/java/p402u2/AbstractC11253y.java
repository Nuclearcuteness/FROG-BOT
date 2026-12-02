package p402u2;

import android.net.Uri;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.chromium.net.UrlRequest;
import p038E3.C0767b;
import p129P.AbstractC3489c;
import p172U1.C4670V;
import p196W7.C5464C;
import p199X1.AbstractC5617G;
import p246c3.C6483m;
import p301i6.AbstractC8303B0;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8315N;
import p301i6.C8316O;
import p301i6.C8319S;
import p301i6.C8354n0;

/* renamed from: u2.y */
/* loaded from: classes3.dex */
public abstract class AbstractC11253y {

    /* renamed from: a */
    public static final Pattern f47865a = Pattern.compile("([A-Z_]+) (.*) RTSP/1\\.0");

    /* renamed from: b */
    public static final Pattern f47866b = Pattern.compile("RTSP/1\\.0 (\\d+) (.+)");

    /* renamed from: c */
    public static final Pattern f47867c = Pattern.compile("Content-Length:\\s?(\\d+)", 2);

    /* renamed from: d */
    public static final Pattern f47868d = Pattern.compile("([\\w$\\-_.+]+)(?:;\\s?timeout=(\\d+))?");

    /* renamed from: e */
    public static final Pattern f47869e = Pattern.compile("Digest realm=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\",\\s?(?:domain=\"(.+)\",\\s?)?nonce=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\"(?:,\\s?opaque=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\")?");

    /* renamed from: f */
    public static final Pattern f47870f = Pattern.compile("Basic realm=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\"");

    /* renamed from: g */
    public static final String f47871g = new String(new byte[]{10});

    /* renamed from: h */
    public static final String f47872h = new String(new byte[]{13, 10});

    /* renamed from: a */
    public static int m18465a(String str) {
        str.getClass();
        switch (str) {
            case "RECORD":
                return 8;
            case "TEARDOWN":
                return 12;
            case "GET_PARAMETER":
                return 3;
            case "OPTIONS":
                return 4;
            case "PLAY_NOTIFY":
                return 7;
            case "PLAY":
                return 6;
            case "REDIRECT":
                return 9;
            case "SET_PARAMETER":
                return 11;
            case "PAUSE":
                return 5;
            case "SETUP":
                return 10;
            case "ANNOUNCE":
                return 1;
            case "DESCRIBE":
                return 2;
            default:
                return 0;
        }
    }

    /* renamed from: b */
    public static C8354n0 m18466b(String str) {
        if (str == null) {
            C8316O c8316o = AbstractC8318Q.f35904n;
            return C8354n0.f35980q;
        }
        AbstractC8367u.m13979g(4, "initialCapacity");
        Object[] objArr = new Object[4];
        String str2 = AbstractC5617G.f22445a;
        int i8 = 0;
        for (String str3 : str.split(",\\s?", -1)) {
            int m18465a = m18465a(str3);
            if (m18465a != 0) {
                Integer valueOf = Integer.valueOf(m18465a);
                int i9 = i8 + 1;
                int m13903g = AbstractC8312K.m13903g(objArr.length, i9);
                if (m13903g > objArr.length) {
                    objArr = Arrays.copyOf(objArr, m13903g);
                }
                objArr[i8] = valueOf;
                i8 = i9;
            }
        }
        return AbstractC8318Q.m13920n(i8, objArr);
    }

    /* renamed from: c */
    public static C0767b m18467c(String str) {
        long parseInt;
        Matcher matcher = f47868d.matcher(str);
        if (!matcher.matches()) {
            throw C4670V.m7744b(str, null);
        }
        String group = matcher.group(1);
        group.getClass();
        if (matcher.group(2) != null) {
            try {
                parseInt = Integer.parseInt(r0) * 1000;
            } catch (NumberFormatException e3) {
                throw C4670V.m7744b(str, e3);
            }
        } else {
            parseInt = 60000;
        }
        return new C0767b(group, parseInt, 8);
    }

    /* renamed from: d */
    public static C5464C m18468d(Uri uri) {
        String userInfo = uri.getUserInfo();
        if (userInfo == null || !userInfo.contains(":")) {
            return null;
        }
        String str = AbstractC5617G.f22445a;
        String[] split = userInfo.split(":", 2);
        return new C5464C(split[0], split[1]);
    }

    /* renamed from: e */
    public static C6483m m18469e(String str) {
        Matcher matcher = f47869e.matcher(str);
        if (matcher.find()) {
            String group = matcher.group(1);
            group.getClass();
            String group2 = matcher.group(3);
            group2.getClass();
            String group3 = matcher.group(4);
            return new C6483m(2, group, group2, group3 != null ? group3 : "");
        }
        Matcher matcher2 = f47870f.matcher(str);
        if (matcher2.matches()) {
            String group4 = matcher2.group(1);
            group4.getClass();
            return new C6483m(1, group4, "", "");
        }
        throw C4670V.m7744b("Invalid WWW-Authenticate header " + str, null);
    }

    /* renamed from: f */
    public static C8354n0 m18470f(C11254z c11254z) {
        AbstractC3489c.m6489z(c11254z.f47875c.m18453b("CSeq") != null);
        C8315N c8315n = new C8315N(4);
        Object[] objArr = {m18471g(c11254z.f47874b), c11254z.f47873a, "RTSP/1.0"};
        String str = AbstractC5617G.f22445a;
        c8315n.m13904a(String.format(Locale.US, "%s %s %s", objArr));
        C8319S c8319s = c11254z.f47875c.f47802a;
        AbstractC8303B0 it = c8319s.f35905p.keySet().iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            AbstractC8318Q m13930d = c8319s.m13930d(str2);
            for (int i8 = 0; i8 < m13930d.size(); i8++) {
                c8315n.m13904a(String.format(Locale.US, "%s: %s", str2, m13930d.get(i8)));
            }
        }
        c8315n.m13904a("");
        c8315n.m13904a(c11254z.f47876d);
        return c8315n.m13918i();
    }

    /* renamed from: g */
    public static String m18471g(int i8) {
        switch (i8) {
            case 1:
                return "ANNOUNCE";
            case 2:
                return "DESCRIBE";
            case 3:
                return "GET_PARAMETER";
            case 4:
                return "OPTIONS";
            case 5:
                return "PAUSE";
            case 6:
                return "PLAY";
            case 7:
                return "PLAY_NOTIFY";
            case 8:
                return "RECORD";
            case 9:
                return "REDIRECT";
            case 10:
                return "SETUP";
            case 11:
                return "SET_PARAMETER";
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return "TEARDOWN";
            default:
                throw new IllegalStateException();
        }
    }
}

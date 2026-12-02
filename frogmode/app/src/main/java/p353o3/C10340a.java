package p353o3;

import java.util.regex.Pattern;
import p199X1.C5642y;

/* renamed from: o3.a */
/* loaded from: classes3.dex */
public final class C10340a {

    /* renamed from: c */
    public static final Pattern f44149c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* renamed from: d */
    public static final Pattern f44150d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* renamed from: a */
    public final C5642y f44151a = new C5642y();

    /* renamed from: b */
    public final StringBuilder f44152b = new StringBuilder();

    /* renamed from: a */
    public static String m16560a(C5642y c5642y, StringBuilder sb) {
        boolean z8 = false;
        sb.setLength(0);
        int i8 = c5642y.f22536b;
        int i9 = c5642y.f22537c;
        while (i8 < i9 && !z8) {
            char c6 = (char) c5642y.f22535a[i8];
            if ((c6 < 'A' || c6 > 'Z') && ((c6 < 'a' || c6 > 'z') && !((c6 >= '0' && c6 <= '9') || c6 == '#' || c6 == '-' || c6 == '.' || c6 == '_'))) {
                z8 = true;
            } else {
                i8++;
                sb.append(c6);
            }
        }
        c5642y.m9409O(i8 - c5642y.f22536b);
        return sb.toString();
    }

    /* renamed from: b */
    public static String m16561b(C5642y c5642y, StringBuilder sb) {
        m16562c(c5642y);
        if (c5642y.m9410a() == 0) {
            return null;
        }
        String m16560a = m16560a(c5642y, sb);
        if (!m16560a.isEmpty()) {
            return m16560a;
        }
        return "" + ((char) c5642y.m9396B());
    }

    /* renamed from: c */
    public static void m16562c(C5642y c5642y) {
        while (true) {
            for (boolean z8 = true; c5642y.m9410a() > 0 && z8; z8 = false) {
                int i8 = c5642y.f22536b;
                byte[] bArr = c5642y.f22535a;
                byte b8 = bArr[i8];
                char c6 = (char) b8;
                if (c6 == '\t' || c6 == '\n' || c6 == '\f' || c6 == '\r' || c6 == ' ') {
                    c5642y.m9409O(1);
                } else {
                    int i9 = c5642y.f22537c;
                    int i10 = i8 + 2;
                    if (i10 <= i9) {
                        int i11 = i8 + 1;
                        if (b8 == 47 && bArr[i11] == 42) {
                            while (true) {
                                int i12 = i10 + 1;
                                if (i12 >= i9) {
                                    break;
                                }
                                if (((char) bArr[i10]) == '*' && ((char) bArr[i12]) == '/') {
                                    i10 += 2;
                                    i9 = i10;
                                } else {
                                    i10 = i12;
                                }
                            }
                            c5642y.m9409O(i9 - c5642y.f22536b);
                        }
                    }
                }
            }
            return;
        }
    }
}

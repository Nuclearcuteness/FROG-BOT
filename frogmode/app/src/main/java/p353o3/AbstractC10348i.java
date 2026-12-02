package p353o3;

import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;
import p172U1.C4670V;
import p199X1.AbstractC5617G;
import p199X1.C5642y;

/* renamed from: o3.i */
/* loaded from: classes3.dex */
public abstract class AbstractC10348i {

    /* renamed from: a */
    public static final Pattern f44197a = Pattern.compile("^NOTE([ \t].*)?$");

    /* renamed from: a */
    public static boolean m16572a(C5642y c5642y) {
        c5642y.getClass();
        String m9421o = c5642y.m9421o(StandardCharsets.UTF_8);
        return m9421o != null && m9421o.startsWith("WEBVTT");
    }

    /* renamed from: b */
    public static float m16573b(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    /* renamed from: c */
    public static long m16574c(String str) {
        String str2 = AbstractC5617G.f22445a;
        String[] split = str.split("\\.", 2);
        long j8 = 0;
        for (String str3 : split[0].split(":", -1)) {
            j8 = (j8 * 60) + Long.parseLong(str3);
        }
        long j9 = j8 * 1000;
        if (split.length == 2) {
            String trim = split[1].trim();
            if (trim.length() != 3) {
                throw new IllegalArgumentException("Expected 3 decimal places, got: ".concat(trim));
            }
            j9 += Long.parseLong(trim);
        }
        return j9 * 1000;
    }

    /* renamed from: d */
    public static void m16575d(C5642y c5642y) {
        int i8 = c5642y.f22536b;
        if (m16572a(c5642y)) {
            return;
        }
        c5642y.m9408N(i8);
        throw C4670V.m7743a(null, "Expected WEBVTT. Got " + c5642y.m9421o(StandardCharsets.UTF_8));
    }
}

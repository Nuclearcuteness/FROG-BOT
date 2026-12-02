package p402u2;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p172U1.C4670V;
import p199X1.AbstractC5617G;

/* renamed from: u2.A */
/* loaded from: classes3.dex */
public final class C11222A {

    /* renamed from: c */
    public static final C11222A f47670c = new C11222A(0, -9223372036854775807L);

    /* renamed from: d */
    public static final Pattern f47671d = Pattern.compile("npt[:=]([.\\d]+|now)\\s?-\\s?([.\\d]+)?");

    /* renamed from: a */
    public final long f47672a;

    /* renamed from: b */
    public final long f47673b;

    public C11222A(long j8, long j9) {
        this.f47672a = j8;
        this.f47673b = j9;
    }

    /* renamed from: a */
    public static C11222A m18435a(String str) {
        long parseFloat;
        Matcher matcher = f47671d.matcher(str);
        boolean matches = matcher.matches();
        Pattern pattern = AbstractC11253y.f47865a;
        if (!matches) {
            throw C4670V.m7744b(str, null);
        }
        String group = matcher.group(1);
        if (group == null) {
            throw C4670V.m7744b(str, null);
        }
        String str2 = AbstractC5617G.f22445a;
        long parseFloat2 = group.equals("now") ? 0L : (long) (Float.parseFloat(group) * 1000.0f);
        String group2 = matcher.group(2);
        if (group2 != null) {
            try {
                parseFloat = (long) (Float.parseFloat(group2) * 1000.0f);
                if (parseFloat < parseFloat2) {
                    throw C4670V.m7744b(str, null);
                }
            } catch (NumberFormatException e3) {
                throw C4670V.m7744b(group2, e3);
            }
        } else {
            parseFloat = -9223372036854775807L;
        }
        return new C11222A(parseFloat2, parseFloat);
    }
}

package p309j3;

import android.graphics.PointF;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;

/* renamed from: j3.c */
/* loaded from: classes3.dex */
public final class C8929c {

    /* renamed from: a */
    public static final Pattern f37409a = Pattern.compile("\\{([^}]*)\\}");

    /* renamed from: b */
    public static final Pattern f37410b;

    /* renamed from: c */
    public static final Pattern f37411c;

    /* renamed from: d */
    public static final Pattern f37412d;

    static {
        String str = AbstractC5617G.f22445a;
        Locale locale = Locale.US;
        f37410b = Pattern.compile(String.format(locale, "\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        f37411c = Pattern.compile(String.format(locale, "\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        f37412d = Pattern.compile("\\\\an(\\d+)");
    }

    /* renamed from: a */
    public static PointF m14886a(String str) {
        String group;
        String group2;
        Matcher matcher = f37410b.matcher(str);
        Matcher matcher2 = f37411c.matcher(str);
        boolean find = matcher.find();
        boolean find2 = matcher2.find();
        if (find) {
            if (find2) {
                AbstractC5622e.m9360g("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
            }
            group = matcher.group(1);
            group2 = matcher.group(2);
        } else {
            if (!find2) {
                return null;
            }
            group = matcher2.group(1);
            group2 = matcher2.group(2);
        }
        group.getClass();
        float parseFloat = Float.parseFloat(group.trim());
        group2.getClass();
        return new PointF(parseFloat, Float.parseFloat(group2.trim()));
    }
}

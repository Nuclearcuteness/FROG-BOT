package p091K4;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p005A4.AbstractC0165m;
import p050F6.AbstractC1147p;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;

/* renamed from: K4.c6 */
/* loaded from: classes3.dex */
public final class C2384c6 {

    /* renamed from: a */
    public static final C2384c6 f8644a = new C2384c6();

    /* renamed from: b */
    public static final C7047n f8645b = new C7047n("https://[A-Za-z0-9.-]+/[A-Za-z0-9/_.-]+\\.m3u8");

    /* renamed from: c */
    public static final C7047n f8646c = new C7047n("https://hentaihaven\\.xxx/watch/([a-z0-9-]+)/?<");

    /* renamed from: a */
    public static Set m4579a(String str, String str2) {
        AbstractC5444k.m9028h(str, "html");
        AbstractC5444k.m9028h(str2, "slug");
        String quote = Pattern.quote(str2);
        String m378A = AbstractC0165m.m378A(quote, "quote(...)", "/watch/", quote, "/episode-(\\d+)");
        AbstractC5444k.m9028h(m378A, "pattern");
        Pattern compile = Pattern.compile(m378A);
        AbstractC5444k.m9027g(compile, "compile(...)");
        ArrayList arrayList = new ArrayList();
        Matcher matcher = compile.matcher(str);
        while (matcher.find()) {
            String group = matcher.group(1);
            Integer m12394L0 = group != null ? AbstractC7056w.m12394L0(group) : null;
            if (m12394L0 != null) {
                arrayList.add(m12394L0);
            }
        }
        return AbstractC1147p.m2337w1(arrayList);
    }

    /* renamed from: b */
    public static String m4580b(String str) {
        AbstractC5444k.m9028h(str, "html");
        C7045l m12323b = f8645b.m12323b(str, 0);
        if (m12323b == null) {
            return null;
        }
        String m12319c = m12323b.m12319c();
        if (AbstractC7049p.m12354c1(m12319c)) {
            return null;
        }
        return m12319c;
    }

    /* renamed from: c */
    public static List m4581c(String str) {
        AbstractC5444k.m9028h(str, "xml");
        ArrayList arrayList = new ArrayList();
        Matcher matcher = f8646c.f28388m.matcher(str);
        while (matcher.find()) {
            String group = matcher.group(1);
            if (group != null) {
                arrayList.add(group);
            }
        }
        return AbstractC1147p.m2295G0(arrayList);
    }
}

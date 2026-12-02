package p091K4;

import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p266e7.EnumC7048o;

/* renamed from: K4.k9 */
/* loaded from: classes.dex */
public abstract class AbstractC2499k9 {

    /* renamed from: a */
    public static final C7047n f9028a = new C7047n("^/anime/[a-f0-9]{32}/[a-f0-9]{32}/", EnumC7048o.f28389n);

    /* renamed from: a */
    public static final String m4720a(String str) {
        String m12364m1;
        int length;
        if (str == null) {
            return null;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        String obj = AbstractC7049p.m12333E1(lowerCase).toString();
        if (obj == null || 4 > (length = (m12364m1 = AbstractC7049p.m12364m1(obj, ".")).length()) || length >= 254 || !AbstractC7049p.m12341P0(m12364m1, '.') || !Character.isLetter(AbstractC7049p.m12355d1(m12364m1)) || AbstractC7056w.m12383A0(m12364m1, ".localhost", false) || AbstractC7056w.m12383A0(m12364m1, ".local", false) || AbstractC7056w.m12383A0(m12364m1, ".internal", false) || AbstractC7056w.m12383A0(m12364m1, ".test", false) || AbstractC7056w.m12383A0(m12364m1, ".invalid", false)) {
            return null;
        }
        Pattern compile = Pattern.compile("[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?");
        AbstractC5444k.m9027g(compile, "compile(...)");
        List<CharSequence> m12369r1 = AbstractC7049p.m12369r1(m12364m1, new char[]{'.'}, 0, 6);
        if (!(m12369r1 instanceof Collection) || !m12369r1.isEmpty()) {
            for (CharSequence charSequence : m12369r1) {
                AbstractC5444k.m9028h(charSequence, "input");
                if (!compile.matcher(charSequence).matches()) {
                    return null;
                }
            }
        }
        return m12364m1;
    }
}

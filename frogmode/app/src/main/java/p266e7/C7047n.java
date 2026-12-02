package p266e7;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p100L4.C2792A;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p259d7.C6892c;
import p264e5.C6971Q;
import p349o.AbstractC10303E;

/* renamed from: e7.n */
/* loaded from: classes.dex */
public final class C7047n implements Serializable {

    /* renamed from: m */
    public final Pattern f28388m;

    public C7047n(String str) {
        AbstractC5444k.m9028h(str, "pattern");
        Pattern compile = Pattern.compile(str);
        AbstractC5444k.m9027g(compile, "compile(...)");
        this.f28388m = compile;
    }

    /* renamed from: c */
    public static C6892c m12321c(C7047n c7047n, CharSequence charSequence) {
        c7047n.getClass();
        AbstractC5444k.m9028h(charSequence, "input");
        if (charSequence.length() >= 0) {
            return new C6892c(new C6971Q(c7047n, 4, charSequence), C7046m.f28387u);
        }
        StringBuilder m16470x = AbstractC10303E.m16470x("Start index out of bounds: ", 0, ", input length: ");
        m16470x.append(charSequence.length());
        throw new IndexOutOfBoundsException(m16470x.toString());
    }

    /* renamed from: a */
    public final boolean m12322a(CharSequence charSequence) {
        AbstractC5444k.m9028h(charSequence, "input");
        return this.f28388m.matcher(charSequence).find();
    }

    /* renamed from: b */
    public final C7045l m12323b(CharSequence charSequence, int i8) {
        AbstractC5444k.m9028h(charSequence, "input");
        Matcher matcher = this.f28388m.matcher(charSequence);
        AbstractC5444k.m9027g(matcher, "matcher(...)");
        return AbstractC3488b.m6403k(matcher, i8, charSequence);
    }

    /* renamed from: d */
    public final C7045l m12324d(String str) {
        AbstractC5444k.m9028h(str, "input");
        Matcher matcher = this.f28388m.matcher(str);
        AbstractC5444k.m9027g(matcher, "matcher(...)");
        if (matcher.matches()) {
            return new C7045l(matcher, str);
        }
        return null;
    }

    /* renamed from: e */
    public final boolean m12325e(CharSequence charSequence) {
        AbstractC5444k.m9028h(charSequence, "input");
        return this.f28388m.matcher(charSequence).matches();
    }

    /* renamed from: f */
    public final String m12326f(InterfaceC5042c interfaceC5042c, String str) {
        AbstractC5444k.m9028h(str, "input");
        int i8 = 0;
        C7045l m12323b = m12323b(str, 0);
        if (m12323b == null) {
            return str.toString();
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append((CharSequence) str, i8, m12323b.m12318b().f25935m);
            sb.append((CharSequence) interfaceC5042c.mo350c(m12323b));
            i8 = m12323b.m12318b().f25936n + 1;
            m12323b = m12323b.m12320d();
            if (i8 >= length) {
                break;
            }
        } while (m12323b != null);
        if (i8 < length) {
            sb.append((CharSequence) str, i8, length);
        }
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "toString(...)");
        return sb2;
    }

    /* renamed from: g */
    public final String m12327g(CharSequence charSequence, String str) {
        AbstractC5444k.m9028h(charSequence, "input");
        AbstractC5444k.m9028h(str, "replacement");
        String replaceAll = this.f28388m.matcher(charSequence).replaceAll(str);
        AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
        return replaceAll;
    }

    /* renamed from: h */
    public final List m12328h(CharSequence charSequence, int i8) {
        AbstractC5444k.m9028h(charSequence, "input");
        AbstractC7049p.m12367p1(i8);
        Matcher matcher = this.f28388m.matcher(charSequence);
        if (i8 == 1 || !matcher.find()) {
            return AbstractC4759u.m7871M(charSequence.toString());
        }
        int i9 = 10;
        if (i8 > 0 && i8 <= 10) {
            i9 = i8;
        }
        ArrayList arrayList = new ArrayList(i9);
        int i10 = i8 - 1;
        int i11 = 0;
        do {
            arrayList.add(charSequence.subSequence(i11, matcher.start()).toString());
            i11 = matcher.end();
            if (i10 >= 0 && arrayList.size() == i10) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(i11, charSequence.length()).toString());
        return arrayList;
    }

    public final String toString() {
        String pattern = this.f28388m.toString();
        AbstractC5444k.m9027g(pattern, "toString(...)");
        return pattern;
    }

    public C7047n(String str, EnumC7048o enumC7048o) {
        AbstractC5444k.m9028h(str, "pattern");
        Pattern compile = Pattern.compile(str, C2792A.m5099a(enumC7048o.f28393m));
        AbstractC5444k.m9027g(compile, "compile(...)");
        this.f28388m = compile;
    }

    public C7047n(String str, Set set) {
        AbstractC5444k.m9028h(str, "pattern");
        AbstractC5444k.m9028h(set, "options");
        Iterator it = set.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            i8 |= ((EnumC7048o) ((InterfaceC7037d) it.next())).f28393m;
        }
        Pattern compile = Pattern.compile(str, C2792A.m5099a(i8));
        AbstractC5444k.m9027g(compile, "compile(...)");
        this.f28388m = compile;
    }
}

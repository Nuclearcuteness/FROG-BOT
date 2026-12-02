package p449z7;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.regex.Pattern;
import p016B7.AbstractC0387c;
import p050F6.C1120B;
import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;
import p241b7.C6432d;
import p266e7.AbstractC7049p;

/* renamed from: z7.z */
/* loaded from: classes.dex */
public final class C12505z {

    /* renamed from: k */
    public static final char[] f52731k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a */
    public final String f52732a;

    /* renamed from: b */
    public final String f52733b;

    /* renamed from: c */
    public final String f52734c;

    /* renamed from: d */
    public final String f52735d;

    /* renamed from: e */
    public final int f52736e;

    /* renamed from: f */
    public final ArrayList f52737f;

    /* renamed from: g */
    public final ArrayList f52738g;

    /* renamed from: h */
    public final String f52739h;

    /* renamed from: i */
    public final String f52740i;

    /* renamed from: j */
    public final boolean f52741j;

    public C12505z(String str, String str2, String str3, String str4, int i8, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        AbstractC5444k.m9028h(str, "scheme");
        AbstractC5444k.m9028h(str4, "host");
        this.f52732a = str;
        this.f52733b = str2;
        this.f52734c = str3;
        this.f52735d = str4;
        this.f52736e = i8;
        this.f52737f = arrayList;
        this.f52738g = arrayList2;
        this.f52739h = str5;
        this.f52740i = str6;
        this.f52741j = str.equals("https");
    }

    /* renamed from: a */
    public final String m19786a() {
        if (this.f52734c.length() == 0) {
            return "";
        }
        int length = this.f52732a.length() + 3;
        String str = this.f52740i;
        String substring = str.substring(AbstractC7049p.m12351Z0(str, ':', length, 4) + 1, AbstractC7049p.m12351Z0(str, '@', 0, 6));
        AbstractC5444k.m9027g(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: b */
    public final String m19787b() {
        int length = this.f52732a.length() + 3;
        String str = this.f52740i;
        int m12351Z0 = AbstractC7049p.m12351Z0(str, '/', length, 4);
        String substring = str.substring(m12351Z0, AbstractC0387c.m936f(m12351Z0, str.length(), str, "?#"));
        AbstractC5444k.m9027g(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: c */
    public final ArrayList m19788c() {
        int length = this.f52732a.length() + 3;
        String str = this.f52740i;
        int m12351Z0 = AbstractC7049p.m12351Z0(str, '/', length, 4);
        int m936f = AbstractC0387c.m936f(m12351Z0, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (m12351Z0 < m936f) {
            int i8 = m12351Z0 + 1;
            int m937g = AbstractC0387c.m937g(str, '/', i8, m936f);
            String substring = str.substring(i8, m937g);
            AbstractC5444k.m9027g(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(substring);
            m12351Z0 = m937g;
        }
        return arrayList;
    }

    /* renamed from: d */
    public final String m19789d() {
        if (this.f52738g == null) {
            return null;
        }
        String str = this.f52740i;
        int m12351Z0 = AbstractC7049p.m12351Z0(str, '?', 0, 6) + 1;
        String substring = str.substring(m12351Z0, AbstractC0387c.m937g(str, '#', m12351Z0, str.length()));
        AbstractC5444k.m9027g(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: e */
    public final String m19790e() {
        if (this.f52733b.length() == 0) {
            return "";
        }
        int length = this.f52732a.length() + 3;
        String str = this.f52740i;
        String substring = str.substring(length, AbstractC0387c.m936f(length, str.length(), str, ":@"));
        AbstractC5444k.m9027g(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C12505z) && AbstractC5444k.m9023c(((C12505z) obj).f52740i, this.f52740i);
    }

    /* renamed from: f */
    public final C12504y m19791f() {
        String substring;
        C12504y c12504y = new C12504y();
        String str = this.f52732a;
        c12504y.f52723a = str;
        c12504y.f52724b = m19790e();
        c12504y.f52725c = m19786a();
        c12504y.f52726d = this.f52735d;
        AbstractC5444k.m9028h(str, "scheme");
        int i8 = str.equals("http") ? 80 : str.equals("https") ? 443 : -1;
        int i9 = this.f52736e;
        c12504y.f52727e = i9 != i8 ? i9 : -1;
        ArrayList arrayList = c12504y.f52728f;
        arrayList.clear();
        arrayList.addAll(m19788c());
        c12504y.m19780g(m19789d());
        if (this.f52739h == null) {
            substring = null;
        } else {
            String str2 = this.f52740i;
            substring = str2.substring(AbstractC7049p.m12351Z0(str2, '#', 0, 6) + 1);
            AbstractC5444k.m9027g(substring, "this as java.lang.String).substring(startIndex)");
        }
        c12504y.f52730h = substring;
        return c12504y;
    }

    /* renamed from: g */
    public final String m19792g() {
        ArrayList arrayList = this.f52738g;
        if (arrayList == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        C12481b.m19752j(arrayList, sb);
        return sb.toString();
    }

    /* renamed from: h */
    public final String m19793h(String str) {
        AbstractC5444k.m9028h(str, "name");
        ArrayList arrayList = this.f52738g;
        if (arrayList == null) {
            return null;
        }
        C6432d m6331f0 = AbstractC3487a.m6331f0(2, AbstractC3487a.m6345m0(0, arrayList.size()));
        int i8 = m6331f0.f25935m;
        int i9 = m6331f0.f25936n;
        int i10 = m6331f0.f25937o;
        if ((i10 <= 0 || i8 > i9) && (i10 >= 0 || i9 > i8)) {
            return null;
        }
        while (!str.equals(arrayList.get(i8))) {
            if (i8 == i9) {
                return null;
            }
            i8 += i10;
        }
        return (String) arrayList.get(i8 + 1);
    }

    public final int hashCode() {
        return this.f52740i.hashCode();
    }

    /* renamed from: i */
    public final Set m19794i() {
        ArrayList arrayList = this.f52738g;
        if (arrayList == null) {
            return C1120B.f3914m;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C6432d m6331f0 = AbstractC3487a.m6331f0(2, AbstractC3487a.m6345m0(0, arrayList.size()));
        int i8 = m6331f0.f25935m;
        int i9 = m6331f0.f25936n;
        int i10 = m6331f0.f25937o;
        if ((i10 > 0 && i8 <= i9) || (i10 < 0 && i9 <= i8)) {
            while (true) {
                Object obj = arrayList.get(i8);
                AbstractC5444k.m9025e(obj);
                linkedHashSet.add(obj);
                if (i8 == i9) {
                    break;
                }
                i8 += i10;
            }
        }
        Set unmodifiableSet = Collections.unmodifiableSet(linkedHashSet);
        AbstractC5444k.m9027g(unmodifiableSet, "unmodifiableSet(result)");
        return unmodifiableSet;
    }

    /* renamed from: j */
    public final String m19795j() {
        C12504y c12504y;
        try {
            c12504y = new C12504y();
            c12504y.m19782i(this, "/...");
        } catch (IllegalArgumentException unused) {
            c12504y = null;
        }
        AbstractC5444k.m9025e(c12504y);
        c12504y.f52724b = C12481b.m19747c(0, 0, 251, "", " \"':;<=>@[]^`{}|/\\?#", false);
        c12504y.f52725c = C12481b.m19747c(0, 0, 251, "", " \"':;<=>@[]^`{}|/\\?#", false);
        return c12504y.m19777d().f52740i;
    }

    /* renamed from: k */
    public final C12505z m19796k(String str) {
        C12504y c12504y;
        AbstractC5444k.m9028h(str, "link");
        try {
            c12504y = new C12504y();
            c12504y.m19782i(this, str);
        } catch (IllegalArgumentException unused) {
            c12504y = null;
        }
        if (c12504y != null) {
            return c12504y.m19777d();
        }
        return null;
    }

    /* renamed from: l */
    public final URI m19797l() {
        String str;
        C12504y m19791f = m19791f();
        String str2 = m19791f.f52726d;
        if (str2 != null) {
            Pattern compile = Pattern.compile("[\"<>^`{|}]");
            AbstractC5444k.m9027g(compile, "compile(...)");
            str = compile.matcher(str2).replaceAll("");
            AbstractC5444k.m9027g(str, "replaceAll(...)");
        } else {
            str = null;
        }
        m19791f.f52726d = str;
        ArrayList arrayList = m19791f.f52728f;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            arrayList.set(i8, C12481b.m19747c(0, 0, 227, (String) arrayList.get(i8), "[]", true));
        }
        ArrayList arrayList2 = m19791f.f52729g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i9 = 0; i9 < size2; i9++) {
                String str3 = (String) arrayList2.get(i9);
                arrayList2.set(i9, str3 != null ? C12481b.m19747c(0, 0, 195, str3, "\\^`{|}", true) : null);
            }
        }
        String str4 = m19791f.f52730h;
        m19791f.f52730h = str4 != null ? C12481b.m19747c(0, 0, 163, str4, " \"#<>\\^`{|}", true) : null;
        String c12504y = m19791f.toString();
        try {
            return new URI(c12504y);
        } catch (URISyntaxException e3) {
            try {
                Pattern compile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                AbstractC5444k.m9027g(compile2, "compile(...)");
                String replaceAll = compile2.matcher(c12504y).replaceAll("");
                AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
                URI create = URI.create(replaceAll);
                AbstractC5444k.m9027g(create, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return create;
            } catch (Exception unused) {
                throw new RuntimeException(e3);
            }
        }
    }

    public final String toString() {
        return this.f52740i;
    }
}

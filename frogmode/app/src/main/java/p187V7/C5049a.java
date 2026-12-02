package p187V7;

import java.util.Arrays;
import java.util.Map;
import java.util.regex.Pattern;
import p169T7.AbstractC4587d;
import p178U7.AbstractC4814i;
import p178U7.C4806a;
import p304j$.util.Objects;

/* renamed from: V7.a */
/* loaded from: classes3.dex */
public final class C5049a implements Map.Entry, Cloneable {

    /* renamed from: p */
    public static final String[] f20451p = {"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", "disabled", "formnovalidate", "hidden", "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", "open", "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};

    /* renamed from: q */
    public static final Pattern f20452q = Pattern.compile("[^-a-zA-Z0-9_:.]+");

    /* renamed from: r */
    public static final Pattern f20453r = Pattern.compile("[\\x00-\\x1f\\x7f-\\x9f \"'/=]+");

    /* renamed from: m */
    public final String f20454m;

    /* renamed from: n */
    public String f20455n;

    /* renamed from: o */
    public C5051c f20456o;

    public C5049a(String str, String str2, C5051c c5051c) {
        AbstractC4587d.m7631I(str);
        String trim = str.trim();
        AbstractC4587d.m7629G(trim);
        this.f20454m = trim;
        this.f20455n = str2;
        this.f20456o = c5051c;
    }

    /* renamed from: a */
    public static String m8220a(int i8, String str) {
        if (i8 == 2 && !m8223d(str)) {
            String replaceAll = f20452q.matcher(str).replaceAll("_");
            if (m8223d(replaceAll)) {
                return replaceAll;
            }
            return null;
        }
        if (i8 != 1 || m8222c(str)) {
            return str;
        }
        String replaceAll2 = f20453r.matcher(str).replaceAll("_");
        if (m8222c(replaceAll2)) {
            return replaceAll2;
        }
        return null;
    }

    /* renamed from: b */
    public static void m8221b(String str, String str2, C4806a c4806a, C5055g c5055g) {
        c4806a.m7965b(str);
        if (c5055g.f20469r == 1) {
            if (str2 == null) {
                return;
            }
            if ((str2.isEmpty() || str2.equalsIgnoreCase(str)) && Arrays.binarySearch(f20451p, C4806a.m7960c(str)) >= 0) {
                return;
            }
        }
        c4806a.m7965b("=\"");
        if (str2 == null) {
            str2 = "";
        }
        AbstractC5062n.m8277c(c4806a, str2, c5055g, 2);
        c4806a.m7964a('\"');
    }

    /* renamed from: c */
    public static boolean m8222c(String str) {
        int length = str.length();
        if (length == 0) {
            return false;
        }
        for (int i8 = 0; i8 < length; i8++) {
            char charAt = str.charAt(i8);
            if (charAt <= 31 || ((charAt >= 127 && charAt <= 159) || charAt == ' ' || charAt == '\"' || charAt == '\'' || charAt == '/' || charAt == '=')) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m8223d(String str) {
        int length = str.length();
        if (length == 0) {
            return false;
        }
        char charAt = str.charAt(0);
        if ((charAt < 'a' || charAt > 'z') && !((charAt >= 'A' && charAt <= 'Z') || charAt == '_' || charAt == ':')) {
            return false;
        }
        for (int i8 = 1; i8 < length; i8++) {
            char charAt2 = str.charAt(i8);
            if ((charAt2 < 'a' || charAt2 > 'z') && ((charAt2 < 'A' || charAt2 > 'Z') && !((charAt2 >= '0' && charAt2 <= '9') || charAt2 == '-' || charAt2 == '_' || charAt2 == ':' || charAt2 == '.'))) {
                return false;
            }
        }
        return true;
    }

    public final Object clone() {
        try {
            return (C5049a) super.clone();
        } catch (CloneNotSupportedException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5049a.class == obj.getClass()) {
            C5049a c5049a = (C5049a) obj;
            if (Objects.equals(this.f20454m, c5049a.f20454m) && Objects.equals(this.f20455n, c5049a.f20455n)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f20454m;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        String str = this.f20455n;
        return str == null ? "" : str;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return Objects.hash(this.f20454m, this.f20455n);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        String str;
        int m8233o;
        String str2 = (String) obj;
        String str3 = this.f20455n;
        C5051c c5051c = this.f20456o;
        if (c5051c != null && (m8233o = c5051c.m8233o((str = this.f20454m))) != -1) {
            str3 = this.f20456o.m8228j(str);
            this.f20456o.f20463o[m8233o] = str2;
        }
        this.f20455n = str2;
        return str3 == null ? "" : str3;
    }

    public final String toString() {
        StringBuilder m7970c = AbstractC4814i.m7970c();
        C4806a m7962e = C4806a.m7962e(m7970c);
        C5055g c5055g = new C5055g();
        String str = this.f20455n;
        String m8220a = m8220a(c5055g.f20469r, this.f20454m);
        if (m8220a != null) {
            m8221b(m8220a, str, m7962e, c5055g);
        }
        return AbstractC4814i.m7980m(m7970c);
    }
}

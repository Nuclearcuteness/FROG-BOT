package p065H3;

import java.util.Locale;
import p176U5.AbstractC4802a;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;

/* renamed from: H3.a */
/* loaded from: classes3.dex */
public final class C1434a {

    /* renamed from: a */
    public final String f5016a;

    /* renamed from: b */
    public final String f5017b;

    /* renamed from: c */
    public final boolean f5018c;

    /* renamed from: d */
    public final int f5019d;

    /* renamed from: e */
    public final String f5020e;

    /* renamed from: f */
    public final int f5021f;

    /* renamed from: g */
    public final int f5022g;

    public C1434a(int i8, int i9, String str, String str2, String str3, boolean z8) {
        this.f5016a = str;
        this.f5017b = str2;
        this.f5018c = z8;
        this.f5019d = i8;
        this.f5020e = str3;
        this.f5021f = i9;
        Locale locale = Locale.US;
        AbstractC5444k.m9027g(locale, "US");
        String upperCase = str2.toUpperCase(locale);
        AbstractC5444k.m9027g(upperCase, "this as java.lang.String).toUpperCase(locale)");
        this.f5022g = AbstractC7049p.m12340O0(upperCase, "INT", false) ? 3 : (AbstractC7049p.m12340O0(upperCase, "CHAR", false) || AbstractC7049p.m12340O0(upperCase, "CLOB", false) || AbstractC7049p.m12340O0(upperCase, "TEXT", false)) ? 2 : AbstractC7049p.m12340O0(upperCase, "BLOB", false) ? 5 : (AbstractC7049p.m12340O0(upperCase, "REAL", false) || AbstractC7049p.m12340O0(upperCase, "FLOA", false) || AbstractC7049p.m12340O0(upperCase, "DOUB", false)) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C1434a)) {
                return false;
            }
            C1434a c1434a = (C1434a) obj;
            if (this.f5019d != c1434a.f5019d) {
                return false;
            }
            if (!this.f5016a.equals(c1434a.f5016a) || this.f5018c != c1434a.f5018c) {
                return false;
            }
            int i8 = c1434a.f5021f;
            String str = c1434a.f5020e;
            String str2 = this.f5020e;
            int i9 = this.f5021f;
            if (i9 == 1 && i8 == 2 && str2 != null && !AbstractC4802a.m7938i(str2, str)) {
                return false;
            }
            if (i9 == 2 && i8 == 1 && str != null && !AbstractC4802a.m7938i(str, str2)) {
                return false;
            }
            if (i9 != 0 && i9 == i8) {
                if (str2 != null) {
                    if (!AbstractC4802a.m7938i(str2, str)) {
                        return false;
                    }
                } else if (str != null) {
                    return false;
                }
            }
            if (this.f5022g != c1434a.f5022g) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((((this.f5016a.hashCode() * 31) + this.f5022g) * 31) + (this.f5018c ? 1231 : 1237)) * 31) + this.f5019d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Column{name='");
        sb.append(this.f5016a);
        sb.append("', type='");
        sb.append(this.f5017b);
        sb.append("', affinity='");
        sb.append(this.f5022g);
        sb.append("', notNull=");
        sb.append(this.f5018c);
        sb.append(", primaryKeyPosition=");
        sb.append(this.f5019d);
        sb.append(", defaultValue='");
        String str = this.f5020e;
        if (str == null) {
            str = "undefined";
        }
        return AbstractC5147m.m8448s(sb, str, "'}");
    }
}

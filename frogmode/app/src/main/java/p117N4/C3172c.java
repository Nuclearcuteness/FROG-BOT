package p117N4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;

/* renamed from: N4.c */
/* loaded from: classes3.dex */
public final class C3172c {

    /* renamed from: a */
    public final EnumC3170a f11449a;

    /* renamed from: b */
    public final String f11450b;

    /* renamed from: c */
    public final String f11451c;

    /* renamed from: d */
    public final String f11452d;

    public C3172c(EnumC3170a enumC3170a, String str, String str2, String str3) {
        AbstractC5444k.m9028h(enumC3170a, "error");
        AbstractC5444k.m9028h(str, "message");
        this.f11449a = enumC3170a;
        this.f11450b = str;
        this.f11451c = str2;
        this.f11452d = str3;
    }

    /* renamed from: a */
    public final String m5552a() {
        EnumC3170a enumC3170a = this.f11449a;
        String str = this.f11452d;
        return (str == null || AbstractC7049p.m12354c1(str)) ? enumC3170a.m5550a() : AbstractC5147m.m8428G(enumC3170a.m5550a(), "/", str);
    }

    /* renamed from: b */
    public final String m5553b() {
        return this.f11451c;
    }

    /* renamed from: c */
    public final String m5554c() {
        return this.f11450b;
    }

    /* renamed from: d */
    public final String m5555d() {
        String str = this.f11450b;
        int m12352a1 = AbstractC7049p.m12352a1(str, ". ", 0, false, 6);
        if (m12352a1 >= 0) {
            str = str.substring(0, m12352a1 + 1);
            AbstractC5444k.m9027g(str, "substring(...)");
        }
        return AbstractC5147m.m8428G(str, " · ", m5552a());
    }

    /* renamed from: e */
    public final String m5556e(String str) {
        String str2 = this.f11450b;
        if (str == null || AbstractC7049p.m12354c1(str)) {
            return AbstractC5147m.m8428G(str2, " · ", m5552a());
        }
        return str2 + " " + str + " · " + m5552a();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3172c)) {
            return false;
        }
        C3172c c3172c = (C3172c) obj;
        return this.f11449a == c3172c.f11449a && AbstractC5444k.m9023c(this.f11450b, c3172c.f11450b) && AbstractC5444k.m9023c(this.f11451c, c3172c.f11451c) && AbstractC5444k.m9023c(this.f11452d, c3172c.f11452d);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f11449a.hashCode() * 31, 31, this.f11450b);
        String str = this.f11451c;
        int hashCode = (m503d + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f11452d;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return m5556e(null);
    }
}

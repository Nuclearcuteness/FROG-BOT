package p091K4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: K4.Bc */
/* loaded from: classes3.dex */
public final class C2020Bc {

    /* renamed from: a */
    public final String f7315a;

    /* renamed from: b */
    public final String f7316b;

    /* renamed from: c */
    public final Integer f7317c;

    public C2020Bc(String str, String str2, Integer num) {
        AbstractC5444k.m9028h(str, "url");
        this.f7315a = str;
        this.f7316b = str2;
        this.f7317c = num;
    }

    /* renamed from: a */
    public static C2020Bc m4177a(C2020Bc c2020Bc, String str, String str2, int i8) {
        if ((i8 & 1) != 0) {
            str = c2020Bc.f7315a;
        }
        if ((i8 & 2) != 0) {
            str2 = c2020Bc.f7316b;
        }
        Integer num = c2020Bc.f7317c;
        c2020Bc.getClass();
        AbstractC5444k.m9028h(str, "url");
        AbstractC5444k.m9028h(str2, "label");
        return new C2020Bc(str, str2, num);
    }

    /* renamed from: b */
    public final Integer m4178b() {
        return this.f7317c;
    }

    /* renamed from: c */
    public final String m4179c() {
        return this.f7316b;
    }

    /* renamed from: d */
    public final String m4180d() {
        return this.f7315a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2020Bc)) {
            return false;
        }
        C2020Bc c2020Bc = (C2020Bc) obj;
        return AbstractC5444k.m9023c(this.f7315a, c2020Bc.f7315a) && AbstractC5444k.m9023c(this.f7316b, c2020Bc.f7316b) && AbstractC5444k.m9023c(this.f7317c, c2020Bc.f7317c);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f7315a.hashCode() * 31, 31, this.f7316b);
        Integer num = this.f7317c;
        return m503d + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "Link(url=" + this.f7315a + ", label=" + this.f7316b + ", height=" + this.f7317c + ")";
    }
}

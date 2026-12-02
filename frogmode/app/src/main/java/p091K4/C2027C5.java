package p091K4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;

/* renamed from: K4.C5 */
/* loaded from: classes3.dex */
public final class C2027C5 {
    public static final C2013B5 Companion = new C2013B5();

    /* renamed from: a */
    public final String f7353a;

    /* renamed from: b */
    public final String f7354b;

    /* renamed from: c */
    public final String f7355c;

    /* renamed from: d */
    public final Integer f7356d;

    /* renamed from: e */
    public final Integer f7357e;

    public /* synthetic */ C2027C5(int i8, String str, String str2, String str3, Integer num, Integer num2) {
        if ((i8 & 1) == 0) {
            this.f7353a = "";
        } else {
            this.f7353a = str;
        }
        if ((i8 & 2) == 0) {
            this.f7354b = "";
        } else {
            this.f7354b = str2;
        }
        if ((i8 & 4) == 0) {
            this.f7355c = "";
        } else {
            this.f7355c = str3;
        }
        if ((i8 & 8) == 0) {
            this.f7356d = null;
        } else {
            this.f7356d = num;
        }
        if ((i8 & 16) == 0) {
            this.f7357e = null;
        } else {
            this.f7357e = num2;
        }
    }

    /* renamed from: a */
    public final Integer m4199a() {
        return this.f7357e;
    }

    /* renamed from: b */
    public final String m4200b() {
        return this.f7354b;
    }

    /* renamed from: c */
    public final String m4201c() {
        return this.f7353a;
    }

    /* renamed from: d */
    public final Integer m4202d() {
        return this.f7356d;
    }

    /* renamed from: e */
    public final boolean m4203e() {
        return AbstractC5444k.m9023c(this.f7355c, "normal") && !AbstractC7049p.m12354c1(this.f7353a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2027C5)) {
            return false;
        }
        C2027C5 c2027c5 = (C2027C5) obj;
        return AbstractC5444k.m9023c(this.f7353a, c2027c5.f7353a) && AbstractC5444k.m9023c(this.f7354b, c2027c5.f7354b) && AbstractC5444k.m9023c(this.f7355c, c2027c5.f7355c) && AbstractC5444k.m9023c(this.f7356d, c2027c5.f7356d) && AbstractC5444k.m9023c(this.f7357e, c2027c5.f7357e);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(AbstractC0203L.m503d(this.f7353a.hashCode() * 31, 31, this.f7354b), 31, this.f7355c);
        Integer num = this.f7356d;
        int hashCode = (m503d + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f7357e;
        return hashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "HanimeSource(src=" + this.f7353a + ", label=" + this.f7354b + ", kind=" + this.f7355c + ", width=" + this.f7356d + ", height=" + this.f7357e + ")";
    }
}

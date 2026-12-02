package p189W0;

import p129P.AbstractC3489c;
import p137Q0.C3616L;
import p137Q0.C3625f;
import p195W6.AbstractC5444k;
import p247c4.C6505n;
import p268f0.AbstractC7073o;
import p271f3.AbstractC7166j;

/* renamed from: W0.B */
/* loaded from: classes.dex */
public final class C5176B {

    /* renamed from: a */
    public final C3625f f20867a;

    /* renamed from: b */
    public final long f20868b;

    /* renamed from: c */
    public final C3616L f20869c;

    static {
        C6505n c6505n = AbstractC7073o.f28434a;
    }

    public C5176B(C3625f c3625f, long j8, C3616L c3616l) {
        this.f20867a = c3625f;
        this.f20868b = AbstractC3489c.m6429I(c3625f.f13147m.length(), j8);
        this.f20869c = c3616l != null ? new C3616L(AbstractC3489c.m6429I(c3625f.f13147m.length(), c3616l.f13121a)) : null;
    }

    /* renamed from: a */
    public static C5176B m8653a(C5176B c5176b, C3625f c3625f, long j8, int i8) {
        if ((i8 & 1) != 0) {
            c3625f = c5176b.f20867a;
        }
        if ((i8 & 2) != 0) {
            j8 = c5176b.f20868b;
        }
        C3616L c3616l = (i8 & 4) != 0 ? c5176b.f20869c : null;
        c5176b.getClass();
        return new C5176B(c3625f, j8, c3616l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5176B)) {
            return false;
        }
        C5176B c5176b = (C5176B) obj;
        return C3616L.m6716a(this.f20868b, c5176b.f20868b) && AbstractC5444k.m9023c(this.f20869c, c5176b.f20869c) && AbstractC5444k.m9023c(this.f20867a, c5176b.f20867a);
    }

    public final int hashCode() {
        int hashCode = this.f20867a.hashCode() * 31;
        int i8 = C3616L.f13120c;
        int m12518l = (AbstractC7166j.m12518l(this.f20868b) + hashCode) * 31;
        C3616L c3616l = this.f20869c;
        return m12518l + (c3616l != null ? AbstractC7166j.m12518l(c3616l.f13121a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.f20867a) + "', selection=" + ((Object) C3616L.m6722g(this.f20868b)) + ", composition=" + this.f20869c + ')';
    }

    public C5176B(String str, long j8, int i8) {
        this(new C3625f((i8 & 1) != 0 ? "" : str, null, 6), (i8 & 2) != 0 ? C3616L.f13119b : j8, (C3616L) null);
    }
}

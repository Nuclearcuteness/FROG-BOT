package p402u2;

import android.net.Uri;
import p199X1.AbstractC5617G;
import p301i6.AbstractC8321U;
import p301i6.AbstractC8367u;
import p301i6.C8354n0;
import p304j$.util.Objects;

/* renamed from: u2.D */
/* loaded from: classes3.dex */
public final class C11225D {

    /* renamed from: a */
    public final AbstractC8321U f47689a;

    /* renamed from: b */
    public final C8354n0 f47690b;

    /* renamed from: c */
    public final String f47691c;

    /* renamed from: d */
    public final String f47692d;

    /* renamed from: e */
    public final String f47693e;

    /* renamed from: f */
    public final int f47694f;

    /* renamed from: g */
    public final Uri f47695g;

    /* renamed from: h */
    public final String f47696h;

    /* renamed from: i */
    public final String f47697i;

    /* renamed from: j */
    public final String f47698j;

    /* renamed from: k */
    public final String f47699k;

    /* renamed from: l */
    public final String f47700l;

    public C11225D(C11224C c11224c) {
        this.f47689a = AbstractC8321U.m13932a(c11224c.f47677a);
        this.f47690b = c11224c.f47678b.m13918i();
        String str = c11224c.f47680d;
        String str2 = AbstractC5617G.f22445a;
        this.f47691c = str;
        this.f47692d = c11224c.f47681e;
        this.f47693e = c11224c.f47682f;
        this.f47695g = c11224c.f47683g;
        this.f47696h = c11224c.f47684h;
        this.f47694f = c11224c.f47679c;
        this.f47697i = c11224c.f47685i;
        this.f47698j = c11224c.f47687k;
        this.f47699k = c11224c.f47688l;
        this.f47700l = c11224c.f47686j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C11225D.class != obj.getClass()) {
            return false;
        }
        C11225D c11225d = (C11225D) obj;
        if (this.f47694f != c11225d.f47694f) {
            return false;
        }
        AbstractC8321U abstractC8321U = this.f47689a;
        abstractC8321U.getClass();
        if (!AbstractC8367u.m13982k(c11225d.f47689a, abstractC8321U)) {
            return false;
        }
        C8354n0 c8354n0 = this.f47690b;
        c8354n0.getClass();
        return AbstractC8367u.m13983l(c8354n0, c11225d.f47690b) && Objects.equals(this.f47692d, c11225d.f47692d) && Objects.equals(this.f47691c, c11225d.f47691c) && Objects.equals(this.f47693e, c11225d.f47693e) && Objects.equals(this.f47700l, c11225d.f47700l) && Objects.equals(this.f47695g, c11225d.f47695g) && Objects.equals(this.f47698j, c11225d.f47698j) && Objects.equals(this.f47699k, c11225d.f47699k) && Objects.equals(this.f47696h, c11225d.f47696h) && Objects.equals(this.f47697i, c11225d.f47697i);
    }

    public final int hashCode() {
        int hashCode = (this.f47690b.hashCode() + ((this.f47689a.hashCode() + 217) * 31)) * 31;
        String str = this.f47692d;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f47691c;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f47693e;
        int hashCode4 = (((hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f47694f) * 31;
        String str4 = this.f47700l;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Uri uri = this.f47695g;
        int hashCode6 = (hashCode5 + (uri == null ? 0 : uri.hashCode())) * 31;
        String str5 = this.f47698j;
        int hashCode7 = (hashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f47699k;
        int hashCode8 = (hashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f47696h;
        int hashCode9 = (hashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f47697i;
        return hashCode9 + (str8 != null ? str8.hashCode() : 0);
    }
}

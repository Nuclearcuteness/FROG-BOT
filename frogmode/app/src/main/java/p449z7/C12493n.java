package p449z7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import p016B7.AbstractC0387c;
import p050F6.AbstractC1147p;
import p076I6.C1792c;
import p304j$.util.Objects;
import p445z3.C12384f;

/* renamed from: z7.n */
/* loaded from: classes.dex */
public final class C12493n {

    /* renamed from: e */
    public static final C12493n f52693e;

    /* renamed from: f */
    public static final C12493n f52694f;

    /* renamed from: a */
    public final boolean f52695a;

    /* renamed from: b */
    public final boolean f52696b;

    /* renamed from: c */
    public final String[] f52697c;

    /* renamed from: d */
    public final String[] f52698d;

    static {
        C12492m c12492m = C12492m.f52689r;
        C12492m c12492m2 = C12492m.f52690s;
        C12492m c12492m3 = C12492m.f52691t;
        C12492m c12492m4 = C12492m.f52683l;
        C12492m c12492m5 = C12492m.f52685n;
        C12492m c12492m6 = C12492m.f52684m;
        C12492m c12492m7 = C12492m.f52686o;
        C12492m c12492m8 = C12492m.f52688q;
        C12492m c12492m9 = C12492m.f52687p;
        C12492m[] c12492mArr = {c12492m, c12492m2, c12492m3, c12492m4, c12492m5, c12492m6, c12492m7, c12492m8, c12492m9, C12492m.f52681j, C12492m.f52682k, C12492m.f52679h, C12492m.f52680i, C12492m.f52677f, C12492m.f52678g, C12492m.f52676e};
        C12384f c12384f = new C12384f();
        c12384f.m19623c((C12492m[]) Arrays.copyOf(new C12492m[]{c12492m, c12492m2, c12492m3, c12492m4, c12492m5, c12492m6, c12492m7, c12492m8, c12492m9}, 9));
        EnumC12479M enumC12479M = EnumC12479M.TLS_1_3;
        EnumC12479M enumC12479M2 = EnumC12479M.TLS_1_2;
        c12384f.m19625e(enumC12479M, enumC12479M2);
        if (!c12384f.f52274a) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        c12384f.f52275b = true;
        c12384f.m19621a();
        C12384f c12384f2 = new C12384f();
        c12384f2.m19623c((C12492m[]) Arrays.copyOf(c12492mArr, 16));
        c12384f2.m19625e(enumC12479M, enumC12479M2);
        if (!c12384f2.f52274a) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        c12384f2.f52275b = true;
        f52693e = c12384f2.m19621a();
        C12384f c12384f3 = new C12384f();
        c12384f3.m19623c((C12492m[]) Arrays.copyOf(c12492mArr, 16));
        c12384f3.m19625e(enumC12479M, enumC12479M2, EnumC12479M.TLS_1_1, EnumC12479M.TLS_1_0);
        if (!c12384f3.f52274a) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        c12384f3.f52275b = true;
        c12384f3.m19621a();
        f52694f = new C12493n(false, false, null, null);
    }

    public C12493n(boolean z8, boolean z9, String[] strArr, String[] strArr2) {
        this.f52695a = z8;
        this.f52696b = z9;
        this.f52697c = strArr;
        this.f52698d = strArr2;
    }

    /* renamed from: a */
    public final List m19761a() {
        String[] strArr = this.f52697c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(C12492m.f52673b.m19753e(str));
        }
        return AbstractC1147p.m2332r1(arrayList);
    }

    /* renamed from: b */
    public final boolean m19762b(SSLSocket sSLSocket) {
        if (!this.f52695a) {
            return false;
        }
        String[] strArr = this.f52698d;
        if (strArr != null && !AbstractC0387c.m941k(strArr, sSLSocket.getEnabledProtocols(), C1792c.f6367n)) {
            return false;
        }
        String[] strArr2 = this.f52697c;
        return strArr2 == null || AbstractC0387c.m941k(strArr2, sSLSocket.getEnabledCipherSuites(), C12492m.f52674c);
    }

    /* renamed from: c */
    public final List m19763c() {
        String[] strArr = this.f52698d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(AbstractC12474H.m19725e(str));
        }
        return AbstractC1147p.m2332r1(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C12493n)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C12493n c12493n = (C12493n) obj;
        boolean z8 = c12493n.f52695a;
        boolean z9 = this.f52695a;
        if (z9 != z8) {
            return false;
        }
        if (z9) {
            return Arrays.equals(this.f52697c, c12493n.f52697c) && Arrays.equals(this.f52698d, c12493n.f52698d) && this.f52696b == c12493n.f52696b;
        }
        return true;
    }

    public final int hashCode() {
        if (!this.f52695a) {
            return 17;
        }
        String[] strArr = this.f52697c;
        int hashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f52698d;
        return ((hashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f52696b ? 1 : 0);
    }

    public final String toString() {
        if (!this.f52695a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(m19761a(), "[all enabled]") + ", tlsVersions=" + Objects.toString(m19763c(), "[all enabled]") + ", supportsTlsExtensions=" + this.f52696b + ')';
    }
}

package p005A4;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.List;
import p008B.AbstractC0203L;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1119A;
import p050F6.C1157z;
import p085J7.AbstractC1957d;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p349o.AbstractC10303E;
import p423w7.C11869z;
import p442z0.AbstractC12295c;

/* renamed from: A4.j */
/* loaded from: classes3.dex */
public final class C0162j {
    public static final C0161i Companion = new C0161i();

    /* renamed from: l */
    public static final InterfaceC0908g[] f572l;

    /* renamed from: a */
    public final String f573a;

    /* renamed from: b */
    public final int f574b;

    /* renamed from: c */
    public final long f575c;

    /* renamed from: d */
    public final String f576d;

    /* renamed from: e */
    public final C11869z f577e;

    /* renamed from: f */
    public final List f578f;

    /* renamed from: g */
    public final List f579g;

    /* renamed from: h */
    public final List f580h;

    /* renamed from: i */
    public final List f581i;

    /* renamed from: j */
    public final List f582j;

    /* renamed from: k */
    public final C0175w f583k;

    static {
        EnumC0909h enumC0909h = EnumC0909h.f3265n;
        f572l = new InterfaceC0908g[]{null, null, null, null, null, AbstractC12295c.m19506A(enumC0909h, new C0159g(0)), AbstractC12295c.m19506A(enumC0909h, new C0159g(1)), AbstractC12295c.m19506A(enumC0909h, new C0159g(2)), AbstractC12295c.m19506A(enumC0909h, new C0159g(3)), AbstractC12295c.m19506A(enumC0909h, new C0159g(4)), null};
    }

    public /* synthetic */ C0162j(int i8, String str, int i9, long j8, String str2, C11869z c11869z, List list, List list2, List list3, List list4, List list5, C0175w c0175w) {
        this.f573a = (i8 & 1) == 0 ? "anilili-backup" : str;
        if ((i8 & 2) == 0) {
            this.f574b = 1;
        } else {
            this.f574b = i9;
        }
        if ((i8 & 4) == 0) {
            this.f575c = 0L;
        } else {
            this.f575c = j8;
        }
        if ((i8 & 8) == 0) {
            this.f576d = "";
        } else {
            this.f576d = str2;
        }
        if ((i8 & 16) == 0) {
            this.f577e = new C11869z(C1119A.f3913m);
        } else {
            this.f577e = c11869z;
        }
        int i10 = i8 & 32;
        C1157z c1157z = C1157z.f3959m;
        if (i10 == 0) {
            this.f578f = c1157z;
        } else {
            this.f578f = list;
        }
        if ((i8 & 64) == 0) {
            this.f579g = c1157z;
        } else {
            this.f579g = list2;
        }
        if ((i8 & 128) == 0) {
            this.f580h = c1157z;
        } else {
            this.f580h = list3;
        }
        if ((i8 & 256) == 0) {
            this.f581i = c1157z;
        } else {
            this.f581i = list4;
        }
        if ((i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) == 0) {
            this.f582j = c1157z;
        } else {
            this.f582j = list5;
        }
        if ((i8 & 1024) == 0) {
            this.f583k = null;
        } else {
            this.f583k = c0175w;
        }
    }

    /* renamed from: a */
    public final byte[] m374a() {
        byte[] bytes = (this.f573a + "/" + this.f574b).getBytes(AbstractC7034a.f28352a);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        return bytes;
    }

    /* renamed from: b */
    public final String m375b() {
        int size = this.f577e.f50184m.size();
        int size2 = this.f578f.size();
        int size3 = this.f579g.size();
        int size4 = this.f580h.size();
        C0175w c0175w = this.f583k;
        List list = c0175w != null ? c0175w.f627f : null;
        if (list == null) {
            list = C1157z.f3959m;
        }
        return AbstractC1957d.m4069d(size, size2, size3, size4, list.size(), this.f581i.size(), this.f582j.size());
    }

    /* renamed from: c */
    public final long m376c() {
        return this.f575c;
    }

    /* renamed from: d */
    public final C0175w m377d() {
        return this.f583k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0162j)) {
            return false;
        }
        C0162j c0162j = (C0162j) obj;
        return AbstractC5444k.m9023c(this.f573a, c0162j.f573a) && this.f574b == c0162j.f574b && this.f575c == c0162j.f575c && AbstractC5444k.m9023c(this.f576d, c0162j.f576d) && AbstractC5444k.m9023c(this.f577e, c0162j.f577e) && AbstractC5444k.m9023c(this.f578f, c0162j.f578f) && AbstractC5444k.m9023c(this.f579g, c0162j.f579g) && AbstractC5444k.m9023c(this.f580h, c0162j.f580h) && AbstractC5444k.m9023c(this.f581i, c0162j.f581i) && AbstractC5444k.m9023c(this.f582j, c0162j.f582j) && AbstractC5444k.m9023c(this.f583k, c0162j.f583k);
    }

    public final int hashCode() {
        int hashCode = ((this.f573a.hashCode() * 31) + this.f574b) * 31;
        long j8 = this.f575c;
        int m16462p = AbstractC10303E.m16462p(AbstractC10303E.m16462p(AbstractC10303E.m16462p(AbstractC10303E.m16462p(AbstractC10303E.m16462p((this.f577e.f50184m.hashCode() + AbstractC0203L.m503d((hashCode + ((int) (j8 ^ (j8 >>> 32)))) * 31, 31, this.f576d)) * 31, 31, this.f578f), 31, this.f579g), 31, this.f580h), 31, this.f581i), 31, this.f582j);
        C0175w c0175w = this.f583k;
        return m16462p + (c0175w == null ? 0 : c0175w.hashCode());
    }

    public final String toString() {
        return "BackupDocument(format=" + this.f573a + ", version=" + this.f574b + ", createdAt=" + this.f575c + ", appVersion=" + this.f576d + ", settings=" + this.f577e + ", watchlist=" + this.f578f + ", history=" + this.f579g + ", searchHistory=" + this.f580h + ", customLists=" + this.f581i + ", watched=" + this.f582j + ", credentials=" + this.f583k + ")";
    }

    public C0162j(String str, int i8, long j8, String str2, C11869z c11869z, List list, List list2, List list3, List list4, List list5, C0175w c0175w) {
        AbstractC5444k.m9028h(str2, "appVersion");
        AbstractC5444k.m9028h(c11869z, "settings");
        AbstractC5444k.m9028h(list, "watchlist");
        AbstractC5444k.m9028h(list2, "history");
        AbstractC5444k.m9028h(list3, "searchHistory");
        AbstractC5444k.m9028h(list4, "customLists");
        AbstractC5444k.m9028h(list5, "watched");
        this.f573a = str;
        this.f574b = i8;
        this.f575c = j8;
        this.f576d = str2;
        this.f577e = c11869z;
        this.f578f = list;
        this.f579g = list2;
        this.f580h = list3;
        this.f581i = list4;
        this.f582j = list5;
        this.f583k = c0175w;
    }
}

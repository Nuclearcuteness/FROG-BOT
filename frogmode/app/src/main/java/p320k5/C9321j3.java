package p320k5;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.j3 */
/* loaded from: classes3.dex */
public final class C9321j3 {

    /* renamed from: a */
    public final String f39270a;

    /* renamed from: b */
    public final String f39271b;

    /* renamed from: c */
    public final String f39272c;

    /* renamed from: d */
    public final String f39273d;

    /* renamed from: e */
    public final String f39274e;

    /* renamed from: f */
    public final String f39275f;

    /* renamed from: g */
    public final String f39276g;

    /* renamed from: h */
    public final String f39277h;

    public C9321j3(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        AbstractC5444k.m9028h(str, "title");
        AbstractC5444k.m9028h(str2, "artist");
        AbstractC5444k.m9028h(str3, "url");
        AbstractC5444k.m9028h(str4, "cover");
        AbstractC5444k.m9028h(str5, "credits");
        AbstractC5444k.m9028h(str6, "library");
        AbstractC5444k.m9028h(str8, "origin");
        this.f39270a = str;
        this.f39271b = str2;
        this.f39272c = str3;
        this.f39273d = str4;
        this.f39274e = str5;
        this.f39275f = str6;
        this.f39276g = str7;
        this.f39277h = str8;
    }

    /* renamed from: a */
    public static C9321j3 m15535a(C9321j3 c9321j3, String str) {
        String str2 = c9321j3.f39270a;
        AbstractC5444k.m9028h(str2, "title");
        String str3 = c9321j3.f39271b;
        AbstractC5444k.m9028h(str3, "artist");
        String str4 = c9321j3.f39272c;
        AbstractC5444k.m9028h(str4, "url");
        AbstractC5444k.m9028h(str, "cover");
        String str5 = c9321j3.f39274e;
        AbstractC5444k.m9028h(str5, "credits");
        String str6 = c9321j3.f39275f;
        AbstractC5444k.m9028h(str6, "library");
        String str7 = c9321j3.f39277h;
        AbstractC5444k.m9028h(str7, "origin");
        return new C9321j3(str2, str3, str4, str, str5, str6, c9321j3.f39276g, str7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9321j3)) {
            return false;
        }
        C9321j3 c9321j3 = (C9321j3) obj;
        return AbstractC5444k.m9023c(this.f39270a, c9321j3.f39270a) && AbstractC5444k.m9023c(this.f39271b, c9321j3.f39271b) && AbstractC5444k.m9023c(this.f39272c, c9321j3.f39272c) && AbstractC5444k.m9023c(this.f39273d, c9321j3.f39273d) && AbstractC5444k.m9023c(this.f39274e, c9321j3.f39274e) && AbstractC5444k.m9023c(this.f39275f, c9321j3.f39275f) && AbstractC5444k.m9023c(this.f39276g, c9321j3.f39276g) && AbstractC5444k.m9023c(this.f39277h, c9321j3.f39277h);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(this.f39270a.hashCode() * 31, 31, this.f39271b), 31, this.f39272c), 31, this.f39273d), 31, this.f39274e), 31, this.f39275f);
        String str = this.f39276g;
        return this.f39277h.hashCode() + ((m503d + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListeningTrack(title=");
        sb.append(this.f39270a);
        sb.append(", artist=");
        sb.append(this.f39271b);
        sb.append(", url=");
        sb.append(this.f39272c);
        sb.append(", cover=");
        sb.append(this.f39273d);
        sb.append(", credits=");
        sb.append(this.f39274e);
        sb.append(", library=");
        sb.append(this.f39275f);
        sb.append(", downloadUrl=");
        sb.append(this.f39276g);
        sb.append(", origin=");
        return AbstractC5147m.m8448s(sb, this.f39277h, ")");
    }

    public /* synthetic */ C9321j3(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i8) {
        this(str, str2, str3, (i8 & 8) != 0 ? "" : str4, (i8 & 16) != 0 ? "" : str5, (i8 & 32) != 0 ? "" : str6, (i8 & 64) != 0 ? str3 : str7, (i8 & 128) != 0 ? "" : str8);
    }
}

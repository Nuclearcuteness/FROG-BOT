package p125O4;

import java.util.Map;
import p008B.AbstractC0203L;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1119A;
import p091K4.C2294V9;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;
import p442z0.AbstractC12295c;

/* renamed from: O4.m0 */
/* loaded from: classes3.dex */
public final class C3414m0 {
    public static final C3409l0 Companion = new C3409l0();

    /* renamed from: h */
    public static final InterfaceC0908g[] f12321h = {null, null, null, null, null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C2294V9(15)), null};

    /* renamed from: a */
    public final String f12322a;

    /* renamed from: b */
    public final String f12323b;

    /* renamed from: c */
    public final String f12324c;

    /* renamed from: d */
    public final String f12325d;

    /* renamed from: e */
    public final String f12326e;

    /* renamed from: f */
    public final Map f12327f;

    /* renamed from: g */
    public final String f12328g;

    public /* synthetic */ C3414m0(int i8, String str, String str2, String str3, String str4, String str5, Map map, String str6) {
        if (7 != (i8 & 7)) {
            AbstractC11572P.m18854e(i8, 7, C3404k0.INSTANCE.getDescriptor());
            throw null;
        }
        this.f12322a = str;
        this.f12323b = str2;
        this.f12324c = str3;
        if ((i8 & 8) == 0) {
            this.f12325d = null;
        } else {
            this.f12325d = str4;
        }
        if ((i8 & 16) == 0) {
            this.f12326e = null;
        } else {
            this.f12326e = str5;
        }
        if ((i8 & 32) == 0) {
            this.f12327f = C1119A.f3913m;
        } else {
            this.f12327f = map;
        }
        if ((i8 & 64) == 0) {
            this.f12328g = null;
        } else {
            this.f12328g = str6;
        }
    }

    /* renamed from: a */
    public static C3414m0 m6093a(C3414m0 c3414m0, String str) {
        String str2 = c3414m0.f12322a;
        AbstractC5444k.m9028h(str2, "url");
        String str3 = c3414m0.f12323b;
        AbstractC5444k.m9028h(str3, "label");
        String str4 = c3414m0.f12324c;
        AbstractC5444k.m9028h(str4, "language");
        Map map = c3414m0.f12327f;
        AbstractC5444k.m9028h(map, "headers");
        return new C3414m0(str2, str3, str4, str, c3414m0.f12326e, map, c3414m0.f12328g);
    }

    /* renamed from: b */
    public final String m6094b() {
        return this.f12325d;
    }

    /* renamed from: c */
    public final String m6095c() {
        return this.f12323b;
    }

    /* renamed from: d */
    public final String m6096d() {
        return this.f12324c;
    }

    /* renamed from: e */
    public final String m6097e() {
        return this.f12328g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3414m0)) {
            return false;
        }
        C3414m0 c3414m0 = (C3414m0) obj;
        return AbstractC5444k.m9023c(this.f12322a, c3414m0.f12322a) && AbstractC5444k.m9023c(this.f12323b, c3414m0.f12323b) && AbstractC5444k.m9023c(this.f12324c, c3414m0.f12324c) && AbstractC5444k.m9023c(this.f12325d, c3414m0.f12325d) && AbstractC5444k.m9023c(this.f12326e, c3414m0.f12326e) && AbstractC5444k.m9023c(this.f12327f, c3414m0.f12327f) && AbstractC5444k.m9023c(this.f12328g, c3414m0.f12328g);
    }

    /* renamed from: f */
    public final String m6098f() {
        return this.f12322a;
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(AbstractC0203L.m503d(this.f12322a.hashCode() * 31, 31, this.f12323b), 31, this.f12324c);
        String str = this.f12325d;
        int hashCode = (m503d + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f12326e;
        int hashCode2 = (this.f12327f.hashCode() + ((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.f12328g;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EpisodeDownloadSubtitle(url=");
        sb.append(this.f12322a);
        sb.append(", label=");
        sb.append(this.f12323b);
        sb.append(", language=");
        sb.append(this.f12324c);
        sb.append(", fileName=");
        sb.append(this.f12325d);
        sb.append(", referer=");
        sb.append(this.f12326e);
        sb.append(", headers=");
        sb.append(this.f12327f);
        sb.append(", mimeType=");
        return AbstractC5147m.m8448s(sb, this.f12328g, ")");
    }

    public C3414m0(String str, String str2, String str3, String str4, String str5, Map map, String str6) {
        AbstractC5444k.m9028h(str, "url");
        AbstractC5444k.m9028h(str2, "label");
        AbstractC5444k.m9028h(str3, "language");
        AbstractC5444k.m9028h(map, "headers");
        this.f12322a = str;
        this.f12323b = str2;
        this.f12324c = str3;
        this.f12325d = str4;
        this.f12326e = str5;
        this.f12327f = map;
        this.f12328g = str6;
    }

    public /* synthetic */ C3414m0(String str, String str2, String str3, String str4, Map map, String str5, int i8) {
        this(str, str2, str3, (String) null, (i8 & 16) != 0 ? null : str4, (i8 & 32) != 0 ? C1119A.f3913m : map, (i8 & 64) != 0 ? null : str5);
    }
}

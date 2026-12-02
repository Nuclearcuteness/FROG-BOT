package p091K4;

import java.util.List;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p048F4.C1084a;
import p050F6.C1127I;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p395t2.AbstractC10980c;
import p414v7.AbstractC11572P;
import p442z0.AbstractC12295c;

/* renamed from: K4.b6 */
/* loaded from: classes3.dex */
public final class C2370b6 {
    public static final C2356a6 Companion = new C2356a6();

    /* renamed from: j */
    public static final InterfaceC0908g[] f8540j = {null, null, null, null, null, null, null, null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C1084a(17))};

    /* renamed from: a */
    public final int f8541a;

    /* renamed from: b */
    public final String f8542b;

    /* renamed from: c */
    public final String f8543c;

    /* renamed from: d */
    public final String f8544d;

    /* renamed from: e */
    public final String f8545e;

    /* renamed from: f */
    public final String f8546f;

    /* renamed from: g */
    public final String f8547g;

    /* renamed from: h */
    public final String f8548h;

    /* renamed from: i */
    public final List f8549i;

    public /* synthetic */ C2370b6(int i8, int i9, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list) {
        if (1 != (i8 & 1)) {
            AbstractC11572P.m18854e(i8, 1, C2342Z5.INSTANCE.getDescriptor());
            throw null;
        }
        this.f8541a = i9;
        if ((i8 & 2) == 0) {
            this.f8542b = "";
        } else {
            this.f8542b = str;
        }
        if ((i8 & 4) == 0) {
            this.f8543c = "";
        } else {
            this.f8543c = str2;
        }
        if ((i8 & 8) == 0) {
            this.f8544d = "";
        } else {
            this.f8544d = str3;
        }
        if ((i8 & 16) == 0) {
            this.f8545e = "";
        } else {
            this.f8545e = str4;
        }
        if ((i8 & 32) == 0) {
            this.f8546f = "";
        } else {
            this.f8546f = str5;
        }
        if ((i8 & 64) == 0) {
            this.f8547g = "";
        } else {
            this.f8547g = str6;
        }
        if ((i8 & 128) == 0) {
            this.f8548h = "";
        } else {
            this.f8548h = str7;
        }
        if ((i8 & 256) == 0) {
            this.f8549i = C1157z.f3959m;
        } else {
            this.f8549i = list;
        }
    }

    /* renamed from: a */
    public final int m4499a() {
        String str;
        Integer m12394L0;
        C7047n c7047n = AbstractC2209P5.f8035a;
        String str2 = this.f8543c;
        C7045l m12323b = AbstractC2209P5.f8035a.m12323b(AbstractC10980c.m17932n(str2, "slug", str2), 0);
        if (m12323b == null || (str = (String) ((C1127I) m12323b.m12317a()).get(1)) == null || (m12394L0 = AbstractC7056w.m12394L0(str)) == null) {
            return 1;
        }
        return m12394L0.intValue();
    }

    /* renamed from: b */
    public final int m4500b() {
        return this.f8541a;
    }

    /* renamed from: c */
    public final String m4501c() {
        C7047n c7047n = AbstractC2209P5.f8035a;
        String str = this.f8543c;
        return AbstractC2209P5.f8035a.m12327g(AbstractC10980c.m17932n(str, "slug", str), "");
    }

    /* renamed from: d */
    public final String m4502d() {
        return this.f8543c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2370b6)) {
            return false;
        }
        C2370b6 c2370b6 = (C2370b6) obj;
        return this.f8541a == c2370b6.f8541a && AbstractC5444k.m9023c(this.f8542b, c2370b6.f8542b) && AbstractC5444k.m9023c(this.f8543c, c2370b6.f8543c) && AbstractC5444k.m9023c(this.f8544d, c2370b6.f8544d) && AbstractC5444k.m9023c(this.f8545e, c2370b6.f8545e) && AbstractC5444k.m9023c(this.f8546f, c2370b6.f8546f) && AbstractC5444k.m9023c(this.f8547g, c2370b6.f8547g) && AbstractC5444k.m9023c(this.f8548h, c2370b6.f8548h) && AbstractC5444k.m9023c(this.f8549i, c2370b6.f8549i);
    }

    public final int hashCode() {
        return this.f8549i.hashCode() + AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(this.f8541a * 31, 31, this.f8542b), 31, this.f8543c), 31, this.f8544d), 31, this.f8545e), 31, this.f8546f), 31, this.f8547g), 31, this.f8548h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HanimeVideo(id=");
        sb.append(this.f8541a);
        sb.append(", name=");
        sb.append(this.f8542b);
        sb.append(", slug=");
        sb.append(this.f8543c);
        sb.append(", searchTitles=");
        sb.append(this.f8544d);
        sb.append(", brand=");
        sb.append(this.f8545e);
        sb.append(", description=");
        sb.append(this.f8546f);
        sb.append(", posterUrl=");
        sb.append(this.f8547g);
        sb.append(", releasedAt=");
        sb.append(this.f8548h);
        sb.append(", tags=");
        return AbstractC0165m.m379B(sb, this.f8549i, ")");
    }
}

package p091K4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p048F4.C1084a;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p414v7.AbstractC11572P;
import p442z0.AbstractC12295c;

/* renamed from: K4.F9 */
/* loaded from: classes3.dex */
public final class C2073F9 {
    public static final C2059E9 Companion = new C2059E9();

    /* renamed from: j */
    public static final InterfaceC0908g[] f7529j = {null, null, null, null, null, null, null, null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C1084a(28))};

    /* renamed from: a */
    public final String f7530a;

    /* renamed from: b */
    public final String f7531b;

    /* renamed from: c */
    public final int f7532c;

    /* renamed from: d */
    public final String f7533d;

    /* renamed from: e */
    public final String f7534e;

    /* renamed from: f */
    public final String f7535f;

    /* renamed from: g */
    public final String f7536g;

    /* renamed from: h */
    public final boolean f7537h;

    /* renamed from: i */
    public final List f7538i;

    public /* synthetic */ C2073F9(int i8, String str, String str2, int i9, String str3, String str4, String str5, String str6, boolean z8, List list) {
        if (7 != (i8 & 7)) {
            AbstractC11572P.m18854e(i8, 7, C2045D9.INSTANCE.getDescriptor());
            throw null;
        }
        this.f7530a = str;
        this.f7531b = str2;
        this.f7532c = i9;
        if ((i8 & 8) == 0) {
            this.f7533d = null;
        } else {
            this.f7533d = str3;
        }
        if ((i8 & 16) == 0) {
            this.f7534e = null;
        } else {
            this.f7534e = str4;
        }
        if ((i8 & 32) == 0) {
            this.f7535f = null;
        } else {
            this.f7535f = str5;
        }
        if ((i8 & 64) == 0) {
            this.f7536g = null;
        } else {
            this.f7536g = str6;
        }
        if ((i8 & 128) == 0) {
            this.f7537h = false;
        } else {
            this.f7537h = z8;
        }
        if ((i8 & 256) == 0) {
            this.f7538i = C1157z.f3959m;
        } else {
            this.f7538i = list;
        }
    }

    /* renamed from: a */
    public final String m4231a() {
        String obj;
        boolean z8 = this.f7537h;
        int i8 = this.f7532c;
        String str = this.f7531b;
        String m8428G = (!z8 || i8 > 1) ? AbstractC5147m.m8428G(str, " ", AbstractC7049p.m12361j1(2, String.valueOf(i8))) : str;
        String str2 = this.f7533d;
        if (str2 == null || (obj = AbstractC7049p.m12333E1(str2).toString()) == null) {
            return m8428G;
        }
        if (obj.length() <= 0) {
            obj = null;
        }
        if (obj == null || obj.equalsIgnoreCase(m8428G)) {
            return m8428G;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" ");
        sb.append(i8);
        return (obj.equalsIgnoreCase(sb.toString()) || obj.equalsIgnoreCase(str)) ? m8428G : AbstractC5147m.m8428G(m8428G, ": ", obj);
    }

    /* renamed from: b */
    public final Integer m4232b() {
        int i8 = 0;
        String str = this.f7535f;
        if (str == null) {
            return null;
        }
        List m12369r1 = AbstractC7049p.m12369r1(str, new char[]{':'}, 0, 6);
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m12369r1, 10));
        Iterator it = m12369r1.iterator();
        while (it.hasNext()) {
            Integer m12394L0 = AbstractC7056w.m12394L0(AbstractC7049p.m12333E1((String) it.next()).toString());
            if (m12394L0 == null) {
                return null;
            }
            arrayList.add(m12394L0);
        }
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            i8 = (i8 * 60) + ((Number) obj).intValue();
        }
        int i10 = (i8 + 30) / 60;
        Integer valueOf = Integer.valueOf(i10);
        if (i10 > 0) {
            return valueOf;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2073F9)) {
            return false;
        }
        C2073F9 c2073f9 = (C2073F9) obj;
        return AbstractC5444k.m9023c(this.f7530a, c2073f9.f7530a) && AbstractC5444k.m9023c(this.f7531b, c2073f9.f7531b) && this.f7532c == c2073f9.f7532c && AbstractC5444k.m9023c(this.f7533d, c2073f9.f7533d) && AbstractC5444k.m9023c(this.f7534e, c2073f9.f7534e) && AbstractC5444k.m9023c(this.f7535f, c2073f9.f7535f) && AbstractC5444k.m9023c(this.f7536g, c2073f9.f7536g) && this.f7537h == c2073f9.f7537h && AbstractC5444k.m9023c(this.f7538i, c2073f9.f7538i);
    }

    public final int hashCode() {
        int m503d = (AbstractC0203L.m503d(this.f7530a.hashCode() * 31, 31, this.f7531b) + this.f7532c) * 31;
        String str = this.f7533d;
        int hashCode = (m503d + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f7534e;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f7535f;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f7536g;
        return this.f7538i.hashCode() + ((((hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + (this.f7537h ? 1231 : 1237)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OnePaceEpisode(slug=");
        sb.append(this.f7530a);
        sb.append(", arc=");
        sb.append(this.f7531b);
        sb.append(", part=");
        sb.append(this.f7532c);
        sb.append(", title=");
        sb.append(this.f7533d);
        sb.append(", description=");
        sb.append(this.f7534e);
        sb.append(", duration=");
        sb.append(this.f7535f);
        sb.append(", still=");
        sb.append(this.f7536g);
        sb.append(", special=");
        sb.append(this.f7537h);
        sb.append(", groups=");
        return AbstractC0165m.m379B(sb, this.f7538i, ")");
    }

    public C2073F9(String str, String str2, int i8, String str3, String str4, String str5, String str6, boolean z8, ArrayList arrayList) {
        this.f7530a = str;
        this.f7531b = str2;
        this.f7532c = i8;
        this.f7533d = str3;
        this.f7534e = str4;
        this.f7535f = str5;
        this.f7536g = str6;
        this.f7537h = z8;
        this.f7538i = arrayList;
    }
}

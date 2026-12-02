package p159S4;

import com.anilili.data.model.Category;
import com.anilili.data.model.Media;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import p100L4.C2880c2;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p322k7.C9528m0;
import p349o.AbstractC10303E;
import p395t2.AbstractC10980c;

/* renamed from: S4.g */
/* loaded from: classes.dex */
public final class C4148g {

    /* renamed from: a */
    public final Media f15380a;

    /* renamed from: b */
    public final List f15381b;

    /* renamed from: c */
    public final Category f15382c;

    /* renamed from: d */
    public final List f15383d;

    /* renamed from: e */
    public final boolean f15384e;

    /* renamed from: f */
    public final List f15385f;

    /* renamed from: g */
    public final boolean f15386g;

    /* renamed from: h */
    public final int f15387h;

    /* renamed from: i */
    public final boolean f15388i;

    /* renamed from: j */
    public final String f15389j;

    /* renamed from: k */
    public final String f15390k;

    public C4148g(Media media, List list, Category category, List list2, boolean z8, List list3, boolean z9, int i8, boolean z10, String str, String str2) {
        AbstractC5444k.m9028h(category, "preferredCategory");
        AbstractC5444k.m9028h(list3, "recommendations");
        this.f15380a = media;
        this.f15381b = list;
        this.f15382c = category;
        this.f15383d = list2;
        this.f15384e = z8;
        this.f15385f = list3;
        this.f15386g = z9;
        this.f15387h = i8;
        this.f15388i = z10;
        this.f15389j = str;
        this.f15390k = str2;
    }

    /* renamed from: a */
    public static C4148g m7332a(C4148g c4148g, Media media, List list, List list2, List list3, int i8, boolean z8, String str, String str2, int i9) {
        Media media2 = (i9 & 1) != 0 ? c4148g.f15380a : media;
        List list4 = (i9 & 2) != 0 ? c4148g.f15381b : list;
        Category category = c4148g.f15382c;
        List list5 = (i9 & 8) != 0 ? c4148g.f15383d : list2;
        boolean z9 = (i9 & 16) != 0 ? c4148g.f15384e : false;
        List list6 = (i9 & 32) != 0 ? c4148g.f15385f : list3;
        boolean z10 = (i9 & 64) != 0 ? c4148g.f15386g : false;
        int i10 = (i9 & 128) != 0 ? c4148g.f15387h : i8;
        boolean z11 = (i9 & 256) != 0 ? c4148g.f15388i : z8;
        String str3 = (i9 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? c4148g.f15389j : str;
        String str4 = (i9 & 1024) != 0 ? c4148g.f15390k : str2;
        c4148g.getClass();
        AbstractC5444k.m9028h(media2, "info");
        AbstractC5444k.m9028h(list4, "episodes");
        AbstractC5444k.m9028h(category, "preferredCategory");
        AbstractC5444k.m9028h(list5, "series");
        AbstractC5444k.m9028h(list6, "recommendations");
        return new C4148g(media2, list4, category, list5, z9, list6, z10, i10, z11, str3, str4);
    }

    /* renamed from: b */
    public final Map m7333b() {
        return AbstractC4153h1.m7341c(m7334c(), C4145f.f15355u);
    }

    /* renamed from: c */
    public final ArrayList m7334c() {
        return AbstractC4092M0.m7269h(this.f15383d, this.f15380a);
    }

    /* renamed from: d */
    public final Media m7335d() {
        Object obj;
        ArrayList m7334c = m7334c();
        int size = m7334c.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                obj = null;
                break;
            }
            obj = m7334c.get(i8);
            i8++;
            if (((Media) obj).getId() == this.f15387h) {
                break;
            }
        }
        Media media = (Media) obj;
        return media == null ? this.f15380a : media;
    }

    /* renamed from: e */
    public final int m7336e() {
        return this.f15387h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4148g)) {
            return false;
        }
        C4148g c4148g = (C4148g) obj;
        return AbstractC5444k.m9023c(this.f15380a, c4148g.f15380a) && AbstractC5444k.m9023c(this.f15381b, c4148g.f15381b) && this.f15382c == c4148g.f15382c && AbstractC5444k.m9023c(this.f15383d, c4148g.f15383d) && this.f15384e == c4148g.f15384e && AbstractC5444k.m9023c(this.f15385f, c4148g.f15385f) && this.f15386g == c4148g.f15386g && this.f15387h == c4148g.f15387h && this.f15388i == c4148g.f15388i && AbstractC5444k.m9023c(this.f15389j, c4148g.f15389j) && AbstractC5444k.m9023c(this.f15390k, c4148g.f15390k);
    }

    /* renamed from: f */
    public final ArrayList m7337f() {
        ArrayList m7338g = m7338g();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = m7338g.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m7338g.get(i8);
            i8++;
            linkedHashSet.add(Integer.valueOf(((C4119V1) obj).m7324b().getId()));
        }
        List list = this.f15385f;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            Media media = (Media) obj2;
            if (media.getId() != this.f15380a.getId() && !linkedHashSet.contains(Integer.valueOf(media.getId()))) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public final ArrayList m7338g() {
        return AbstractC4125X1.m7327a(this.f15380a, this.f15383d, m7334c(), ((Boolean) ((C9528m0) C2880c2.f10135L.f40064m).getValue()).booleanValue());
    }

    public final int hashCode() {
        int m17930l = (AbstractC10980c.m17930l(this.f15388i) + ((((AbstractC10980c.m17930l(this.f15386g) + AbstractC10303E.m16462p((AbstractC10980c.m17930l(this.f15384e) + AbstractC10303E.m16462p((this.f15382c.hashCode() + AbstractC10303E.m16462p(this.f15380a.hashCode() * 31, 31, this.f15381b)) * 31, 31, this.f15383d)) * 31, 31, this.f15385f)) * 31) + this.f15387h) * 31)) * 31;
        String str = this.f15389j;
        int hashCode = (m17930l + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f15390k;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DetailData(info=");
        sb.append(this.f15380a);
        sb.append(", episodes=");
        sb.append(this.f15381b);
        sb.append(", preferredCategory=");
        sb.append(this.f15382c);
        sb.append(", series=");
        sb.append(this.f15383d);
        sb.append(", seriesLoading=");
        sb.append(this.f15384e);
        sb.append(", recommendations=");
        sb.append(this.f15385f);
        sb.append(", recommendationsLoading=");
        sb.append(this.f15386g);
        sb.append(", selectedSeasonId=");
        sb.append(this.f15387h);
        sb.append(", seasonEpisodesLoading=");
        sb.append(this.f15388i);
        sb.append(", logo=");
        sb.append(this.f15389j);
        sb.append(", pageLogo=");
        return AbstractC5147m.m8448s(sb, this.f15390k, ")");
    }
}

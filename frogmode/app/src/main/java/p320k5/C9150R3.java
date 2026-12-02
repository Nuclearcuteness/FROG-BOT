package p320k5;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p008B.AbstractC0203L;
import p050F6.AbstractC1147p;
import p195W6.AbstractC5444k;
import p304j$.time.LocalDate;
import p349o.AbstractC10303E;

/* renamed from: k5.R3 */
/* loaded from: classes3.dex */
public final class C9150R3 {

    /* renamed from: a */
    public final String f38451a;

    /* renamed from: b */
    public final String f38452b;

    /* renamed from: c */
    public final String f38453c;

    /* renamed from: d */
    public final String f38454d;

    /* renamed from: e */
    public final String f38455e;

    /* renamed from: f */
    public final List f38456f;

    /* renamed from: g */
    public final String f38457g;

    /* renamed from: h */
    public final LocalDate f38458h;

    /* renamed from: i */
    public final Long f38459i;

    /* renamed from: j */
    public final EnumC9351m3 f38460j;

    /* renamed from: k */
    public final String f38461k;

    /* renamed from: l */
    public final String f38462l;

    /* renamed from: m */
    public final LocalDate f38463m;

    public C9150R3(String str, String str2, String str3, String str4, String str5, List list, String str6, LocalDate localDate, Long l8, EnumC9351m3 enumC9351m3, String str7, String str8, LocalDate localDate2) {
        AbstractC5444k.m9028h(str, "time");
        AbstractC5444k.m9028h(str2, "title");
        AbstractC5444k.m9028h(list, "channels");
        AbstractC5444k.m9028h(str6, "sourceCategory");
        this.f38451a = str;
        this.f38452b = str2;
        this.f38453c = str3;
        this.f38454d = str4;
        this.f38455e = str5;
        this.f38456f = list;
        this.f38457g = str6;
        this.f38458h = localDate;
        this.f38459i = l8;
        this.f38460j = enumC9351m3;
        this.f38461k = str7;
        this.f38462l = str8;
        this.f38463m = localDate2;
    }

    /* renamed from: a */
    public static C9150R3 m15282a(C9150R3 c9150r3, String str, String str2, ArrayList arrayList, Long l8, EnumC9351m3 enumC9351m3, String str3, String str4, int i8) {
        String str5 = c9150r3.f38451a;
        String str6 = c9150r3.f38452b;
        String str7 = (i8 & 4) != 0 ? c9150r3.f38453c : str;
        String str8 = c9150r3.f38454d;
        String str9 = (i8 & 16) != 0 ? c9150r3.f38455e : str2;
        List list = (i8 & 32) != 0 ? c9150r3.f38456f : arrayList;
        String str10 = c9150r3.f38457g;
        LocalDate localDate = c9150r3.f38458h;
        Long l9 = (i8 & 256) != 0 ? c9150r3.f38459i : l8;
        EnumC9351m3 enumC9351m32 = (i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? c9150r3.f38460j : enumC9351m3;
        String str11 = (i8 & 1024) != 0 ? c9150r3.f38461k : str3;
        String str12 = (i8 & 2048) != 0 ? c9150r3.f38462l : str4;
        LocalDate localDate2 = c9150r3.f38463m;
        c9150r3.getClass();
        AbstractC5444k.m9028h(str5, "time");
        AbstractC5444k.m9028h(str6, "title");
        AbstractC5444k.m9028h(list, "channels");
        AbstractC5444k.m9028h(str10, "sourceCategory");
        AbstractC5444k.m9028h(str11, "statusLabel");
        AbstractC5444k.m9028h(str12, "fixtureId");
        return new C9150R3(str5, str6, str7, str8, str9, list, str10, localDate, l9, enumC9351m32, str11, str12, localDate2);
    }

    /* renamed from: b */
    public final boolean m15283b() {
        if (!m15284c()) {
            return false;
        }
        EnumC9351m3 enumC9351m3 = this.f38460j;
        return enumC9351m3 == null || enumC9351m3 == EnumC9351m3.f39393m;
    }

    /* renamed from: c */
    public final boolean m15284c() {
        return !m15285d().isEmpty();
    }

    /* renamed from: d */
    public final ArrayList m15285d() {
        ArrayList m2318d1 = AbstractC1147p.m2318d1(this.f38456f, new C9159S3(this.f38455e, this.f38453c));
        ArrayList arrayList = new ArrayList();
        int size = m2318d1.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj = m2318d1.get(i9);
            i9++;
            C9352m4 c9352m4 = C9352m4.f39410a;
            String str = ((C9159S3) obj).f38505a;
            AbstractC5444k.m9028h(str, "id");
            if (C9352m4.f39411b.m12325e(str)) {
                int i10 = 0;
                while (true) {
                    if (i10 >= str.length()) {
                        break;
                    }
                    if (str.charAt(i10) != '0') {
                        arrayList.add(obj);
                        break;
                    }
                    i10++;
                }
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        while (i8 < size2) {
            Object obj2 = arrayList.get(i8);
            i8++;
            if (hashSet.add(((C9159S3) obj2).f38505a)) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9150R3)) {
            return false;
        }
        C9150R3 c9150r3 = (C9150R3) obj;
        return AbstractC5444k.m9023c(this.f38451a, c9150r3.f38451a) && AbstractC5444k.m9023c(this.f38452b, c9150r3.f38452b) && AbstractC5444k.m9023c(this.f38453c, c9150r3.f38453c) && AbstractC5444k.m9023c(this.f38454d, c9150r3.f38454d) && AbstractC5444k.m9023c(this.f38455e, c9150r3.f38455e) && AbstractC5444k.m9023c(this.f38456f, c9150r3.f38456f) && AbstractC5444k.m9023c(this.f38457g, c9150r3.f38457g) && AbstractC5444k.m9023c(this.f38458h, c9150r3.f38458h) && AbstractC5444k.m9023c(this.f38459i, c9150r3.f38459i) && this.f38460j == c9150r3.f38460j && AbstractC5444k.m9023c(this.f38461k, c9150r3.f38461k) && AbstractC5444k.m9023c(this.f38462l, c9150r3.f38462l) && AbstractC5444k.m9023c(this.f38463m, c9150r3.f38463m);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(AbstractC10303E.m16462p(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(this.f38451a.hashCode() * 31, 31, this.f38452b), 31, this.f38453c), 31, this.f38454d), 31, this.f38455e), 31, this.f38456f), 31, this.f38457g);
        LocalDate localDate = this.f38458h;
        int hashCode = (m503d + (localDate == null ? 0 : localDate.hashCode())) * 31;
        Long l8 = this.f38459i;
        int hashCode2 = (hashCode + (l8 == null ? 0 : l8.hashCode())) * 31;
        EnumC9351m3 enumC9351m3 = this.f38460j;
        int m503d2 = AbstractC0203L.m503d(AbstractC0203L.m503d((hashCode2 + (enumC9351m3 == null ? 0 : enumC9351m3.hashCode())) * 31, 31, this.f38461k), 31, this.f38462l);
        LocalDate localDate2 = this.f38463m;
        return m503d2 + (localDate2 != null ? localDate2.hashCode() : 0);
    }

    public final String toString() {
        return "Event(time=" + this.f38451a + ", title=" + this.f38452b + ", channelName=" + this.f38453c + ", category=" + this.f38454d + ", channelId=" + this.f38455e + ", channels=" + this.f38456f + ", sourceCategory=" + this.f38457g + ", date=" + this.f38458h + ", verifiedStart=" + this.f38459i + ", liveState=" + this.f38460j + ", statusLabel=" + this.f38461k + ", fixtureId=" + this.f38462l + ", guideDate=" + this.f38463m + ")";
    }
}

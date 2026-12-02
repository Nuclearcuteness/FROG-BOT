package p329l5;

import java.util.Set;
import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p320k5.EnumC9351m3;
import p442z0.AbstractC12295c;

/* renamed from: l5.T6 */
/* loaded from: classes3.dex */
public final class C9765T6 {

    /* renamed from: a */
    public final String f41341a;

    /* renamed from: b */
    public final String f41342b;

    /* renamed from: c */
    public final String f41343c;

    /* renamed from: d */
    public final Long f41344d;

    /* renamed from: e */
    public final Integer f41345e;

    /* renamed from: f */
    public final String f41346f;

    /* renamed from: g */
    public final String f41347g;

    /* renamed from: h */
    public final boolean f41348h;

    /* renamed from: i */
    public final String f41349i;

    /* renamed from: j */
    public final Set f41350j;

    /* renamed from: k */
    public final EnumC9351m3 f41351k;

    /* renamed from: l */
    public final String f41352l;

    public C9765T6(String str, String str2, String str3, Long l8, Integer num, String str4, String str5, boolean z8, String str6, Set set, EnumC9351m3 enumC9351m3, String str7) {
        AbstractC5444k.m9028h(str, "title");
        AbstractC5444k.m9028h(str2, "subtitle");
        AbstractC5444k.m9028h(str3, "cover");
        AbstractC5444k.m9028h(str4, "query");
        AbstractC5444k.m9028h(str6, "channelKey");
        this.f41341a = str;
        this.f41342b = str2;
        this.f41343c = str3;
        this.f41344d = l8;
        this.f41345e = num;
        this.f41346f = str4;
        this.f41347g = str5;
        this.f41348h = z8;
        this.f41349i = str6;
        this.f41350j = set;
        this.f41351k = enumC9351m3;
        this.f41352l = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9765T6)) {
            return false;
        }
        C9765T6 c9765t6 = (C9765T6) obj;
        return AbstractC5444k.m9023c(this.f41341a, c9765t6.f41341a) && AbstractC5444k.m9023c(this.f41342b, c9765t6.f41342b) && AbstractC5444k.m9023c(this.f41343c, c9765t6.f41343c) && AbstractC5444k.m9023c(this.f41344d, c9765t6.f41344d) && AbstractC5444k.m9023c(this.f41345e, c9765t6.f41345e) && AbstractC5444k.m9023c(this.f41346f, c9765t6.f41346f) && AbstractC5444k.m9023c(this.f41347g, c9765t6.f41347g) && this.f41348h == c9765t6.f41348h && AbstractC5444k.m9023c(this.f41349i, c9765t6.f41349i) && AbstractC5444k.m9023c(this.f41350j, c9765t6.f41350j) && this.f41351k == c9765t6.f41351k && AbstractC5444k.m9023c(this.f41352l, c9765t6.f41352l);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(AbstractC0203L.m503d(this.f41341a.hashCode() * 31, 31, this.f41342b), 31, this.f41343c);
        Long l8 = this.f41344d;
        int hashCode = (m503d + (l8 == null ? 0 : l8.hashCode())) * 31;
        Integer num = this.f41345e;
        int hashCode2 = (this.f41350j.hashCode() + AbstractC0203L.m503d((AbstractC0203L.m503d(AbstractC0203L.m503d((hashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.f41346f), 31, this.f41347g) + (this.f41348h ? 1231 : 1237)) * 31, 31, this.f41349i)) * 31;
        EnumC9351m3 enumC9351m3 = this.f41351k;
        return this.f41352l.hashCode() + ((hashCode2 + (enumC9351m3 != null ? enumC9351m3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReleaseRow(title=");
        sb.append(this.f41341a);
        sb.append(", subtitle=");
        sb.append(this.f41342b);
        sb.append(", cover=");
        sb.append(this.f41343c);
        sb.append(", time=");
        sb.append(this.f41344d);
        sb.append(", id=");
        sb.append(this.f41345e);
        sb.append(", query=");
        sb.append(this.f41346f);
        sb.append(", category=");
        sb.append(this.f41347g);
        sb.append(", liveCandidate=");
        sb.append(this.f41348h);
        sb.append(", channelKey=");
        sb.append(this.f41349i);
        sb.append(", channelKeys=");
        sb.append(this.f41350j);
        sb.append(", liveState=");
        sb.append(this.f41351k);
        sb.append(", statusLabel=");
        return AbstractC5147m.m8448s(sb, this.f41352l, ")");
    }

    public /* synthetic */ C9765T6(String str, String str2, String str3, Long l8, Integer num, String str4) {
        this(str, str2, str3, l8, num, str4, "", true, str4, AbstractC12295c.m19518M(str4), null, "");
    }
}

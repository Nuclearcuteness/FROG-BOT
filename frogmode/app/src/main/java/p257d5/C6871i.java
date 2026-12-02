package p257d5;

import java.util.List;
import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: d5.i */
/* loaded from: classes3.dex */
public final class C6871i {

    /* renamed from: a */
    public final String f27510a;

    /* renamed from: b */
    public final String f27511b;

    /* renamed from: c */
    public final String f27512c;

    /* renamed from: d */
    public final String f27513d;

    /* renamed from: e */
    public final List f27514e;

    /* renamed from: f */
    public final boolean f27515f;

    /* renamed from: g */
    public final String f27516g;

    /* renamed from: h */
    public final Long f27517h;

    /* renamed from: i */
    public final String f27518i;

    /* renamed from: j */
    public final String f27519j;

    /* renamed from: k */
    public final String f27520k;

    /* renamed from: l */
    public final String f27521l;

    public C6871i(String str, String str2, String str3, String str4, List list, boolean z8, String str5, Long l8, String str6, String str7, String str8, String str9) {
        AbstractC5444k.m9028h(str, "key");
        AbstractC5444k.m9028h(str2, "title");
        AbstractC5444k.m9028h(str3, "cover");
        AbstractC5444k.m9028h(str4, "subtitle");
        AbstractC5444k.m9028h(str7, "sourceLabel");
        AbstractC5444k.m9028h(str8, "sourceUrl");
        AbstractC5444k.m9028h(str9, "note");
        this.f27510a = str;
        this.f27511b = str2;
        this.f27512c = str3;
        this.f27513d = str4;
        this.f27514e = list;
        this.f27515f = z8;
        this.f27516g = str5;
        this.f27517h = l8;
        this.f27518i = str6;
        this.f27519j = str7;
        this.f27520k = str8;
        this.f27521l = str9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6871i)) {
            return false;
        }
        C6871i c6871i = (C6871i) obj;
        return AbstractC5444k.m9023c(this.f27510a, c6871i.f27510a) && AbstractC5444k.m9023c(this.f27511b, c6871i.f27511b) && AbstractC5444k.m9023c(this.f27512c, c6871i.f27512c) && AbstractC5444k.m9023c(this.f27513d, c6871i.f27513d) && AbstractC5444k.m9023c(this.f27514e, c6871i.f27514e) && this.f27515f == c6871i.f27515f && AbstractC5444k.m9023c(this.f27516g, c6871i.f27516g) && AbstractC5444k.m9023c(this.f27517h, c6871i.f27517h) && AbstractC5444k.m9023c(this.f27518i, c6871i.f27518i) && AbstractC5444k.m9023c(this.f27519j, c6871i.f27519j) && AbstractC5444k.m9023c(this.f27520k, c6871i.f27520k) && AbstractC5444k.m9023c(this.f27521l, c6871i.f27521l);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d((AbstractC10303E.m16462p(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(this.f27510a.hashCode() * 31, 31, this.f27511b), 31, this.f27512c), 31, this.f27513d), 31, this.f27514e) + (this.f27515f ? 1231 : 1237)) * 31, 31, this.f27516g);
        Long l8 = this.f27517h;
        return this.f27521l.hashCode() + AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d((m503d + (l8 == null ? 0 : l8.hashCode())) * 31, 31, this.f27518i), 31, this.f27519j), 31, this.f27520k);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScheduleEntry(key=");
        sb.append(this.f27510a);
        sb.append(", title=");
        sb.append(this.f27511b);
        sb.append(", cover=");
        sb.append(this.f27512c);
        sb.append(", subtitle=");
        sb.append(this.f27513d);
        sb.append(", tags=");
        sb.append(this.f27514e);
        sb.append(", upcoming=");
        sb.append(this.f27515f);
        sb.append(", status=");
        sb.append(this.f27516g);
        sb.append(", time=");
        sb.append(this.f27517h);
        sb.append(", timingLabel=");
        sb.append(this.f27518i);
        sb.append(", sourceLabel=");
        sb.append(this.f27519j);
        sb.append(", sourceUrl=");
        sb.append(this.f27520k);
        sb.append(", note=");
        return AbstractC5147m.m8448s(sb, this.f27521l, ")");
    }
}

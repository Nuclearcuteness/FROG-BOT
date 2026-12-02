package p005A4;

import java.util.List;
import p085J7.AbstractC1957d;
import p195W6.AbstractC5444k;

/* renamed from: A4.t */
/* loaded from: classes3.dex */
public final class C0172t {

    /* renamed from: a */
    public final int f613a;

    /* renamed from: b */
    public final int f614b;

    /* renamed from: c */
    public final int f615c;

    /* renamed from: d */
    public final int f616d;

    /* renamed from: e */
    public final int f617e;

    /* renamed from: f */
    public final int f618f;

    /* renamed from: g */
    public final int f619g;

    /* renamed from: h */
    public final List f620h;

    public C0172t(int i8, int i9, int i10, int i11, int i12, int i13, int i14, List list) {
        AbstractC5444k.m9028h(list, "warnings");
        this.f613a = i8;
        this.f614b = i9;
        this.f615c = i10;
        this.f616d = i11;
        this.f617e = i12;
        this.f618f = i13;
        this.f619g = i14;
        this.f620h = list;
    }

    /* renamed from: a */
    public final String m419a() {
        return AbstractC1957d.m4069d(this.f613a, this.f614b, this.f615c, this.f616d, this.f617e, this.f618f, this.f619g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0172t)) {
            return false;
        }
        C0172t c0172t = (C0172t) obj;
        return this.f613a == c0172t.f613a && this.f614b == c0172t.f614b && this.f615c == c0172t.f615c && this.f616d == c0172t.f616d && this.f617e == c0172t.f617e && this.f618f == c0172t.f618f && this.f619g == c0172t.f619g && AbstractC5444k.m9023c(this.f620h, c0172t.f620h);
    }

    public final int hashCode() {
        return this.f620h.hashCode() + (((((((((((((this.f613a * 31) + this.f614b) * 31) + this.f615c) * 31) + this.f616d) * 31) + this.f617e) * 31) + this.f618f) * 31) + this.f619g) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestoreSummary(settings=");
        sb.append(this.f613a);
        sb.append(", watchlist=");
        sb.append(this.f614b);
        sb.append(", history=");
        sb.append(this.f615c);
        sb.append(", searchHistory=");
        sb.append(this.f616d);
        sb.append(", logins=");
        sb.append(this.f617e);
        sb.append(", customLists=");
        sb.append(this.f618f);
        sb.append(", watched=");
        sb.append(this.f619g);
        sb.append(", warnings=");
        return AbstractC0165m.m379B(sb, this.f620h, ")");
    }
}

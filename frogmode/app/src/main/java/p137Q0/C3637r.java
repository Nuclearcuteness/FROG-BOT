package p137Q0;

import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p395t2.AbstractC10980c;

/* renamed from: Q0.r */
/* loaded from: classes.dex */
public final class C3637r {

    /* renamed from: a */
    public final C3620a f13185a;

    /* renamed from: b */
    public final int f13186b;

    /* renamed from: c */
    public final int f13187c;

    /* renamed from: d */
    public final int f13188d;

    /* renamed from: e */
    public final int f13189e;

    /* renamed from: f */
    public final float f13190f;

    /* renamed from: g */
    public final float f13191g;

    public C3637r(C3620a c3620a, int i8, int i9, int i10, int i11, float f8, float f9) {
        this.f13185a = c3620a;
        this.f13186b = i8;
        this.f13187c = i9;
        this.f13188d = i10;
        this.f13189e = i11;
        this.f13190f = f8;
        this.f13191g = f9;
    }

    /* renamed from: a */
    public final long m6768a(long j8, boolean z8) {
        if (z8) {
            long j9 = C3616L.f13119b;
            if (C3616L.m6716a(j8, j9)) {
                return j9;
            }
        }
        int i8 = C3616L.f13120c;
        int i9 = (int) (j8 >> 32);
        int i10 = this.f13186b;
        return AbstractC3489c.m6471m(i9 + i10, ((int) (j8 & 4294967295L)) + i10);
    }

    /* renamed from: b */
    public final int m6769b(int i8) {
        int i9 = this.f13187c;
        int i10 = this.f13186b;
        return AbstractC3487a.m6301E(i8, i10, i9) - i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3637r)) {
            return false;
        }
        C3637r c3637r = (C3637r) obj;
        return this.f13185a.equals(c3637r.f13185a) && this.f13186b == c3637r.f13186b && this.f13187c == c3637r.f13187c && this.f13188d == c3637r.f13188d && this.f13189e == c3637r.f13189e && Float.compare(this.f13190f, c3637r.f13190f) == 0 && Float.compare(this.f13191g, c3637r.f13191g) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f13191g) + AbstractC10980c.m17928j(this.f13190f, ((((((((this.f13185a.hashCode() * 31) + this.f13186b) * 31) + this.f13187c) * 31) + this.f13188d) * 31) + this.f13189e) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphInfo(paragraph=");
        sb.append(this.f13185a);
        sb.append(", startIndex=");
        sb.append(this.f13186b);
        sb.append(", endIndex=");
        sb.append(this.f13187c);
        sb.append(", startLineIndex=");
        sb.append(this.f13188d);
        sb.append(", endLineIndex=");
        sb.append(this.f13189e);
        sb.append(", top=");
        sb.append(this.f13190f);
        sb.append(", bottom=");
        return AbstractC10980c.m17933o(sb, this.f13191g, ')');
    }
}

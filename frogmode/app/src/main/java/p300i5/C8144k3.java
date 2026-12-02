package p300i5;

import p008B.AbstractC0203L;
import p244c1.C6450e;
import p244c1.C6460o;
import p244c1.C6461p;
import p271f3.AbstractC7166j;
import p395t2.AbstractC10980c;

/* renamed from: i5.k3 */
/* loaded from: classes3.dex */
public final class C8144k3 {

    /* renamed from: a */
    public final float f34692a;

    /* renamed from: b */
    public final float f34693b;

    /* renamed from: c */
    public final float f34694c;

    /* renamed from: d */
    public final float f34695d;

    /* renamed from: e */
    public final float f34696e;

    /* renamed from: f */
    public final float f34697f;

    /* renamed from: g */
    public final float f34698g;

    /* renamed from: h */
    public final long f34699h;

    /* renamed from: i */
    public final long f34700i;

    /* renamed from: j */
    public final float f34701j;

    /* renamed from: k */
    public final boolean f34702k;

    /* renamed from: l */
    public final boolean f34703l;

    public C8144k3(float f8, float f9, float f10, float f11, float f12, float f13, float f14, long j8, long j9, float f15, boolean z8, boolean z9) {
        this.f34692a = f8;
        this.f34693b = f9;
        this.f34694c = f10;
        this.f34695d = f11;
        this.f34696e = f12;
        this.f34697f = f13;
        this.f34698g = f14;
        this.f34699h = j8;
        this.f34700i = j9;
        this.f34701j = f15;
        this.f34702k = z8;
        this.f34703l = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8144k3)) {
            return false;
        }
        C8144k3 c8144k3 = (C8144k3) obj;
        return C6450e.m11067b(this.f34692a, c8144k3.f34692a) && C6450e.m11067b(this.f34693b, c8144k3.f34693b) && C6450e.m11067b(this.f34694c, c8144k3.f34694c) && C6450e.m11067b(this.f34695d, c8144k3.f34695d) && C6450e.m11067b(this.f34696e, c8144k3.f34696e) && C6450e.m11067b(this.f34697f, c8144k3.f34697f) && C6450e.m11067b(this.f34698g, c8144k3.f34698g) && C6460o.m11151a(this.f34699h, c8144k3.f34699h) && C6460o.m11151a(this.f34700i, c8144k3.f34700i) && C6450e.m11067b(this.f34701j, c8144k3.f34701j) && this.f34702k == c8144k3.f34702k && this.f34703l == c8144k3.f34703l;
    }

    public final int hashCode() {
        int m17928j = AbstractC10980c.m17928j(this.f34698g, AbstractC10980c.m17928j(this.f34697f, AbstractC10980c.m17928j(this.f34696e, AbstractC10980c.m17928j(this.f34695d, AbstractC10980c.m17928j(this.f34694c, AbstractC10980c.m17928j(this.f34693b, Float.floatToIntBits(this.f34692a) * 31, 31), 31), 31), 31), 31), 31);
        C6461p[] c6461pArr = C6460o.f26003b;
        return ((AbstractC10980c.m17928j(this.f34701j, (AbstractC7166j.m12518l(this.f34700i) + ((AbstractC7166j.m12518l(this.f34699h) + m17928j) * 31)) * 31, 31) + (this.f34702k ? 1231 : 1237)) * 31) + (this.f34703l ? 1231 : 1237);
    }

    public final String toString() {
        String m11068c = C6450e.m11068c(this.f34692a);
        String m11068c2 = C6450e.m11068c(this.f34693b);
        String m11068c3 = C6450e.m11068c(this.f34694c);
        String m11068c4 = C6450e.m11068c(this.f34695d);
        String m11068c5 = C6450e.m11068c(this.f34696e);
        String m11068c6 = C6450e.m11068c(this.f34697f);
        String m11068c7 = C6450e.m11068c(this.f34698g);
        String m11154d = C6460o.m11154d(this.f34699h);
        String m11154d2 = C6460o.m11154d(this.f34700i);
        String m11068c8 = C6450e.m11068c(this.f34701j);
        StringBuilder m519t = AbstractC0203L.m519t("PlayerLayoutMetrics(horizontalPadding=", m11068c, ", barTopPadding=", m11068c2, ", centerGap=");
        AbstractC0203L.m525z(m519t, m11068c3, ", playButtonSize=", m11068c4, ", playGlyphSize=");
        AbstractC0203L.m525z(m519t, m11068c5, ", seekTrackHeight=", m11068c6, ", seekTouchHeight=");
        AbstractC0203L.m525z(m519t, m11068c7, ", timeTextSize=", m11154d, ", titleTextSize=");
        AbstractC0203L.m525z(m519t, m11154d2, ", edgeInset=", m11068c8, ", showPillLabels=");
        m519t.append(this.f34702k);
        m519t.append(", compactHeight=");
        return AbstractC7166j.m12520n(")", m519t, this.f34703l);
    }
}

package p125O4;

import android.text.Layout;
import p395t2.AbstractC10980c;

/* renamed from: O4.D */
/* loaded from: classes3.dex */
public final class C3262D {

    /* renamed from: a */
    public final float f11770a;

    /* renamed from: b */
    public final int f11771b;

    /* renamed from: c */
    public final int f11772c;

    /* renamed from: d */
    public final float f11773d;

    /* renamed from: e */
    public final int f11774e;

    /* renamed from: f */
    public final float f11775f;

    /* renamed from: g */
    public final int f11776g;

    /* renamed from: h */
    public final float f11777h;

    /* renamed from: i */
    public final int f11778i;

    /* renamed from: j */
    public final Layout.Alignment f11779j;

    /* renamed from: k */
    public final Layout.Alignment f11780k;

    public C3262D(float f8, int i8, int i9, float f9, int i10, float f10, int i11, float f11, int i12, Layout.Alignment alignment, Layout.Alignment alignment2) {
        this.f11770a = f8;
        this.f11771b = i8;
        this.f11772c = i9;
        this.f11773d = f9;
        this.f11774e = i10;
        this.f11775f = f10;
        this.f11776g = i11;
        this.f11777h = f11;
        this.f11778i = i12;
        this.f11779j = alignment;
        this.f11780k = alignment2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3262D)) {
            return false;
        }
        C3262D c3262d = (C3262D) obj;
        return Float.compare(this.f11770a, c3262d.f11770a) == 0 && this.f11771b == c3262d.f11771b && this.f11772c == c3262d.f11772c && Float.compare(this.f11773d, c3262d.f11773d) == 0 && this.f11774e == c3262d.f11774e && Float.compare(this.f11775f, c3262d.f11775f) == 0 && this.f11776g == c3262d.f11776g && Float.compare(this.f11777h, c3262d.f11777h) == 0 && this.f11778i == c3262d.f11778i && this.f11779j == c3262d.f11779j && this.f11780k == c3262d.f11780k;
    }

    public final int hashCode() {
        int m17928j = (AbstractC10980c.m17928j(this.f11777h, (AbstractC10980c.m17928j(this.f11775f, (AbstractC10980c.m17928j(this.f11773d, ((((Float.floatToIntBits(this.f11770a) * 31) + this.f11771b) * 31) + this.f11772c) * 31, 31) + this.f11774e) * 31, 31) + this.f11776g) * 31, 31) + this.f11778i) * 31;
        Layout.Alignment alignment = this.f11779j;
        int hashCode = (m17928j + (alignment == null ? 0 : alignment.hashCode())) * 31;
        Layout.Alignment alignment2 = this.f11780k;
        return hashCode + (alignment2 != null ? alignment2.hashCode() : 0);
    }

    public final String toString() {
        return "CueBox(line=" + this.f11770a + ", lineType=" + this.f11771b + ", lineAnchor=" + this.f11772c + ", position=" + this.f11773d + ", positionAnchor=" + this.f11774e + ", size=" + this.f11775f + ", verticalType=" + this.f11776g + ", textSize=" + this.f11777h + ", textSizeType=" + this.f11778i + ", textAlignment=" + this.f11779j + ", multiRowAlignment=" + this.f11780k + ")";
    }
}

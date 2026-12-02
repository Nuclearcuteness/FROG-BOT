package p125O4;

import android.text.Layout;
import p395t2.AbstractC10980c;

/* renamed from: O4.O2 */
/* loaded from: classes3.dex */
public final class C3309O2 {

    /* renamed from: a */
    public final int f11902a;

    /* renamed from: b */
    public final float f11903b;

    /* renamed from: c */
    public final int f11904c;

    /* renamed from: d */
    public final float f11905d;

    /* renamed from: e */
    public final int f11906e;

    /* renamed from: f */
    public final float f11907f;

    /* renamed from: g */
    public final int f11908g;

    /* renamed from: h */
    public final Layout.Alignment f11909h;

    /* renamed from: i */
    public final Layout.Alignment f11910i;

    public C3309O2(int i8, float f8, int i9, float f9, int i10, float f10, int i11, Layout.Alignment alignment, Layout.Alignment alignment2) {
        this.f11902a = i8;
        this.f11903b = f8;
        this.f11904c = i9;
        this.f11905d = f9;
        this.f11906e = i10;
        this.f11907f = f10;
        this.f11908g = i11;
        this.f11909h = alignment;
        this.f11910i = alignment2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3309O2)) {
            return false;
        }
        C3309O2 c3309o2 = (C3309O2) obj;
        return this.f11902a == c3309o2.f11902a && Float.compare(this.f11903b, c3309o2.f11903b) == 0 && this.f11904c == c3309o2.f11904c && Float.compare(this.f11905d, c3309o2.f11905d) == 0 && this.f11906e == c3309o2.f11906e && Float.compare(this.f11907f, c3309o2.f11907f) == 0 && this.f11908g == c3309o2.f11908g && this.f11909h == c3309o2.f11909h && this.f11910i == c3309o2.f11910i;
    }

    public final int hashCode() {
        int m17928j = (AbstractC10980c.m17928j(this.f11907f, (AbstractC10980c.m17928j(this.f11905d, (AbstractC10980c.m17928j(this.f11903b, this.f11902a * 31, 31) + this.f11904c) * 31, 31) + this.f11906e) * 31, 31) + this.f11908g) * 31;
        Layout.Alignment alignment = this.f11909h;
        int hashCode = (m17928j + (alignment == null ? 0 : alignment.hashCode())) * 31;
        Layout.Alignment alignment2 = this.f11910i;
        return hashCode + (alignment2 != null ? alignment2.hashCode() : 0);
    }

    public final String toString() {
        return "StackBox(lineAnchor=" + this.f11902a + ", position=" + this.f11903b + ", positionAnchor=" + this.f11904c + ", size=" + this.f11905d + ", verticalType=" + this.f11906e + ", textSize=" + this.f11907f + ", textSizeType=" + this.f11908g + ", textAlignment=" + this.f11909h + ", multiRowAlignment=" + this.f11910i + ")";
    }
}

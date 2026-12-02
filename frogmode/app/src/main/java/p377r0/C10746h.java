package p377r0;

import p395t2.AbstractC10980c;

/* renamed from: r0.h */
/* loaded from: classes.dex */
public final class C10746h extends AbstractC10743e {

    /* renamed from: a */
    public final float f45706a;

    /* renamed from: b */
    public final float f45707b;

    /* renamed from: c */
    public final int f45708c;

    /* renamed from: d */
    public final int f45709d;

    public C10746h(float f8, float f9, int i8, int i9, int i10) {
        f9 = (i10 & 2) != 0 ? 4.0f : f9;
        i8 = (i10 & 4) != 0 ? 0 : i8;
        i9 = (i10 & 8) != 0 ? 0 : i9;
        this.f45706a = f8;
        this.f45707b = f9;
        this.f45708c = i8;
        this.f45709d = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10746h)) {
            return false;
        }
        C10746h c10746h = (C10746h) obj;
        if (this.f45706a == c10746h.f45706a && this.f45707b == c10746h.f45707b) {
            if (this.f45708c == c10746h.f45708c) {
                if (this.f45709d == c10746h.f45709d) {
                    c10746h.getClass();
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((AbstractC10980c.m17928j(this.f45707b, Float.floatToIntBits(this.f45706a) * 31, 31) + this.f45708c) * 31) + this.f45709d) * 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Stroke(width=");
        sb.append(this.f45706a);
        sb.append(", miter=");
        sb.append(this.f45707b);
        sb.append(", cap=");
        String str = "Unknown";
        int i8 = this.f45708c;
        sb.append((Object) (i8 == 0 ? "Butt" : i8 == 1 ? "Round" : i8 == 2 ? "Square" : "Unknown"));
        sb.append(", join=");
        int i9 = this.f45709d;
        if (i9 == 0) {
            str = "Miter";
        } else if (i9 == 1) {
            str = "Round";
        } else if (i9 == 2) {
            str = "Bevel";
        }
        sb.append((Object) str);
        sb.append(", pathEffect=null)");
        return sb.toString();
    }
}

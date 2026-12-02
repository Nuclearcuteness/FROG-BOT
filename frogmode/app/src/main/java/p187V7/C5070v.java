package p187V7;

import p304j$.util.Objects;

/* renamed from: V7.v */
/* loaded from: classes3.dex */
public final class C5070v {

    /* renamed from: a */
    public final int f20509a;

    /* renamed from: b */
    public final int f20510b;

    /* renamed from: c */
    public final int f20511c;

    public C5070v(int i8, int i9, int i10) {
        this.f20509a = i8;
        this.f20510b = i9;
        this.f20511c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5070v.class == obj.getClass()) {
            C5070v c5070v = (C5070v) obj;
            if (this.f20509a == c5070v.f20509a && this.f20510b == c5070v.f20510b && this.f20511c == c5070v.f20511c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f20509a), Integer.valueOf(this.f20510b), Integer.valueOf(this.f20511c));
    }

    public final String toString() {
        return this.f20510b + "," + this.f20511c + ":" + this.f20509a;
    }
}

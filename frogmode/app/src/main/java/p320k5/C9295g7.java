package p320k5;

import p159S4.AbstractC4069E1;
import p395t2.AbstractC10980c;

/* renamed from: k5.g7 */
/* loaded from: classes3.dex */
public final class C9295g7 {

    /* renamed from: a */
    public final int f39192a;

    /* renamed from: b */
    public final float f39193b;

    /* renamed from: c */
    public final long f39194c;

    public C9295g7(float f8, int i8, long j8) {
        this.f39192a = i8;
        this.f39193b = f8;
        this.f39194c = j8;
    }

    /* renamed from: a */
    public final int m15449a() {
        return this.f39192a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9295g7)) {
            return false;
        }
        C9295g7 c9295g7 = (C9295g7) obj;
        return this.f39192a == c9295g7.f39192a && Float.compare(this.f39193b, c9295g7.f39193b) == 0 && this.f39194c == c9295g7.f39194c;
    }

    public final int hashCode() {
        int m17928j = AbstractC10980c.m17928j(this.f39193b, this.f39192a * 31, 31);
        long j8 = this.f39194c;
        return m17928j + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Progress(entry=");
        sb.append(this.f39192a);
        sb.append(", fraction=");
        sb.append(this.f39193b);
        sb.append(", at=");
        return AbstractC4069E1.m7230p(this.f39194c, ")", sb);
    }
}

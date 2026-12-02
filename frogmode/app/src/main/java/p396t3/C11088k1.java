package p396t3;

import p199X1.AbstractC5617G;
import p304j$.util.Objects;

/* renamed from: t3.k1 */
/* loaded from: classes3.dex */
public final class C11088k1 {

    /* renamed from: c */
    public static final C11088k1 f47154c = new C11088k1(false, false);

    /* renamed from: d */
    public static final String f47155d;

    /* renamed from: e */
    public static final String f47156e;

    /* renamed from: a */
    public final boolean f47157a;

    /* renamed from: b */
    public final boolean f47158b;

    static {
        String str = AbstractC5617G.f22445a;
        f47155d = Integer.toString(0, 36);
        f47156e = Integer.toString(1, 36);
    }

    public C11088k1(boolean z8, boolean z9) {
        this.f47157a = z8;
        this.f47158b = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11088k1)) {
            return false;
        }
        C11088k1 c11088k1 = (C11088k1) obj;
        return this.f47157a == c11088k1.f47157a && this.f47158b == c11088k1.f47158b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f47157a), Boolean.valueOf(this.f47158b));
    }
}

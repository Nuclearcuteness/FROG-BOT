package p172U1;

import android.os.Bundle;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p304j$.util.Objects;

/* renamed from: U1.h0 */
/* loaded from: classes3.dex */
public final class C4690h0 extends AbstractC4686f0 {

    /* renamed from: d */
    public static final String f18354d;

    /* renamed from: e */
    public static final String f18355e;

    /* renamed from: b */
    public final int f18356b;

    /* renamed from: c */
    public final float f18357c;

    static {
        String str = AbstractC5617G.f22445a;
        f18354d = Integer.toString(1, 36);
        f18355e = Integer.toString(2, 36);
    }

    public C4690h0(int i8) {
        AbstractC3489c.m6488y("maxStars must be a positive integer", i8 > 0);
        this.f18356b = i8;
        this.f18357c = -1.0f;
    }

    @Override // p172U1.AbstractC4686f0
    /* renamed from: b */
    public final boolean mo7746b() {
        return this.f18357c != -1.0f;
    }

    @Override // p172U1.AbstractC4686f0
    /* renamed from: c */
    public final Bundle mo7747c() {
        Bundle bundle = new Bundle();
        bundle.putInt(AbstractC4686f0.f18333a, 2);
        bundle.putInt(f18354d, this.f18356b);
        bundle.putFloat(f18355e, this.f18357c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4690h0)) {
            return false;
        }
        C4690h0 c4690h0 = (C4690h0) obj;
        return this.f18356b == c4690h0.f18356b && this.f18357c == c4690h0.f18357c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f18356b), Float.valueOf(this.f18357c));
    }

    public C4690h0(int i8, float f8) {
        boolean z8 = false;
        AbstractC3489c.m6488y("maxStars must be a positive integer", i8 > 0);
        if (f8 >= 0.0f && f8 <= i8) {
            z8 = true;
        }
        AbstractC3489c.m6488y("starRating is out of range [0, maxStars]", z8);
        this.f18356b = i8;
        this.f18357c = f8;
    }
}

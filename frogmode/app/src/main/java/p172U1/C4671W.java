package p172U1;

import android.os.Bundle;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p304j$.util.Objects;

/* renamed from: U1.W */
/* loaded from: classes3.dex */
public final class C4671W extends AbstractC4686f0 {

    /* renamed from: c */
    public static final String f18244c;

    /* renamed from: b */
    public final float f18245b;

    static {
        String str = AbstractC5617G.f22445a;
        f18244c = Integer.toString(1, 36);
    }

    public C4671W() {
        this.f18245b = -1.0f;
    }

    @Override // p172U1.AbstractC4686f0
    /* renamed from: b */
    public final boolean mo7746b() {
        return this.f18245b != -1.0f;
    }

    @Override // p172U1.AbstractC4686f0
    /* renamed from: c */
    public final Bundle mo7747c() {
        Bundle bundle = new Bundle();
        bundle.putInt(AbstractC4686f0.f18333a, 1);
        bundle.putFloat(f18244c, this.f18245b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4671W) {
            return this.f18245b == ((C4671W) obj).f18245b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.f18245b));
    }

    public C4671W(float f8) {
        AbstractC3489c.m6488y("percent must be in the range of [0, 100]", f8 >= 0.0f && f8 <= 100.0f);
        this.f18245b = f8;
    }
}

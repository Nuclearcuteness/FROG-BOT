package p172U1;

import android.os.Bundle;
import p199X1.AbstractC5617G;
import p304j$.util.Objects;

/* renamed from: U1.x */
/* loaded from: classes3.dex */
public final class C4721x extends AbstractC4686f0 {

    /* renamed from: d */
    public static final String f18702d;

    /* renamed from: e */
    public static final String f18703e;

    /* renamed from: b */
    public final boolean f18704b;

    /* renamed from: c */
    public final boolean f18705c;

    static {
        String str = AbstractC5617G.f22445a;
        f18702d = Integer.toString(1, 36);
        f18703e = Integer.toString(2, 36);
    }

    public C4721x() {
        this.f18704b = false;
        this.f18705c = false;
    }

    @Override // p172U1.AbstractC4686f0
    /* renamed from: b */
    public final boolean mo7746b() {
        return this.f18704b;
    }

    @Override // p172U1.AbstractC4686f0
    /* renamed from: c */
    public final Bundle mo7747c() {
        Bundle bundle = new Bundle();
        bundle.putInt(AbstractC4686f0.f18333a, 0);
        bundle.putBoolean(f18702d, this.f18704b);
        bundle.putBoolean(f18703e, this.f18705c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4721x)) {
            return false;
        }
        C4721x c4721x = (C4721x) obj;
        return this.f18705c == c4721x.f18705c && this.f18704b == c4721x.f18704b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f18704b), Boolean.valueOf(this.f18705c));
    }

    public C4721x(boolean z8) {
        this.f18704b = true;
        this.f18705c = z8;
    }
}

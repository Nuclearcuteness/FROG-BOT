package p172U1;

import android.os.Bundle;
import p199X1.AbstractC5617G;
import p304j$.util.Objects;

/* renamed from: U1.k0 */
/* loaded from: classes3.dex */
public final class C4696k0 extends AbstractC4686f0 {

    /* renamed from: d */
    public static final String f18380d;

    /* renamed from: e */
    public static final String f18381e;

    /* renamed from: b */
    public final boolean f18382b;

    /* renamed from: c */
    public final boolean f18383c;

    static {
        String str = AbstractC5617G.f22445a;
        f18380d = Integer.toString(1, 36);
        f18381e = Integer.toString(2, 36);
    }

    public C4696k0() {
        this.f18382b = false;
        this.f18383c = false;
    }

    @Override // p172U1.AbstractC4686f0
    /* renamed from: b */
    public final boolean mo7746b() {
        return this.f18382b;
    }

    @Override // p172U1.AbstractC4686f0
    /* renamed from: c */
    public final Bundle mo7747c() {
        Bundle bundle = new Bundle();
        bundle.putInt(AbstractC4686f0.f18333a, 3);
        bundle.putBoolean(f18380d, this.f18382b);
        bundle.putBoolean(f18381e, this.f18383c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4696k0)) {
            return false;
        }
        C4696k0 c4696k0 = (C4696k0) obj;
        return this.f18383c == c4696k0.f18383c && this.f18382b == c4696k0.f18382b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f18382b), Boolean.valueOf(this.f18383c));
    }

    public C4696k0(boolean z8) {
        this.f18382b = true;
        this.f18383c = z8;
    }
}

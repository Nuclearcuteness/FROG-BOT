package p118N5;

import java.util.Arrays;
import p101L5.C2961c;
import p134P5.AbstractC3556s;
import p403u3.C11272S;

/* renamed from: N5.q */
/* loaded from: classes3.dex */
public final class C3197q {

    /* renamed from: a */
    public final C3182b f11548a;

    /* renamed from: b */
    public final C2961c f11549b;

    public /* synthetic */ C3197q(C3182b c3182b, C2961c c2961c) {
        this.f11548a = c3182b;
        this.f11549b = c2961c;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C3197q)) {
            C3197q c3197q = (C3197q) obj;
            if (AbstractC3556s.m6547h(this.f11548a, c3197q.f11548a) && AbstractC3556s.m6547h(this.f11549b, c3197q.f11549b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f11548a, this.f11549b});
    }

    public final String toString() {
        C11272S c11272s = new C11272S(this);
        c11272s.m18518s(this.f11548a, "key");
        c11272s.m18518s(this.f11549b, "feature");
        return c11272s.toString();
    }
}

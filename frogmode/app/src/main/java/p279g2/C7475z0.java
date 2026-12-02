package p279g2;

import p189W0.C5179E;
import p301i6.AbstractC8323W;
import p304j$.util.Objects;

/* renamed from: g2.z0 */
/* loaded from: classes3.dex */
public final class C7475z0 {

    /* renamed from: b */
    public static final C7475z0 f30786b;

    /* renamed from: a */
    public final AbstractC8323W f30787a;

    static {
        C5179E c5179e = new C5179E(9, false);
        c5179e.f20878n = AbstractC8323W.m13941o(2, 1, 5);
        f30786b = new C7475z0(c5179e);
    }

    public C7475z0(C5179E c5179e) {
        this.f30787a = (AbstractC8323W) c5179e.f20878n;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7475z0) {
            return this.f30787a.equals(((C7475z0) obj).f30787a);
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.f30787a, null, null, bool, bool, bool, bool);
    }
}

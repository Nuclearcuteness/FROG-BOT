package p256d4;

import android.net.NetworkRequest;
import p166T3.C4521v;
import p195W6.AbstractC5444k;

/* renamed from: d4.h */
/* loaded from: classes.dex */
public final class C6841h {

    /* renamed from: b */
    public static final String f27381b;

    /* renamed from: a */
    public final NetworkRequest f27382a;

    static {
        String m7576g = C4521v.m7576g("NetworkRequestCompat");
        AbstractC5444k.m9027g(m7576g, "tagWithPrefix(\"NetworkRequestCompat\")");
        f27381b = m7576g;
    }

    public C6841h(NetworkRequest networkRequest) {
        this.f27382a = networkRequest;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6841h) && AbstractC5444k.m9023c(this.f27382a, ((C6841h) obj).f27382a);
    }

    public final int hashCode() {
        NetworkRequest networkRequest = this.f27382a;
        if (networkRequest == null) {
            return 0;
        }
        return networkRequest.hashCode();
    }

    public final String toString() {
        return "NetworkRequestCompat(wrapped=" + this.f27382a + ')';
    }
}

package p396t3;

import java.util.List;
import p244c1.AbstractC6453h;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;

/* renamed from: t3.u0 */
/* loaded from: classes3.dex */
public final class C11117u0 {

    /* renamed from: a */
    public final AbstractC8318Q f47317a;

    /* renamed from: b */
    public final int f47318b;

    /* renamed from: c */
    public final long f47319c;

    public C11117u0(List list, int i8, long j8) {
        this.f47317a = AbstractC8318Q.m13922p(list);
        this.f47318b = i8;
        this.f47319c = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11117u0)) {
            return false;
        }
        C11117u0 c11117u0 = (C11117u0) obj;
        AbstractC8318Q abstractC8318Q = c11117u0.f47317a;
        AbstractC8318Q abstractC8318Q2 = this.f47317a;
        abstractC8318Q2.getClass();
        return AbstractC8367u.m13983l(abstractC8318Q2, abstractC8318Q) && this.f47318b == c11117u0.f47318b && this.f47319c == c11117u0.f47319c;
    }

    public final int hashCode() {
        return AbstractC6453h.m11103w(this.f47319c) + (((this.f47317a.hashCode() * 31) + this.f47318b) * 31);
    }
}

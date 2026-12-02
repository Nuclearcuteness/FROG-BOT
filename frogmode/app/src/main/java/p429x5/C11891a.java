package p429x5;

import java.util.HashMap;
import p101L5.C2967i;
import p347n5.EnumC10297c;

/* renamed from: x5.a */
/* loaded from: classes3.dex */
public final class C11891a {

    /* renamed from: a */
    public final C2967i f50269a;

    /* renamed from: b */
    public final HashMap f50270b;

    public C11891a(C2967i c2967i, HashMap hashMap) {
        this.f50269a = c2967i;
        this.f50270b = hashMap;
    }

    /* renamed from: a */
    public final long m19068a(EnumC10297c enumC10297c, long j8, int i8) {
        long m5259D = j8 - this.f50269a.m5259D();
        C11892b c11892b = (C11892b) this.f50270b.get(enumC10297c);
        long j9 = c11892b.f50271a;
        return Math.min(Math.max((long) (Math.pow(3.0d, i8 - 1) * j9 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j9 > 1 ? j9 : 2L) * r12))), m5259D), c11892b.f50272b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C11891a)) {
            return false;
        }
        C11891a c11891a = (C11891a) obj;
        return this.f50269a.equals(c11891a.f50269a) && this.f50270b.equals(c11891a.f50270b);
    }

    public final int hashCode() {
        return ((this.f50269a.hashCode() ^ 1000003) * 1000003) ^ this.f50270b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f50269a + ", values=" + this.f50270b + "}";
    }
}

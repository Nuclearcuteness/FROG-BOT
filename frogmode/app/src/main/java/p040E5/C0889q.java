package p040E5;

import java.util.Arrays;
import p134P5.AbstractC3556s;

/* renamed from: E5.q */
/* loaded from: classes3.dex */
public final class C0889q {

    /* renamed from: a */
    public final long f3197a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0889q) {
            return this.f3197a == ((C0889q) obj).f3197a && AbstractC3556s.m6547h(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f3197a), 0, Boolean.FALSE, null});
    }
}

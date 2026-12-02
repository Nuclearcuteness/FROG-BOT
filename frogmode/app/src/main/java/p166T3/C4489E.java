package p166T3;

import android.os.Build;
import java.util.concurrent.TimeUnit;
import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;
import p247c4.C6510s;

/* renamed from: T3.E */
/* loaded from: classes.dex */
public final class C4489E extends AbstractC4496L {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4489E(Class cls, long j8, TimeUnit timeUnit) {
        super(cls);
        AbstractC5444k.m9028h(timeUnit, "repeatIntervalTimeUnit");
        C6510s c6510s = this.f17410c;
        long millis = timeUnit.toMillis(j8);
        c6510s.getClass();
        String str = C6510s.f26272y;
        if (millis < 900000) {
            C4521v.m7575e().m7582h(str, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        long j9 = millis < 900000 ? 900000L : millis;
        long j10 = millis < 900000 ? 900000L : millis;
        if (j9 < 900000) {
            C4521v.m7575e().m7582h(str, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        c6510s.f26281h = j9 >= 900000 ? j9 : 900000L;
        if (j10 < 300000) {
            C4521v.m7575e().m7582h(str, "Flex duration lesser than minimum allowed value; Changed to 300000");
        }
        if (j10 > c6510s.f26281h) {
            C4521v.m7575e().m7582h(str, "Flex duration greater than interval duration; Changed to " + j9);
        }
        c6510s.f26282i = AbstractC3487a.m6303G(j10, 300000L, c6510s.f26281h);
    }

    @Override // p166T3.AbstractC4496L
    /* renamed from: c */
    public final AbstractC4497M mo7545c() {
        if (this.f17408a && Build.VERSION.SDK_INT >= 23 && this.f17410c.f26283j.f17439d) {
            throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
        }
        C6510s c6510s = this.f17410c;
        if (c6510s.f26290q) {
            throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited");
        }
        return new C4490F(this.f17409b, c6510s, this.f17411d);
    }

    @Override // p166T3.AbstractC4496L
    /* renamed from: d */
    public final AbstractC4496L mo7546d() {
        return this;
    }
}

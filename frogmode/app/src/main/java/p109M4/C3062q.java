package p109M4;

import java.util.concurrent.CountDownLatch;
import p195W6.AbstractC5444k;

/* renamed from: M4.q */
/* loaded from: classes.dex */
public final class C3062q implements InterfaceC3066s {

    /* renamed from: a */
    public final CountDownLatch f11042a;

    public C3062q(CountDownLatch countDownLatch) {
        this.f11042a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3062q) && AbstractC5444k.m9023c(this.f11042a, ((C3062q) obj).f11042a);
    }

    public final int hashCode() {
        return this.f11042a.hashCode();
    }

    public final String toString() {
        return "Flush(latch=" + this.f11042a + ")";
    }
}

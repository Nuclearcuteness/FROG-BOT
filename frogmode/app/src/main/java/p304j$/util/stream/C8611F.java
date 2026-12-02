package p304j$.util.stream;

import java.util.function.LongConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.C8579m;

/* renamed from: j$.util.stream.F */
/* loaded from: classes2.dex */
public final class C8611F extends AbstractC8621H implements InterfaceC8749g2 {

    /* renamed from: c */
    public static final C8596C f36611c;

    /* renamed from: d */
    public static final C8596C f36612d;

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC8385a.m14043d(this, longConsumer);
    }

    @Override // p304j$.util.stream.AbstractC8621H, p304j$.util.stream.InterfaceC8754h2
    public final void accept(long j8) {
        m14499q(Long.valueOf(j8));
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.f36635a) {
            return new C8579m(((Long) this.f36636b).longValue());
        }
        return null;
    }

    static {
        EnumC8698W2 enumC8698W2 = EnumC8698W2.LONG_VALUE;
        C8579m c8579m = C8579m.f36561c;
        f36611c = new C8596C(true, enumC8698W2, c8579m, new C8781n(15), new C8781n(16));
        f36612d = new C8596C(false, enumC8698W2, c8579m, new C8781n(15), new C8781n(16));
    }
}

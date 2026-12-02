package p304j$.util.stream;

import java.util.function.LongConsumer;
import java.util.function.LongPredicate;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.stream.n0 */
/* loaded from: classes2.dex */
public final class C8782n0 extends AbstractC8792p0 implements InterfaceC8749g2 {
    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        mo14523k((Long) obj);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC8385a.m14043d(this, longConsumer);
    }

    @Override // p304j$.util.stream.InterfaceC8749g2
    /* renamed from: k */
    public final /* synthetic */ void mo14523k(Long l8) {
        AbstractC8808s1.m14648i(this, l8);
    }

    @Override // p304j$.util.stream.AbstractC8792p0, p304j$.util.stream.InterfaceC8754h2
    public final void accept(long j8) {
        if (this.f36905a) {
            return;
        }
        LongPredicate longPredicate = null;
        longPredicate.test(j8);
        throw null;
    }
}

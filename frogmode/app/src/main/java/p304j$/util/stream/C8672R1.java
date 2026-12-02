package p304j$.util.stream;

import java.util.function.LongConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.stream.R1 */
/* loaded from: classes2.dex */
public final class C8672R1 extends AbstractC8682T1 implements InterfaceC8749g2 {
    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m14499q(Object obj) {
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

    @Override // p304j$.util.stream.AbstractC8658O1, java.util.function.Supplier
    public final Object get() {
        return Long.valueOf(this.f36716b);
    }

    @Override // p304j$.util.stream.InterfaceC8653N1
    /* renamed from: h */
    public final void mo14465h(InterfaceC8653N1 interfaceC8653N1) {
        this.f36716b += ((AbstractC8682T1) interfaceC8653N1).f36716b;
    }

    @Override // p304j$.util.stream.AbstractC8682T1, p304j$.util.stream.InterfaceC8754h2
    public final void accept(long j8) {
        this.f36716b++;
    }
}

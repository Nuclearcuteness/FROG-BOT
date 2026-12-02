package p304j$.util.stream;

import java.util.function.DoubleConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.stream.P1 */
/* loaded from: classes2.dex */
public final class C8663P1 extends AbstractC8682T1 implements InterfaceC8739e2 {
    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m14499q(Object obj) {
        mo14469q((Double) obj);
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC8385a.m14041b(this, doubleConsumer);
    }

    @Override // p304j$.util.stream.InterfaceC8739e2
    /* renamed from: q */
    public final /* synthetic */ void mo14469q(Double d8) {
        AbstractC8808s1.m14644e(this, d8);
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

    @Override // p304j$.util.stream.AbstractC8682T1, p304j$.util.stream.InterfaceC8754h2, p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final void accept(double d8) {
        this.f36716b++;
    }
}

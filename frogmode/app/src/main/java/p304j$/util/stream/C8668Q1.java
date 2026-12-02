package p304j$.util.stream;

import java.util.function.IntConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.stream.Q1 */
/* loaded from: classes2.dex */
public final class C8668Q1 extends AbstractC8682T1 implements InterfaceC8744f2 {
    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m14499q(Object obj) {
        mo14500n((Integer) obj);
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC8385a.m14042c(this, intConsumer);
    }

    @Override // p304j$.util.stream.InterfaceC8744f2
    /* renamed from: n */
    public final /* synthetic */ void mo14500n(Integer num) {
        AbstractC8808s1.m14646g(this, num);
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
    public final void accept(int i8) {
        this.f36716b++;
    }
}

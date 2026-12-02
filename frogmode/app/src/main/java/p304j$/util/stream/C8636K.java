package p304j$.util.stream;

import java.util.function.DoubleConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.K */
/* loaded from: classes2.dex */
public final class C8636K extends AbstractC8656O implements InterfaceC8739e2 {

    /* renamed from: b */
    public final DoubleConsumer f36666b;

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m14499q(Object obj) {
        mo14469q((Double) obj);
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC8385a.m14041b(this, doubleConsumer);
    }

    @Override // java.util.function.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return null;
    }

    @Override // p304j$.util.stream.InterfaceC8739e2
    /* renamed from: q */
    public final /* synthetic */ void mo14469q(Double d8) {
        AbstractC8808s1.m14644e(this, d8);
    }

    @Override // p304j$.util.stream.InterfaceC8595B3
    /* renamed from: b */
    public final Object mo14447b(AbstractC8715a abstractC8715a, Spliterator spliterator) {
        abstractC8715a.m14570Q(spliterator, this);
        return null;
    }

    @Override // p304j$.util.stream.InterfaceC8595B3
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ Object mo14448c(AbstractC8715a abstractC8715a, Spliterator spliterator) {
        m14525e(abstractC8715a, spliterator);
        return null;
    }

    public C8636K(DoubleConsumer doubleConsumer, boolean z8) {
        super(z8);
        this.f36666b = doubleConsumer;
    }

    @Override // p304j$.util.stream.AbstractC8656O, p304j$.util.stream.InterfaceC8754h2, p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final void accept(double d8) {
        this.f36666b.accept(d8);
    }
}

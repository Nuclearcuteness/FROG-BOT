package p304j$.util.stream;

import java.util.function.IntConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.L */
/* loaded from: classes2.dex */
public final class C8641L extends AbstractC8656O implements InterfaceC8744f2 {

    /* renamed from: b */
    public final IntConsumer f36671b;

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m14499q(Object obj) {
        mo14500n((Integer) obj);
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC8385a.m14042c(this, intConsumer);
    }

    @Override // java.util.function.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return null;
    }

    @Override // p304j$.util.stream.InterfaceC8744f2
    /* renamed from: n */
    public final /* synthetic */ void mo14500n(Integer num) {
        AbstractC8808s1.m14646g(this, num);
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

    public C8641L(IntConsumer intConsumer, boolean z8) {
        super(z8);
        this.f36671b = intConsumer;
    }

    @Override // p304j$.util.stream.AbstractC8656O, p304j$.util.stream.InterfaceC8754h2
    public final void accept(int i8) {
        this.f36671b.accept(i8);
    }
}

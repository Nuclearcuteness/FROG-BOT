package p304j$.util.stream;

import java.util.function.Consumer;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.N */
/* loaded from: classes2.dex */
public final class C8651N extends AbstractC8656O {

    /* renamed from: b */
    public final Consumer f36682b;

    @Override // java.util.function.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return null;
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

    public C8651N(Consumer consumer, boolean z8) {
        super(z8);
        this.f36682b = consumer;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f36682b.accept(obj);
    }
}

package p304j$.util.stream;

import java.util.function.LongConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.M */
/* loaded from: classes2.dex */
public final class C8646M extends AbstractC8656O implements InterfaceC8749g2 {

    /* renamed from: b */
    public final LongConsumer f36677b;

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m14499q(Object obj) {
        mo14523k((Long) obj);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC8385a.m14043d(this, longConsumer);
    }

    @Override // java.util.function.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return null;
    }

    @Override // p304j$.util.stream.InterfaceC8749g2
    /* renamed from: k */
    public final /* synthetic */ void mo14523k(Long l8) {
        AbstractC8808s1.m14648i(this, l8);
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

    public C8646M(LongConsumer longConsumer, boolean z8) {
        super(z8);
        this.f36677b = longConsumer;
    }

    @Override // p304j$.util.stream.AbstractC8656O, p304j$.util.stream.InterfaceC8754h2
    public final void accept(long j8) {
        this.f36677b.accept(j8);
    }
}

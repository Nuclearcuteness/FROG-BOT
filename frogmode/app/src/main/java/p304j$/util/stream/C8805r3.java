package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.InterfaceC8509D;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.r3 */
/* loaded from: classes2.dex */
public final class C8805r3 extends AbstractC8820u3 implements InterfaceC8509D, DoubleConsumer {

    /* renamed from: f */
    public double f36933f;

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC8385a.m14041b(this, doubleConsumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC8385a.m14049j(this, consumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC8385a.m14016B(this, consumer);
    }

    @Override // p304j$.util.stream.AbstractC8835x3
    /* renamed from: c */
    public final Spliterator mo14616c(Spliterator spliterator) {
        return new C8805r3((InterfaceC8509D) spliterator, this);
    }

    @Override // p304j$.util.stream.AbstractC8820u3
    /* renamed from: e */
    public final void mo14617e(Object obj) {
        ((DoubleConsumer) obj).accept(this.f36933f);
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d8) {
        this.f36933f = d8;
    }

    @Override // p304j$.util.stream.AbstractC8820u3
    /* renamed from: f */
    public final AbstractC8725b3 mo14618f(int i8) {
        return new C8708Y2(i8);
    }
}

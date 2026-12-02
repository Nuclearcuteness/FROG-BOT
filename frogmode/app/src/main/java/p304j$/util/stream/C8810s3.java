package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.InterfaceC8512G;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.s3 */
/* loaded from: classes2.dex */
public final class C8810s3 extends AbstractC8820u3 implements InterfaceC8512G, IntConsumer {

    /* renamed from: f */
    public int f36943f;

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC8385a.m14042c(this, intConsumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC8385a.m14050k(this, consumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC8385a.m14017C(this, consumer);
    }

    @Override // p304j$.util.stream.AbstractC8835x3
    /* renamed from: c */
    public final Spliterator mo14616c(Spliterator spliterator) {
        return new C8810s3((InterfaceC8512G) spliterator, this);
    }

    @Override // p304j$.util.stream.AbstractC8820u3
    /* renamed from: e */
    public final void mo14617e(Object obj) {
        ((IntConsumer) obj).accept(this.f36943f);
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i8) {
        this.f36943f = i8;
    }

    @Override // p304j$.util.stream.AbstractC8820u3
    /* renamed from: f */
    public final AbstractC8725b3 mo14618f(int i8) {
        return new C8713Z2(i8);
    }
}

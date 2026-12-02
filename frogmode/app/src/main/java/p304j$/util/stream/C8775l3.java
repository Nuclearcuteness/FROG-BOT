package p304j$.util.stream;

import java.util.function.Consumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.InterfaceC8509D;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.l3 */
/* loaded from: classes2.dex */
public final class C8775l3 extends AbstractC8790o3 implements InterfaceC8509D {
    @Override // p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC8385a.m14049j(this, consumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC8385a.m14016B(this, consumer);
    }

    @Override // p304j$.util.stream.AbstractC8800q3
    /* renamed from: a */
    public final Spliterator mo14610a(Spliterator spliterator, long j8, long j9, long j10, long j11) {
        return new C8775l3((InterfaceC8509D) spliterator, j8, j9, j10, j11);
    }

    @Override // p304j$.util.stream.AbstractC8790o3
    /* renamed from: b */
    public final Object mo14611b() {
        return new C8827w0(1);
    }
}

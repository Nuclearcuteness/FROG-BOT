package p304j$.util.stream;

import java.util.function.Consumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.InterfaceC8512G;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.m3 */
/* loaded from: classes2.dex */
public final class C8780m3 extends AbstractC8790o3 implements InterfaceC8512G {
    @Override // p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC8385a.m14050k(this, consumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC8385a.m14017C(this, consumer);
    }

    @Override // p304j$.util.stream.AbstractC8800q3
    /* renamed from: a */
    public final Spliterator mo14610a(Spliterator spliterator, long j8, long j9, long j10, long j11) {
        return new C8780m3((InterfaceC8512G) spliterator, j8, j9, j10, j11);
    }

    @Override // p304j$.util.stream.AbstractC8790o3
    /* renamed from: b */
    public final Object mo14611b() {
        return new C8837y0(1);
    }
}

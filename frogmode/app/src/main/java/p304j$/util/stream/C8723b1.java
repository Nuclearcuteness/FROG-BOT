package p304j$.util.stream;

import java.util.function.Consumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.InterfaceC8509D;

/* renamed from: j$.util.stream.b1 */
/* loaded from: classes2.dex */
public final class C8723b1 extends AbstractC8738e1 implements InterfaceC8509D {
    @Override // p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC8385a.m14049j(this, consumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC8385a.m14016B(this, consumer);
    }
}

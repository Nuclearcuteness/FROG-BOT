package p304j$.util.stream;

import java.util.function.IntConsumer;
import java.util.function.IntPredicate;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.stream.m0 */
/* loaded from: classes2.dex */
public final class C8777m0 extends AbstractC8792p0 implements InterfaceC8744f2 {
    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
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

    @Override // p304j$.util.stream.AbstractC8792p0, p304j$.util.stream.InterfaceC8754h2
    public final void accept(int i8) {
        if (this.f36905a) {
            return;
        }
        IntPredicate intPredicate = null;
        intPredicate.test(i8);
        throw null;
    }
}

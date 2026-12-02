package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntFunction;
import p304j$.util.InterfaceC8518M;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.K0 */
/* loaded from: classes2.dex */
public final class C8637K0 extends AbstractC8652N0 implements InterfaceC8832x0 {
    @Override // p304j$.util.stream.InterfaceC8602D0
    public final /* synthetic */ void forEach(Consumer consumer) {
        AbstractC8808s1.m14656q(this, consumer);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: i */
    public final /* synthetic */ InterfaceC8602D0 mo14490i(long j8, long j9, IntFunction intFunction) {
        return AbstractC8808s1.m14659t(this, j8, j9);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: j */
    public final /* synthetic */ void mo14491j(Object[] objArr, int i8) {
        AbstractC8808s1.m14653n(this, (Double[]) objArr, i8);
    }

    @Override // p304j$.util.stream.InterfaceC8597C0
    /* renamed from: c */
    public final Object mo14484c(int i8) {
        return new double[i8];
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    public final InterfaceC8518M spliterator() {
        return new C8723b1(this);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    public final Spliterator spliterator() {
        return new C8723b1(this);
    }
}

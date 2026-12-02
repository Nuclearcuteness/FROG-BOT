package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntFunction;
import p304j$.util.InterfaceC8518M;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.L0 */
/* loaded from: classes2.dex */
public final class C8642L0 extends AbstractC8652N0 implements InterfaceC8842z0 {
    @Override // p304j$.util.stream.InterfaceC8602D0
    public final /* synthetic */ void forEach(Consumer consumer) {
        AbstractC8808s1.m14657r(this, consumer);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: i */
    public final /* synthetic */ InterfaceC8602D0 mo14490i(long j8, long j9, IntFunction intFunction) {
        return AbstractC8808s1.m14660u(this, j8, j9);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: j */
    public final /* synthetic */ void mo14491j(Object[] objArr, int i8) {
        AbstractC8808s1.m14654o(this, (Integer[]) objArr, i8);
    }

    @Override // p304j$.util.stream.InterfaceC8597C0
    /* renamed from: c */
    public final Object mo14484c(int i8) {
        return new int[i8];
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    public final InterfaceC8518M spliterator() {
        return new C8728c1(this);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    public final Spliterator spliterator() {
        return new C8728c1(this);
    }
}

package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntFunction;
import p304j$.util.InterfaceC8518M;
import p304j$.util.Spliterator;
import p304j$.util.Spliterators;

/* renamed from: j$.util.stream.T0 */
/* loaded from: classes2.dex */
public final class C8681T0 extends AbstractC8696W0 implements InterfaceC8842z0 {
    @Override // p304j$.util.stream.InterfaceC8602D0
    public final /* synthetic */ void forEach(Consumer consumer) {
        AbstractC8808s1.m14657r(this, consumer);
    }

    @Override // p304j$.util.stream.AbstractC8696W0, p304j$.util.stream.InterfaceC8602D0
    /* renamed from: i */
    public final /* synthetic */ InterfaceC8602D0 mo14490i(long j8, long j9, IntFunction intFunction) {
        return AbstractC8808s1.m14660u(this, j8, j9);
    }

    @Override // p304j$.util.stream.AbstractC8696W0, p304j$.util.stream.InterfaceC8602D0
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ InterfaceC8602D0 mo14483b(int i8) {
        mo14483b(i8);
        throw null;
    }

    @Override // p304j$.util.stream.AbstractC8696W0, p304j$.util.stream.InterfaceC8602D0
    /* renamed from: b */
    public final InterfaceC8597C0 mo14483b(int i8) {
        throw new IndexOutOfBoundsException();
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: j */
    public final /* synthetic */ void mo14491j(Object[] objArr, int i8) {
        AbstractC8808s1.m14654o(this, (Integer[]) objArr, i8);
    }

    @Override // p304j$.util.stream.InterfaceC8597C0
    /* renamed from: e */
    public final /* bridge */ /* synthetic */ Object mo14486e() {
        return AbstractC8808s1.f36939e;
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    public final /* bridge */ /* synthetic */ InterfaceC8518M spliterator() {
        return Spliterators.f36418b;
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return Spliterators.f36418b;
    }
}

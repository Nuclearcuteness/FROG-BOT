package p304j$.util.stream;

import java.util.function.IntFunction;

/* renamed from: j$.util.stream.W0 */
/* loaded from: classes2.dex */
public abstract class AbstractC8696W0 implements InterfaceC8602D0 {
    @Override // p304j$.util.stream.InterfaceC8602D0
    public final long count() {
        return 0L;
    }

    /* renamed from: d */
    public final void m14547d(Object obj, int i8) {
    }

    /* renamed from: f */
    public final void m14548f(Object obj) {
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: i */
    public /* synthetic */ InterfaceC8602D0 mo14490i(long j8, long j9, IntFunction intFunction) {
        return AbstractC8808s1.m14662w(this, j8, j9, intFunction);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: r */
    public final /* synthetic */ int mo14493r() {
        return 0;
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: b */
    public InterfaceC8602D0 mo14483b(int i8) {
        throw new IndexOutOfBoundsException();
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: p */
    public final Object[] mo14492p(IntFunction intFunction) {
        return (Object[]) intFunction.apply(0);
    }
}

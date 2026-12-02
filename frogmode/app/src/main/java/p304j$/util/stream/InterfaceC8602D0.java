package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntFunction;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.D0 */
/* loaded from: classes2.dex */
public interface InterfaceC8602D0 {
    /* renamed from: b */
    InterfaceC8602D0 mo14483b(int i8);

    long count();

    void forEach(Consumer consumer);

    /* renamed from: i */
    InterfaceC8602D0 mo14490i(long j8, long j9, IntFunction intFunction);

    /* renamed from: j */
    void mo14491j(Object[] objArr, int i8);

    /* renamed from: p */
    Object[] mo14492p(IntFunction intFunction);

    /* renamed from: r */
    int mo14493r();

    Spliterator spliterator();
}

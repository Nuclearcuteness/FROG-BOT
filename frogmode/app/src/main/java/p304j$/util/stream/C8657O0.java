package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntFunction;
import p304j$.util.Objects;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.O0 */
/* loaded from: classes2.dex */
public final class C8657O0 extends AbstractC8612F0 {
    @Override // p304j$.util.stream.InterfaceC8602D0
    public final Spliterator spliterator() {
        return new C8743f1(this);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: j */
    public final void mo14491j(Object[] objArr, int i8) {
        Objects.requireNonNull(objArr);
        InterfaceC8602D0 interfaceC8602D0 = this.f36613a;
        interfaceC8602D0.mo14491j(objArr, i8);
        this.f36614b.mo14491j(objArr, i8 + ((int) interfaceC8602D0.count()));
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: p */
    public final Object[] mo14492p(IntFunction intFunction) {
        long j8 = this.f36615c;
        if (j8 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object[] objArr = (Object[]) intFunction.apply((int) j8);
        mo14491j(objArr, 0);
        return objArr;
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    public final void forEach(Consumer consumer) {
        this.f36613a.forEach(consumer);
        this.f36614b.forEach(consumer);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: i */
    public final InterfaceC8602D0 mo14490i(long j8, long j9, IntFunction intFunction) {
        if (j8 == 0 && j9 == this.f36615c) {
            return this;
        }
        long count = this.f36613a.count();
        if (j8 >= count) {
            return this.f36614b.mo14490i(j8 - count, j9 - count, intFunction);
        }
        if (j9 > count) {
            return AbstractC8808s1.m14624F(EnumC8698W2.REFERENCE, this.f36613a.mo14490i(j8, count, intFunction), this.f36614b.mo14490i(0L, j9 - count, intFunction));
        }
        return this.f36613a.mo14490i(j8, j9, intFunction);
    }

    public final String toString() {
        long j8 = this.f36615c;
        return j8 < 32 ? String.format("ConcNode[%s.%s]", this.f36613a, this.f36614b) : String.format("ConcNode[size=%d]", Long.valueOf(j8));
    }
}

package p304j$.util.stream;

import java.util.function.IntConsumer;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.X */
/* loaded from: classes2.dex */
public final class C8700X extends AbstractC8710Z {
    @Override // p304j$.util.stream.AbstractC8715a, p304j$.util.stream.InterfaceC8746g
    public final IntStream sequential() {
        this.f36792a.f36802k = false;
        return this;
    }

    @Override // p304j$.util.stream.AbstractC8715a, p304j$.util.stream.InterfaceC8746g
    public final IntStream parallel() {
        this.f36792a.f36802k = true;
        return this;
    }

    @Override // p304j$.util.stream.AbstractC8710Z, p304j$.util.stream.IntStream
    public final void forEach(IntConsumer intConsumer) {
        if (this.f36792a.f36802k) {
            super.forEach(intConsumer);
        } else {
            AbstractC8710Z.m14556T(m14569O()).forEachRemaining(intConsumer);
        }
    }

    @Override // p304j$.util.stream.AbstractC8710Z, p304j$.util.stream.IntStream
    public final void forEachOrdered(IntConsumer intConsumer) {
        if (this.f36792a.f36802k) {
            super.forEachOrdered(intConsumer);
        } else {
            AbstractC8710Z.m14556T(m14569O()).forEachRemaining(intConsumer);
        }
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final InterfaceC8746g unordered() {
        return !EnumC8693V2.ORDERED.m14545t(this.f36797f) ? this : new C8806s(this, EnumC8693V2.f36750r, 2);
    }

    @Override // p304j$.util.stream.AbstractC8715a, p304j$.util.stream.InterfaceC8746g
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: L */
    public final boolean mo14549L() {
        throw new UnsupportedOperationException();
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: M */
    public final InterfaceC8754h2 mo14472M(int i8, InterfaceC8754h2 interfaceC8754h2) {
        throw new UnsupportedOperationException();
    }
}

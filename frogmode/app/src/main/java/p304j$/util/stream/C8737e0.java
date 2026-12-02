package p304j$.util.stream;

import java.util.function.LongConsumer;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.e0 */
/* loaded from: classes2.dex */
public final class C8737e0 extends AbstractC8747g0 {
    @Override // p304j$.util.stream.AbstractC8715a, p304j$.util.stream.InterfaceC8746g
    public final InterfaceC8762j0 sequential() {
        this.f36792a.f36802k = false;
        return this;
    }

    @Override // p304j$.util.stream.AbstractC8715a, p304j$.util.stream.InterfaceC8746g
    public final InterfaceC8762j0 parallel() {
        this.f36792a.f36802k = true;
        return this;
    }

    @Override // p304j$.util.stream.AbstractC8747g0, p304j$.util.stream.InterfaceC8762j0
    public final void forEach(LongConsumer longConsumer) {
        if (this.f36792a.f36802k) {
            super.forEach(longConsumer);
        } else {
            AbstractC8747g0.m14585T(m14569O()).forEachRemaining(longConsumer);
        }
    }

    @Override // p304j$.util.stream.AbstractC8747g0, p304j$.util.stream.InterfaceC8762j0
    public final void forEachOrdered(LongConsumer longConsumer) {
        if (this.f36792a.f36802k) {
            super.forEachOrdered(longConsumer);
        } else {
            AbstractC8747g0.m14585T(m14569O()).forEachRemaining(longConsumer);
        }
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final InterfaceC8746g unordered() {
        return !EnumC8693V2.ORDERED.m14545t(this.f36797f) ? this : new C8811t(this, EnumC8693V2.f36750r, 4);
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

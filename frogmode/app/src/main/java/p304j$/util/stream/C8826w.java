package p304j$.util.stream;

import java.util.function.DoubleConsumer;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.w */
/* loaded from: classes2.dex */
public final class C8826w extends AbstractC8836y {
    @Override // p304j$.util.stream.AbstractC8715a, p304j$.util.stream.InterfaceC8746g
    public final InterfaceC8591B sequential() {
        this.f36792a.f36802k = false;
        return this;
    }

    @Override // p304j$.util.stream.AbstractC8715a, p304j$.util.stream.InterfaceC8746g
    public final InterfaceC8591B parallel() {
        this.f36792a.f36802k = true;
        return this;
    }

    @Override // p304j$.util.stream.AbstractC8836y, p304j$.util.stream.InterfaceC8591B
    public final void forEach(DoubleConsumer doubleConsumer) {
        if (this.f36792a.f36802k) {
            super.forEach(doubleConsumer);
        } else {
            AbstractC8836y.m14669T(m14569O()).forEachRemaining(doubleConsumer);
        }
    }

    @Override // p304j$.util.stream.AbstractC8836y, p304j$.util.stream.InterfaceC8591B
    public final void forEachOrdered(DoubleConsumer doubleConsumer) {
        if (this.f36792a.f36802k) {
            super.forEachOrdered(doubleConsumer);
        } else {
            AbstractC8836y.m14669T(m14569O()).forEachRemaining(doubleConsumer);
        }
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final InterfaceC8746g unordered() {
        return !EnumC8693V2.ORDERED.m14545t(this.f36797f) ? this : new C8821v(this, EnumC8693V2.f36750r, 0);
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

package p304j$.util.stream;

import java.util.function.Consumer;

/* renamed from: j$.util.stream.X1 */
/* loaded from: classes2.dex */
public final class C8702X1 extends AbstractC8712Z1 {
    @Override // p304j$.util.stream.AbstractC8712Z1, p304j$.util.stream.Stream
    public final void forEach(Consumer consumer) {
        if (!this.f36792a.f36802k) {
            m14569O().forEachRemaining(consumer);
        } else {
            super.forEach(consumer);
        }
    }

    @Override // p304j$.util.stream.AbstractC8712Z1, p304j$.util.stream.Stream
    public final void forEachOrdered(Consumer consumer) {
        if (!this.f36792a.f36802k) {
            m14569O().forEachRemaining(consumer);
        } else {
            super.forEachOrdered(consumer);
        }
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final InterfaceC8746g unordered() {
        return !EnumC8693V2.ORDERED.m14545t(this.f36797f) ? this : new C8697W1(this, EnumC8693V2.f36750r, 1);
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

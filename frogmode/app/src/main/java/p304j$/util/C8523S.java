package p304j$.util;

import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.S */
/* loaded from: classes2.dex */
public final class C8523S implements InterfaceC8583q, DoubleConsumer, InterfaceC8575i {

    /* renamed from: a */
    public boolean f36413a = false;

    /* renamed from: b */
    public double f36414b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC8509D f36415c;

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC8385a.m14041b(this, doubleConsumer);
    }

    @Override // p304j$.util.InterfaceC8852z
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
        while (hasNext()) {
            doubleConsumer.accept(nextDouble());
        }
    }

    @Override // java.util.Iterator
    public final Double next() {
        if (AbstractC8562d0.f36528a) {
            AbstractC8562d0.m14453a(C8523S.class, "{0} calling PrimitiveIterator.OfDouble.nextLong()");
            throw null;
        }
        return Double.valueOf(nextDouble());
    }

    @Override // p304j$.util.InterfaceC8583q, java.util.Iterator, p304j$.util.InterfaceC8575i
    public final void forEachRemaining(Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            forEachRemaining((DoubleConsumer) consumer);
            return;
        }
        Objects.requireNonNull(consumer);
        if (AbstractC8562d0.f36528a) {
            AbstractC8562d0.m14453a(C8523S.class, "{0} calling PrimitiveIterator.OfDouble.forEachRemainingDouble(action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        forEachRemaining((DoubleConsumer) new C8580n(consumer, 0));
    }

    public C8523S(InterfaceC8509D interfaceC8509D) {
        this.f36415c = interfaceC8509D;
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d8) {
        this.f36413a = true;
        this.f36414b = d8;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f36413a) {
            this.f36415c.tryAdvance((DoubleConsumer) this);
        }
        return this.f36413a;
    }

    @Override // p304j$.util.InterfaceC8583q
    public final double nextDouble() {
        if (!this.f36413a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f36413a = false;
        return this.f36414b;
    }
}

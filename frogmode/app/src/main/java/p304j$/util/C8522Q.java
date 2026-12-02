package p304j$.util;

import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.Q */
/* loaded from: classes2.dex */
public final class C8522Q implements InterfaceC8851y, LongConsumer, InterfaceC8575i {

    /* renamed from: a */
    public boolean f36410a = false;

    /* renamed from: b */
    public long f36411b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC8515J f36412c;

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC8385a.m14043d(this, longConsumer);
    }

    @Override // p304j$.util.InterfaceC8852z
    public final void forEachRemaining(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        while (hasNext()) {
            longConsumer.accept(nextLong());
        }
    }

    @Override // java.util.Iterator
    public final Long next() {
        if (AbstractC8562d0.f36528a) {
            AbstractC8562d0.m14453a(C8522Q.class, "{0} calling PrimitiveIterator.OfLong.nextLong()");
            throw null;
        }
        return Long.valueOf(nextLong());
    }

    @Override // p304j$.util.InterfaceC8851y, java.util.Iterator, p304j$.util.InterfaceC8575i
    public final void forEachRemaining(Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            forEachRemaining((LongConsumer) consumer);
            return;
        }
        Objects.requireNonNull(consumer);
        if (AbstractC8562d0.f36528a) {
            AbstractC8562d0.m14453a(C8522Q.class, "{0} calling PrimitiveIterator.OfLong.forEachRemainingLong(action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        forEachRemaining((LongConsumer) new C8848v(consumer, 0));
    }

    public C8522Q(InterfaceC8515J interfaceC8515J) {
        this.f36412c = interfaceC8515J;
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j8) {
        this.f36410a = true;
        this.f36411b = j8;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f36410a) {
            this.f36412c.tryAdvance((LongConsumer) this);
        }
        return this.f36410a;
    }

    @Override // p304j$.util.InterfaceC8851y
    public final long nextLong() {
        if (!this.f36410a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f36410a = false;
        return this.f36411b;
    }
}

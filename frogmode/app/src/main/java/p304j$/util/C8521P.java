package p304j$.util;

import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.P */
/* loaded from: classes2.dex */
public final class C8521P implements InterfaceC8847u, IntConsumer, InterfaceC8575i {

    /* renamed from: a */
    public boolean f36407a = false;

    /* renamed from: b */
    public int f36408b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC8512G f36409c;

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC8385a.m14042c(this, intConsumer);
    }

    @Override // p304j$.util.InterfaceC8852z
    public final void forEachRemaining(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        while (hasNext()) {
            intConsumer.accept(nextInt());
        }
    }

    @Override // java.util.Iterator
    public final Integer next() {
        if (AbstractC8562d0.f36528a) {
            AbstractC8562d0.m14453a(C8521P.class, "{0} calling PrimitiveIterator.OfInt.nextInt()");
            throw null;
        }
        return Integer.valueOf(nextInt());
    }

    @Override // p304j$.util.InterfaceC8847u, java.util.Iterator, p304j$.util.InterfaceC8575i
    public final void forEachRemaining(Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            forEachRemaining((IntConsumer) consumer);
            return;
        }
        Objects.requireNonNull(consumer);
        if (AbstractC8562d0.f36528a) {
            AbstractC8562d0.m14453a(C8521P.class, "{0} calling PrimitiveIterator.OfInt.forEachRemainingInt(action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        forEachRemaining((IntConsumer) new C8584r(consumer, 0));
    }

    public C8521P(InterfaceC8512G interfaceC8512G) {
        this.f36409c = interfaceC8512G;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i8) {
        this.f36407a = true;
        this.f36408b = i8;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f36407a) {
            this.f36409c.tryAdvance((IntConsumer) this);
        }
        return this.f36407a;
    }

    @Override // p304j$.util.InterfaceC8847u
    public final int nextInt() {
        if (!this.f36407a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f36407a = false;
        return this.f36408b;
    }
}

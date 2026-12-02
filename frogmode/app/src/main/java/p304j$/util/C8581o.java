package p304j$.util;

import java.util.PrimitiveIterator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* renamed from: j$.util.o */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8581o implements InterfaceC8583q, InterfaceC8575i {

    /* renamed from: a */
    public final /* synthetic */ PrimitiveIterator.OfDouble f36566a;

    public /* synthetic */ C8581o(PrimitiveIterator.OfDouble ofDouble) {
        this.f36566a = ofDouble;
    }

    public final /* synthetic */ boolean equals(Object obj) {
        PrimitiveIterator.OfDouble ofDouble = this.f36566a;
        if (obj instanceof C8581o) {
            obj = ((C8581o) obj).f36566a;
        }
        return ofDouble.equals(obj);
    }

    @Override // p304j$.util.InterfaceC8852z
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f36566a.forEachRemaining((PrimitiveIterator.OfDouble) obj);
    }

    @Override // p304j$.util.InterfaceC8583q, java.util.Iterator, p304j$.util.InterfaceC8575i
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f36566a.forEachRemaining((Consumer<? super Double>) consumer);
    }

    @Override // p304j$.util.InterfaceC8583q
    public final /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        this.f36566a.forEachRemaining(doubleConsumer);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ boolean hasNext() {
        return this.f36566a.hasNext();
    }

    public final /* synthetic */ int hashCode() {
        return this.f36566a.hashCode();
    }

    @Override // p304j$.util.InterfaceC8583q, java.util.Iterator
    public final /* synthetic */ Double next() {
        return this.f36566a.next();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f36566a.next();
    }

    @Override // p304j$.util.InterfaceC8583q
    public final /* synthetic */ double nextDouble() {
        return this.f36566a.nextDouble();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void remove() {
        this.f36566a.remove();
    }
}

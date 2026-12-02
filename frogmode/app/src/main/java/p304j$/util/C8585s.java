package p304j$.util;

import java.util.PrimitiveIterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* renamed from: j$.util.s */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8585s implements InterfaceC8847u, InterfaceC8575i {

    /* renamed from: a */
    public final /* synthetic */ PrimitiveIterator.OfInt f36570a;

    public /* synthetic */ C8585s(PrimitiveIterator.OfInt ofInt) {
        this.f36570a = ofInt;
    }

    public final /* synthetic */ boolean equals(Object obj) {
        PrimitiveIterator.OfInt ofInt = this.f36570a;
        if (obj instanceof C8585s) {
            obj = ((C8585s) obj).f36570a;
        }
        return ofInt.equals(obj);
    }

    @Override // p304j$.util.InterfaceC8852z
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f36570a.forEachRemaining((PrimitiveIterator.OfInt) obj);
    }

    @Override // p304j$.util.InterfaceC8847u, java.util.Iterator, p304j$.util.InterfaceC8575i
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f36570a.forEachRemaining((Consumer<? super Integer>) consumer);
    }

    @Override // p304j$.util.InterfaceC8847u
    public final /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        this.f36570a.forEachRemaining(intConsumer);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ boolean hasNext() {
        return this.f36570a.hasNext();
    }

    public final /* synthetic */ int hashCode() {
        return this.f36570a.hashCode();
    }

    @Override // p304j$.util.InterfaceC8847u, java.util.Iterator
    public final /* synthetic */ Integer next() {
        return this.f36570a.next();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f36570a.next();
    }

    @Override // p304j$.util.InterfaceC8847u
    public final /* synthetic */ int nextInt() {
        return this.f36570a.nextInt();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void remove() {
        this.f36570a.remove();
    }
}

package p304j$.util;

import java.util.PrimitiveIterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* renamed from: j$.util.w */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8849w implements InterfaceC8851y, InterfaceC8575i {

    /* renamed from: a */
    public final /* synthetic */ PrimitiveIterator.OfLong f36992a;

    public /* synthetic */ C8849w(PrimitiveIterator.OfLong ofLong) {
        this.f36992a = ofLong;
    }

    public final /* synthetic */ boolean equals(Object obj) {
        PrimitiveIterator.OfLong ofLong = this.f36992a;
        if (obj instanceof C8849w) {
            obj = ((C8849w) obj).f36992a;
        }
        return ofLong.equals(obj);
    }

    @Override // p304j$.util.InterfaceC8852z
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f36992a.forEachRemaining((PrimitiveIterator.OfLong) obj);
    }

    @Override // p304j$.util.InterfaceC8851y, java.util.Iterator, p304j$.util.InterfaceC8575i
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f36992a.forEachRemaining((Consumer<? super Long>) consumer);
    }

    @Override // p304j$.util.InterfaceC8851y
    public final /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        this.f36992a.forEachRemaining(longConsumer);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ boolean hasNext() {
        return this.f36992a.hasNext();
    }

    public final /* synthetic */ int hashCode() {
        return this.f36992a.hashCode();
    }

    @Override // p304j$.util.InterfaceC8851y, java.util.Iterator
    public final /* synthetic */ Long next() {
        return this.f36992a.next();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f36992a.next();
    }

    @Override // p304j$.util.InterfaceC8851y
    public final /* synthetic */ long nextLong() {
        return this.f36992a.nextLong();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void remove() {
        this.f36992a.remove();
    }
}

package p304j$.util;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.Consumer;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.O */
/* loaded from: classes2.dex */
public final class C8520O implements Iterator, Consumer {

    /* renamed from: a */
    public boolean f36402a = false;

    /* renamed from: b */
    public Object f36403b;

    /* renamed from: c */
    public final /* synthetic */ Spliterator f36404c;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public C8520O(Spliterator spliterator) {
        this.f36404c = spliterator;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f36402a = true;
        this.f36403b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f36402a) {
            this.f36404c.tryAdvance(this);
        }
        return this.f36402a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f36402a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f36402a = false;
        return this.f36403b;
    }
}

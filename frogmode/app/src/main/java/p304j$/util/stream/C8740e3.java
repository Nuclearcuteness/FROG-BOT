package p304j$.util.stream;

import java.util.Comparator;
import java.util.function.Consumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.Spliterator;
import p304j$.util.concurrent.C8555s;
import p304j$.util.concurrent.ConcurrentHashMap;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.e3 */
/* loaded from: classes2.dex */
public final class C8740e3 implements Spliterator, Consumer {

    /* renamed from: d */
    public static final Object f36834d = new Object();

    /* renamed from: a */
    public final Spliterator f36835a;

    /* renamed from: b */
    public final ConcurrentHashMap f36836b;

    /* renamed from: c */
    public Object f36837c;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC8385a.m14054o(this);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i8) {
        return AbstractC8385a.m14056q(this, i8);
    }

    public C8740e3(Spliterator spliterator, ConcurrentHashMap concurrentHashMap) {
        this.f36835a = spliterator;
        this.f36836b = concurrentHashMap;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void m14499q(Object obj) {
        this.f36837c = obj;
    }

    @Override // p304j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        while (this.f36835a.tryAdvance(this)) {
            Object obj = this.f36837c;
            if (obj == null) {
                obj = f36834d;
            }
            if (this.f36836b.putIfAbsent(obj, Boolean.TRUE) == null) {
                consumer.m14499q(this.f36837c);
                this.f36837c = null;
                return true;
            }
        }
        return false;
    }

    @Override // p304j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        this.f36835a.forEachRemaining(new C8555s(8, this, consumer));
    }

    @Override // p304j$.util.Spliterator
    public final Spliterator trySplit() {
        Spliterator trySplit = this.f36835a.trySplit();
        if (trySplit != null) {
            return new C8740e3(trySplit, this.f36836b);
        }
        return null;
    }

    @Override // p304j$.util.Spliterator
    public final long estimateSize() {
        return this.f36835a.estimateSize();
    }

    @Override // p304j$.util.Spliterator
    public final int characteristics() {
        return (this.f36835a.characteristics() & (-16469)) | 1;
    }

    @Override // p304j$.util.Spliterator
    public final Comparator getComparator() {
        return this.f36835a.getComparator();
    }
}

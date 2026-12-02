package p304j$.util;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.function.Consumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.a0 */
/* loaded from: classes2.dex */
public class C8532a0 implements Spliterator {

    /* renamed from: a */
    public final Collection f36436a;

    /* renamed from: b */
    public Iterator f36437b;

    /* renamed from: c */
    public final int f36438c;

    /* renamed from: d */
    public long f36439d;

    /* renamed from: e */
    public int f36440e;

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC8385a.m14054o(this);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i8) {
        return AbstractC8385a.m14056q(this, i8);
    }

    public C8532a0(Collection collection, int i8) {
        this.f36436a = collection;
        this.f36437b = null;
        this.f36438c = (i8 & 4096) == 0 ? i8 | 16448 : i8;
    }

    public C8532a0(Iterator it, int i8) {
        this.f36436a = null;
        this.f36437b = it;
        this.f36439d = Long.MAX_VALUE;
        this.f36438c = i8 & (-16449);
    }

    @Override // p304j$.util.Spliterator
    public final Spliterator trySplit() {
        long j8;
        Iterator it = this.f36437b;
        if (it == null) {
            Collection collection = this.f36436a;
            Iterator it2 = collection.iterator();
            this.f36437b = it2;
            j8 = collection.size();
            this.f36439d = j8;
            it = it2;
        } else {
            j8 = this.f36439d;
        }
        if (j8 <= 1 || !it.hasNext()) {
            return null;
        }
        int i8 = this.f36440e + 1024;
        if (i8 > j8) {
            i8 = (int) j8;
        }
        if (i8 > 33554432) {
            i8 = 33554432;
        }
        Object[] objArr = new Object[i8];
        int i9 = 0;
        do {
            objArr[i9] = it.next();
            i9++;
            if (i9 >= i8) {
                break;
            }
        } while (it.hasNext());
        this.f36440e = i9;
        long j9 = this.f36439d;
        if (j9 != Long.MAX_VALUE) {
            this.f36439d = j9 - i9;
        }
        return new C8524T(objArr, 0, i9, this.f36438c);
    }

    @Override // p304j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        consumer.getClass();
        Iterator it = this.f36437b;
        if (it == null) {
            Iterator it2 = this.f36436a.iterator();
            this.f36437b = it2;
            this.f36439d = r0.size();
            it = it2;
        }
        if (it instanceof InterfaceC8575i) {
            ((InterfaceC8575i) it).forEachRemaining(consumer);
            return;
        }
        Objects.requireNonNull(consumer);
        while (it.hasNext()) {
            consumer.accept(it.next());
        }
    }

    @Override // p304j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        consumer.getClass();
        if (this.f36437b == null) {
            this.f36437b = this.f36436a.iterator();
            this.f36439d = r0.size();
        }
        if (!this.f36437b.hasNext()) {
            return false;
        }
        consumer.accept(this.f36437b.next());
        return true;
    }

    @Override // p304j$.util.Spliterator
    public final long estimateSize() {
        if (this.f36437b == null) {
            Collection collection = this.f36436a;
            this.f36437b = collection.iterator();
            long size = collection.size();
            this.f36439d = size;
            return size;
        }
        return this.f36439d;
    }

    @Override // p304j$.util.Spliterator
    public final int characteristics() {
        return this.f36438c;
    }

    @Override // p304j$.util.Spliterator
    public Comparator getComparator() {
        if (AbstractC8385a.m14056q(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}

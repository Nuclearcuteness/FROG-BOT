package p304j$.util;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.util.Z */
/* loaded from: classes2.dex */
public final class C8530Z implements InterfaceC8512G {

    /* renamed from: a */
    public final int[] f36429a;

    /* renamed from: b */
    public int f36430b;

    /* renamed from: c */
    public final int f36431c;

    /* renamed from: d */
    public final int f36432d;

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC8385a.m14050k(this, consumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC8385a.m14054o(this);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i8) {
        return AbstractC8385a.m14056q(this, i8);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC8385a.m14017C(this, consumer);
    }

    public C8530Z(int[] iArr, int i8, int i9, int i10) {
        this.f36429a = iArr;
        this.f36430b = i8;
        this.f36431c = i9;
        this.f36432d = i10 | 16448;
    }

    @Override // p304j$.util.Spliterator
    public final InterfaceC8512G trySplit() {
        int i8 = this.f36430b;
        int i9 = (this.f36431c + i8) >>> 1;
        if (i8 >= i9) {
            return null;
        }
        this.f36430b = i9;
        return new C8530Z(this.f36429a, i8, i9, this.f36432d);
    }

    @Override // p304j$.util.InterfaceC8518M
    public final void forEachRemaining(IntConsumer intConsumer) {
        int i8;
        intConsumer.getClass();
        int[] iArr = this.f36429a;
        int length = iArr.length;
        int i9 = this.f36431c;
        if (length < i9 || (i8 = this.f36430b) < 0) {
            return;
        }
        this.f36430b = i9;
        if (i8 < i9) {
            do {
                intConsumer.accept(iArr[i8]);
                i8++;
            } while (i8 < i9);
        }
    }

    @Override // p304j$.util.InterfaceC8518M
    public final boolean tryAdvance(IntConsumer intConsumer) {
        intConsumer.getClass();
        int i8 = this.f36430b;
        if (i8 < 0 || i8 >= this.f36431c) {
            return false;
        }
        this.f36430b = i8 + 1;
        intConsumer.accept(this.f36429a[i8]);
        return true;
    }

    @Override // p304j$.util.Spliterator
    public final long estimateSize() {
        return this.f36431c - this.f36430b;
    }

    @Override // p304j$.util.Spliterator
    public final int characteristics() {
        return this.f36432d;
    }

    @Override // p304j$.util.Spliterator
    public final Comparator getComparator() {
        if (AbstractC8385a.m14056q(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}

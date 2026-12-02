package p304j$.util.concurrent;

import java.util.Comparator;
import java.util.function.Consumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.Spliterator;

/* renamed from: j$.util.concurrent.i */
/* loaded from: classes2.dex */
public final class C8545i extends C8551o implements Spliterator {

    /* renamed from: i */
    public final /* synthetic */ int f36481i;

    /* renamed from: j */
    public long f36482j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8545i(C8547k[] c8547kArr, int i8, int i9, int i10, long j8, int i11) {
        super(c8547kArr, i8, i9, i10);
        this.f36481i = i11;
        this.f36482j = j8;
    }

    @Override // p304j$.util.Spliterator
    public final int characteristics() {
        switch (this.f36481i) {
            case 0:
                return 4353;
            default:
                return 4352;
        }
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        switch (this.f36481i) {
        }
        return AbstractC8385a.m14054o(this);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i8) {
        switch (this.f36481i) {
        }
        return AbstractC8385a.m14056q(this, i8);
    }

    @Override // p304j$.util.Spliterator
    public final Comparator getComparator() {
        switch (this.f36481i) {
            case 0:
                throw new IllegalStateException();
            default:
                throw new IllegalStateException();
        }
    }

    @Override // p304j$.util.Spliterator
    public final Spliterator trySplit() {
        switch (this.f36481i) {
            case 0:
                int i8 = this.f36499f;
                int i9 = this.f36500g;
                int i10 = (i8 + i9) >>> 1;
                if (i10 <= i8) {
                    return null;
                }
                C8547k[] c8547kArr = this.f36494a;
                this.f36500g = i10;
                long j8 = this.f36482j >>> 1;
                this.f36482j = j8;
                return new C8545i(c8547kArr, this.f36501h, i10, i9, j8, 0);
            default:
                int i11 = this.f36499f;
                int i12 = this.f36500g;
                int i13 = (i11 + i12) >>> 1;
                if (i13 <= i11) {
                    return null;
                }
                C8547k[] c8547kArr2 = this.f36494a;
                this.f36500g = i13;
                long j9 = this.f36482j >>> 1;
                this.f36482j = j9;
                return new C8545i(c8547kArr2, this.f36501h, i13, i12, j9, 1);
        }
    }

    @Override // p304j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        switch (this.f36481i) {
            case 0:
                consumer.getClass();
                while (true) {
                    C8547k m14437a = m14437a();
                    if (m14437a == null) {
                        break;
                    } else {
                        consumer.m14499q(m14437a.f36487b);
                    }
                }
            default:
                consumer.getClass();
                while (true) {
                    C8547k m14437a2 = m14437a();
                    if (m14437a2 == null) {
                        break;
                    } else {
                        consumer.m14499q(m14437a2.f36488c);
                    }
                }
        }
    }

    @Override // p304j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        switch (this.f36481i) {
            case 0:
                consumer.getClass();
                C8547k m14437a = m14437a();
                if (m14437a != null) {
                    consumer.m14499q(m14437a.f36487b);
                    break;
                }
                break;
            default:
                consumer.getClass();
                C8547k m14437a2 = m14437a();
                if (m14437a2 != null) {
                    consumer.m14499q(m14437a2.f36488c);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // p304j$.util.Spliterator
    public final long estimateSize() {
        switch (this.f36481i) {
        }
        return this.f36482j;
    }
}

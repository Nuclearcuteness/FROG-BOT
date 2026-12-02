package p304j$.util.stream;

import java.util.Comparator;
import java.util.function.Consumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.C8524T;
import p304j$.util.Objects;
import p304j$.util.Spliterator;
import p304j$.util.Spliterators;

/* renamed from: j$.util.stream.I2 */
/* loaded from: classes2.dex */
public final class C8629I2 implements Spliterator {

    /* renamed from: a */
    public int f36649a;

    /* renamed from: b */
    public final int f36650b;

    /* renamed from: c */
    public int f36651c;

    /* renamed from: d */
    public final int f36652d;

    /* renamed from: e */
    public Object[] f36653e;

    /* renamed from: f */
    public final /* synthetic */ C8673R2 f36654f;

    @Override // p304j$.util.Spliterator
    public final int characteristics() {
        return 16464;
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC8385a.m14054o(this);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i8) {
        return AbstractC8385a.m14056q(this, i8);
    }

    public C8629I2(C8673R2 c8673r2, int i8, int i9, int i10, int i11) {
        this.f36654f = c8673r2;
        this.f36649a = i8;
        this.f36650b = i9;
        this.f36651c = i10;
        this.f36652d = i11;
        Object[][] objArr = c8673r2.f36710f;
        this.f36653e = objArr == null ? c8673r2.f36709e : objArr[i8];
    }

    @Override // p304j$.util.Spliterator
    public final long estimateSize() {
        int i8 = this.f36649a;
        int i9 = this.f36652d;
        int i10 = this.f36650b;
        if (i8 == i10) {
            return i9 - this.f36651c;
        }
        long[] jArr = this.f36654f.f36816d;
        return ((jArr[i10] + i9) - jArr[i8]) - this.f36651c;
    }

    @Override // p304j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        Objects.requireNonNull(consumer);
        int i8 = this.f36649a;
        int i9 = this.f36650b;
        if (i8 >= i9 && (i8 != i9 || this.f36651c >= this.f36652d)) {
            return false;
        }
        Object[] objArr = this.f36653e;
        int i10 = this.f36651c;
        this.f36651c = i10 + 1;
        consumer.m14499q(objArr[i10]);
        if (this.f36651c == this.f36653e.length) {
            this.f36651c = 0;
            int i11 = this.f36649a + 1;
            this.f36649a = i11;
            Object[][] objArr2 = this.f36654f.f36710f;
            if (objArr2 != null && i11 <= i9) {
                this.f36653e = objArr2[i11];
            }
        }
        return true;
    }

    @Override // p304j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        C8673R2 c8673r2;
        Objects.requireNonNull(consumer);
        int i8 = this.f36649a;
        int i9 = this.f36652d;
        int i10 = this.f36650b;
        if (i8 < i10 || (i8 == i10 && this.f36651c < i9)) {
            int i11 = this.f36651c;
            while (true) {
                c8673r2 = this.f36654f;
                if (i8 >= i10) {
                    break;
                }
                Object[] objArr = c8673r2.f36710f[i8];
                while (i11 < objArr.length) {
                    consumer.m14499q(objArr[i11]);
                    i11++;
                }
                i8++;
                i11 = 0;
            }
            Object[] objArr2 = this.f36649a == i10 ? this.f36653e : c8673r2.f36710f[i10];
            while (i11 < i9) {
                consumer.m14499q(objArr2[i11]);
                i11++;
            }
            this.f36649a = i10;
            this.f36651c = i9;
        }
    }

    @Override // p304j$.util.Spliterator
    public final Spliterator trySplit() {
        int i8 = this.f36649a;
        int i9 = this.f36650b;
        if (i8 < i9) {
            int i10 = i9 - 1;
            int i11 = this.f36651c;
            C8673R2 c8673r2 = this.f36654f;
            C8629I2 c8629i2 = new C8629I2(c8673r2, i8, i10, i11, c8673r2.f36710f[i10].length);
            this.f36649a = i9;
            this.f36651c = 0;
            this.f36653e = c8673r2.f36710f[i9];
            return c8629i2;
        }
        if (i8 != i9) {
            return null;
        }
        int i12 = this.f36651c;
        int i13 = (this.f36652d - i12) / 2;
        if (i13 == 0) {
            return null;
        }
        Object[] objArr = this.f36653e;
        int i14 = i12 + i13;
        Spliterators.m14411a(((Object[]) Objects.requireNonNull(objArr)).length, i12, i14);
        C8524T c8524t = new C8524T(objArr, i12, i14, 1040);
        this.f36651c += i13;
        return c8524t;
    }

    @Override // p304j$.util.Spliterator
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }
}

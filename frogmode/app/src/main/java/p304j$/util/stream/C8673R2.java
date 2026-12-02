package p304j$.util.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;
import p304j$.lang.Iterable;
import p304j$.util.C8520O;
import p304j$.util.Objects;
import p304j$.util.Spliterator;
import p304j$.util.function.C8572h;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.R2 */
/* loaded from: classes2.dex */
public class C8673R2 extends AbstractC8726c implements Consumer, Iterable, Iterable {

    /* renamed from: e */
    public Object[] f36709e = new Object[1 << 4];

    /* renamed from: f */
    public Object[][] f36710f;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return Spliterator.Wrapper.convert(spliterator());
    }

    /* renamed from: s */
    public final void m14531s(long j8) {
        long length;
        int i8 = this.f36815c;
        if (i8 == 0) {
            length = this.f36709e.length;
        } else {
            length = this.f36816d[i8] + this.f36710f[i8].length;
        }
        if (j8 > length) {
            if (this.f36710f == null) {
                Object[][] objArr = new Object[8][];
                this.f36710f = objArr;
                this.f36816d = new long[8];
                objArr[0] = this.f36709e;
            }
            int i9 = i8 + 1;
            while (j8 > length) {
                Object[][] objArr2 = this.f36710f;
                if (i9 >= objArr2.length) {
                    int length2 = objArr2.length * 2;
                    this.f36710f = (Object[][]) Arrays.copyOf(objArr2, length2);
                    this.f36816d = Arrays.copyOf(this.f36816d, length2);
                }
                int i10 = this.f36813a;
                if (i9 != 0 && i9 != 1) {
                    i10 = Math.min((i10 + i9) - 1, 30);
                }
                int i11 = 1 << i10;
                this.f36710f[i9] = new Object[i11];
                long[] jArr = this.f36816d;
                jArr[i9] = jArr[i9 - 1] + r5[r7].length;
                length += i11;
                i9++;
            }
        }
    }

    @Override // p304j$.util.stream.AbstractC8726c
    public final void clear() {
        Object[][] objArr = this.f36710f;
        if (objArr != null) {
            this.f36709e = objArr[0];
            int i8 = 0;
            while (true) {
                Object[] objArr2 = this.f36709e;
                if (i8 >= objArr2.length) {
                    break;
                }
                objArr2[i8] = null;
                i8++;
            }
            this.f36710f = null;
            this.f36816d = null;
        } else {
            for (int i9 = 0; i9 < this.f36814b; i9++) {
                this.f36709e[i9] = null;
            }
        }
        this.f36814b = 0;
        this.f36815c = 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        p304j$.util.Spliterator spliterator = spliterator();
        Objects.requireNonNull(spliterator);
        return new C8520O(spliterator);
    }

    @Override // java.lang.Iterable, p304j$.lang.Iterable
    public void forEach(Consumer consumer) {
        for (int i8 = 0; i8 < this.f36815c; i8++) {
            for (Object obj : this.f36710f[i8]) {
                consumer.m14499q(obj);
            }
        }
        for (int i9 = 0; i9 < this.f36814b; i9++) {
            consumer.m14499q(this.f36709e[i9]);
        }
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public void m14499q(Object obj) {
        long length;
        int i8 = this.f36814b;
        Object[] objArr = this.f36709e;
        if (i8 == objArr.length) {
            if (this.f36710f == null) {
                Object[][] objArr2 = new Object[8][];
                this.f36710f = objArr2;
                this.f36816d = new long[8];
                objArr2[0] = objArr;
            }
            int i9 = this.f36815c;
            int i10 = i9 + 1;
            Object[][] objArr3 = this.f36710f;
            if (i10 >= objArr3.length || objArr3[i10] == null) {
                if (i9 == 0) {
                    length = objArr.length;
                } else {
                    length = objArr3[i9].length + this.f36816d[i9];
                }
                m14531s(length + 1);
            }
            this.f36814b = 0;
            int i11 = this.f36815c + 1;
            this.f36815c = i11;
            this.f36709e = this.f36710f[i11];
        }
        Object[] objArr4 = this.f36709e;
        int i12 = this.f36814b;
        this.f36814b = i12 + 1;
        objArr4[i12] = obj;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Objects.requireNonNull(arrayList);
        forEach(new C8572h(arrayList, 7));
        return "SpinedBuffer:" + arrayList.toString();
    }

    @Override // java.lang.Iterable, p304j$.lang.Iterable, p304j$.util.List, p304j$.util.Collection
    public p304j$.util.Spliterator spliterator() {
        return new C8629I2(this, 0, this.f36815c, 0, this.f36814b);
    }
}

package p304j$.util.stream;

import java.util.Arrays;
import p304j$.lang.Iterable;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.Q2 */
/* loaded from: classes2.dex */
public abstract class AbstractC8669Q2 extends AbstractC8726c implements Iterable, Iterable {

    /* renamed from: e */
    public Object f36707e;

    /* renamed from: f */
    public Object[] f36708f;

    /* renamed from: c */
    public abstract Object mo14518c(int i8);

    /* renamed from: s */
    public abstract void mo14519s(Object obj, int i8, int i9, Object obj2);

    public abstract Spliterator spliterator();

    @Override // java.lang.Iterable
    public final /* synthetic */ java.util.Spliterator spliterator() {
        return Spliterator.Wrapper.convert(spliterator());
    }

    /* renamed from: t */
    public abstract int mo14520t(Object obj);

    /* renamed from: w */
    public abstract Object[] mo14521w();

    public AbstractC8669Q2(int i8) {
        super(i8);
        this.f36707e = mo14518c(1 << this.f36813a);
    }

    public AbstractC8669Q2() {
        this.f36707e = mo14518c(16);
    }

    /* renamed from: v */
    public final void m14529v(long j8) {
        long mo14520t;
        int i8 = this.f36815c;
        if (i8 == 0) {
            mo14520t = mo14520t(this.f36707e);
        } else {
            mo14520t = mo14520t(this.f36708f[i8]) + this.f36816d[i8];
        }
        if (j8 > mo14520t) {
            if (this.f36708f == null) {
                Object[] mo14521w = mo14521w();
                this.f36708f = mo14521w;
                this.f36816d = new long[8];
                mo14521w[0] = this.f36707e;
            }
            int i9 = this.f36815c + 1;
            while (j8 > mo14520t) {
                Object[] objArr = this.f36708f;
                if (i9 >= objArr.length) {
                    int length = objArr.length * 2;
                    this.f36708f = Arrays.copyOf(objArr, length);
                    this.f36816d = Arrays.copyOf(this.f36816d, length);
                }
                int i10 = this.f36813a;
                if (i9 != 0 && i9 != 1) {
                    i10 = Math.min((i10 + i9) - 1, 30);
                }
                int i11 = 1 << i10;
                this.f36708f[i9] = mo14518c(i11);
                long[] jArr = this.f36816d;
                jArr[i9] = jArr[i9 - 1] + mo14520t(this.f36708f[r6]);
                mo14520t += i11;
                i9++;
            }
        }
    }

    /* renamed from: u */
    public final int m14528u(long j8) {
        if (this.f36815c == 0) {
            if (j8 < this.f36814b) {
                return 0;
            }
            throw new IndexOutOfBoundsException(Long.toString(j8));
        }
        if (j8 >= count()) {
            throw new IndexOutOfBoundsException(Long.toString(j8));
        }
        for (int i8 = 0; i8 <= this.f36815c; i8++) {
            if (j8 < this.f36816d[i8] + mo14520t(this.f36708f[i8])) {
                return i8;
            }
        }
        throw new IndexOutOfBoundsException(Long.toString(j8));
    }

    /* renamed from: d */
    public void mo14485d(Object obj, int i8) {
        long j8 = i8;
        long count = count() + j8;
        if (count > mo14520t(obj) || count < j8) {
            throw new IndexOutOfBoundsException("does not fit");
        }
        if (this.f36815c == 0) {
            System.arraycopy(this.f36707e, 0, obj, i8, this.f36814b);
            return;
        }
        for (int i9 = 0; i9 < this.f36815c; i9++) {
            Object obj2 = this.f36708f[i9];
            System.arraycopy(obj2, 0, obj, i8, mo14520t(obj2));
            i8 += mo14520t(this.f36708f[i9]);
        }
        int i10 = this.f36814b;
        if (i10 > 0) {
            System.arraycopy(this.f36707e, 0, obj, i8, i10);
        }
    }

    /* renamed from: e */
    public Object mo14486e() {
        long count = count();
        if (count >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object mo14518c = mo14518c((int) count);
        mo14485d(mo14518c, 0);
        return mo14518c;
    }

    /* renamed from: x */
    public final void m14530x() {
        long mo14520t;
        if (this.f36814b == mo14520t(this.f36707e)) {
            if (this.f36708f == null) {
                Object[] mo14521w = mo14521w();
                this.f36708f = mo14521w;
                this.f36816d = new long[8];
                mo14521w[0] = this.f36707e;
            }
            int i8 = this.f36815c;
            int i9 = i8 + 1;
            Object[] objArr = this.f36708f;
            if (i9 >= objArr.length || objArr[i9] == null) {
                if (i8 == 0) {
                    mo14520t = mo14520t(this.f36707e);
                } else {
                    mo14520t = mo14520t(objArr[i8]) + this.f36816d[i8];
                }
                m14529v(mo14520t + 1);
            }
            this.f36814b = 0;
            int i10 = this.f36815c + 1;
            this.f36815c = i10;
            this.f36707e = this.f36708f[i10];
        }
    }

    @Override // p304j$.util.stream.AbstractC8726c
    public final void clear() {
        Object[] objArr = this.f36708f;
        if (objArr != null) {
            this.f36707e = objArr[0];
            this.f36708f = null;
            this.f36816d = null;
        }
        this.f36814b = 0;
        this.f36815c = 0;
    }

    /* renamed from: f */
    public void mo14487f(Object obj) {
        for (int i8 = 0; i8 < this.f36815c; i8++) {
            Object obj2 = this.f36708f[i8];
            mo14519s(obj2, 0, mo14520t(obj2), obj);
        }
        mo14519s(this.f36707e, 0, this.f36814b, obj);
    }
}

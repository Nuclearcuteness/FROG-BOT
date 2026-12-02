package p223a0;

import java.util.NoSuchElementException;
import p129P.AbstractC3489c;
import p195W6.AbstractC5444k;

/* renamed from: a0.k */
/* loaded from: classes3.dex */
public final class C5863k extends AbstractC5853a {

    /* renamed from: o */
    public int f23103o;

    /* renamed from: p */
    public Object[] f23104p;

    /* renamed from: q */
    public boolean f23105q;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public C5863k(Object[] objArr, int i8, int i9, int i10) {
        super(i8, i9);
        this.f23103o = i10;
        Object[] objArr2 = new Object[i10];
        this.f23104p = objArr2;
        ?? r52 = i8 == i9 ? 1 : 0;
        this.f23105q = r52;
        objArr2[0] = objArr;
        m9736c(i8 - r52, 1);
    }

    /* renamed from: a */
    public final Object m9735a() {
        int i8 = this.f23077m & 31;
        Object obj = this.f23104p[this.f23103o - 1];
        AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return ((Object[]) obj)[i8];
    }

    /* renamed from: c */
    public final void m9736c(int i8, int i9) {
        int i10 = (this.f23103o - i9) * 5;
        while (i9 < this.f23103o) {
            Object[] objArr = this.f23104p;
            Object obj = objArr[i9 - 1];
            AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr[i9] = ((Object[]) obj)[AbstractC3489c.m6450b0(i8, i10)];
            i10 -= 5;
            i9++;
        }
    }

    /* renamed from: d */
    public final void m9737d(int i8) {
        int i9 = 0;
        while (AbstractC3489c.m6450b0(this.f23077m, i9) == i8) {
            i9 += 5;
        }
        if (i9 > 0) {
            m9736c(this.f23077m, ((this.f23103o - 1) - (i9 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object m9735a = m9735a();
        int i8 = this.f23077m + 1;
        this.f23077m = i8;
        if (i8 == this.f23078n) {
            this.f23105q = true;
            return m9735a;
        }
        m9737d(0);
        return m9735a;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f23077m--;
        if (this.f23105q) {
            this.f23105q = false;
            return m9735a();
        }
        m9737d(31);
        return m9735a();
    }
}

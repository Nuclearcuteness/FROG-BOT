package p304j$.util.stream;

import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.n1 */
/* loaded from: classes2.dex */
public final class C8783n1 extends AbstractC8788o1 {

    /* renamed from: h */
    public final Object[] f36888h;

    public C8783n1(Spliterator spliterator, AbstractC8715a abstractC8715a, Object[] objArr) {
        super(spliterator, abstractC8715a, objArr.length);
        this.f36888h = objArr;
    }

    public C8783n1(C8783n1 c8783n1, Spliterator spliterator, long j8, long j9) {
        super(c8783n1, spliterator, j8, j9, c8783n1.f36888h.length);
        this.f36888h = c8783n1.f36888h;
    }

    @Override // p304j$.util.stream.AbstractC8788o1
    /* renamed from: b */
    public final AbstractC8788o1 mo14609b(Spliterator spliterator, long j8, long j9) {
        return new C8783n1(this, spliterator, j8, j9);
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i8 = this.f36898f;
        if (i8 >= this.f36899g) {
            throw new IndexOutOfBoundsException(Integer.toString(this.f36898f));
        }
        Object[] objArr = this.f36888h;
        this.f36898f = i8 + 1;
        objArr[i8] = obj;
    }
}

package p304j$.util.stream;

import java.util.function.DoubleConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.k1 */
/* loaded from: classes2.dex */
public final class C8768k1 extends AbstractC8788o1 implements InterfaceC8739e2 {

    /* renamed from: h */
    public final double[] f36872h;

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m14499q(Object obj) {
        mo14469q((Double) obj);
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC8385a.m14041b(this, doubleConsumer);
    }

    @Override // p304j$.util.stream.InterfaceC8739e2
    /* renamed from: q */
    public final /* synthetic */ void mo14469q(Double d8) {
        AbstractC8808s1.m14644e(this, d8);
    }

    public C8768k1(Spliterator spliterator, AbstractC8715a abstractC8715a, double[] dArr) {
        super(spliterator, abstractC8715a, dArr.length);
        this.f36872h = dArr;
    }

    public C8768k1(C8768k1 c8768k1, Spliterator spliterator, long j8, long j9) {
        super(c8768k1, spliterator, j8, j9, c8768k1.f36872h.length);
        this.f36872h = c8768k1.f36872h;
    }

    @Override // p304j$.util.stream.AbstractC8788o1
    /* renamed from: b */
    public final AbstractC8788o1 mo14609b(Spliterator spliterator, long j8, long j9) {
        return new C8768k1(this, spliterator, j8, j9);
    }

    @Override // p304j$.util.stream.AbstractC8788o1, p304j$.util.stream.InterfaceC8754h2, p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final void accept(double d8) {
        int i8 = this.f36898f;
        if (i8 >= this.f36899g) {
            throw new IndexOutOfBoundsException(Integer.toString(this.f36898f));
        }
        double[] dArr = this.f36872h;
        this.f36898f = i8 + 1;
        dArr[i8] = d8;
    }
}

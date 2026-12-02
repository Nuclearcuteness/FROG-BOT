package p304j$.util.stream;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.IntFunction;
import p304j$.util.C8525U;
import p304j$.util.InterfaceC8518M;
import p304j$.util.Objects;
import p304j$.util.Spliterator;
import p304j$.util.Spliterators;

/* renamed from: j$.util.stream.P0 */
/* loaded from: classes2.dex */
public class C8662P0 implements InterfaceC8832x0 {

    /* renamed from: a */
    public final double[] f36694a;

    /* renamed from: b */
    public int f36695b;

    @Override // p304j$.util.stream.InterfaceC8602D0
    public final /* synthetic */ void forEach(Consumer consumer) {
        AbstractC8808s1.m14656q(this, consumer);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: i */
    public final /* synthetic */ InterfaceC8602D0 mo14490i(long j8, long j9, IntFunction intFunction) {
        return AbstractC8808s1.m14659t(this, j8, j9);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: p */
    public final /* synthetic */ Object[] mo14492p(IntFunction intFunction) {
        return AbstractC8808s1.m14652m(this, intFunction);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: r */
    public final /* synthetic */ int mo14493r() {
        return 0;
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ InterfaceC8602D0 mo14483b(int i8) {
        mo14483b(i8);
        throw null;
    }

    @Override // p304j$.util.stream.InterfaceC8597C0, p304j$.util.stream.InterfaceC8602D0
    /* renamed from: b */
    public final InterfaceC8597C0 mo14483b(int i8) {
        throw new IndexOutOfBoundsException();
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: j */
    public final /* synthetic */ void mo14491j(Object[] objArr, int i8) {
        AbstractC8808s1.m14653n(this, (Double[]) objArr, i8);
    }

    @Override // p304j$.util.stream.InterfaceC8597C0
    /* renamed from: d */
    public final void mo14485d(Object obj, int i8) {
        int i9 = this.f36695b;
        System.arraycopy(this.f36694a, 0, (double[]) obj, i8, i9);
    }

    @Override // p304j$.util.stream.InterfaceC8597C0
    /* renamed from: f */
    public final void mo14487f(Object obj) {
        DoubleConsumer doubleConsumer = (DoubleConsumer) obj;
        for (int i8 = 0; i8 < this.f36695b; i8++) {
            doubleConsumer.accept(this.f36694a[i8]);
        }
    }

    public C8662P0(long j8) {
        if (j8 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f36694a = new double[(int) j8];
        this.f36695b = 0;
    }

    public C8662P0(double[] dArr) {
        this.f36694a = dArr;
        this.f36695b = dArr.length;
    }

    @Override // p304j$.util.stream.InterfaceC8597C0, p304j$.util.stream.InterfaceC8602D0
    public final InterfaceC8518M spliterator() {
        int i8 = this.f36695b;
        double[] dArr = this.f36694a;
        Spliterators.m14411a(((double[]) Objects.requireNonNull(dArr)).length, 0, i8);
        return new C8525U(dArr, 0, i8, 1040);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    public final Spliterator spliterator() {
        int i8 = this.f36695b;
        double[] dArr = this.f36694a;
        Spliterators.m14411a(((double[]) Objects.requireNonNull(dArr)).length, 0, i8);
        return new C8525U(dArr, 0, i8, 1040);
    }

    @Override // p304j$.util.stream.InterfaceC8597C0
    /* renamed from: e */
    public final Object mo14486e() {
        double[] dArr = this.f36694a;
        int length = dArr.length;
        int i8 = this.f36695b;
        return length == i8 ? dArr : Arrays.copyOf(dArr, i8);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    public final long count() {
        return this.f36695b;
    }

    public String toString() {
        double[] dArr = this.f36694a;
        return String.format("DoubleArrayNode[%d][%s]", Integer.valueOf(dArr.length - this.f36695b), Arrays.toString(dArr));
    }
}

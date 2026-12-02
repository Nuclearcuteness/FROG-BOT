package p304j$.util.stream;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.LongConsumer;
import p304j$.util.C8534b0;
import p304j$.util.InterfaceC8518M;
import p304j$.util.Objects;
import p304j$.util.Spliterator;
import p304j$.util.Spliterators;

/* renamed from: j$.util.stream.h1 */
/* loaded from: classes2.dex */
public class C8753h1 implements InterfaceC8592B0 {

    /* renamed from: a */
    public final long[] f36849a;

    /* renamed from: b */
    public int f36850b;

    @Override // p304j$.util.stream.InterfaceC8602D0
    public final /* synthetic */ void forEach(Consumer consumer) {
        AbstractC8808s1.m14658s(this, consumer);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: i */
    public final /* synthetic */ InterfaceC8602D0 mo14490i(long j8, long j9, IntFunction intFunction) {
        return AbstractC8808s1.m14661v(this, j8, j9);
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
        AbstractC8808s1.m14655p(this, (Long[]) objArr, i8);
    }

    @Override // p304j$.util.stream.InterfaceC8597C0
    /* renamed from: d */
    public final void mo14485d(Object obj, int i8) {
        int i9 = this.f36850b;
        System.arraycopy(this.f36849a, 0, (long[]) obj, i8, i9);
    }

    @Override // p304j$.util.stream.InterfaceC8597C0
    /* renamed from: f */
    public final void mo14487f(Object obj) {
        LongConsumer longConsumer = (LongConsumer) obj;
        for (int i8 = 0; i8 < this.f36850b; i8++) {
            longConsumer.accept(this.f36849a[i8]);
        }
    }

    public C8753h1(long j8) {
        if (j8 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f36849a = new long[(int) j8];
        this.f36850b = 0;
    }

    public C8753h1(long[] jArr) {
        this.f36849a = jArr;
        this.f36850b = jArr.length;
    }

    @Override // p304j$.util.stream.InterfaceC8597C0, p304j$.util.stream.InterfaceC8602D0
    public final InterfaceC8518M spliterator() {
        int i8 = this.f36850b;
        long[] jArr = this.f36849a;
        Spliterators.m14411a(((long[]) Objects.requireNonNull(jArr)).length, 0, i8);
        return new C8534b0(jArr, 0, i8, 1040);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    public final Spliterator spliterator() {
        int i8 = this.f36850b;
        long[] jArr = this.f36849a;
        Spliterators.m14411a(((long[]) Objects.requireNonNull(jArr)).length, 0, i8);
        return new C8534b0(jArr, 0, i8, 1040);
    }

    @Override // p304j$.util.stream.InterfaceC8597C0
    /* renamed from: e */
    public final Object mo14486e() {
        long[] jArr = this.f36849a;
        int length = jArr.length;
        int i8 = this.f36850b;
        return length == i8 ? jArr : Arrays.copyOf(jArr, i8);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    public final long count() {
        return this.f36850b;
    }

    public String toString() {
        long[] jArr = this.f36849a;
        return String.format("LongArrayNode[%d][%s]", Integer.valueOf(jArr.length - this.f36850b), Arrays.toString(jArr));
    }
}

package p304j$.util.stream;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import p304j$.util.C8530Z;
import p304j$.util.InterfaceC8518M;
import p304j$.util.Objects;
import p304j$.util.Spliterator;
import p304j$.util.Spliterators;

/* renamed from: j$.util.stream.Y0 */
/* loaded from: classes2.dex */
public class C8706Y0 implements InterfaceC8842z0 {

    /* renamed from: a */
    public final int[] f36780a;

    /* renamed from: b */
    public int f36781b;

    @Override // p304j$.util.stream.InterfaceC8602D0
    public final /* synthetic */ void forEach(Consumer consumer) {
        AbstractC8808s1.m14657r(this, consumer);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: i */
    public final /* synthetic */ InterfaceC8602D0 mo14490i(long j8, long j9, IntFunction intFunction) {
        return AbstractC8808s1.m14660u(this, j8, j9);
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
        AbstractC8808s1.m14654o(this, (Integer[]) objArr, i8);
    }

    @Override // p304j$.util.stream.InterfaceC8597C0
    /* renamed from: d */
    public final void mo14485d(Object obj, int i8) {
        int i9 = this.f36781b;
        System.arraycopy(this.f36780a, 0, (int[]) obj, i8, i9);
    }

    @Override // p304j$.util.stream.InterfaceC8597C0
    /* renamed from: f */
    public final void mo14487f(Object obj) {
        IntConsumer intConsumer = (IntConsumer) obj;
        for (int i8 = 0; i8 < this.f36781b; i8++) {
            intConsumer.accept(this.f36780a[i8]);
        }
    }

    public C8706Y0(long j8) {
        if (j8 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f36780a = new int[(int) j8];
        this.f36781b = 0;
    }

    public C8706Y0(int[] iArr) {
        this.f36780a = iArr;
        this.f36781b = iArr.length;
    }

    @Override // p304j$.util.stream.InterfaceC8597C0, p304j$.util.stream.InterfaceC8602D0
    public final InterfaceC8518M spliterator() {
        int i8 = this.f36781b;
        int[] iArr = this.f36780a;
        Spliterators.m14411a(((int[]) Objects.requireNonNull(iArr)).length, 0, i8);
        return new C8530Z(iArr, 0, i8, 1040);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    public final Spliterator spliterator() {
        int i8 = this.f36781b;
        int[] iArr = this.f36780a;
        Spliterators.m14411a(((int[]) Objects.requireNonNull(iArr)).length, 0, i8);
        return new C8530Z(iArr, 0, i8, 1040);
    }

    @Override // p304j$.util.stream.InterfaceC8597C0
    /* renamed from: e */
    public final Object mo14486e() {
        int[] iArr = this.f36780a;
        int length = iArr.length;
        int i8 = this.f36781b;
        return length == i8 ? iArr : Arrays.copyOf(iArr, i8);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    public final long count() {
        return this.f36781b;
    }

    public String toString() {
        int[] iArr = this.f36780a;
        return String.format("IntArrayNode[%d][%s]", Integer.valueOf(iArr.length - this.f36781b), Arrays.toString(iArr));
    }
}

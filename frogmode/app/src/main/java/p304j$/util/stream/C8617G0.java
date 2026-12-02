package p304j$.util.stream;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import p304j$.util.C8524T;
import p304j$.util.Objects;
import p304j$.util.Spliterator;
import p304j$.util.Spliterators;

/* renamed from: j$.util.stream.G0 */
/* loaded from: classes2.dex */
public class C8617G0 implements InterfaceC8602D0 {

    /* renamed from: a */
    public final Object[] f36627a;

    /* renamed from: b */
    public int f36628b;

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: i */
    public final /* synthetic */ InterfaceC8602D0 mo14490i(long j8, long j9, IntFunction intFunction) {
        return AbstractC8808s1.m14662w(this, j8, j9, intFunction);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: r */
    public final /* synthetic */ int mo14493r() {
        return 0;
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: b */
    public final InterfaceC8602D0 mo14483b(int i8) {
        throw new IndexOutOfBoundsException();
    }

    public C8617G0(long j8, IntFunction intFunction) {
        if (j8 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f36627a = (Object[]) intFunction.apply((int) j8);
        this.f36628b = 0;
    }

    public C8617G0(Object[] objArr) {
        this.f36627a = objArr;
        this.f36628b = objArr.length;
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    public final Spliterator spliterator() {
        int i8 = this.f36628b;
        Object[] objArr = this.f36627a;
        Spliterators.m14411a(((Object[]) Objects.requireNonNull(objArr)).length, 0, i8);
        return new C8524T(objArr, 0, i8, 1040);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: j */
    public final void mo14491j(Object[] objArr, int i8) {
        System.arraycopy(this.f36627a, 0, objArr, i8, this.f36628b);
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: p */
    public final Object[] mo14492p(IntFunction intFunction) {
        Object[] objArr = this.f36627a;
        if (objArr.length == this.f36628b) {
            return objArr;
        }
        throw new IllegalStateException();
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    public final long count() {
        return this.f36628b;
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    public final void forEach(Consumer consumer) {
        for (int i8 = 0; i8 < this.f36628b; i8++) {
            consumer.m14499q(this.f36627a[i8]);
        }
    }

    public String toString() {
        Object[] objArr = this.f36627a;
        return String.format("ArrayNode[%d][%s]", Integer.valueOf(objArr.length - this.f36628b), Arrays.toString(objArr));
    }
}

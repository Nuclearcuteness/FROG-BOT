package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.C8534b0;
import p304j$.util.InterfaceC8515J;
import p304j$.util.InterfaceC8518M;
import p304j$.util.Objects;
import p304j$.util.Spliterators;

/* renamed from: j$.util.stream.N2 */
/* loaded from: classes2.dex */
public final class C8654N2 extends AbstractC8664P2 implements InterfaceC8515J {

    /* renamed from: g */
    public final /* synthetic */ C8659O2 f36683g;

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC8385a.m14051l(this, consumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC8385a.m14018D(this, consumer);
    }

    @Override // p304j$.util.stream.AbstractC8664P2
    /* renamed from: a */
    public final void mo14515a(int i8, Object obj, Object obj2) {
        ((LongConsumer) obj2).accept(((long[]) obj)[i8]);
    }

    @Override // p304j$.util.stream.AbstractC8664P2
    /* renamed from: b */
    public final InterfaceC8518M mo14516b(Object obj, int i8, int i9) {
        long[] jArr = (long[]) obj;
        int i10 = i9 + i8;
        Spliterators.m14411a(((long[]) Objects.requireNonNull(jArr)).length, i8, i10);
        return new C8534b0(jArr, i8, i10, 1040);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8654N2(C8659O2 c8659o2, int i8, int i9, int i10, int i11) {
        super(c8659o2, i8, i9, i10, i11);
        this.f36683g = c8659o2;
    }

    @Override // p304j$.util.stream.AbstractC8664P2
    /* renamed from: c */
    public final InterfaceC8518M mo14517c(int i8, int i9, int i10, int i11) {
        return new C8654N2(this.f36683g, i8, i9, i10, i11);
    }
}

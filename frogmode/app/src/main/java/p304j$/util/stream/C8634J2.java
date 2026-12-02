package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.C8525U;
import p304j$.util.InterfaceC8509D;
import p304j$.util.InterfaceC8518M;
import p304j$.util.Objects;
import p304j$.util.Spliterators;

/* renamed from: j$.util.stream.J2 */
/* loaded from: classes2.dex */
public final class C8634J2 extends AbstractC8664P2 implements InterfaceC8509D {

    /* renamed from: g */
    public final /* synthetic */ C8639K2 f36665g;

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC8385a.m14049j(this, consumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC8385a.m14016B(this, consumer);
    }

    @Override // p304j$.util.stream.AbstractC8664P2
    /* renamed from: a */
    public final void mo14515a(int i8, Object obj, Object obj2) {
        ((DoubleConsumer) obj2).accept(((double[]) obj)[i8]);
    }

    @Override // p304j$.util.stream.AbstractC8664P2
    /* renamed from: b */
    public final InterfaceC8518M mo14516b(Object obj, int i8, int i9) {
        double[] dArr = (double[]) obj;
        int i10 = i9 + i8;
        Spliterators.m14411a(((double[]) Objects.requireNonNull(dArr)).length, i8, i10);
        return new C8525U(dArr, i8, i10, 1040);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8634J2(C8639K2 c8639k2, int i8, int i9, int i10, int i11) {
        super(c8639k2, i8, i9, i10, i11);
        this.f36665g = c8639k2;
    }

    @Override // p304j$.util.stream.AbstractC8664P2
    /* renamed from: c */
    public final InterfaceC8518M mo14517c(int i8, int i9, int i10, int i11) {
        return new C8634J2(this.f36665g, i8, i9, i10, i11);
    }
}

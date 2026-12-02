package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.C8530Z;
import p304j$.util.InterfaceC8512G;
import p304j$.util.InterfaceC8518M;
import p304j$.util.Objects;
import p304j$.util.Spliterators;

/* renamed from: j$.util.stream.L2 */
/* loaded from: classes2.dex */
public final class C8644L2 extends AbstractC8664P2 implements InterfaceC8512G {

    /* renamed from: g */
    public final /* synthetic */ C8649M2 f36675g;

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC8385a.m14050k(this, consumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC8385a.m14017C(this, consumer);
    }

    @Override // p304j$.util.stream.AbstractC8664P2
    /* renamed from: a */
    public final void mo14515a(int i8, Object obj, Object obj2) {
        ((IntConsumer) obj2).accept(((int[]) obj)[i8]);
    }

    @Override // p304j$.util.stream.AbstractC8664P2
    /* renamed from: b */
    public final InterfaceC8518M mo14516b(Object obj, int i8, int i9) {
        int[] iArr = (int[]) obj;
        int i10 = i9 + i8;
        Spliterators.m14411a(((int[]) Objects.requireNonNull(iArr)).length, i8, i10);
        return new C8530Z(iArr, i8, i10, 1040);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8644L2(C8649M2 c8649m2, int i8, int i9, int i10, int i11) {
        super(c8649m2, i8, i9, i10, i11);
        this.f36675g = c8649m2;
    }

    @Override // p304j$.util.stream.AbstractC8664P2
    /* renamed from: c */
    public final InterfaceC8518M mo14517c(int i8, int i9, int i10, int i11) {
        return new C8644L2(this.f36675g, i8, i9, i10, i11);
    }
}

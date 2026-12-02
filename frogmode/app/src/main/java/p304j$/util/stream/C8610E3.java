package p304j$.util.stream;

import java.util.function.IntFunction;
import java.util.function.Predicate;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.E3 */
/* loaded from: classes2.dex */
public final class C8610E3 extends AbstractC8707Y1 {

    /* renamed from: m */
    public final /* synthetic */ Predicate f36610m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8610E3(AbstractC8712Z1 abstractC8712Z1, int i8, Predicate predicate) {
        super(abstractC8712Z1, i8, 0);
        this.f36610m = predicate;
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: K */
    public final Spliterator mo14471K(AbstractC8715a abstractC8715a, Spliterator spliterator) {
        return EnumC8693V2.ORDERED.m14545t(abstractC8715a.f36797f) ? mo14470J(abstractC8715a, spliterator, new C8675S(13)).spliterator() : new C8709Y3(abstractC8715a.m14572S(spliterator), this.f36610m, 1);
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: J */
    public final InterfaceC8602D0 mo14470J(AbstractC8715a abstractC8715a, Spliterator spliterator, IntFunction intFunction) {
        return (InterfaceC8602D0) new C8689U3(this, abstractC8715a, spliterator, intFunction).invoke();
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: M */
    public final InterfaceC8754h2 mo14472M(int i8, InterfaceC8754h2 interfaceC8754h2) {
        return new C8766k(this, interfaceC8754h2);
    }
}

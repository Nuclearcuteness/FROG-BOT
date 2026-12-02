package p304j$.util.stream;

import java.util.function.IntFunction;
import java.util.function.Predicate;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.G3 */
/* loaded from: classes2.dex */
public final class C8620G3 extends AbstractC8707Y1 implements InterfaceC8674R3 {

    /* renamed from: m */
    public final /* synthetic */ Predicate f36634m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8620G3(AbstractC8712Z1 abstractC8712Z1, int i8, Predicate predicate) {
        super(abstractC8712Z1, i8, 0);
        this.f36634m = predicate;
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: K */
    public final Spliterator mo14471K(AbstractC8715a abstractC8715a, Spliterator spliterator) {
        return EnumC8693V2.ORDERED.m14545t(abstractC8715a.f36797f) ? mo14470J(abstractC8715a, spliterator, new C8675S(13)).spliterator() : new C8709Y3(abstractC8715a.m14572S(spliterator), this.f36634m, 0);
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: J */
    public final InterfaceC8602D0 mo14470J(AbstractC8715a abstractC8715a, Spliterator spliterator, IntFunction intFunction) {
        return (InterfaceC8602D0) new C8684T3(this, abstractC8715a, spliterator, intFunction).invoke();
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: M */
    public final InterfaceC8754h2 mo14472M(int i8, InterfaceC8754h2 interfaceC8754h2) {
        return new C8615F3(this, interfaceC8754h2, false);
    }

    @Override // p304j$.util.stream.InterfaceC8674R3
    /* renamed from: j */
    public final InterfaceC8679S3 mo14496j(InterfaceC8822v0 interfaceC8822v0, boolean z8) {
        return new C8615F3(this, interfaceC8822v0, z8);
    }
}

package p304j$.util.stream;

import java.util.function.IntFunction;
import p304j$.util.InterfaceC8515J;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.N3 */
/* loaded from: classes2.dex */
public final class C8655N3 extends AbstractC8742f0 implements InterfaceC8674R3 {
    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: K */
    public final Spliterator mo14471K(AbstractC8715a abstractC8715a, Spliterator spliterator) {
        return EnumC8693V2.ORDERED.m14545t(abstractC8715a.f36797f) ? mo14470J(abstractC8715a, spliterator, new C8645L3(0)).spliterator() : new C8704X3((InterfaceC8515J) abstractC8715a.m14572S(spliterator), 0);
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: J */
    public final InterfaceC8602D0 mo14470J(AbstractC8715a abstractC8715a, Spliterator spliterator, IntFunction intFunction) {
        return (InterfaceC8602D0) new C8684T3(this, abstractC8715a, spliterator, intFunction).invoke();
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: M */
    public final InterfaceC8754h2 mo14472M(int i8, InterfaceC8754h2 interfaceC8754h2) {
        return new C8650M3(this, interfaceC8754h2, false);
    }

    @Override // p304j$.util.stream.InterfaceC8674R3
    /* renamed from: j */
    public final InterfaceC8679S3 mo14496j(InterfaceC8822v0 interfaceC8822v0, boolean z8) {
        return new C8650M3(this, interfaceC8822v0, z8);
    }
}

package p304j$.util.stream;

import java.util.Arrays;
import java.util.function.IntFunction;
import p304j$.util.InterfaceC8509D;
import p304j$.util.Objects;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.z2 */
/* loaded from: classes2.dex */
public final class C8844z2 extends AbstractC8831x {

    /* renamed from: m */
    public final /* synthetic */ int f36988m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8844z2(AbstractC8715a abstractC8715a, int i8, int i9) {
        super(abstractC8715a, i8, 0);
        this.f36988m = i9;
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: K */
    public Spliterator mo14471K(AbstractC8715a abstractC8715a, Spliterator spliterator) {
        switch (this.f36988m) {
            case 1:
                return EnumC8693V2.ORDERED.m14545t(abstractC8715a.f36797f) ? mo14470J(abstractC8715a, spliterator, new C8645L3(1)).spliterator() : new C8694V3((InterfaceC8509D) abstractC8715a.m14572S(spliterator), 1);
            default:
                return super.mo14471K(abstractC8715a, spliterator);
        }
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: J */
    public final InterfaceC8602D0 mo14470J(AbstractC8715a abstractC8715a, Spliterator spliterator, IntFunction intFunction) {
        switch (this.f36988m) {
            case 0:
                if (EnumC8693V2.SORTED.m14545t(abstractC8715a.f36797f)) {
                    return abstractC8715a.m14564B(spliterator, false, intFunction);
                }
                double[] dArr = (double[]) ((InterfaceC8832x0) abstractC8715a.m14564B(spliterator, true, intFunction)).mo14486e();
                Arrays.sort(dArr);
                return new C8662P0(dArr);
            default:
                return (InterfaceC8602D0) new C8689U3(this, abstractC8715a, spliterator, intFunction).invoke();
        }
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: M */
    public final InterfaceC8754h2 mo14472M(int i8, InterfaceC8754h2 interfaceC8754h2) {
        switch (this.f36988m) {
            case 0:
                Objects.requireNonNull(interfaceC8754h2);
                if (EnumC8693V2.SORTED.m14545t(i8)) {
                    return interfaceC8754h2;
                }
                return EnumC8693V2.SIZED.m14545t(i8) ? new C8609E2(interfaceC8754h2) : new C8829w2(interfaceC8754h2);
            default:
                return new C8660O3(this, interfaceC8754h2);
        }
    }
}

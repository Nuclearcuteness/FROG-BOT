package p304j$.util.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.function.IntFunction;
import p304j$.util.EnumC8561d;
import p304j$.util.Objects;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.C2 */
/* loaded from: classes2.dex */
public final class C8599C2 extends AbstractC8707Y1 {

    /* renamed from: m */
    public final boolean f36589m;

    /* renamed from: n */
    public final Comparator f36590n;

    public C8599C2(AbstractC8712Z1 abstractC8712Z1) {
        super(abstractC8712Z1, EnumC8693V2.f36749q | EnumC8693V2.f36747o, 0);
        this.f36589m = true;
        this.f36590n = EnumC8561d.INSTANCE;
    }

    public C8599C2(AbstractC8712Z1 abstractC8712Z1, Comparator comparator) {
        super(abstractC8712Z1, EnumC8693V2.f36749q | EnumC8693V2.f36748p, 0);
        this.f36589m = false;
        this.f36590n = (Comparator) Objects.requireNonNull(comparator);
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: M */
    public final InterfaceC8754h2 mo14472M(int i8, InterfaceC8754h2 interfaceC8754h2) {
        Objects.requireNonNull(interfaceC8754h2);
        if (EnumC8693V2.SORTED.m14545t(i8) && this.f36589m) {
            return interfaceC8754h2;
        }
        boolean m14545t = EnumC8693V2.SIZED.m14545t(i8);
        Comparator comparator = this.f36590n;
        if (m14545t) {
            return new C8624H2(interfaceC8754h2, comparator);
        }
        return new C8604D2(interfaceC8754h2, comparator);
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: J */
    public final InterfaceC8602D0 mo14470J(AbstractC8715a abstractC8715a, Spliterator spliterator, IntFunction intFunction) {
        if (EnumC8693V2.SORTED.m14545t(abstractC8715a.f36797f) && this.f36589m) {
            return abstractC8715a.m14564B(spliterator, false, intFunction);
        }
        Object[] mo14492p = abstractC8715a.m14564B(spliterator, true, intFunction).mo14492p(intFunction);
        Arrays.sort(mo14492p, this.f36590n);
        return new C8617G0(mo14492p);
    }
}

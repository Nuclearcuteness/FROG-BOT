package p304j$.util.stream;

import java.util.function.Predicate;
import java.util.function.Supplier;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.C */
/* loaded from: classes2.dex */
public final class C8596C implements InterfaceC8595B3 {

    /* renamed from: a */
    public final int f36582a;

    /* renamed from: b */
    public final Object f36583b;

    /* renamed from: c */
    public final Predicate f36584c;

    /* renamed from: d */
    public final Supplier f36585d;

    public C8596C(boolean z8, EnumC8698W2 enumC8698W2, Object obj, Predicate predicate, Supplier supplier) {
        this.f36582a = (z8 ? 0 : EnumC8693V2.f36750r) | EnumC8693V2.f36753u;
        this.f36583b = obj;
        this.f36584c = predicate;
        this.f36585d = supplier;
    }

    @Override // p304j$.util.stream.InterfaceC8595B3
    /* renamed from: d */
    public final int mo14449d() {
        return this.f36582a;
    }

    @Override // p304j$.util.stream.InterfaceC8595B3
    /* renamed from: b */
    public final Object mo14447b(AbstractC8715a abstractC8715a, Spliterator spliterator) {
        InterfaceC8600C3 interfaceC8600C3 = (InterfaceC8600C3) this.f36585d.get();
        abstractC8715a.m14570Q(spliterator, interfaceC8600C3);
        Object obj = interfaceC8600C3.get();
        return obj != null ? obj : this.f36583b;
    }

    @Override // p304j$.util.stream.InterfaceC8595B3
    /* renamed from: c */
    public final Object mo14448c(AbstractC8715a abstractC8715a, Spliterator spliterator) {
        return new C8626I(this, EnumC8693V2.ORDERED.m14545t(abstractC8715a.f36797f), abstractC8715a, spliterator).invoke();
    }
}

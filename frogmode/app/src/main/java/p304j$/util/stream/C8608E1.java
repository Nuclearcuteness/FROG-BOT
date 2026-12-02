package p304j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Supplier;
import p304j$.util.stream.Collector;

/* renamed from: j$.util.stream.E1 */
/* loaded from: classes2.dex */
public final class C8608E1 extends AbstractC8808s1 {

    /* renamed from: h */
    public final /* synthetic */ BinaryOperator f36604h;

    /* renamed from: i */
    public final /* synthetic */ BiConsumer f36605i;

    /* renamed from: j */
    public final /* synthetic */ Supplier f36606j;

    /* renamed from: k */
    public final /* synthetic */ Collector f36607k;

    @Override // p304j$.util.stream.AbstractC8808s1
    /* renamed from: Y */
    public final InterfaceC8653N1 mo14482Y() {
        return new C8613F1(this.f36606j, this.f36605i, this.f36604h);
    }

    @Override // p304j$.util.stream.AbstractC8808s1, p304j$.util.stream.InterfaceC8595B3
    /* renamed from: d */
    public final int mo14449d() {
        if (this.f36607k.characteristics().contains(Collector.Characteristics.UNORDERED)) {
            return EnumC8693V2.f36750r;
        }
        return 0;
    }

    public C8608E1(EnumC8698W2 enumC8698W2, BinaryOperator binaryOperator, BiConsumer biConsumer, Supplier supplier, Collector collector) {
        this.f36604h = binaryOperator;
        this.f36605i = biConsumer;
        this.f36606j = supplier;
        this.f36607k = collector;
    }
}

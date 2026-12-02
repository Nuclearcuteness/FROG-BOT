package p304j$.util.stream;

import java.util.function.DoubleBinaryOperator;

/* renamed from: j$.util.stream.B1 */
/* loaded from: classes2.dex */
public final class C8593B1 extends AbstractC8808s1 {

    /* renamed from: h */
    public final /* synthetic */ DoubleBinaryOperator f36579h;

    /* renamed from: i */
    public final /* synthetic */ double f36580i;

    @Override // p304j$.util.stream.AbstractC8808s1
    /* renamed from: Y */
    public final InterfaceC8653N1 mo14482Y() {
        return new C8828w1(this.f36580i, this.f36579h);
    }

    public C8593B1(EnumC8698W2 enumC8698W2, DoubleBinaryOperator doubleBinaryOperator, double d8) {
        this.f36579h = doubleBinaryOperator;
        this.f36580i = d8;
    }
}

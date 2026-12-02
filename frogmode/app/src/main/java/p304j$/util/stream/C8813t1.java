package p304j$.util.stream;

import java.util.function.LongBinaryOperator;

/* renamed from: j$.util.stream.t1 */
/* loaded from: classes2.dex */
public final class C8813t1 extends AbstractC8808s1 {

    /* renamed from: h */
    public final /* synthetic */ LongBinaryOperator f36945h;

    /* renamed from: i */
    public final /* synthetic */ long f36946i;

    @Override // p304j$.util.stream.AbstractC8808s1
    /* renamed from: Y */
    public final InterfaceC8653N1 mo14482Y() {
        return new C8643L1(this.f36946i, this.f36945h);
    }

    public C8813t1(EnumC8698W2 enumC8698W2, LongBinaryOperator longBinaryOperator, long j8) {
        this.f36945h = longBinaryOperator;
        this.f36946i = j8;
    }
}

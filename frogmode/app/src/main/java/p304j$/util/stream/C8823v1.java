package p304j$.util.stream;

import java.util.function.BinaryOperator;
import java.util.function.DoubleBinaryOperator;
import java.util.function.IntBinaryOperator;
import java.util.function.LongBinaryOperator;

/* renamed from: j$.util.stream.v1 */
/* loaded from: classes2.dex */
public final class C8823v1 extends AbstractC8808s1 {

    /* renamed from: h */
    public final /* synthetic */ int f36957h;

    /* renamed from: i */
    public final /* synthetic */ Object f36958i;

    public /* synthetic */ C8823v1(EnumC8698W2 enumC8698W2, Object obj, int i8) {
        this.f36957h = i8;
        this.f36958i = obj;
    }

    @Override // p304j$.util.stream.AbstractC8808s1
    /* renamed from: Y */
    public final InterfaceC8653N1 mo14482Y() {
        switch (this.f36957h) {
            case 0:
                return new C8648M1((LongBinaryOperator) this.f36958i);
            case 1:
                return new C8838y1((DoubleBinaryOperator) this.f36958i);
            case 2:
                return new C8603D1((BinaryOperator) this.f36958i);
            default:
                return new C8633J1((IntBinaryOperator) this.f36958i);
        }
    }
}

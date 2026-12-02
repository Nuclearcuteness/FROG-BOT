package p304j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.ObjDoubleConsumer;
import java.util.function.ObjIntConsumer;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;

/* renamed from: j$.util.stream.x1 */
/* loaded from: classes2.dex */
public final class C8833x1 extends AbstractC8808s1 {

    /* renamed from: h */
    public final /* synthetic */ int f36969h;

    /* renamed from: i */
    public final /* synthetic */ Object f36970i;

    /* renamed from: j */
    public final /* synthetic */ Object f36971j;

    /* renamed from: k */
    public final /* synthetic */ Object f36972k;

    public /* synthetic */ C8833x1(EnumC8698W2 enumC8698W2, Object obj, Object obj2, Object obj3, int i8) {
        this.f36969h = i8;
        this.f36971j = obj;
        this.f36972k = obj2;
        this.f36970i = obj3;
    }

    @Override // p304j$.util.stream.AbstractC8808s1
    /* renamed from: Y */
    public final InterfaceC8653N1 mo14482Y() {
        switch (this.f36969h) {
            case 0:
                return new C8818u1((Supplier) this.f36970i, (ObjLongConsumer) this.f36972k, (C8786o) this.f36971j);
            case 1:
                return new C8588A1((Supplier) this.f36970i, (ObjDoubleConsumer) this.f36972k, (C8786o) this.f36971j);
            case 2:
                return new C8598C1(this.f36970i, (BiFunction) this.f36972k, (BinaryOperator) this.f36971j);
            case 3:
                return new C8618G1((Supplier) this.f36970i, (BiConsumer) this.f36972k, (BiConsumer) this.f36971j);
            default:
                return new C8638K1((Supplier) this.f36970i, (ObjIntConsumer) this.f36972k, (C8786o) this.f36971j);
        }
    }
}

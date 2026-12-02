package p304j$.util.stream;

import java.util.function.IntConsumer;

/* renamed from: j$.util.stream.U */
/* loaded from: classes2.dex */
public final class C8685U extends AbstractC8705Y {

    /* renamed from: m */
    public final /* synthetic */ int f36722m;

    /* renamed from: n */
    public final /* synthetic */ Object f36723n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8685U(AbstractC8715a abstractC8715a, int i8, Object obj, int i9) {
        super(abstractC8715a, i8, 1);
        this.f36722m = i9;
        this.f36723n = obj;
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: M */
    public final InterfaceC8754h2 mo14472M(int i8, InterfaceC8754h2 interfaceC8754h2) {
        switch (this.f36722m) {
            case 0:
                return new C8680T(this, interfaceC8754h2, 1);
            case 1:
                return new C8695W(this, interfaceC8754h2);
            case 2:
                return new C8771l(this, interfaceC8754h2, 4);
            default:
                return new C8692V1(this, interfaceC8754h2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8685U(AbstractC8710Z abstractC8710Z, IntConsumer intConsumer) {
        super(abstractC8710Z, 0, 1);
        this.f36722m = 0;
        this.f36723n = intConsumer;
    }
}

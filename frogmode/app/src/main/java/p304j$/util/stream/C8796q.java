package p304j$.util.stream;

import java.util.function.Consumer;

/* renamed from: j$.util.stream.q */
/* loaded from: classes2.dex */
public final class C8796q extends AbstractC8707Y1 {

    /* renamed from: m */
    public final /* synthetic */ int f36909m;

    /* renamed from: n */
    public final /* synthetic */ Object f36910n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8796q(AbstractC8715a abstractC8715a, int i8, Object obj, int i9) {
        super(abstractC8715a, i8, 1);
        this.f36909m = i9;
        this.f36910n = obj;
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: M */
    public final InterfaceC8754h2 mo14472M(int i8, InterfaceC8754h2 interfaceC8754h2) {
        switch (this.f36909m) {
            case 0:
                return new C8791p(this, interfaceC8754h2, 0);
            case 1:
                return new C8680T(this, interfaceC8754h2, 0);
            case 2:
                return new C8716a0(this, interfaceC8754h2, 0);
            case 3:
                return new C8771l(this, interfaceC8754h2, 1);
            case 4:
                return new C8771l(this, interfaceC8754h2, 2);
            case 5:
                return new C8771l(this, interfaceC8754h2, 3);
            default:
                return new C8766k(this, interfaceC8754h2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8796q(AbstractC8712Z1 abstractC8712Z1, Consumer consumer) {
        super(abstractC8712Z1, 0, 1);
        this.f36909m = 3;
        this.f36910n = consumer;
    }
}

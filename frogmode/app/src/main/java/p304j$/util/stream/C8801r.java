package p304j$.util.stream;

import java.util.function.DoubleConsumer;

/* renamed from: j$.util.stream.r */
/* loaded from: classes2.dex */
public final class C8801r extends AbstractC8831x {

    /* renamed from: m */
    public final /* synthetic */ int f36920m;

    /* renamed from: n */
    public final /* synthetic */ Object f36921n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8801r(AbstractC8715a abstractC8715a, int i8, Object obj, int i9) {
        super(abstractC8715a, i8, 1);
        this.f36920m = i9;
        this.f36921n = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8801r(AbstractC8836y abstractC8836y, DoubleConsumer doubleConsumer) {
        super(abstractC8836y, 0, 1);
        this.f36920m = 2;
        this.f36921n = doubleConsumer;
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: M */
    public final InterfaceC8754h2 mo14472M(int i8, InterfaceC8754h2 interfaceC8754h2) {
        switch (this.f36920m) {
            case 0:
                return new C8791p(this, interfaceC8754h2, 1);
            case 1:
                return new C8816u(this, interfaceC8754h2);
            case 2:
                return new C8791p(this, interfaceC8754h2, 5);
            case 3:
                return new C8771l(this, interfaceC8754h2, 6);
            default:
                return new C8692V1(this, interfaceC8754h2);
        }
    }
}

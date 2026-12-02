package p304j$.util.stream;

import java.util.function.LongConsumer;

/* renamed from: j$.util.stream.d0 */
/* loaded from: classes2.dex */
public final class C8732d0 extends AbstractC8742f0 {

    /* renamed from: m */
    public final /* synthetic */ int f36829m;

    /* renamed from: n */
    public final /* synthetic */ Object f36830n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8732d0(AbstractC8715a abstractC8715a, int i8, Object obj, int i9) {
        super(abstractC8715a, i8, 1);
        this.f36829m = i9;
        this.f36830n = obj;
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: M */
    public final InterfaceC8754h2 mo14472M(int i8, InterfaceC8754h2 interfaceC8754h2) {
        switch (this.f36829m) {
            case 0:
                return new C8727c0(this, interfaceC8754h2);
            case 1:
                return new C8716a0(this, interfaceC8754h2, 5);
            case 2:
                return new C8692V1(this, interfaceC8754h2);
            default:
                return new C8771l(this, interfaceC8754h2, 5);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8732d0(AbstractC8747g0 abstractC8747g0, LongConsumer longConsumer) {
        super(abstractC8747g0, 0, 1);
        this.f36829m = 1;
        this.f36830n = longConsumer;
    }
}

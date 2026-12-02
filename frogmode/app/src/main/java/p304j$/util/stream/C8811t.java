package p304j$.util.stream;

/* renamed from: j$.util.stream.t */
/* loaded from: classes2.dex */
public final class C8811t extends AbstractC8742f0 {

    /* renamed from: m */
    public final /* synthetic */ int f36944m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8811t(AbstractC8715a abstractC8715a, int i8, int i9) {
        super(abstractC8715a, i8, 1);
        this.f36944m = i9;
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: M */
    public final InterfaceC8754h2 mo14472M(int i8, InterfaceC8754h2 interfaceC8754h2) {
        switch (this.f36944m) {
            case 0:
                return new C8791p(this, interfaceC8754h2, 3);
            case 1:
                return new C8690V(0, interfaceC8754h2);
            case 2:
                return new C8680T(this, interfaceC8754h2, 3);
            case 3:
                return new C8716a0(this, interfaceC8754h2, 1);
            case 4:
                return interfaceC8754h2;
            default:
                return new C8716a0(this, interfaceC8754h2, 4);
        }
    }
}

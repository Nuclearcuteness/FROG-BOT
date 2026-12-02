package p304j$.util.stream;

/* renamed from: j$.util.stream.s */
/* loaded from: classes2.dex */
public final class C8806s extends AbstractC8705Y {

    /* renamed from: m */
    public final /* synthetic */ int f36934m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8806s(AbstractC8715a abstractC8715a, int i8, int i9) {
        super(abstractC8715a, i8, 1);
        this.f36934m = i9;
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: M */
    public final InterfaceC8754h2 mo14472M(int i8, InterfaceC8754h2 interfaceC8754h2) {
        switch (this.f36934m) {
            case 0:
                return new C8791p(this, interfaceC8754h2, 2);
            case 1:
                return new C8680T(this, interfaceC8754h2, 2);
            case 2:
                return interfaceC8754h2;
            case 3:
                return new C8680T(this, interfaceC8754h2, 5);
            default:
                return new C8716a0(this, interfaceC8754h2, 2);
        }
    }
}

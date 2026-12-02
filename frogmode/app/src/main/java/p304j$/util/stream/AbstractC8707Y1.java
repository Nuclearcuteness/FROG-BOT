package p304j$.util.stream;

/* renamed from: j$.util.stream.Y1 */
/* loaded from: classes2.dex */
public abstract class AbstractC8707Y1 extends AbstractC8712Z1 {

    /* renamed from: l */
    public final /* synthetic */ int f36782l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AbstractC8707Y1(AbstractC8715a abstractC8715a, int i8, int i9) {
        super(abstractC8715a, i8);
        this.f36782l = i9;
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: L */
    public final boolean mo14549L() {
        switch (this.f36782l) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final InterfaceC8746g unordered() {
        switch (this.f36782l) {
            case 0:
                if (!EnumC8693V2.ORDERED.m14545t(this.f36797f)) {
                    break;
                } else {
                    break;
                }
            default:
                if (!EnumC8693V2.ORDERED.m14545t(this.f36797f)) {
                    break;
                } else {
                    break;
                }
        }
        return new C8697W1(this, EnumC8693V2.f36750r, 1);
    }
}

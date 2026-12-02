package p304j$.util.stream;

import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.f0 */
/* loaded from: classes2.dex */
public abstract class AbstractC8742f0 extends AbstractC8747g0 {

    /* renamed from: l */
    public final /* synthetic */ int f36839l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AbstractC8742f0(AbstractC8715a abstractC8715a, int i8, int i9) {
        super(abstractC8715a, i8);
        this.f36839l = i9;
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: L */
    public final boolean mo14549L() {
        switch (this.f36839l) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // p304j$.util.stream.AbstractC8715a, p304j$.util.stream.InterfaceC8746g
    public final InterfaceC8762j0 sequential() {
        switch (this.f36839l) {
            case 0:
                this.f36792a.f36802k = false;
                break;
            default:
                this.f36792a.f36802k = false;
                break;
        }
        return this;
    }

    @Override // p304j$.util.stream.AbstractC8715a, p304j$.util.stream.InterfaceC8746g
    public final InterfaceC8762j0 parallel() {
        switch (this.f36839l) {
            case 0:
                this.f36792a.f36802k = true;
                break;
            default:
                this.f36792a.f36802k = true;
                break;
        }
        return this;
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final InterfaceC8746g unordered() {
        switch (this.f36839l) {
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
        return new C8811t(this, EnumC8693V2.f36750r, 4);
    }

    @Override // p304j$.util.stream.AbstractC8715a, p304j$.util.stream.InterfaceC8746g
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        switch (this.f36839l) {
        }
        return spliterator();
    }
}

package p078J;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;

/* renamed from: J.p0 */
/* loaded from: classes3.dex */
public final class C1876p0 extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f6741n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC1886u0 f6742o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1876p0(InterfaceC1886u0 interfaceC1886u0, int i8) {
        super(0);
        this.f6741n = i8;
        this.f6742o = interfaceC1886u0;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f6741n) {
            case 0:
                this.f6742o.mo3927a();
                break;
            default:
                this.f6742o.onCancel();
                break;
        }
        return C0900B.f3255a;
    }
}

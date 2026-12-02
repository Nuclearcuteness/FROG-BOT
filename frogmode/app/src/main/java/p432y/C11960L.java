package p432y;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;
import p313j7.C8947e;

/* renamed from: y.L */
/* loaded from: classes3.dex */
public final class C11960L extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f50536n;

    /* renamed from: o */
    public final /* synthetic */ AbstractC11975T f50537o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11960L(AbstractC11975T abstractC11975T, int i8) {
        super(0);
        this.f50536n = i8;
        this.f50537o = abstractC11975T;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f50536n) {
            case 0:
                C8947e c8947e = this.f50537o.f50596F;
                if (c8947e != null) {
                    c8947e.mo14943s(C12036r.f50792a);
                }
                return C0900B.f3255a;
            default:
                return Boolean.valueOf(!this.f50537o.mo19179I0());
        }
    }
}

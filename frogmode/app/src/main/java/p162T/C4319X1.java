package p162T;

import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;

/* renamed from: T.X1 */
/* loaded from: classes3.dex */
public final class C4319X1 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f16411n;

    /* renamed from: o */
    public final /* synthetic */ AbstractC1007U f16412o;

    /* renamed from: p */
    public final /* synthetic */ int f16413p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4319X1(AbstractC1007U abstractC1007U, int i8, int i9) {
        super(1);
        this.f16411n = i9;
        this.f16412o = abstractC1007U;
        this.f16413p = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f16411n) {
            case 0:
                AbstractC1006T.m2108d(0, -this.f16413p, (AbstractC1006T) obj, this.f16412o);
                break;
            default:
                AbstractC1006T.m2108d(-this.f16413p, 0, (AbstractC1006T) obj, this.f16412o);
                break;
        }
        return C0900B.f3255a;
    }
}

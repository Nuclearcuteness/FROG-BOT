package p008B;

import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0999L;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p244c1.C6454i;
import p244c1.C6457l;

/* renamed from: B.K0 */
/* loaded from: classes3.dex */
public final class C0202K0 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ C0204L0 f701n;

    /* renamed from: o */
    public final /* synthetic */ int f702o;

    /* renamed from: p */
    public final /* synthetic */ AbstractC1007U f703p;

    /* renamed from: q */
    public final /* synthetic */ int f704q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC0999L f705r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0202K0(C0204L0 c0204l0, int i8, AbstractC1007U abstractC1007U, int i9, InterfaceC0999L interfaceC0999L) {
        super(1);
        this.f701n = c0204l0;
        this.f702o = i8;
        this.f703p = abstractC1007U;
        this.f704q = i9;
        this.f705r = interfaceC0999L;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [V6.e, W6.l] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        ?? r02 = this.f701n.f707B;
        AbstractC1007U abstractC1007U = this.f703p;
        AbstractC1006T.m2109e((AbstractC1006T) obj, abstractC1007U, ((C6454i) r02.mo3i(new C6457l(AbstractC3487a.m6332g(this.f702o - abstractC1007U.f3638m, this.f704q - abstractC1007U.f3639n)), this.f705r.getLayoutDirection())).f25992a);
        return C0900B.f3255a;
    }
}

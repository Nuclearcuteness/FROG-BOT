package p162T;

import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;

/* renamed from: T.D1 */
/* loaded from: classes3.dex */
public final class C4230D1 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ AbstractC1007U f15863n;

    /* renamed from: o */
    public final /* synthetic */ AbstractC1007U f15864o;

    /* renamed from: p */
    public final /* synthetic */ int f15865p;

    /* renamed from: q */
    public final /* synthetic */ int f15866q;

    /* renamed from: r */
    public final /* synthetic */ AbstractC1007U f15867r;

    /* renamed from: s */
    public final /* synthetic */ int f15868s;

    /* renamed from: t */
    public final /* synthetic */ int f15869t;

    /* renamed from: u */
    public final /* synthetic */ int f15870u;

    /* renamed from: v */
    public final /* synthetic */ int f15871v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4230D1(AbstractC1007U abstractC1007U, AbstractC1007U abstractC1007U2, int i8, int i9, AbstractC1007U abstractC1007U3, int i10, int i11, int i12, int i13) {
        super(1);
        this.f15863n = abstractC1007U;
        this.f15864o = abstractC1007U2;
        this.f15865p = i8;
        this.f15866q = i9;
        this.f15867r = abstractC1007U3;
        this.f15868s = i10;
        this.f15869t = i11;
        this.f15870u = i12;
        this.f15871v = i13;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
        AbstractC1007U abstractC1007U = this.f15863n;
        if (abstractC1007U != null) {
            AbstractC1006T.m2110f((this.f15870u - abstractC1007U.f3638m) / 2, (this.f15871v - abstractC1007U.f3639n) / 2, abstractC1006T, abstractC1007U);
        }
        AbstractC1006T.m2110f(this.f15865p, this.f15866q, abstractC1006T, this.f15864o);
        AbstractC1006T.m2110f(this.f15868s, this.f15869t, abstractC1006T, this.f15867r);
        return C0900B.f3255a;
    }
}

package p162T;

import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0999L;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p213Y6.AbstractC5779a;

/* renamed from: T.E1 */
/* loaded from: classes3.dex */
public final class C4235E1 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: A */
    public final /* synthetic */ int f15911A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC0999L f15912B;

    /* renamed from: n */
    public final /* synthetic */ AbstractC1007U f15913n;

    /* renamed from: o */
    public final /* synthetic */ boolean f15914o;

    /* renamed from: p */
    public final /* synthetic */ float f15915p;

    /* renamed from: q */
    public final /* synthetic */ AbstractC1007U f15916q;

    /* renamed from: r */
    public final /* synthetic */ int f15917r;

    /* renamed from: s */
    public final /* synthetic */ float f15918s;

    /* renamed from: t */
    public final /* synthetic */ float f15919t;

    /* renamed from: u */
    public final /* synthetic */ AbstractC1007U f15920u;

    /* renamed from: v */
    public final /* synthetic */ int f15921v;

    /* renamed from: w */
    public final /* synthetic */ float f15922w;

    /* renamed from: x */
    public final /* synthetic */ AbstractC1007U f15923x;

    /* renamed from: y */
    public final /* synthetic */ int f15924y;

    /* renamed from: z */
    public final /* synthetic */ float f15925z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4235E1(AbstractC1007U abstractC1007U, boolean z8, float f8, AbstractC1007U abstractC1007U2, int i8, float f9, float f10, AbstractC1007U abstractC1007U3, int i9, float f11, AbstractC1007U abstractC1007U4, int i10, float f12, int i11, InterfaceC0999L interfaceC0999L) {
        super(1);
        this.f15913n = abstractC1007U;
        this.f15914o = z8;
        this.f15915p = f8;
        this.f15916q = abstractC1007U2;
        this.f15917r = i8;
        this.f15918s = f9;
        this.f15919t = f10;
        this.f15920u = abstractC1007U3;
        this.f15921v = i9;
        this.f15922w = f11;
        this.f15923x = abstractC1007U4;
        this.f15924y = i10;
        this.f15925z = f12;
        this.f15911A = i11;
        this.f15912B = interfaceC0999L;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
        float f8 = this.f15922w;
        float f9 = this.f15919t;
        AbstractC1007U abstractC1007U = this.f15913n;
        if (abstractC1007U != null) {
            AbstractC1006T.m2110f((this.f15911A - abstractC1007U.f3638m) / 2, AbstractC5779a.m9570M((f8 - this.f15912B.mo627y(AbstractC4240F1.f15940g)) + f9), abstractC1006T, abstractC1007U);
        }
        if (this.f15914o || this.f15915p != 0.0f) {
            AbstractC1006T.m2110f(this.f15917r, AbstractC5779a.m9570M(this.f15918s + f9), abstractC1006T, this.f15916q);
        }
        AbstractC1006T.m2110f(this.f15921v, AbstractC5779a.m9570M(f8 + f9), abstractC1006T, this.f15920u);
        AbstractC1006T.m2110f(this.f15924y, AbstractC5779a.m9570M(this.f15925z + f9), abstractC1006T, this.f15923x);
        return C0900B.f3255a;
    }
}

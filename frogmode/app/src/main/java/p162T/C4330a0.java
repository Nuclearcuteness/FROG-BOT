package p162T;

import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;

/* renamed from: T.a0 */
/* loaded from: classes3.dex */
public final class C4330a0 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ AbstractC1007U f16472n;

    /* renamed from: o */
    public final /* synthetic */ int f16473o;

    /* renamed from: p */
    public final /* synthetic */ int f16474p;

    /* renamed from: q */
    public final /* synthetic */ AbstractC1007U f16475q;

    /* renamed from: r */
    public final /* synthetic */ int f16476r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC1007U f16477s;

    /* renamed from: t */
    public final /* synthetic */ int f16478t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4330a0(AbstractC1007U abstractC1007U, int i8, int i9, AbstractC1007U abstractC1007U2, int i10, AbstractC1007U abstractC1007U3, int i11) {
        super(1);
        this.f16472n = abstractC1007U;
        this.f16473o = i8;
        this.f16474p = i9;
        this.f16475q = abstractC1007U2;
        this.f16476r = i10;
        this.f16477s = abstractC1007U3;
        this.f16478t = i11;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
        int i8 = this.f16474p;
        AbstractC1007U abstractC1007U = this.f16472n;
        if (abstractC1007U != null) {
            AbstractC1006T.m2110f(0, Math.round((1 + 0.0f) * ((i8 - this.f16473o) / 2.0f)), abstractC1006T, abstractC1007U);
        }
        AbstractC1007U abstractC1007U2 = this.f16475q;
        int i9 = this.f16476r;
        AbstractC1006T.m2110f(i9, 0, abstractC1006T, abstractC1007U2);
        AbstractC1007U abstractC1007U3 = this.f16477s;
        if (abstractC1007U3 != null) {
            AbstractC1006T.m2110f(i9 + abstractC1007U2.f3638m, Math.round((1 + 0.0f) * ((i8 - this.f16478t) / 2.0f)), abstractC1006T, abstractC1007U3);
        }
        return C0900B.f3255a;
    }
}

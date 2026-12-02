package p162T;

import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;

/* renamed from: T.W2 */
/* loaded from: classes3.dex */
public final class C4316W2 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ AbstractC1007U f16392n;

    /* renamed from: o */
    public final /* synthetic */ int f16393o;

    /* renamed from: p */
    public final /* synthetic */ AbstractC1007U f16394p;

    /* renamed from: q */
    public final /* synthetic */ int f16395q;

    /* renamed from: r */
    public final /* synthetic */ int f16396r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC1007U f16397s;

    /* renamed from: t */
    public final /* synthetic */ int f16398t;

    /* renamed from: u */
    public final /* synthetic */ int f16399u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4316W2(AbstractC1007U abstractC1007U, int i8, AbstractC1007U abstractC1007U2, int i9, int i10, AbstractC1007U abstractC1007U3, int i11, int i12) {
        super(1);
        this.f16392n = abstractC1007U;
        this.f16393o = i8;
        this.f16394p = abstractC1007U2;
        this.f16395q = i9;
        this.f16396r = i10;
        this.f16397s = abstractC1007U3;
        this.f16398t = i11;
        this.f16399u = i12;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
        AbstractC1006T.m2110f(0, this.f16393o, abstractC1006T, this.f16392n);
        AbstractC1007U abstractC1007U = this.f16394p;
        if (abstractC1007U != null) {
            AbstractC1006T.m2110f(this.f16395q, this.f16396r, abstractC1006T, abstractC1007U);
        }
        AbstractC1007U abstractC1007U2 = this.f16397s;
        if (abstractC1007U2 != null) {
            AbstractC1006T.m2110f(this.f16398t, this.f16399u, abstractC1006T, abstractC1007U2);
        }
        return C0900B.f3255a;
    }
}

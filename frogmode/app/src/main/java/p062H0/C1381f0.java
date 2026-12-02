package p062H0;

import p041E6.C0900B;
import p085J7.AbstractC1957d;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;
import p295i0.AbstractC7737p;

/* renamed from: H0.f0 */
/* loaded from: classes3.dex */
public final class C1381f0 extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f4842n;

    /* renamed from: o */
    public final /* synthetic */ AbstractC1383g0 f4843o;

    /* renamed from: p */
    public final /* synthetic */ AbstractC7737p f4844p;

    /* renamed from: q */
    public final /* synthetic */ C1378e f4845q;

    /* renamed from: r */
    public final /* synthetic */ long f4846r;

    /* renamed from: s */
    public final /* synthetic */ C1406s f4847s;

    /* renamed from: t */
    public final /* synthetic */ boolean f4848t;

    /* renamed from: u */
    public final /* synthetic */ boolean f4849u;

    /* renamed from: v */
    public final /* synthetic */ float f4850v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1381f0(AbstractC1383g0 abstractC1383g0, AbstractC7737p abstractC7737p, C1378e c1378e, long j8, C1406s c1406s, boolean z8, boolean z9, float f8, int i8) {
        super(0);
        this.f4842n = i8;
        this.f4843o = abstractC1383g0;
        this.f4844p = abstractC7737p;
        this.f4845q = c1378e;
        this.f4846r = j8;
        this.f4847s = c1406s;
        this.f4848t = z8;
        this.f4849u = z9;
        this.f4850v = f8;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f4842n) {
            case 0:
                AbstractC7737p m4070e = AbstractC1957d.m4070e(this.f4844p, this.f4845q.m2999a());
                boolean z8 = this.f4849u;
                AbstractC1383g0 abstractC1383g0 = this.f4843o;
                C1378e c1378e = this.f4845q;
                long j8 = this.f4846r;
                C1406s c1406s = this.f4847s;
                boolean z9 = this.f4848t;
                if (m4070e == null) {
                    abstractC1383g0.mo3034P0(c1378e, j8, c1406s, z9, z8);
                } else {
                    abstractC1383g0.getClass();
                    float f8 = this.f4850v;
                    c1406s.m3097h(m4070e, f8, z8, new C1381f0(abstractC1383g0, m4070e, c1378e, j8, c1406s, z9, z8, f8, 0));
                }
                break;
            default:
                this.f4843o.m3044a1(AbstractC1957d.m4070e(this.f4844p, this.f4845q.m2999a()), this.f4845q, this.f4846r, this.f4847s, this.f4848t, this.f4849u, this.f4850v);
                break;
        }
        return C0900B.f3255a;
    }
}

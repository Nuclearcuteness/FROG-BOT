package p399u;

import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0999L;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p244c1.EnumC6458m;

/* renamed from: u.Z */
/* loaded from: classes3.dex */
public final class C11171Z extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ C11173a0 f47521n;

    /* renamed from: o */
    public final /* synthetic */ long f47522o;

    /* renamed from: p */
    public final /* synthetic */ int f47523p;

    /* renamed from: q */
    public final /* synthetic */ int f47524q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC0999L f47525r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC1007U f47526s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11171Z(C11173a0 c11173a0, long j8, int i8, int i9, InterfaceC0999L interfaceC0999L, AbstractC1007U abstractC1007U) {
        super(1);
        this.f47521n = c11173a0;
        this.f47522o = j8;
        this.f47523p = i8;
        this.f47524q = i9;
        this.f47525r = interfaceC0999L;
        this.f47526s = abstractC1007U;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
        this.f47521n.getClass();
        long m6332g = AbstractC3487a.m6332g(this.f47523p, this.f47524q);
        EnumC6458m layoutDirection = this.f47525r.getLayoutDirection();
        long j8 = this.f47522o;
        float f8 = (((int) (m6332g >> 32)) - ((int) (j8 >> 32))) / 2.0f;
        float f9 = (((int) (m6332g & 4294967295L)) - ((int) (j8 & 4294967295L))) / 2.0f;
        float f10 = layoutDirection == EnumC6458m.f25999m ? -1.0f : (-1) * (-1.0f);
        float f11 = 1;
        AbstractC1006T.m2109e(abstractC1006T, this.f47526s, AbstractC3489c.m6465j(Math.round((f10 + f11) * f8), Math.round((f11 - 1.0f) * f9)));
        return C0900B.f3255a;
    }
}

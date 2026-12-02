package p162T;

import androidx.compose.foundation.layout.AbstractC6075a;
import p008B.C0253r0;
import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0999L;
import p129P.AbstractC3489c;
import p170U.AbstractC4610W;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p213Y6.AbstractC5779a;
import p244c1.EnumC6458m;

/* renamed from: T.Q1 */
/* loaded from: classes3.dex */
public final class C4292Q1 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f16260n;

    /* renamed from: o */
    public final /* synthetic */ int f16261o;

    /* renamed from: p */
    public final /* synthetic */ AbstractC1007U f16262p;

    /* renamed from: q */
    public final /* synthetic */ AbstractC1007U f16263q;

    /* renamed from: r */
    public final /* synthetic */ AbstractC1007U f16264r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC1007U f16265s;

    /* renamed from: t */
    public final /* synthetic */ AbstractC1007U f16266t;

    /* renamed from: u */
    public final /* synthetic */ AbstractC1007U f16267u;

    /* renamed from: v */
    public final /* synthetic */ AbstractC1007U f16268v;

    /* renamed from: w */
    public final /* synthetic */ AbstractC1007U f16269w;

    /* renamed from: x */
    public final /* synthetic */ AbstractC1007U f16270x;

    /* renamed from: y */
    public final /* synthetic */ C4295R1 f16271y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC0999L f16272z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4292Q1(int i8, int i9, AbstractC1007U abstractC1007U, AbstractC1007U abstractC1007U2, AbstractC1007U abstractC1007U3, AbstractC1007U abstractC1007U4, AbstractC1007U abstractC1007U5, AbstractC1007U abstractC1007U6, AbstractC1007U abstractC1007U7, AbstractC1007U abstractC1007U8, AbstractC1007U abstractC1007U9, C4295R1 c4295r1, InterfaceC0999L interfaceC0999L) {
        super(1);
        this.f16260n = i8;
        this.f16261o = i9;
        this.f16262p = abstractC1007U;
        this.f16263q = abstractC1007U2;
        this.f16264r = abstractC1007U3;
        this.f16265s = abstractC1007U4;
        this.f16266t = abstractC1007U5;
        this.f16267u = abstractC1007U6;
        this.f16268v = abstractC1007U7;
        this.f16269w = abstractC1007U8;
        this.f16270x = abstractC1007U9;
        this.f16271y = c4295r1;
        this.f16272z = interfaceC0999L;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        float f8;
        int i8;
        AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
        C4295R1 c4295r1 = this.f16271y;
        float f9 = c4295r1.f16279c;
        InterfaceC0999L interfaceC0999L = this.f16272z;
        float mo615b = interfaceC0999L.mo615b();
        EnumC6458m layoutDirection = interfaceC0999L.getLayoutDirection();
        float f10 = AbstractC4288P1.f16249a;
        AbstractC1006T.m2109e(abstractC1006T, this.f16269w, 0L);
        float f11 = AbstractC4610W.f17880b;
        AbstractC1007U abstractC1007U = this.f16270x;
        int i9 = this.f16260n - (abstractC1007U != null ? abstractC1007U.f3639n : 0);
        C0253r0 c0253r0 = c4295r1.f16280d;
        int m9570M = AbstractC5779a.m9570M(c0253r0.f845b * mo615b);
        int m9570M2 = AbstractC5779a.m9570M(AbstractC6075a.m10195f(c0253r0, layoutDirection) * mo615b);
        float f12 = AbstractC4610W.f17881c * mo615b;
        AbstractC1007U abstractC1007U2 = this.f16262p;
        if (abstractC1007U2 != null) {
            AbstractC1006T.m2110f(0, Math.round((1 + 0.0f) * ((i9 - abstractC1007U2.f3639n) / 2.0f)), abstractC1006T, abstractC1007U2);
        }
        boolean z8 = c4295r1.f16278b;
        AbstractC1007U abstractC1007U3 = this.f16267u;
        if (abstractC1007U3 != null) {
            if (z8) {
                f8 = 2.0f;
                i8 = Math.round((1 + 0.0f) * ((i9 - abstractC1007U3.f3639n) / 2.0f));
            } else {
                f8 = 2.0f;
                i8 = m9570M;
            }
            AbstractC1006T.m2110f(AbstractC5779a.m9570M(abstractC1007U2 == null ? 0.0f : (1 - f9) * (abstractC1007U2.f3638m - f12)) + m9570M2, AbstractC3489c.m6460g0(f9, i8, -(abstractC1007U3.f3639n / 2)), abstractC1006T, abstractC1007U3);
        } else {
            f8 = 2.0f;
        }
        AbstractC1007U abstractC1007U4 = this.f16264r;
        if (abstractC1007U4 != null) {
            AbstractC1006T.m2110f(abstractC1007U2 != null ? abstractC1007U2.f3638m : 0, AbstractC4288P1.m7431e(z8, i9, m9570M, abstractC1007U3, abstractC1007U4), abstractC1006T, abstractC1007U4);
        }
        int i10 = (abstractC1007U2 != null ? abstractC1007U2.f3638m : 0) + (abstractC1007U4 != null ? abstractC1007U4.f3638m : 0);
        AbstractC1007U abstractC1007U5 = this.f16266t;
        AbstractC1006T.m2110f(i10, AbstractC4288P1.m7431e(z8, i9, m9570M, abstractC1007U3, abstractC1007U5), abstractC1006T, abstractC1007U5);
        AbstractC1007U abstractC1007U6 = this.f16268v;
        if (abstractC1007U6 != null) {
            AbstractC1006T.m2110f(i10, AbstractC4288P1.m7431e(z8, i9, m9570M, abstractC1007U3, abstractC1007U6), abstractC1006T, abstractC1007U6);
        }
        int i11 = this.f16261o;
        AbstractC1007U abstractC1007U7 = this.f16263q;
        AbstractC1007U abstractC1007U8 = this.f16265s;
        if (abstractC1007U8 != null) {
            AbstractC1006T.m2110f((i11 - (abstractC1007U7 != null ? abstractC1007U7.f3638m : 0)) - abstractC1007U8.f3638m, AbstractC4288P1.m7431e(z8, i9, m9570M, abstractC1007U3, abstractC1007U8), abstractC1006T, abstractC1007U8);
        }
        if (abstractC1007U7 != null) {
            AbstractC1006T.m2110f(i11 - abstractC1007U7.f3638m, Math.round((1 + 0.0f) * ((i9 - abstractC1007U7.f3639n) / f8)), abstractC1006T, abstractC1007U7);
        }
        if (abstractC1007U != null) {
            AbstractC1006T.m2110f(0, i9, abstractC1006T, abstractC1007U);
        }
        return C0900B.f3255a;
    }
}

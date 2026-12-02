package p413v6;

import com.google.android.gms.internal.cast.AbstractC6689e;
import org.chromium.net.UrlRequest;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p316k1.AbstractC8970b;
import p422w6.AbstractC11834a;
import p422w6.C11835b;
import p430x6.C11900b;
import p439y6.AbstractC12273a;
import p439y6.EnumC12276d;
import p442z0.AbstractC12295c;

/* renamed from: v6.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C11550c implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f49159m;

    /* renamed from: n */
    public final /* synthetic */ C11554g f49160n;

    public /* synthetic */ C11550c(C11554g c11554g, int i8) {
        this.f49159m = i8;
        this.f49160n = c11554g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:155:0x030c, code lost:
    
        if (r3 != false) goto L152;
     */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        boolean z8;
        double d8;
        double d9;
        double d10;
        double d11;
        double d12 = 30.0d;
        C11554g c11554g = this.f49160n;
        switch (this.f49159m) {
            case 0:
                AbstractC12273a abstractC12273a = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a, "scheme");
                c11554g.getClass();
                return C11554g.m18825c(abstractC12273a);
            case 1:
                AbstractC5444k.m9028h((AbstractC12273a) obj, "it");
                C11549b m18833i = c11554g.m18833i();
                C11549b m18832h = c11554g.m18832h();
                EnumC11556i enumC11556i = EnumC11556i.f49166m;
                return new C11555h(m18833i, m18832h);
            case 2:
                AbstractC12273a abstractC12273a2 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a2, "scheme");
                c11554g.getClass();
                return C11554g.m18825c(abstractC12273a2);
            case 3:
                AbstractC5444k.m9028h((AbstractC12273a) obj, "it");
                C11549b m18831g = c11554g.m18831g();
                C11549b m18830f = c11554g.m18830f();
                EnumC11556i enumC11556i2 = EnumC11556i.f49166m;
                return new C11555h(m18831g, m18830f);
            case 4:
                AbstractC12273a abstractC12273a3 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a3, "scheme");
                z8 = abstractC12273a3.f51853b == EnumC12276d.f51865m;
                boolean z9 = abstractC12273a3.f51854c;
                if (z8) {
                    if (!z9) {
                        d12 = 10.0d;
                    }
                    d12 = 90.0d;
                } else if (c11554g.m18829e(abstractC12273a3)) {
                    d12 = AbstractC8970b.m15033r(((Number) c11554g.m18833i().f49153c.mo350c(abstractC12273a3)).doubleValue(), 4.5d);
                }
                return Double.valueOf(d12);
            case 5:
                AbstractC5444k.m9028h((AbstractC12273a) obj, "it");
                return c11554g.m18833i();
            case 6:
                AbstractC5444k.m9028h((AbstractC12273a) obj, "it");
                return c11554g.m18828b();
            case 7:
                AbstractC12273a abstractC12273a4 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a4, "scheme");
                z8 = abstractC12273a4.f51853b == EnumC12276d.f51865m;
                boolean z10 = abstractC12273a4.f51854c;
                if (z8) {
                    d12 = z10 ? 60.0d : 49.0d;
                } else if (c11554g.m18829e(abstractC12273a4)) {
                    double d13 = abstractC12273a4.f51852a.f50118d;
                    C11900b c11900b = abstractC12273a4.f51858g;
                    d12 = AbstractC6689e.m11944M(new C11835b(AbstractC11834a.m19031f(c11900b.f50304a, c11900b.f50305b, d13))).f50118d;
                } else if (!z10) {
                    d12 = 90.0d;
                }
                return Double.valueOf(d12);
            case 8:
                AbstractC12273a abstractC12273a5 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a5, "scheme");
                c11554g.getClass();
                return C11554g.m18825c(abstractC12273a5);
            case 9:
                AbstractC5444k.m9028h((AbstractC12273a) obj, "it");
                C11549b m18835k = c11554g.m18835k();
                C11549b m18834j = c11554g.m18834j();
                EnumC11556i enumC11556i3 = EnumC11556i.f49166m;
                return new C11555h(m18835k, m18834j);
            case 10:
                AbstractC5444k.m9028h((AbstractC12273a) obj, "it");
                return c11554g.m18827a();
            case 11:
                AbstractC12273a abstractC12273a6 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a6, "scheme");
                c11554g.getClass();
                return C11554g.m18825c(abstractC12273a6);
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                AbstractC5444k.m9028h((AbstractC12273a) obj, "it");
                return c11554g.m18830f();
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                AbstractC5444k.m9028h((AbstractC12273a) obj, "it");
                C11549b m18828b = c11554g.m18828b();
                C11549b m18827a = c11554g.m18827a();
                EnumC11556i enumC11556i4 = EnumC11556i.f49166m;
                return new C11555h(m18828b, m18827a);
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                AbstractC12273a abstractC12273a7 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a7, "scheme");
                c11554g.getClass();
                return C11554g.m18825c(abstractC12273a7);
            case AbstractC12295c.f51960e /* 15 */:
                AbstractC5444k.m9028h((AbstractC12273a) obj, "it");
                C11549b m18835k2 = c11554g.m18835k();
                C11549b m18834j2 = c11554g.m18834j();
                EnumC11556i enumC11556i5 = EnumC11556i.f49166m;
                return new C11555h(m18835k2, m18834j2);
            case 16:
                AbstractC12273a abstractC12273a8 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a8, "scheme");
                if (c11554g.m18829e(abstractC12273a8)) {
                    d8 = abstractC12273a8.f51852a.f50118d;
                } else {
                    z8 = abstractC12273a8.f51853b == EnumC12276d.f51865m;
                    boolean z11 = abstractC12273a8.f51854c;
                    d8 = z8 ? z11 ? 85.0d : 25.0d : z11 ? 30.0d : 90.0d;
                }
                return Double.valueOf(d8);
            case 17:
                AbstractC12273a abstractC12273a9 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a9, "scheme");
                c11554g.getClass();
                return C11554g.m18825c(abstractC12273a9);
            case 18:
                AbstractC5444k.m9028h((AbstractC12273a) obj, "it");
                C11549b m18831g2 = c11554g.m18831g();
                C11549b m18830f2 = c11554g.m18830f();
                EnumC11556i enumC11556i6 = EnumC11556i.f49166m;
                return new C11555h(m18831g2, m18830f2);
            case 19:
                AbstractC12273a abstractC12273a10 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a10, "scheme");
                if (c11554g.m18829e(abstractC12273a10)) {
                    d9 = AbstractC8970b.m15033r(((Number) c11554g.m18831g().f49153c.mo350c(abstractC12273a10)).doubleValue(), 4.5d);
                } else {
                    z8 = abstractC12273a10.f51853b == EnumC12276d.f51865m;
                    boolean z12 = abstractC12273a10.f51854c;
                    d9 = z8 ? z12 ? 0.0d : 100.0d : z12 ? 90.0d : 30.0d;
                }
                return Double.valueOf(d9);
            case 20:
                AbstractC5444k.m9028h((AbstractC12273a) obj, "it");
                return c11554g.m18831g();
            case 21:
                AbstractC12273a abstractC12273a11 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a11, "scheme");
                boolean z13 = abstractC12273a11.f51854c;
                double d14 = z13 ? 30.0d : 90.0d;
                if (abstractC12273a11.f51853b == EnumC12276d.f51865m) {
                    d10 = z13 ? 30.0d : 85.0d;
                } else {
                    if (c11554g.m18829e(abstractC12273a11)) {
                        C11900b c11900b2 = abstractC12273a11.f51857f;
                        double d15 = c11900b2.f50304a;
                        double d16 = c11900b2.f50305b;
                        C11835b c11835b = new C11835b(AbstractC11834a.m19031f(d15, d16, d14));
                        double d17 = c11835b.f50117c;
                        if (d17 < d16) {
                            double d18 = d14;
                            C11835b c11835b2 = c11835b;
                            d10 = d18;
                            while (true) {
                                double d19 = c11835b2.f50117c;
                                if (d19 < d16) {
                                    d11 = (!z13 ? -1.0d : 1.0d) + d10;
                                    double d20 = d17;
                                    double d21 = d15;
                                    double d22 = d16;
                                    C11835b c11835b3 = new C11835b(AbstractC11834a.m19031f(d21, d22, d11));
                                    boolean z14 = z13;
                                    double d23 = c11835b3.f50117c;
                                    if (d20 <= d23) {
                                        double d24 = d23 - d22;
                                        if (Math.abs(d24) >= 0.4d) {
                                            if (Math.abs(d24) < Math.abs(d19 - d22)) {
                                                c11835b2 = c11835b3;
                                            }
                                            d15 = d21;
                                            d16 = d22;
                                            z13 = z14;
                                            d17 = Math.max(d20, d23);
                                            d10 = d11;
                                        }
                                    }
                                }
                            }
                            d10 = d11;
                        }
                    }
                    d10 = d14;
                }
                return Double.valueOf(d10);
            case 22:
                AbstractC12273a abstractC12273a12 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a12, "scheme");
                c11554g.getClass();
                return C11554g.m18825c(abstractC12273a12);
            case 23:
                AbstractC5444k.m9028h((AbstractC12273a) obj, "it");
                C11549b m18833i2 = c11554g.m18833i();
                C11549b m18832h2 = c11554g.m18832h();
                EnumC11556i enumC11556i7 = EnumC11556i.f49166m;
                return new C11555h(m18833i2, m18832h2);
            case 24:
                AbstractC12273a abstractC12273a13 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a13, "scheme");
                z8 = abstractC12273a13.f51853b == EnumC12276d.f51865m;
                boolean z15 = abstractC12273a13.f51854c;
                return Double.valueOf(z8 ? z15 ? 0.0d : 100.0d : !c11554g.m18829e(abstractC12273a13) ? z15 ? 90.0d : 30.0d : AbstractC8970b.m15033r(((Number) c11554g.m18835k().f49153c.mo350c(abstractC12273a13)).doubleValue(), 4.5d));
            case 25:
                AbstractC5444k.m9028h((AbstractC12273a) obj, "it");
                return c11554g.m18835k();
            case 26:
                AbstractC12273a abstractC12273a14 = (AbstractC12273a) obj;
                AbstractC5444k.m9028h(abstractC12273a14, "scheme");
                c11554g.getClass();
                return C11554g.m18825c(abstractC12273a14);
            case 27:
                AbstractC5444k.m9028h((AbstractC12273a) obj, "it");
                C11549b m18828b2 = c11554g.m18828b();
                C11549b m18827a2 = c11554g.m18827a();
                EnumC11556i enumC11556i8 = EnumC11556i.f49166m;
                return new C11555h(m18828b2, m18827a2);
            case 28:
                AbstractC5444k.m9028h((AbstractC12273a) obj, "it");
                return c11554g.m18834j();
            default:
                AbstractC5444k.m9028h((AbstractC12273a) obj, "it");
                return c11554g.m18832h();
        }
    }
}

package p104M;

import java.util.List;
import p062H0.AbstractC1382g;
import p137Q0.C3612H;
import p137Q0.C3613I;
import p137Q0.C3617M;
import p137Q0.C3625f;
import p180V0.InterfaceC4859h;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p359p0.C10548x;

/* renamed from: M.g */
/* loaded from: classes.dex */
public final class C2987g extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f10785n;

    /* renamed from: o */
    public final /* synthetic */ C2988h f10786o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2987g(C2988h c2988h, int i8) {
        super(1);
        this.f10785n = i8;
        this.f10786o = c2988h;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C3613I c3613i;
        switch (this.f10785n) {
            case 0:
                List list = (List) obj;
                C2988h c2988h = this.f10786o;
                C3613I c3613i2 = c2988h.m5276y0().f10760n;
                if (c3613i2 != null) {
                    C3612H c3612h = c3613i2.f13105a;
                    c3613i = new C3613I(new C3612H(c3612h.f13095a, C3617M.m6724e(c2988h.f10787A, C10548x.f44721i, 0L, null, null, 0L, 0, 0L, 16777214), c3612h.f13097c, c3612h.f13098d, c3612h.f13099e, c3612h.f13100f, c3612h.f13101g, c3612h.f13102h, c3612h.f13103i, c3612h.f13104j), c3613i2.f13106b, c3613i2.f13107c);
                    list.add(c3613i);
                } else {
                    c3613i = null;
                }
                break;
            case 1:
                C3625f c3625f = (C3625f) obj;
                C2988h c2988h2 = this.f10786o;
                C2986f c2986f = c2988h2.f10800N;
                if (c2986f == null) {
                    C2986f c2986f2 = new C2986f(c2988h2.f10801z, c3625f);
                    C2984d c2984d = new C2984d(c3625f, c2988h2.f10787A, c2988h2.f10788B, c2988h2.f10790D, c2988h2.f10791E, c2988h2.f10792F, c2988h2.f10793G, c2988h2.f10794H);
                    c2984d.m5269c(c2988h2.m5276y0().f10757k);
                    c2986f2.f10784d = c2984d;
                    c2988h2.f10800N = c2986f2;
                } else if (!AbstractC5444k.m9023c(c3625f, c2986f.f10782b)) {
                    c2986f.f10782b = c3625f;
                    C2984d c2984d2 = c2986f.f10784d;
                    if (c2984d2 != null) {
                        C3617M c3617m = c2988h2.f10787A;
                        InterfaceC4859h interfaceC4859h = c2988h2.f10788B;
                        int i8 = c2988h2.f10790D;
                        boolean z8 = c2988h2.f10791E;
                        int i9 = c2988h2.f10792F;
                        int i10 = c2988h2.f10793G;
                        List list2 = c2988h2.f10794H;
                        c2984d2.f10747a = c3625f;
                        c2984d2.f10748b = c3617m;
                        c2984d2.f10749c = interfaceC4859h;
                        c2984d2.f10750d = i8;
                        c2984d2.f10751e = z8;
                        c2984d2.f10752f = i9;
                        c2984d2.f10753g = i10;
                        c2984d2.f10754h = list2;
                        c2984d2.f10758l = null;
                        c2984d2.f10760n = null;
                        c2984d2.f10762p = -1;
                        c2984d2.f10761o = -1;
                    }
                }
                AbstractC1382g.m3011l(c2988h2);
                AbstractC1382g.m3010k(c2988h2);
                AbstractC1382g.m3009j(c2988h2);
                break;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C2988h c2988h3 = this.f10786o;
                C2986f c2986f3 = c2988h3.f10800N;
                if (c2986f3 != null) {
                    InterfaceC5042c interfaceC5042c = c2988h3.f10796J;
                    if (interfaceC5042c != null) {
                        interfaceC5042c.mo350c(c2986f3);
                    }
                    C2986f c2986f4 = c2988h3.f10800N;
                    if (c2986f4 != null) {
                        c2986f4.f10783c = booleanValue;
                    }
                    AbstractC1382g.m3011l(c2988h3);
                    AbstractC1382g.m3010k(c2988h3);
                    AbstractC1382g.m3009j(c2988h3);
                    break;
                } else {
                    break;
                }
        }
        return Boolean.TRUE;
    }
}

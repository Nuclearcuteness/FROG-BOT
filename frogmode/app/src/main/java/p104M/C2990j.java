package p104M;

import java.util.List;
import p050F6.C1157z;
import p062H0.AbstractC1382g;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p137Q0.C3612H;
import p137Q0.C3613I;
import p137Q0.C3617M;
import p137Q0.C3625f;
import p137Q0.C3634o;
import p137Q0.C3636q;
import p180V0.InterfaceC4859h;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p244c1.C6446a;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p359p0.C10548x;

/* renamed from: M.j */
/* loaded from: classes.dex */
public final class C2990j extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f10806n;

    /* renamed from: o */
    public final /* synthetic */ C2991k f10807o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2990j(C2991k c2991k, int i8) {
        super(1);
        this.f10806n = i8;
        this.f10807o = c2991k;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0148  */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        InterfaceC6447b interfaceC6447b;
        C3613I c3613i;
        switch (this.f10806n) {
            case 0:
                List list = (List) obj;
                C2991k c2991k = this.f10807o;
                C2985e m5278y0 = c2991k.m5278y0();
                C3617M m6724e = C3617M.m6724e(c2991k.f10808A, C10548x.f44721i, 0L, null, null, 0L, 0, 0L, 16777214);
                EnumC6458m enumC6458m = m5278y0.f10777o;
                C3613I c3613i2 = null;
                if (enumC6458m != null && (interfaceC6447b = m5278y0.f10771i) != null) {
                    C3625f c3625f = new C3625f(m5278y0.f10763a, null, 6);
                    if (m5278y0.f10772j != null && m5278y0.f10776n != null) {
                        long m11054a = C6446a.m11054a(m5278y0.f10778p, 0, 0, 0, 0, 10);
                        C1157z c1157z = C1157z.f3959m;
                        int i8 = m5278y0.f10768f;
                        boolean z8 = m5278y0.f10767e;
                        int i9 = m5278y0.f10766d;
                        InterfaceC4859h interfaceC4859h = m5278y0.f10765c;
                        c3613i = new C3613I(new C3612H(c3625f, m6724e, c1157z, i8, z8, i9, interfaceC6447b, enumC6458m, interfaceC4859h, m11054a), new C3634o(new C3636q(c3625f, m6724e, c1157z, interfaceC6447b, interfaceC4859h), m11054a, m5278y0.f10768f, m5278y0.f10766d == 2), m5278y0.f10774l);
                        if (c3613i != null) {
                            list.add(c3613i);
                            c3613i2 = c3613i;
                        }
                        break;
                    }
                }
                c3613i = null;
                if (c3613i != null) {
                }
                break;
            case 1:
                String str = ((C3625f) obj).f13147m;
                C2991k c2991k2 = this.f10807o;
                C2989i c2989i = c2991k2.f10817J;
                if (c2989i == null) {
                    C2989i c2989i2 = new C2989i(c2991k2.f10818z, str);
                    C2985e c2985e = new C2985e(str, c2991k2.f10808A, c2991k2.f10809B, c2991k2.f10810C, c2991k2.f10811D, c2991k2.f10812E, c2991k2.f10813F);
                    c2985e.m5274c(c2991k2.m5278y0().f10771i);
                    c2989i2.f10805d = c2985e;
                    c2991k2.f10817J = c2989i2;
                } else if (!AbstractC5444k.m9023c(str, c2989i.f10803b)) {
                    c2989i.f10803b = str;
                    C2985e c2985e2 = c2989i.f10805d;
                    if (c2985e2 != null) {
                        C3617M c3617m = c2991k2.f10808A;
                        InterfaceC4859h interfaceC4859h2 = c2991k2.f10809B;
                        int i10 = c2991k2.f10810C;
                        boolean z9 = c2991k2.f10811D;
                        int i11 = c2991k2.f10812E;
                        int i12 = c2991k2.f10813F;
                        c2985e2.f10763a = str;
                        c2985e2.f10764b = c3617m;
                        c2985e2.f10765c = interfaceC4859h2;
                        c2985e2.f10766d = i10;
                        c2985e2.f10767e = z9;
                        c2985e2.f10768f = i11;
                        c2985e2.f10769g = i12;
                        c2985e2.f10772j = null;
                        c2985e2.f10776n = null;
                        c2985e2.f10777o = null;
                        c2985e2.f10779q = -1;
                        c2985e2.f10780r = -1;
                        c2985e2.f10778p = AbstractC3489c.m6434N(0, 0, 0, 0);
                        c2985e2.f10774l = AbstractC3487a.m6332g(0, 0);
                        c2985e2.f10773k = false;
                    }
                }
                AbstractC1382g.m3011l(c2991k2);
                AbstractC1382g.m3010k(c2991k2);
                AbstractC1382g.m3009j(c2991k2);
                break;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C2991k c2991k3 = this.f10807o;
                C2989i c2989i3 = c2991k3.f10817J;
                if (c2989i3 != null) {
                    c2989i3.f10804c = booleanValue;
                    AbstractC1382g.m3011l(c2991k3);
                    AbstractC1382g.m3010k(c2991k3);
                    AbstractC1382g.m3009j(c2991k3);
                    break;
                } else {
                    break;
                }
        }
        return Boolean.TRUE;
    }
}

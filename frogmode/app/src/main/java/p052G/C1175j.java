package p052G;

import android.graphics.Rect;
import android.view.View;
import p041E6.C0900B;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1383g0;
import p062H0.InterfaceC1396n;
import p111M6.AbstractC3097c;
import p186V6.InterfaceC5040a;
import p350o0.C10334d;

/* renamed from: G.j */
/* loaded from: classes.dex */
public final class C1175j implements InterfaceC1166a {

    /* renamed from: m */
    public final /* synthetic */ InterfaceC1396n f4007m;

    public C1175j(InterfaceC1396n interfaceC1396n) {
        this.f4007m = interfaceC1396n;
    }

    @Override // p052G.InterfaceC1166a
    /* renamed from: u */
    public final Object mo2385u(AbstractC1383g0 abstractC1383g0, InterfaceC5040a interfaceC5040a, AbstractC3097c abstractC3097c) {
        View m3018s = AbstractC1382g.m3018s(this.f4007m);
        long mo2085L = abstractC1383g0.mo2085L(0L);
        C10334d c10334d = (C10334d) interfaceC5040a.mo15a();
        C10334d m16548i = c10334d != null ? c10334d.m16548i(mo2085L) : null;
        if (m16548i != null) {
            m3018s.requestRectangleOnScreen(new Rect((int) m16548i.f44135a, (int) m16548i.f44136b, (int) m16548i.f44137c, (int) m16548i.f44138d), false);
        }
        return C0900B.f3255a;
    }
}

package p044F0;

import java.util.Map;
import p062H0.C1408t;
import p062H0.C1410u;
import p186V6.InterfaceC5042c;

/* renamed from: F0.y */
/* loaded from: classes.dex */
public final class C1048y implements InterfaceC0998K {

    /* renamed from: a */
    public final /* synthetic */ int f3709a;

    /* renamed from: b */
    public final /* synthetic */ int f3710b;

    /* renamed from: c */
    public final /* synthetic */ Map f3711c;

    /* renamed from: d */
    public final /* synthetic */ C1049z f3712d;

    /* renamed from: e */
    public final /* synthetic */ C0993F f3713e;

    /* renamed from: f */
    public final /* synthetic */ InterfaceC5042c f3714f;

    public C1048y(int i8, int i9, Map map, C1049z c1049z, C0993F c0993f, InterfaceC5042c interfaceC5042c) {
        this.f3709a = i8;
        this.f3710b = i9;
        this.f3711c = map;
        this.f3712d = c1049z;
        this.f3713e = c0993f;
        this.f3714f = interfaceC5042c;
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: d */
    public final int mo969d() {
        return this.f3710b;
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: k */
    public final int mo970k() {
        return this.f3709a;
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: l */
    public final Map mo971l() {
        return this.f3711c;
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: m */
    public final void mo972m() {
        C1408t c1408t;
        boolean mo1535t = this.f3712d.mo1535t();
        InterfaceC5042c interfaceC5042c = this.f3714f;
        C0993F c0993f = this.f3713e;
        if (!mo1535t || (c1408t = ((C1410u) c0993f.f3613m.f4651J.f4808c).f4922X) == null) {
            interfaceC5042c.mo350c(((C1410u) c0993f.f3613m.f4651J.f4808c).f4770u);
        } else {
            interfaceC5042c.mo350c(c1408t.f4770u);
        }
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: n */
    public final InterfaceC5042c mo973n() {
        return null;
    }
}

package p062H0;

import java.util.Map;
import p044F0.InterfaceC0998K;
import p186V6.InterfaceC5042c;

/* renamed from: H0.S */
/* loaded from: classes.dex */
public final class C1362S implements InterfaceC0998K {

    /* renamed from: a */
    public final /* synthetic */ int f4761a;

    /* renamed from: b */
    public final /* synthetic */ int f4762b;

    /* renamed from: c */
    public final /* synthetic */ Map f4763c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC5042c f4764d;

    /* renamed from: e */
    public final /* synthetic */ AbstractC1364U f4765e;

    public C1362S(int i8, int i9, Map map, InterfaceC5042c interfaceC5042c, AbstractC1364U abstractC1364U) {
        this.f4761a = i8;
        this.f4762b = i9;
        this.f4763c = map;
        this.f4764d = interfaceC5042c;
        this.f4765e = abstractC1364U;
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: d */
    public final int mo969d() {
        return this.f4762b;
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: k */
    public final int mo970k() {
        return this.f4761a;
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: l */
    public final Map mo971l() {
        return this.f4763c;
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: m */
    public final void mo972m() {
        this.f4764d.mo350c(this.f4765e.f4770u);
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: n */
    public final InterfaceC5042c mo973n() {
        return null;
    }
}

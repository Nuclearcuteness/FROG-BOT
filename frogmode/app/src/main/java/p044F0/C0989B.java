package p044F0;

import java.util.Map;
import p186V6.InterfaceC5042c;

/* renamed from: F0.B */
/* loaded from: classes.dex */
public final class C0989B implements InterfaceC0998K {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC0998K f3603a;

    /* renamed from: b */
    public final /* synthetic */ C0993F f3604b;

    /* renamed from: c */
    public final /* synthetic */ int f3605c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC0998K f3606d;

    public C0989B(InterfaceC0998K interfaceC0998K, C0993F c0993f, int i8, InterfaceC0998K interfaceC0998K2) {
        this.f3604b = c0993f;
        this.f3605c = i8;
        this.f3606d = interfaceC0998K2;
        this.f3603a = interfaceC0998K;
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: d */
    public final int mo969d() {
        return this.f3603a.mo969d();
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: k */
    public final int mo970k() {
        return this.f3603a.mo970k();
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: l */
    public final Map mo971l() {
        return this.f3603a.mo971l();
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: m */
    public final void mo972m() {
        C0993F c0993f = this.f3604b;
        c0993f.f3616p = this.f3605c;
        this.f3606d.mo972m();
        c0993f.m2071a(c0993f.f3616p);
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: n */
    public final InterfaceC5042c mo973n() {
        return this.f3603a.mo973n();
    }
}

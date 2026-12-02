package p044F0;

import java.util.Map;
import p008B.C0208P;
import p050F6.AbstractC1154w;
import p186V6.InterfaceC5042c;

/* renamed from: F0.A */
/* loaded from: classes3.dex */
public final class C0988A implements InterfaceC0998K {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC0998K f3599a;

    /* renamed from: b */
    public final /* synthetic */ C0993F f3600b;

    /* renamed from: c */
    public final /* synthetic */ int f3601c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC0998K f3602d;

    public C0988A(InterfaceC0998K interfaceC0998K, C0993F c0993f, int i8, InterfaceC0998K interfaceC0998K2) {
        this.f3600b = c0993f;
        this.f3601c = i8;
        this.f3602d = interfaceC0998K2;
        this.f3599a = interfaceC0998K;
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: d */
    public final int mo969d() {
        return this.f3599a.mo969d();
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: k */
    public final int mo970k() {
        return this.f3599a.mo970k();
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: l */
    public final Map mo971l() {
        return this.f3599a.mo971l();
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: m */
    public final void mo972m() {
        C0993F c0993f = this.f3600b;
        c0993f.f3617q = this.f3601c;
        this.f3602d.mo972m();
        AbstractC1154w.m2365z0(c0993f.f3624x.entrySet(), new C0208P(5, c0993f));
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: n */
    public final InterfaceC5042c mo973n() {
        return this.f3599a.mo973n();
    }
}

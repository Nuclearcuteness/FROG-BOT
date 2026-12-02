package p164T1;

import p049F5.AbstractC1099g;
import p049F5.C1096d;
import p049F5.InterfaceC1101i;
import p058G5.AbstractC1304g;
import p181V1.AbstractC4881d;
import p199X1.AbstractC5622e;
import p349o.AbstractC10303E;

/* renamed from: T1.j */
/* loaded from: classes3.dex */
public final class C4480j extends AbstractC1304g implements InterfaceC1101i {

    /* renamed from: m */
    public final /* synthetic */ C4481k f17312m;

    public C4480j(C4481k c4481k) {
        this.f17312m = c4481k;
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: a */
    public final void mo1068a(AbstractC1099g abstractC1099g, int i8) {
        StringBuilder m16470x = AbstractC10303E.m16470x("Session resume failed. Error code ", i8, ": ");
        m16470x.append(AbstractC4881d.m8069C(i8));
        AbstractC5622e.m9357d("CastPlayer", m16470x.toString());
    }

    @Override // p058G5.AbstractC1304g
    /* renamed from: f */
    public final void mo2182f() {
        C4481k c4481k = this.f17312m;
        c4481k.m7540p1();
        c4481k.f17349y.m9383b();
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: g */
    public final void mo1072g(AbstractC1099g abstractC1099g, int i8) {
        this.f17312m.m7527c1(null);
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: h */
    public final void mo1073h(AbstractC1099g abstractC1099g, String str) {
        this.f17312m.m7527c1((C1096d) abstractC1099g);
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ void mo1074i(AbstractC1099g abstractC1099g, String str) {
    }

    @Override // p058G5.AbstractC1304g
    /* renamed from: j */
    public final void mo2183j() {
        this.f17312m.m7536l1();
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: o */
    public final /* bridge */ /* synthetic */ void mo1076o(AbstractC1099g abstractC1099g) {
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: p */
    public final void mo1077p(AbstractC1099g abstractC1099g, boolean z8) {
        this.f17312m.m7527c1((C1096d) abstractC1099g);
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: r */
    public final void mo1078r(AbstractC1099g abstractC1099g, int i8) {
        this.f17312m.m7527c1(null);
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: t */
    public final /* bridge */ /* synthetic */ void mo1080t(AbstractC1099g abstractC1099g) {
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: w */
    public final void mo1083w(AbstractC1099g abstractC1099g, int i8) {
        StringBuilder m16470x = AbstractC10303E.m16470x("Session start failed. Error code ", i8, ": ");
        m16470x.append(AbstractC4881d.m8069C(i8));
        AbstractC5622e.m9357d("CastPlayer", m16470x.toString());
    }

    @Override // p058G5.AbstractC1304g
    /* renamed from: b */
    public final void mo2179b() {
    }

    @Override // p058G5.AbstractC1304g
    /* renamed from: d */
    public final void mo2180d() {
    }

    @Override // p058G5.AbstractC1304g
    /* renamed from: e */
    public final void mo2181e() {
    }
}

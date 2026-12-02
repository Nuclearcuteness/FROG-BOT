package p125O4;

import android.os.Bundle;
import p172U1.C4711s;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p279g2.InterfaceC7463t0;
import p279g2.InterfaceC7465u0;

/* renamed from: O4.a0 */
/* loaded from: classes3.dex */
public final class C3354a0 implements InterfaceC7465u0 {

    /* renamed from: m */
    public final /* synthetic */ InterfaceC7465u0 f12079m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC7465u0 f12080n;

    /* renamed from: o */
    public final /* synthetic */ boolean f12081o;

    /* renamed from: p */
    public final /* synthetic */ boolean f12082p;

    /* renamed from: q */
    public final /* synthetic */ boolean f12083q;

    /* renamed from: r */
    public final /* synthetic */ Bundle f12084r;

    public C3354a0(InterfaceC7465u0 interfaceC7465u0, boolean z8, boolean z9, boolean z10, Bundle bundle) {
        this.f12080n = interfaceC7465u0;
        this.f12081o = z8;
        this.f12082p = z9;
        this.f12083q = z10;
        this.f12084r = bundle;
        this.f12079m = interfaceC7465u0;
    }

    @Override // p279g2.InterfaceC7465u0
    /* renamed from: D */
    public final /* synthetic */ void mo5967D(InterfaceC7463t0 interfaceC7463t0) {
    }

    @Override // p279g2.InterfaceC7465u0
    public final String getName() {
        return this.f12079m.getName();
    }

    @Override // p279g2.InterfaceC7465u0
    /* renamed from: i */
    public final int mo5968i() {
        return this.f12079m.mo5968i();
    }

    @Override // p279g2.InterfaceC7465u0
    /* renamed from: j */
    public final int mo1097j(C4711s c4711s) {
        AbstractC5444k.m9028h(c4711s, "format");
        return C3359b0.m5995k(this.f12081o, this.f12082p, this.f12083q, this.f12084r, c4711s) ? this.f12080n.mo1097j(c4711s) : AbstractC7166j.m12515i(1, 0, 0, 0);
    }

    @Override // p279g2.InterfaceC7465u0
    /* renamed from: l */
    public final /* synthetic */ void mo5969l() {
    }

    @Override // p279g2.InterfaceC7465u0
    /* renamed from: q */
    public final int mo5970q() {
        return this.f12079m.mo5970q();
    }
}

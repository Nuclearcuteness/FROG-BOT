package p070I0;

import androidx.lifecycle.EnumC6222o;
import androidx.lifecycle.InterfaceC6228u;
import androidx.lifecycle.InterfaceC6230w;
import com.frogmode.skeleton.R;
import p004A3.C0113E;
import p106M1.AbstractC2997b;
import p186V6.InterfaceC5044e;
import p188W.C5165v;
import p188W.InterfaceC5159s;
import p261e0.C6928a;

/* renamed from: I0.H1 */
/* loaded from: classes.dex */
public final class C1547H1 implements InterfaceC5159s, InterfaceC6228u {

    /* renamed from: m */
    public final C1660z f5434m;

    /* renamed from: n */
    public final C5165v f5435n;

    /* renamed from: o */
    public boolean f5436o;

    /* renamed from: p */
    public AbstractC2997b f5437p;

    /* renamed from: q */
    public C6928a f5438q = AbstractC1646u0.f5713a;

    public C1547H1(C1660z c1660z, C5165v c5165v) {
        this.f5434m = c1660z;
        this.f5435n = c5165v;
    }

    /* renamed from: a */
    public final void m3286a() {
        if (!this.f5436o) {
            this.f5436o = true;
            this.f5434m.getView().setTag(R.id.wrapped_composition_tag, null);
            AbstractC2997b abstractC2997b = this.f5437p;
            if (abstractC2997b != null) {
                abstractC2997b.mo5286e(this);
            }
        }
        this.f5435n.m8618l();
    }

    /* renamed from: d */
    public final void m3287d(InterfaceC5044e interfaceC5044e) {
        this.f5434m.setOnViewTreeOwnersAvailable(new C0113E(this, 9, (C6928a) interfaceC5044e));
    }

    @Override // androidx.lifecycle.InterfaceC6228u
    /* renamed from: i */
    public final void mo368i(InterfaceC6230w interfaceC6230w, EnumC6222o enumC6222o) {
        if (enumC6222o == EnumC6222o.ON_DESTROY) {
            m3286a();
        } else {
            if (enumC6222o != EnumC6222o.ON_CREATE || this.f5436o) {
                return;
            }
            m3287d(this.f5438q);
        }
    }
}

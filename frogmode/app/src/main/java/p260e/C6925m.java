package p260e;

import p009B0.C0287d;
import p186V6.InterfaceC5044e;
import p251d.AbstractC6778B;
import p251d.C6792b;
import p313j7.C8947e;
import p340m7.C10207e;

/* renamed from: e.m */
/* loaded from: classes.dex */
public final class C6925m extends AbstractC6778B {

    /* renamed from: d */
    public C10207e f27754d;

    /* renamed from: e */
    public InterfaceC5044e f27755e;

    /* renamed from: f */
    public C0287d f27756f;

    @Override // p251d.AbstractC6778B
    /* renamed from: a */
    public final void mo3597a() {
        C0287d c0287d = this.f27756f;
        if (c0287d != null) {
            c0287d.m643d();
        }
        C0287d c0287d2 = this.f27756f;
        if (c0287d2 == null) {
            return;
        }
        c0287d2.f934a = false;
    }

    @Override // p251d.AbstractC6778B
    /* renamed from: b */
    public final void mo3598b() {
        C0287d c0287d = this.f27756f;
        if (c0287d != null && !c0287d.f934a) {
            c0287d.m643d();
            this.f27756f = null;
        }
        if (this.f27756f == null) {
            this.f27756f = new C0287d(this.f27754d, false, this.f27755e, this);
        }
        C0287d c0287d2 = this.f27756f;
        if (c0287d2 != null) {
            ((C8947e) c0287d2.f935b).mo14934j(null);
        }
        C0287d c0287d3 = this.f27756f;
        if (c0287d3 == null) {
            return;
        }
        c0287d3.f934a = false;
    }

    @Override // p251d.AbstractC6778B
    /* renamed from: c */
    public final void mo3599c(C6792b c6792b) {
        super.mo3599c(c6792b);
        C0287d c0287d = this.f27756f;
        if (c0287d != null) {
            ((C8947e) c0287d.f935b).mo14943s(c6792b);
        }
    }

    @Override // p251d.AbstractC6778B
    /* renamed from: d */
    public final void mo3600d(C6792b c6792b) {
        super.mo3600d(c6792b);
        C0287d c0287d = this.f27756f;
        if (c0287d != null) {
            c0287d.m643d();
        }
        if (this.f27202a) {
            this.f27756f = new C0287d(this.f27754d, true, this.f27755e, this);
        }
    }
}

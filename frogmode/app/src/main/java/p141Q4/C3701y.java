package p141Q4;

import p188W.AbstractC5147m;
import p295i0.AbstractC7737p;
import p342n0.EnumC10262u;
import p342n0.InterfaceC10244c;

/* renamed from: Q4.y */
/* loaded from: classes3.dex */
public final class C3701y extends AbstractC7737p implements InterfaceC10244c {

    /* renamed from: A */
    public boolean f13427A;

    /* renamed from: z */
    public C3699w f13428z;

    @Override // p342n0.InterfaceC10244c
    /* renamed from: A */
    public final void mo2992A(EnumC10262u enumC10262u) {
        m6869y0(enumC10262u.m16368b() || enumC10262u.m16367a());
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: q0 */
    public final void mo20q0() {
        AbstractC5147m.m8423B(this.f13428z.f13423b, 1);
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: r0 */
    public final void mo21r0() {
        m6869y0(false);
        AbstractC5147m.m8423B(this.f13428z.f13423b, -1);
    }

    /* renamed from: y0 */
    public final void m6869y0(boolean z8) {
        if (z8 == this.f13427A) {
            return;
        }
        this.f13427A = z8;
        C3699w c3699w = this.f13428z;
        c3699w.f13424c.m8390g(c3699w.f13424c.m8389f() + (z8 ? 1 : -1));
    }
}

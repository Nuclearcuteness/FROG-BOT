package p228a5;

import androidx.lifecycle.AbstractC6195S;
import androidx.lifecycle.AbstractC6201Y;
import p039E4.C0812O;
import p133P4.C3530u;
import p133P4.C3531v;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p322k7.InterfaceC9524k0;
import p333m0.AbstractC10102f;
import p437y4.C12221l1;
import p445z3.C12387i;
import p446z4.C12438e;
import p446z4.C12447k;
import p446z4.EnumC12436d;

/* renamed from: a5.M0 */
/* loaded from: classes3.dex */
public final class C5945M0 extends AbstractC6201Y {

    /* renamed from: b */
    public final C12221l1 f23519b;

    /* renamed from: c */
    public final C9528m0 f23520c;

    /* renamed from: d */
    public final C9497U f23521d;

    /* renamed from: e */
    public final C9528m0 f23522e;

    /* renamed from: f */
    public final C9497U f23523f;

    /* renamed from: g */
    public C7636F0 f23524g;

    public C5945M0() {
        C12221l1 c12221l1 = AbstractC10102f.f43269a;
        if (c12221l1 == null) {
            AbstractC5444k.m9032l("repository");
            throw null;
        }
        this.f23519b = c12221l1;
        C9528m0 m15748b = AbstractC9502Z.m15748b(null);
        this.f23520c = m15748b;
        this.f23521d = new C9497U(m15748b);
        C9528m0 m15748b2 = AbstractC9502Z.m15748b(Boolean.FALSE);
        this.f23522e = m15748b2;
        this.f23523f = new C9497U(m15748b2);
    }

    /* renamed from: e */
    public final InterfaceC9524k0 m9849e() {
        return this.f23523f;
    }

    /* renamed from: f */
    public final void m9850f(boolean z8) {
        C7636F0 c7636f0 = this.f23524g;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        Boolean bool = Boolean.FALSE;
        C9528m0 c9528m0 = this.f23522e;
        c9528m0.getClass();
        c9528m0.m15773k(null, bool);
        EnumC12436d.f52427n.getClass();
        EnumC12436d m19628b = C12387i.m19628b();
        C9528m0 c9528m02 = this.f23520c;
        if (m19628b == null) {
            c9528m02.m15772i(null);
            return;
        }
        Object value = c9528m02.getValue();
        C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
        this.f23524g = AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C5941K0(z8, this, m19628b, c3531v != null ? (C5990j) c3531v.f12820a : null, null), 3);
    }

    /* renamed from: g */
    public final void m9851g() {
        C7636F0 c7636f0 = this.f23524g;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        this.f23524g = null;
        Boolean bool = Boolean.FALSE;
        C9528m0 c9528m0 = this.f23522e;
        c9528m0.getClass();
        c9528m0.m15773k(null, bool);
        C12438e c12438e = C12438e.f52436a;
        C12438e.m19667b(true);
        C12447k c12447k = C12447k.f52458a;
        C12447k.m19684i();
        C0812O c0812o = C0812O.f2913a;
        C0812O.m1848d();
        this.f23520c.m15772i(null);
    }

    /* renamed from: h */
    public final void m9852h(String str) {
        AbstractC5444k.m9028h(str, "token");
        C12438e c12438e = C12438e.f52436a;
        C12438e.m19672g(str);
        C12447k c12447k = C12447k.f52458a;
        C12447k.m19684i();
        C0812O c0812o = C0812O.f2913a;
        C0812O.m1848d();
        C0812O.m1863t();
        m9850f(false);
    }

    /* renamed from: i */
    public final void m9853i(String str) {
        AbstractC5444k.m9028h(str, "code");
        C3530u c3530u = C3530u.f12819a;
        C9528m0 c9528m0 = this.f23520c;
        c9528m0.getClass();
        c9528m0.m15773k(null, c3530u);
        AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C5943L0(str, this, null), 3);
    }
}

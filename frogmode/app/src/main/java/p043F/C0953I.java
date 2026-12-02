package p043F;

import p186V6.InterfaceC5040a;
import p188W.C5128c0;
import p188W.C5130d0;
import p195W6.AbstractC5445l;

/* renamed from: F.I */
/* loaded from: classes.dex */
public final class C0953I extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f3433n;

    /* renamed from: o */
    public final /* synthetic */ AbstractC0954J f3434o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0953I(AbstractC0954J abstractC0954J, int i8) {
        super(0);
        this.f3433n = i8;
        this.f3434o = abstractC0954J;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        int m8389f;
        switch (this.f3433n) {
            case 0:
                AbstractC0954J abstractC0954J = this.f3434o;
                return Integer.valueOf(abstractC0954J.f3451j.mo960b() ? abstractC0954J.f3460s.m8389f() : abstractC0954J.m2050j());
            default:
                AbstractC0954J abstractC0954J2 = this.f3434o;
                if (abstractC0954J2.f3451j.mo960b()) {
                    C5130d0 c5130d0 = abstractC0954J2.f3459r;
                    m8389f = c5130d0.m8389f() != -1 ? c5130d0.m8389f() : Math.abs(((C5128c0) abstractC0954J2.f3444c.f3312d).m8386f()) >= Math.abs(Math.min(abstractC0954J2.f3457p.mo627y(AbstractC0959O.f3477a), ((float) abstractC0954J2.m2053m()) / 2.0f) / ((float) abstractC0954J2.m2053m())) ? ((Boolean) abstractC0954J2.f3440F.getValue()).booleanValue() ? abstractC0954J2.f3445d + 1 : abstractC0954J2.f3445d : abstractC0954J2.m2050j();
                } else {
                    m8389f = abstractC0954J2.m2050j();
                }
                return Integer.valueOf(abstractC0954J2.m2049i(m8389f));
        }
    }
}

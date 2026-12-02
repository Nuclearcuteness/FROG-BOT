package p342n0;

import p070I0.C1633q;
import p070I0.C1636r;
import p384s.AbstractC10816G;
import p384s.C10812C;

/* renamed from: n0.e */
/* loaded from: classes.dex */
public final class C10246e {

    /* renamed from: a */
    public final C1636r f43690a;

    /* renamed from: b */
    public final C1633q f43691b;

    /* renamed from: c */
    public final C10812C f43692c;

    /* renamed from: d */
    public final C10812C f43693d;

    /* renamed from: e */
    public final C10812C f43694e;

    /* renamed from: f */
    public final C10812C f43695f;

    public C10246e(C1636r c1636r, C1633q c1633q) {
        this.f43690a = c1636r;
        this.f43691b = c1633q;
        int i8 = AbstractC10816G.f46022a;
        this.f43692c = new C10812C();
        this.f43693d = new C10812C();
        this.f43694e = new C10812C();
        this.f43695f = new C10812C();
    }

    /* renamed from: a */
    public final boolean m16363a() {
        return this.f43692c.m17358h() || this.f43694e.m17358h() || this.f43693d.m17358h();
    }

    /* renamed from: b */
    public final void m16364b(C10812C c10812c, Object obj) {
        if (c10812c.m17351a(obj) && this.f43692c.f46017d + this.f43693d.f46017d + this.f43694e.f46017d == 1) {
            this.f43690a.mo350c(new C1633q(0, this, C10246e.class, "invalidateNodes", "invalidateNodes()V", 0, 7));
        }
    }
}

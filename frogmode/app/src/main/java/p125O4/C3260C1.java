package p125O4;

import p020C2.C0445e;
import p041E6.C0900B;
import p041E6.C0914m;
import p049F5.C1094b;
import p049F5.C1096d;
import p049F5.C1100h;
import p058G5.C1305h;
import p109M4.C3057n0;
import p134P5.AbstractC3556s;
import p164T1.C4480j;
import p164T1.C4481k;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p403u3.C11272S;

/* renamed from: O4.C1 */
/* loaded from: classes3.dex */
public final class C3260C1 {

    /* renamed from: a */
    public final C4481k f11765a;

    /* renamed from: b */
    public final C1100h f11766b;

    /* renamed from: c */
    public final C3256B1 f11767c;

    /* renamed from: d */
    public final C0445e f11768d;

    public C3260C1(C1094b c1094b, C4481k c4481k) {
        this.f11765a = c4481k;
        AbstractC3556s.m6541b();
        C1100h c1100h = c1094b.f3861c;
        AbstractC5444k.m9027g(c1100h, "getSessionManager(...)");
        this.f11766b = c1100h;
        this.f11767c = new C3256B1(this);
        this.f11768d = new C0445e(22, this);
    }

    /* renamed from: a */
    public final void m5765a() {
        Object m7903z;
        try {
            this.f11766b.m2216b(false);
            m7903z = C0900B.f3255a;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("PlaybackService cast session end failed", m1988a);
        }
    }

    /* renamed from: b */
    public final C4481k m5766b() {
        return this.f11765a;
    }

    /* renamed from: c */
    public final String m5767c() {
        C1096d m2217c = this.f11766b.m2217c();
        if (m2217c != null) {
            return AbstractC3265D2.m5796a(m2217c);
        }
        return null;
    }

    /* renamed from: d */
    public final void m5768d(C3386g2 c3386g2, C3386g2 c3386g22) {
        this.f11765a.f17350z = new C11272S(c3386g2, 13, c3386g22);
    }

    /* renamed from: e */
    public final void m5769e() {
        C1305h m5800c;
        C1100h c1100h = this.f11766b;
        try {
            C1096d m2217c = c1100h.m2217c();
            if (m2217c != null && (m5800c = AbstractC3265D2.m5800c(m2217c)) != null) {
                m5800c.m2770q(this.f11767c);
            }
        } catch (Throwable th) {
            AbstractC4759u.m7903z(th);
        }
        try {
            c1100h.m2219e(this.f11768d);
        } catch (Throwable th2) {
            AbstractC4759u.m7903z(th2);
        }
        C4481k c4481k = this.f11765a;
        C1094b c1094b = c4481k.f17339o;
        c1094b.getClass();
        AbstractC3556s.m6541b();
        C4480j c4480j = c4481k.f17347w;
        C1100h c1100h2 = c1094b.f3861c;
        c1100h2.m2219e(c4480j);
        c1100h2.m2216b(false);
    }
}

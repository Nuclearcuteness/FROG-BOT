package p270f2;

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Build;
import java.util.LinkedHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import p095L.AbstractC2765r;
import p129P.AbstractC3489c;
import p172U1.C4711s;
import p172U1.C4715u;
import p172U1.C4719w;
import p172U1.C4726z0;
import p172U1.InterfaceC4717v;
import p199X1.AbstractC5619b;
import p199X1.C5626i;
import p199X1.C5632o;

/* renamed from: f2.e */
/* loaded from: classes3.dex */
public final class C7122e extends AbstractC7133j0 {

    /* renamed from: p */
    public final LinkedBlockingQueue f28653p;

    /* renamed from: q */
    public final InterfaceC4717v f28654q;

    /* renamed from: r */
    public final boolean f28655r;

    /* renamed from: s */
    public InterfaceC7119c0 f28656s;

    /* renamed from: t */
    public C4719w f28657t;

    /* renamed from: u */
    public int f28658u;

    /* renamed from: v */
    public boolean f28659v;

    /* renamed from: w */
    public boolean f28660w;

    public C7122e(InterfaceC4717v interfaceC4717v, C7147q0 c7147q0, boolean z8) {
        super(c7147q0);
        this.f28654q = interfaceC4717v;
        this.f28653p = new LinkedBlockingQueue();
        this.f28655r = z8;
    }

    @Override // p270f2.InterfaceC7098J
    /* renamed from: R */
    public final void mo810R() {
        this.f28707m.m12480f(new C7118c(this, 1), true);
    }

    @Override // p270f2.AbstractC7133j0
    /* renamed from: b */
    public final void mo12414b() {
        this.f28653p.clear();
        this.f28660w = false;
        this.f28659v = false;
        this.f28658u = 0;
        C4719w c4719w = this.f28657t;
        if (c4719w != null) {
            try {
                c4719w.m7817a();
                this.f28657t = null;
            } catch (C5632o e3) {
                throw C4726z0.m7823a(e3);
            }
        }
        super.mo12414b();
    }

    @Override // p270f2.AbstractC7133j0
    /* renamed from: d */
    public final int mo12416d() {
        return 0;
    }

    @Override // p270f2.AbstractC7133j0
    /* renamed from: e */
    public final void mo12458e(final Bitmap bitmap, final C4715u c4715u, final C5626i c5626i) {
        this.f28707m.m12480f(new InterfaceC7145p0() { // from class: f2.b
            @Override // p270f2.InterfaceC7145p0
            public final void run() {
                C7122e c7122e = C7122e.this;
                c7122e.getClass();
                C5626i c5626i2 = c5626i;
                AbstractC3489c.m6488y("Bitmap queued but no timestamps provided.", c5626i2.m9379b());
                c7122e.f28653p.add(new C7120d(bitmap, c4715u, c5626i2));
                c7122e.m12459o();
                c7122e.f28659v = false;
            }
        }, true);
    }

    @Override // p270f2.AbstractC7133j0
    /* renamed from: h */
    public final void mo12418h() {
        this.f28707m.m12480f(new C7118c(this, 2), true);
    }

    @Override // p270f2.AbstractC7133j0
    /* renamed from: m */
    public final void mo12421m(C7136l c7136l) {
        this.f28658u = 0;
        this.f28656s = c7136l;
    }

    @Override // p270f2.AbstractC7133j0
    /* renamed from: n */
    public final void mo12422n() {
        this.f28707m.m12480f(new C7118c(this, 0), true);
    }

    /* renamed from: o */
    public final void m12459o() {
        boolean hasGainmap;
        Gainmap gainmap;
        if (this.f28653p.isEmpty() || this.f28658u == 0) {
            return;
        }
        C7120d c7120d = (C7120d) this.f28653p.element();
        C4715u c4715u = c7120d.f28648b;
        C5626i c5626i = c7120d.f28649c;
        AbstractC3489c.m6426F(c5626i.m9379b());
        long j8 = c7120d.f28648b.f18590b;
        AbstractC3489c.m6426F(c5626i.m9379b());
        int i8 = c5626i.f22483e;
        c5626i.f22483e = i8 + 1;
        long round = Math.round(c5626i.f22480b * i8);
        AbstractC3489c.m6426F(round >= 0);
        long j9 = round + j8;
        if (!this.f28660w) {
            this.f28660w = true;
            Bitmap bitmap = c7120d.f28647a;
            try {
                C4719w c4719w = this.f28657t;
                if (c4719w != null) {
                    c4719w.m7817a();
                }
                int[] iArr = new int[1];
                GLES20.glGenTextures(1, iArr, 0);
                AbstractC5619b.m9331d();
                int i9 = iArr[0];
                AbstractC5619b.m9328a(bitmap.getWidth(), bitmap.getHeight());
                AbstractC5619b.m9329b(3553, i9, 9729);
                GLUtils.texImage2D(3553, 0, bitmap, 0);
                AbstractC5619b.m9331d();
                C4711s c4711s = c4715u.f18589a;
                this.f28657t = new C4719w(i9, -1, c4711s.f18571u, c4711s.f18572v);
                if (Build.VERSION.SDK_INT >= 34) {
                    hasGainmap = bitmap.hasGainmap();
                    if (hasGainmap) {
                        InterfaceC7119c0 interfaceC7119c0 = this.f28656s;
                        interfaceC7119c0.getClass();
                        gainmap = bitmap.getGainmap();
                        gainmap.getClass();
                        ((C7136l) interfaceC7119c0).m12473o(AbstractC2765r.m4978h(gainmap));
                    }
                }
                if (this.f28655r) {
                    InterfaceC7119c0 interfaceC7119c02 = this.f28656s;
                    interfaceC7119c02.getClass();
                    C7136l c7136l = (C7136l) interfaceC7119c02;
                    AbstractC3489c.m6426F(c7136l.f28617a.f11530c == 1);
                    c7136l.f28728u = true;
                    c7136l.f28729v = false;
                }
            } catch (C5632o e3) {
                throw C4726z0.m7823a(e3);
            }
        }
        this.f28658u--;
        InterfaceC7100L interfaceC7100L = this.f28656s;
        interfaceC7100L.getClass();
        InterfaceC4717v interfaceC4717v = this.f28654q;
        C4719w c4719w2 = this.f28657t;
        c4719w2.getClass();
        ((AbstractC7114a) interfaceC7100L).mo12431g(interfaceC4717v, c4719w2, j9);
        C4711s c4711s2 = c4715u.f18589a;
        int i10 = c4711s2.f18571u;
        int i11 = c4711s2.f18572v;
        LinkedHashMap linkedHashMap = AbstractC7128h.f28685a;
        synchronized (AbstractC7128h.class) {
        }
        if (c7120d.f28649c.m9379b()) {
            return;
        }
        this.f28660w = false;
        ((C7120d) this.f28653p.remove()).f28647a.recycle();
        if (this.f28653p.isEmpty() && this.f28659v) {
            InterfaceC7100L interfaceC7100L2 = this.f28656s;
            interfaceC7100L2.getClass();
            ((AbstractC7114a) interfaceC7100L2).mo12434j();
            AbstractC7128h.m12463c();
            this.f28659v = false;
        }
    }
}

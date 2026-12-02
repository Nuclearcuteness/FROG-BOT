package p338m5;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import p017C.C0399L;
import p041E6.C0907f;
import p041E6.C0916o;
import p129P.AbstractC3487a;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.InterfaceC5170x0;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p244c1.EnumC6458m;
import p333m0.AbstractC10102f;
import p350o0.C10336f;
import p359p0.AbstractC10526e;
import p359p0.AbstractC10549y;
import p359p0.InterfaceC10545u;
import p377r0.InterfaceC10742d;
import p400u0.AbstractC11205b;
import p442z0.AbstractC12295c;

/* renamed from: m5.a */
/* loaded from: classes3.dex */
public final class C10158a extends AbstractC11205b implements InterfaceC5170x0 {

    /* renamed from: q */
    public final Drawable f43494q;

    /* renamed from: r */
    public final C5136g0 f43495r;

    /* renamed from: s */
    public final C5136g0 f43496s;

    /* renamed from: t */
    public final C0916o f43497t;

    public C10158a(Drawable drawable) {
        AbstractC5444k.m9028h(drawable, "drawable");
        this.f43494q = drawable;
        C5112U c5112u = C5112U.f20651r;
        this.f43495r = AbstractC5157r.m8564S(0, c5112u);
        Object obj = AbstractC10160c.f43499a;
        this.f43496s = AbstractC5157r.m8564S(new C10336f((drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) ? 9205357640488583168L : AbstractC10102f.m16043J(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight())), c5112u);
        this.f43497t = AbstractC12295c.m19507B(new C0399L(22, this));
        if (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    @Override // p400u0.AbstractC11205b
    /* renamed from: a */
    public final void mo13176a(float f8) {
        this.f43494q.setAlpha(AbstractC3487a.m6301E(AbstractC5779a.m9570M(f8 * 255), 0, 255));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p188W.InterfaceC5170x0
    /* renamed from: b */
    public final void mo1540b() {
        Drawable.Callback callback = (Drawable.Callback) this.f43497t.getValue();
        Drawable drawable = this.f43494q;
        drawable.setCallback(callback);
        drawable.setVisible(true, true);
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).start();
        }
    }

    @Override // p188W.InterfaceC5170x0
    /* renamed from: c */
    public final void mo1541c() {
        mo1542d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p188W.InterfaceC5170x0
    /* renamed from: d */
    public final void mo1542d() {
        Drawable drawable = this.f43494q;
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        drawable.setVisible(false, false);
        drawable.setCallback(null);
    }

    @Override // p400u0.AbstractC11205b
    /* renamed from: e */
    public final void mo13177e(AbstractC10549y abstractC10549y) {
        this.f43494q.setColorFilter(abstractC10549y != null ? abstractC10549y.f44724a : null);
    }

    @Override // p400u0.AbstractC11205b
    /* renamed from: f */
    public final void mo16261f(EnumC6458m enumC6458m) {
        int i8;
        AbstractC5444k.m9028h(enumC6458m, "layoutDirection");
        if (Build.VERSION.SDK_INT >= 23) {
            int ordinal = enumC6458m.ordinal();
            if (ordinal != 0) {
                i8 = 1;
                if (ordinal != 1) {
                    throw new C0907f();
                }
            } else {
                i8 = 0;
            }
            this.f43494q.setLayoutDirection(i8);
        }
    }

    @Override // p400u0.AbstractC11205b
    /* renamed from: i */
    public final long mo13178i() {
        return ((C10336f) this.f43496s.getValue()).f44147a;
    }

    @Override // p400u0.AbstractC11205b
    /* renamed from: j */
    public final void mo13179j(InterfaceC10742d interfaceC10742d) {
        AbstractC5444k.m9028h(interfaceC10742d, "<this>");
        InterfaceC10545u m11306w = interfaceC10742d.mo2890C().m11306w();
        ((Number) this.f43495r.getValue()).intValue();
        int m9570M = AbstractC5779a.m9570M(C10336f.m16555e(interfaceC10742d.mo2902c()));
        int m9570M2 = AbstractC5779a.m9570M(C10336f.m16552b(interfaceC10742d.mo2902c()));
        Drawable drawable = this.f43494q;
        drawable.setBounds(0, 0, m9570M, m9570M2);
        try {
            m11306w.mo17011m();
            drawable.draw(AbstractC10526e.m17021b(m11306w));
        } finally {
            m11306w.mo17009k();
        }
    }
}

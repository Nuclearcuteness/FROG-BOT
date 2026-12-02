package p415w;

import android.graphics.Canvas;
import android.widget.EdgeEffect;
import p008B.C0253r0;
import p062H0.C1353I;
import p070I0.AbstractC1577W;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p213Y6.AbstractC5779a;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p333m0.InterfaceC10104h;
import p350o0.C10333c;
import p350o0.C10336f;
import p359p0.AbstractC10526e;
import p377r0.C10740b;

/* renamed from: w.G */
/* loaded from: classes3.dex */
public final class C11637G extends AbstractC1577W implements InterfaceC10104h {

    /* renamed from: o */
    public final C11684o f49316o;

    /* renamed from: p */
    public final C11639I f49317p;

    /* renamed from: q */
    public final C11689q0 f49318q;

    public C11637G(C11684o c11684o, C11639I c11639i, C11689q0 c11689q0) {
        this.f49316o = c11684o;
        this.f49317p = c11639i;
        this.f49318q = c11689q0;
    }

    /* renamed from: C */
    public static boolean m18870C(float f8, long j8, EdgeEffect edgeEffect, Canvas canvas) {
        int save = canvas.save();
        canvas.rotate(f8);
        canvas.translate(C10333c.m16533f(j8), C10333c.m16534g(j8));
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: b */
    public final Object mo482b(Object obj, InterfaceC5044e interfaceC5044e) {
        return interfaceC5044e.mo3i(obj, this);
    }

    @Override // p333m0.InterfaceC10104h
    /* renamed from: d */
    public final void mo16099d(C1353I c1353i) {
        C10740b c10740b = c1353i.f4678m;
        long m11270B = c10740b.f45701n.m11270B();
        C11684o c11684o = this.f49316o;
        c11684o.m18908l(m11270B);
        if (C10336f.m16556f(c10740b.f45701n.m11270B())) {
            c1353i.m2900a();
            return;
        }
        c1353i.m2900a();
        c11684o.f49480o.getValue();
        Canvas m17021b = AbstractC10526e.m17021b(c10740b.f45701n.m11306w());
        C11639I c11639i = this.f49317p;
        boolean m18873f = C11639I.m18873f(c11639i.f49327f);
        C0253r0 c0253r0 = this.f49318q.f49500b;
        boolean m18870C = m18873f ? m18870C(270.0f, AbstractC10102f.m16042I(-C10336f.m16552b(c1353i.mo2902c()), c1353i.mo627y(c0253r0.mo567d(c1353i.getLayoutDirection()))), c11639i.m18877c(), m17021b) : false;
        if (C11639I.m18873f(c11639i.f49325d)) {
            m18870C = m18870C(0.0f, AbstractC10102f.m16042I(0.0f, c1353i.mo627y(c0253r0.f845b)), c11639i.m18879e(), m17021b) || m18870C;
        }
        if (C11639I.m18873f(c11639i.f49328g)) {
            m18870C = m18870C(90.0f, AbstractC10102f.m16042I(0.0f, c1353i.mo627y(c0253r0.mo565b(c1353i.getLayoutDirection())) + (-((float) AbstractC5779a.m9570M(C10336f.m16555e(c1353i.mo2902c()))))), c11639i.m18878d(), m17021b) || m18870C;
        }
        if (C11639I.m18873f(c11639i.f49326e)) {
            m18870C = m18870C(180.0f, AbstractC10102f.m16042I(-C10336f.m16555e(c1353i.mo2902c()), (-C10336f.m16552b(c1353i.mo2902c())) + c1353i.mo627y(c0253r0.f847d)), c11639i.m18876b(), m17021b) || m18870C;
        }
        if (m18870C) {
            c11684o.m18903g();
        }
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: j */
    public final /* synthetic */ InterfaceC7738q mo483j(InterfaceC7738q interfaceC7738q) {
        return AbstractC5147m.m8434e(this, interfaceC7738q);
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: l */
    public final boolean mo485l(InterfaceC5042c interfaceC5042c) {
        return ((Boolean) interfaceC5042c.mo350c(this)).booleanValue();
    }
}

package p415w;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.widget.EdgeEffect;
import com.google.android.gms.internal.cast.AbstractC6569A;
import p009B0.C0307x;
import p062H0.C1353I;
import p070I0.AbstractC1577W;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p213Y6.AbstractC5779a;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p247c4.C6491A;
import p295i0.InterfaceC7738q;
import p333m0.InterfaceC10104h;
import p350o0.C10333c;
import p350o0.C10336f;
import p359p0.AbstractC10526e;
import p359p0.C10524d;
import p359p0.InterfaceC10545u;
import p377r0.C10740b;
import p379r2.AbstractC10767s;
import p385s0.C10849c;

/* renamed from: w.H */
/* loaded from: classes.dex */
public final class C11638H extends AbstractC1577W implements InterfaceC10104h {

    /* renamed from: o */
    public final C11684o f49319o;

    /* renamed from: p */
    public final C11639I f49320p;

    /* renamed from: q */
    public RenderNode f49321q;

    public C11638H(C11684o c11684o, C11639I c11639i) {
        this.f49319o = c11684o;
        this.f49320p = c11639i;
    }

    /* renamed from: C */
    public static boolean m18871C(float f8, EdgeEffect edgeEffect, Canvas canvas) {
        if (f8 == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int save = canvas.save();
        canvas.rotate(f8);
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    /* renamed from: D */
    public final RenderNode m18872D() {
        RenderNode renderNode = this.f49321q;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode m17302b = AbstractC10767s.m17302b();
        this.f49321q = m17302b;
        return m17302b;
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: b */
    public final Object mo482b(Object obj, InterfaceC5044e interfaceC5044e) {
        return interfaceC5044e.mo3i(obj, this);
    }

    @Override // p333m0.InterfaceC10104h
    /* renamed from: d */
    public final void mo16099d(C1353I c1353i) {
        RecordingCanvas beginRecording;
        boolean z8;
        float f8;
        float f9;
        C10740b c10740b = c1353i.f4678m;
        long m11270B = c10740b.f45701n.m11270B();
        C11684o c11684o = this.f49319o;
        c11684o.m18908l(m11270B);
        if (C10336f.m16556f(c10740b.f45701n.m11270B())) {
            c1353i.m2900a();
            return;
        }
        c11684o.f49480o.getValue();
        float mo627y = c1353i.mo627y(AbstractC11626A.f49286a);
        C6491A c6491a = c10740b.f45701n;
        Canvas m17021b = AbstractC10526e.m17021b(c6491a.m11306w());
        C11639I c11639i = this.f49320p;
        boolean z9 = C11639I.m18873f(c11639i.f49325d) || C11639I.m18874g(c11639i.f49329h) || C11639I.m18873f(c11639i.f49326e) || C11639I.m18874g(c11639i.f49330i);
        boolean z10 = C11639I.m18873f(c11639i.f49327f) || C11639I.m18874g(c11639i.f49331j) || C11639I.m18873f(c11639i.f49328g) || C11639I.m18874g(c11639i.f49332k);
        if (z9 && z10) {
            m18872D().setPosition(0, 0, m17021b.getWidth(), m17021b.getHeight());
        } else if (z9) {
            m18872D().setPosition(0, 0, (AbstractC5779a.m9570M(mo627y) * 2) + m17021b.getWidth(), m17021b.getHeight());
        } else {
            if (!z10) {
                c1353i.m2900a();
                return;
            }
            m18872D().setPosition(0, 0, m17021b.getWidth(), (AbstractC5779a.m9570M(mo627y) * 2) + m17021b.getHeight());
        }
        beginRecording = m18872D().beginRecording();
        if (C11639I.m18874g(c11639i.f49331j)) {
            EdgeEffect edgeEffect = c11639i.f49331j;
            if (edgeEffect == null) {
                edgeEffect = c11639i.m18875a();
                c11639i.f49331j = edgeEffect;
            }
            m18871C(90.0f, edgeEffect, beginRecording);
            edgeEffect.finish();
        }
        if (C11639I.m18873f(c11639i.f49327f)) {
            EdgeEffect m18877c = c11639i.m18877c();
            z8 = m18871C(270.0f, m18877c, beginRecording);
            if (C11639I.m18874g(c11639i.f49327f)) {
                float m16534g = C10333c.m16534g(c11684o.m18902f());
                EdgeEffect edgeEffect2 = c11639i.f49331j;
                if (edgeEffect2 == null) {
                    edgeEffect2 = c11639i.m18875a();
                    c11639i.f49331j = edgeEffect2;
                }
                AbstractC6569A.m11642U(edgeEffect2, AbstractC6569A.m11635N(m18877c), 1 - m16534g);
            }
        } else {
            z8 = false;
        }
        if (C11639I.m18874g(c11639i.f49329h)) {
            EdgeEffect edgeEffect3 = c11639i.f49329h;
            if (edgeEffect3 == null) {
                edgeEffect3 = c11639i.m18875a();
                c11639i.f49329h = edgeEffect3;
            }
            m18871C(180.0f, edgeEffect3, beginRecording);
            edgeEffect3.finish();
        }
        if (C11639I.m18873f(c11639i.f49325d)) {
            EdgeEffect m18879e = c11639i.m18879e();
            z8 = m18871C(0.0f, m18879e, beginRecording) || z8;
            if (C11639I.m18874g(c11639i.f49325d)) {
                float m16533f = C10333c.m16533f(c11684o.m18902f());
                EdgeEffect edgeEffect4 = c11639i.f49329h;
                if (edgeEffect4 == null) {
                    edgeEffect4 = c11639i.m18875a();
                    c11639i.f49329h = edgeEffect4;
                }
                AbstractC6569A.m11642U(edgeEffect4, AbstractC6569A.m11635N(m18879e), m16533f);
            }
        }
        if (C11639I.m18874g(c11639i.f49332k)) {
            EdgeEffect edgeEffect5 = c11639i.f49332k;
            if (edgeEffect5 == null) {
                edgeEffect5 = c11639i.m18875a();
                c11639i.f49332k = edgeEffect5;
            }
            m18871C(270.0f, edgeEffect5, beginRecording);
            edgeEffect5.finish();
        }
        if (C11639I.m18873f(c11639i.f49328g)) {
            EdgeEffect m18878d = c11639i.m18878d();
            z8 = m18871C(90.0f, m18878d, beginRecording) || z8;
            if (C11639I.m18874g(c11639i.f49328g)) {
                float m16534g2 = C10333c.m16534g(c11684o.m18902f());
                EdgeEffect edgeEffect6 = c11639i.f49332k;
                if (edgeEffect6 == null) {
                    edgeEffect6 = c11639i.m18875a();
                    c11639i.f49332k = edgeEffect6;
                }
                AbstractC6569A.m11642U(edgeEffect6, AbstractC6569A.m11635N(m18878d), m16534g2);
            }
        }
        if (C11639I.m18874g(c11639i.f49330i)) {
            EdgeEffect edgeEffect7 = c11639i.f49330i;
            if (edgeEffect7 == null) {
                edgeEffect7 = c11639i.m18875a();
                c11639i.f49330i = edgeEffect7;
            }
            m18871C(0.0f, edgeEffect7, beginRecording);
            edgeEffect7.finish();
        }
        if (C11639I.m18873f(c11639i.f49326e)) {
            EdgeEffect m18876b = c11639i.m18876b();
            boolean z11 = m18871C(180.0f, m18876b, beginRecording) || z8;
            if (C11639I.m18874g(c11639i.f49326e)) {
                float m16533f2 = C10333c.m16533f(c11684o.m18902f());
                EdgeEffect edgeEffect8 = c11639i.f49330i;
                if (edgeEffect8 == null) {
                    edgeEffect8 = c11639i.m18875a();
                    c11639i.f49330i = edgeEffect8;
                }
                AbstractC6569A.m11642U(edgeEffect8, AbstractC6569A.m11635N(m18876b), 1 - m16533f2);
            }
            z8 = z11;
        }
        if (z8) {
            c11684o.m18903g();
        }
        float f10 = z10 ? 0.0f : mo627y;
        if (z9) {
            mo627y = 0.0f;
        }
        EnumC6458m layoutDirection = c1353i.getLayoutDirection();
        C10524d m17020a = AbstractC10526e.m17020a(beginRecording);
        long m11270B2 = c6491a.m11270B();
        InterfaceC6447b m11308y = c10740b.f45701n.m11308y();
        EnumC6458m m11269A = c10740b.f45701n.m11269A();
        InterfaceC10545u m11306w = c10740b.f45701n.m11306w();
        long m11270B3 = c10740b.f45701n.m11270B();
        C6491A c6491a2 = c10740b.f45701n;
        C10849c c10849c = (C10849c) c6491a2.f26215o;
        c6491a2.m11285V(c1353i);
        c6491a2.m11286W(layoutDirection);
        c6491a2.m11284U(m17020a);
        c6491a2.m11287X(m11270B2);
        c6491a2.f26215o = null;
        m17020a.mo17011m();
        try {
            ((C0307x) c10740b.f45701n.f26214n).m724P(f10, mo627y);
            try {
                c1353i.m2900a();
                m17020a.mo17009k();
                C6491A c6491a3 = c10740b.f45701n;
                c6491a3.m11285V(m11308y);
                c6491a3.m11286W(m11269A);
                c6491a3.m11284U(m11306w);
                c6491a3.m11287X(m11270B3);
                c6491a3.f26215o = c10849c;
                m18872D().endRecording();
                int save = m17021b.save();
                m17021b.translate(f8, f9);
                m17021b.drawRenderNode(m18872D());
                m17021b.restoreToCount(save);
            } finally {
                ((C0307x) c10740b.f45701n.f26214n).m724P(-f10, -mo627y);
            }
        } catch (Throwable th) {
            m17020a.mo17009k();
            C6491A c6491a4 = c10740b.f45701n;
            c6491a4.m11285V(m11308y);
            c6491a4.m11286W(m11269A);
            c6491a4.m11284U(m11306w);
            c6491a4.m11287X(m11270B3);
            c6491a4.f26215o = c10849c;
            throw th;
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

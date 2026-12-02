package p385s0;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;
import p162T.C4318X0;
import p195W6.AbstractC5445l;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p247c4.C6491A;
import p333m0.AbstractC10102f;
import p359p0.C10524d;
import p359p0.C10546v;
import p359p0.InterfaceC10545u;
import p377r0.AbstractC10741c;
import p377r0.C10740b;
import p393t0.AbstractC10902a;

/* renamed from: s0.x */
/* loaded from: classes3.dex */
public final class C10870x extends View {

    /* renamed from: w */
    public static final C4318X0 f46257w = new C4318X0(3);

    /* renamed from: m */
    public final AbstractC10902a f46258m;

    /* renamed from: n */
    public final C10546v f46259n;

    /* renamed from: o */
    public final C10740b f46260o;

    /* renamed from: p */
    public boolean f46261p;

    /* renamed from: q */
    public Outline f46262q;

    /* renamed from: r */
    public boolean f46263r;

    /* renamed from: s */
    public InterfaceC6447b f46264s;

    /* renamed from: t */
    public EnumC6458m f46265t;

    /* renamed from: u */
    public AbstractC5445l f46266u;

    /* renamed from: v */
    public C10849c f46267v;

    public C10870x(AbstractC10902a abstractC10902a, C10546v c10546v, C10740b c10740b) {
        super(abstractC10902a.getContext());
        this.f46258m = abstractC10902a;
        this.f46259n = c10546v;
        this.f46260o = c10740b;
        setOutlineProvider(f46257w);
        this.f46263r = true;
        this.f46264s = AbstractC10741c.f45704a;
        this.f46265t = EnumC6458m.f25999m;
        InterfaceC10852f.f46160a.getClass();
        this.f46266u = C10850d.f46152n;
        setWillNotDraw(false);
        setClipBounds(null);
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [V6.c, W6.l] */
    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        C10546v c10546v = this.f46259n;
        C10524d c10524d = c10546v.f44712a;
        Canvas canvas2 = c10524d.f44677a;
        c10524d.f44677a = canvas;
        InterfaceC6447b interfaceC6447b = this.f46264s;
        EnumC6458m enumC6458m = this.f46265t;
        long m16043J = AbstractC10102f.m16043J(getWidth(), getHeight());
        C10849c c10849c = this.f46267v;
        ?? r9 = this.f46266u;
        C10740b c10740b = this.f46260o;
        InterfaceC6447b m11308y = c10740b.f45701n.m11308y();
        C6491A c6491a = c10740b.f45701n;
        EnumC6458m m11269A = c6491a.m11269A();
        InterfaceC10545u m11306w = c6491a.m11306w();
        long m11270B = c6491a.m11270B();
        C10849c c10849c2 = (C10849c) c6491a.f26215o;
        c6491a.m11285V(interfaceC6447b);
        c6491a.m11286W(enumC6458m);
        c6491a.m11284U(c10524d);
        c6491a.m11287X(m16043J);
        c6491a.f26215o = c10849c;
        c10524d.mo17011m();
        try {
            r9.mo350c(c10740b);
            c10524d.mo17009k();
            c6491a.m11285V(m11308y);
            c6491a.m11286W(m11269A);
            c6491a.m11284U(m11306w);
            c6491a.m11287X(m11270B);
            c6491a.f26215o = c10849c2;
            c10546v.f44712a.f44677a = canvas2;
            this.f46261p = false;
        } catch (Throwable th) {
            c10524d.mo17009k();
            c6491a.m11285V(m11308y);
            c6491a.m11286W(m11269A);
            c6491a.m11284U(m11306w);
            c6491a.m11287X(m11270B);
            c6491a.f26215o = c10849c2;
            throw th;
        }
    }

    public final boolean getCanUseCompositingLayer$ui_graphics_release() {
        return this.f46263r;
    }

    public final C10546v getCanvasHolder() {
        return this.f46259n;
    }

    public final View getOwnerView() {
        return this.f46258m;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f46263r;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.f46261p) {
            return;
        }
        this.f46261p = true;
        super.invalidate();
    }

    public final void setCanUseCompositingLayer$ui_graphics_release(boolean z8) {
        if (this.f46263r != z8) {
            this.f46263r = z8;
            invalidate();
        }
    }

    public final void setInvalidated(boolean z8) {
        this.f46261p = z8;
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
    }
}

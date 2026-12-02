package p189W0;

import android.graphics.Matrix;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import p070I0.AbstractC1577W;
import p070I0.C1660z;
import p137Q0.C3613I;
import p181V1.AbstractC4881d;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p247c4.C6491A;
import p350o0.C10333c;
import p350o0.C10334d;
import p359p0.AbstractC10513V;
import p359p0.C10506N;

/* renamed from: W0.f */
/* loaded from: classes.dex */
public final class C5192f {

    /* renamed from: a */
    public final C1660z f20911a;

    /* renamed from: b */
    public final C6491A f20912b;

    /* renamed from: d */
    public boolean f20914d;

    /* renamed from: e */
    public boolean f20915e;

    /* renamed from: f */
    public boolean f20916f;

    /* renamed from: g */
    public boolean f20917g;

    /* renamed from: h */
    public boolean f20918h;

    /* renamed from: i */
    public boolean f20919i;

    /* renamed from: j */
    public C5176B f20920j;

    /* renamed from: k */
    public C3613I f20921k;

    /* renamed from: l */
    public InterfaceC5207u f20922l;

    /* renamed from: n */
    public C10334d f20924n;

    /* renamed from: o */
    public C10334d f20925o;

    /* renamed from: c */
    public final Object f20913c = new Object();

    /* renamed from: m */
    public AbstractC5445l f20923m = C5191e.f20907o;

    /* renamed from: p */
    public final CursorAnchorInfo.Builder f20926p = new CursorAnchorInfo.Builder();

    /* renamed from: q */
    public final float[] f20927q = C10506N.m16871a();

    /* renamed from: r */
    public final Matrix f20928r = new Matrix();

    public C5192f(C1660z c1660z, C6491A c6491a) {
        this.f20911a = c1660z;
        this.f20912b = c6491a;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [E6.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [V6.c, W6.l] */
    /* renamed from: a */
    public final void m8675a() {
        C6491A c6491a = this.f20912b;
        ?? r22 = c6491a.f26215o;
        InputMethodManager inputMethodManager = (InputMethodManager) r22.getValue();
        View view = (View) c6491a.f26214n;
        if (inputMethodManager.isActive(view)) {
            ?? r3 = this.f20923m;
            float[] fArr = this.f20927q;
            r3.mo350c(new C10506N(fArr));
            C1660z c1660z = this.f20911a;
            c1660z.m3579F();
            C10506N.m16877g(fArr, c1660z.f5790b0);
            float m16533f = C10333c.m16533f(c1660z.f5794f0);
            float m16534g = C10333c.m16534g(c1660z.f5794f0);
            float[] fArr2 = c1660z.f5789a0;
            C10506N.m16874d(fArr2);
            C10506N.m16878h(fArr2, m16533f, m16534g);
            AbstractC1577W.m3494y(fArr, fArr2);
            Matrix matrix = this.f20928r;
            AbstractC10513V.m16880A(matrix, fArr);
            C5176B c5176b = this.f20920j;
            AbstractC5444k.m9025e(c5176b);
            InterfaceC5207u interfaceC5207u = this.f20922l;
            AbstractC5444k.m9025e(interfaceC5207u);
            C3613I c3613i = this.f20921k;
            AbstractC5444k.m9025e(c3613i);
            C10334d c10334d = this.f20924n;
            AbstractC5444k.m9025e(c10334d);
            C10334d c10334d2 = this.f20925o;
            AbstractC5444k.m9025e(c10334d2);
            ((InputMethodManager) r22.getValue()).updateCursorAnchorInfo(view, AbstractC4881d.m8104h(this.f20926p, c5176b, interfaceC5207u, c3613i, matrix, c10334d, c10334d2, this.f20916f, this.f20917g, this.f20918h, this.f20919i));
            this.f20915e = false;
        }
    }
}

package p095L;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import p044F0.InterfaceC1041r;
import p058G5.AbstractC1302e;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p137Q0.C3613I;
import p137Q0.C3616L;
import p189W0.C5176B;
import p189W0.InterfaceC5207u;
import p195W6.AbstractC5444k;
import p235b1.EnumC6306h;
import p350o0.C10334d;
import p359p0.AbstractC10513V;
import p359p0.C10506N;

/* renamed from: L.z */
/* loaded from: classes3.dex */
public final class C2773z {

    /* renamed from: a */
    public final C2751d f9807a;

    /* renamed from: b */
    public final C2770w f9808b;

    /* renamed from: d */
    public boolean f9810d;

    /* renamed from: e */
    public boolean f9811e;

    /* renamed from: f */
    public boolean f9812f;

    /* renamed from: g */
    public boolean f9813g;

    /* renamed from: h */
    public boolean f9814h;

    /* renamed from: i */
    public boolean f9815i;

    /* renamed from: j */
    public C5176B f9816j;

    /* renamed from: k */
    public C3613I f9817k;

    /* renamed from: l */
    public InterfaceC5207u f9818l;

    /* renamed from: m */
    public C10334d f9819m;

    /* renamed from: n */
    public C10334d f9820n;

    /* renamed from: c */
    public final Object f9809c = new Object();

    /* renamed from: o */
    public final CursorAnchorInfo.Builder f9821o = new CursorAnchorInfo.Builder();

    /* renamed from: p */
    public final float[] f9822p = C10506N.m16871a();

    /* renamed from: q */
    public final Matrix f9823q = new Matrix();

    public C2773z(C2751d c2751d, C2770w c2770w) {
        this.f9807a = c2751d;
        this.f9808b = c2770w;
    }

    /* renamed from: a */
    public final void m5064a() {
        boolean z8;
        boolean z9;
        EnumC6306h enumC6306h;
        C2770w c2770w = this.f9808b;
        InputMethodManager m5057o = c2770w.m5057o();
        View view = (View) c2770w.f9798n;
        if (!m5057o.isActive(view) || this.f9816j == null || this.f9818l == null || this.f9817k == null || this.f9819m == null || this.f9820n == null) {
            return;
        }
        float[] fArr = this.f9822p;
        C10506N.m16874d(fArr);
        InterfaceC1041r interfaceC1041r = (InterfaceC1041r) ((C2772y) this.f9807a.f9764v).f9805C.getValue();
        if (interfaceC1041r != null) {
            if (!interfaceC1041r.mo2095u()) {
                interfaceC1041r = null;
            }
            if (interfaceC1041r != null) {
                interfaceC1041r.mo2096x(fArr);
            }
        }
        C10334d c10334d = this.f9820n;
        AbstractC5444k.m9025e(c10334d);
        float f8 = -c10334d.f44135a;
        C10334d c10334d2 = this.f9820n;
        AbstractC5444k.m9025e(c10334d2);
        C10506N.m16878h(fArr, f8, -c10334d2.f44136b);
        Matrix matrix = this.f9823q;
        AbstractC10513V.m16880A(matrix, fArr);
        C5176B c5176b = this.f9816j;
        AbstractC5444k.m9025e(c5176b);
        InterfaceC5207u interfaceC5207u = this.f9818l;
        AbstractC5444k.m9025e(interfaceC5207u);
        C3613I c3613i = this.f9817k;
        AbstractC5444k.m9025e(c3613i);
        C10334d c10334d3 = this.f9819m;
        AbstractC5444k.m9025e(c10334d3);
        C10334d c10334d4 = this.f9820n;
        AbstractC5444k.m9025e(c10334d4);
        boolean z10 = this.f9812f;
        boolean z11 = this.f9813g;
        boolean z12 = this.f9814h;
        boolean z13 = this.f9815i;
        CursorAnchorInfo.Builder builder = this.f9821o;
        builder.reset();
        builder.setMatrix(matrix);
        long j8 = c5176b.f20868b;
        int m6720e = C3616L.m6720e(j8);
        builder.setSelectionRange(m6720e, C3616L.m6719d(j8));
        EnumC6306h enumC6306h2 = EnumC6306h.f25488n;
        if (!z10 || m6720e < 0) {
            z8 = z11;
            z9 = z12;
            enumC6306h = enumC6306h2;
        } else {
            int mo3886e = interfaceC5207u.mo3886e(m6720e);
            C10334d m6700c = c3613i.m6700c(mo3886e);
            z8 = z11;
            z9 = z12;
            float m6300D = AbstractC3487a.m6300D(m6700c.f44135a, 0.0f, (int) (c3613i.f13107c >> 32));
            boolean m2733m = AbstractC1302e.m2733m(c10334d3, m6300D, m6700c.f44136b);
            boolean m2733m2 = AbstractC1302e.m2733m(c10334d3, m6300D, m6700c.f44138d);
            boolean z14 = c3613i.m6698a(mo3886e) == enumC6306h2;
            int i8 = (m2733m || m2733m2) ? 1 : 0;
            if (!m2733m || !m2733m2) {
                i8 |= 2;
            }
            if (z14) {
                i8 |= 4;
            }
            float f9 = m6700c.f44136b;
            float f10 = m6700c.f44138d;
            enumC6306h = enumC6306h2;
            builder.setInsertionMarkerLocation(m6300D, f9, f10, f10, i8);
        }
        if (z8) {
            C3616L c3616l = c5176b.f20869c;
            int m6720e2 = c3616l != null ? C3616L.m6720e(c3616l.f13121a) : -1;
            int m6719d = c3616l != null ? C3616L.m6719d(c3616l.f13121a) : -1;
            if (m6720e2 >= 0 && m6720e2 < m6719d) {
                builder.setComposingText(m6720e2, c5176b.f20867a.f13147m.subSequence(m6720e2, m6719d));
                int mo3886e2 = interfaceC5207u.mo3886e(m6720e2);
                int mo3886e3 = interfaceC5207u.mo3886e(m6719d);
                float[] fArr2 = new float[(mo3886e3 - mo3886e2) * 4];
                InterfaceC5207u interfaceC5207u2 = interfaceC5207u;
                c3613i.f13106b.m6754a(AbstractC3489c.m6471m(mo3886e2, mo3886e3), fArr2);
                while (m6720e2 < m6719d) {
                    InterfaceC5207u interfaceC5207u3 = interfaceC5207u2;
                    int mo3886e4 = interfaceC5207u3.mo3886e(m6720e2);
                    int i9 = (mo3886e4 - mo3886e2) * 4;
                    float[] fArr3 = fArr2;
                    float f11 = fArr3[i9];
                    C2770w c2770w2 = c2770w;
                    float f12 = fArr3[i9 + 1];
                    int i10 = mo3886e2;
                    float f13 = fArr3[i9 + 2];
                    float f14 = fArr3[i9 + 3];
                    int i11 = (c10334d3.f44137c <= f11 || f13 <= c10334d3.f44135a || c10334d3.f44138d <= f12 || f14 <= c10334d3.f44136b) ? 0 : 1;
                    if (!AbstractC1302e.m2733m(c10334d3, f11, f12) || !AbstractC1302e.m2733m(c10334d3, f13, f14)) {
                        i11 |= 2;
                    }
                    if (c3613i.m6698a(mo3886e4) == enumC6306h) {
                        i11 |= 4;
                    }
                    builder.addCharacterBounds(m6720e2, f11, f12, f13, f14, i11);
                    m6720e2++;
                    fArr2 = fArr3;
                    c2770w = c2770w2;
                    mo3886e2 = i10;
                    interfaceC5207u2 = interfaceC5207u3;
                }
            }
        }
        C2770w c2770w3 = c2770w;
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 33 && z9) {
            AbstractC2759l.m4964a(builder, c10334d4);
        }
        if (i12 >= 34 && z13) {
            AbstractC2760m.m4965a(builder, c3613i, c10334d3);
        }
        c2770w3.m5057o().updateCursorAnchorInfo(view, builder.build());
        this.f9811e = false;
    }
}

package p359p0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p350o0.C10333c;
import p350o0.C10334d;

/* renamed from: p0.d */
/* loaded from: classes.dex */
public final class C10524d implements InterfaceC10545u {

    /* renamed from: a */
    public Canvas f44677a = AbstractC10526e.f44681a;

    /* renamed from: b */
    public Rect f44678b;

    /* renamed from: c */
    public Rect f44679c;

    @Override // p359p0.InterfaceC10545u
    /* renamed from: a */
    public final /* synthetic */ void mo16999a(C10334d c10334d) {
        AbstractC7166j.m12507a(this, c10334d);
    }

    @Override // p359p0.InterfaceC10545u
    /* renamed from: b */
    public final void mo17000b(float f8, float f9, float f10, float f11, float f12, float f13, C10533i c10533i) {
        this.f44677a.drawRoundRect(f8, f9, f10, f11, f12, f13, c10533i.f44692a);
    }

    @Override // p359p0.InterfaceC10545u
    /* renamed from: c */
    public final void mo17001c(InterfaceC10511T interfaceC10511T) {
        Canvas canvas = this.f44677a;
        if (!(interfaceC10511T instanceof C10535k)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((C10535k) interfaceC10511T).f44698a, Region.Op.INTERSECT);
    }

    @Override // p359p0.InterfaceC10545u
    /* renamed from: d */
    public final void mo17002d(long j8, long j9, C10533i c10533i) {
        this.f44677a.drawLine(C10333c.m16533f(j8), C10333c.m16534g(j8), C10333c.m16533f(j9), C10333c.m16534g(j9), c10533i.f44692a);
    }

    @Override // p359p0.InterfaceC10545u
    /* renamed from: e */
    public final void mo17003e(float f8, float f9) {
        this.f44677a.scale(f8, f9);
    }

    @Override // p359p0.InterfaceC10545u
    /* renamed from: f */
    public final /* synthetic */ void mo17004f(C10334d c10334d, C10533i c10533i) {
        AbstractC7166j.m12508b(this, c10334d, c10533i);
    }

    @Override // p359p0.InterfaceC10545u
    /* renamed from: g */
    public final void mo17005g(float f8) {
        this.f44677a.rotate(f8);
    }

    @Override // p359p0.InterfaceC10545u
    /* renamed from: h */
    public final void mo17006h(float f8, float f9, float f10, float f11, float f12, float f13, C10533i c10533i) {
        this.f44677a.drawArc(f8, f9, f10, f11, f12, f13, false, c10533i.f44692a);
    }

    @Override // p359p0.InterfaceC10545u
    /* renamed from: i */
    public final void mo17007i(float f8, float f9, float f10, float f11, int i8) {
        this.f44677a.clipRect(f8, f9, f10, f11, i8 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // p359p0.InterfaceC10545u
    /* renamed from: j */
    public final void mo17008j(float f8, float f9) {
        this.f44677a.translate(f8, f9);
    }

    @Override // p359p0.InterfaceC10545u
    /* renamed from: k */
    public final void mo17009k() {
        this.f44677a.restore();
    }

    @Override // p359p0.InterfaceC10545u
    /* renamed from: l */
    public final void mo17010l(C10532h c10532h, long j8, long j9, long j10, long j11, C10533i c10533i) {
        if (this.f44678b == null) {
            this.f44678b = new Rect();
            this.f44679c = new Rect();
        }
        Canvas canvas = this.f44677a;
        Bitmap m16904n = AbstractC10513V.m16904n(c10532h);
        Rect rect = this.f44678b;
        AbstractC5444k.m9025e(rect);
        int i8 = (int) (j8 >> 32);
        rect.left = i8;
        int i9 = (int) (j8 & 4294967295L);
        rect.top = i9;
        rect.right = i8 + ((int) (j9 >> 32));
        rect.bottom = i9 + ((int) (j9 & 4294967295L));
        Rect rect2 = this.f44679c;
        AbstractC5444k.m9025e(rect2);
        int i10 = (int) (j10 >> 32);
        rect2.left = i10;
        int i11 = (int) (j10 & 4294967295L);
        rect2.top = i11;
        rect2.right = i10 + ((int) (j11 >> 32));
        rect2.bottom = i11 + ((int) (j11 & 4294967295L));
        canvas.drawBitmap(m16904n, rect, rect2, c10533i.f44692a);
    }

    @Override // p359p0.InterfaceC10545u
    /* renamed from: m */
    public final void mo17011m() {
        this.f44677a.save();
    }

    @Override // p359p0.InterfaceC10545u
    /* renamed from: n */
    public final void mo17012n() {
        AbstractC10513V.m16908r(this.f44677a, false);
    }

    @Override // p359p0.InterfaceC10545u
    /* renamed from: o */
    public final void mo17013o(float f8, float f9, float f10, float f11, C10533i c10533i) {
        this.f44677a.drawRect(f8, f9, f10, f11, c10533i.f44692a);
    }

    @Override // p359p0.InterfaceC10545u
    /* renamed from: p */
    public final void mo17014p(float[] fArr) {
        int i8 = 0;
        while (i8 < 4) {
            int i9 = 0;
            while (i9 < 4) {
                if (fArr[(i8 * 4) + i9] != (i8 == i9 ? 1.0f : 0.0f)) {
                    Matrix matrix = new Matrix();
                    AbstractC10513V.m16880A(matrix, fArr);
                    this.f44677a.concat(matrix);
                    return;
                }
                i9++;
            }
            i8++;
        }
    }

    @Override // p359p0.InterfaceC10545u
    /* renamed from: q */
    public final void mo17015q(float f8, long j8, C10533i c10533i) {
        this.f44677a.drawCircle(C10333c.m16533f(j8), C10333c.m16534g(j8), f8, c10533i.f44692a);
    }

    @Override // p359p0.InterfaceC10545u
    /* renamed from: r */
    public final void mo17016r() {
        AbstractC10513V.m16908r(this.f44677a, true);
    }

    @Override // p359p0.InterfaceC10545u
    /* renamed from: s */
    public final void mo17017s(C10334d c10334d, C10533i c10533i) {
        Canvas canvas = this.f44677a;
        Paint paint = c10533i.f44692a;
        canvas.saveLayer(c10334d.f44135a, c10334d.f44136b, c10334d.f44137c, c10334d.f44138d, paint, 31);
    }

    @Override // p359p0.InterfaceC10545u
    /* renamed from: t */
    public final void mo17018t(InterfaceC10511T interfaceC10511T, C10533i c10533i) {
        Canvas canvas = this.f44677a;
        if (!(interfaceC10511T instanceof C10535k)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((C10535k) interfaceC10511T).f44698a, c10533i.f44692a);
    }

    @Override // p359p0.InterfaceC10545u
    /* renamed from: u */
    public final void mo17019u(C10532h c10532h, C10533i c10533i) {
        this.f44677a.drawBitmap(AbstractC10513V.m16904n(c10532h), C10333c.m16533f(0L), C10333c.m16534g(0L), c10533i.f44692a);
    }
}

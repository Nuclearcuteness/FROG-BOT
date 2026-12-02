package p359p0;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import p195W6.AbstractC5444k;
import p350o0.C10333c;
import p350o0.C10334d;

/* renamed from: p0.k */
/* loaded from: classes.dex */
public final class C10535k implements InterfaceC10511T {

    /* renamed from: a */
    public final Path f44698a;

    /* renamed from: b */
    public RectF f44699b;

    /* renamed from: c */
    public float[] f44700c;

    /* renamed from: d */
    public Matrix f44701d;

    public C10535k(Path path) {
        this.f44698a = path;
    }

    /* renamed from: a */
    public final void m17043a() {
        this.f44698a.close();
    }

    /* renamed from: b */
    public final C10334d m17044b() {
        if (this.f44699b == null) {
            this.f44699b = new RectF();
        }
        RectF rectF = this.f44699b;
        AbstractC5444k.m9025e(rectF);
        this.f44698a.computeBounds(rectF, true);
        return new C10334d(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* renamed from: c */
    public final void m17045c(float f8, float f9) {
        this.f44698a.lineTo(f8, f9);
    }

    /* renamed from: d */
    public final void m17046d(float f8, float f9) {
        this.f44698a.moveTo(f8, f9);
    }

    /* renamed from: e */
    public final boolean m17047e(InterfaceC10511T interfaceC10511T, InterfaceC10511T interfaceC10511T2, int i8) {
        Path.Op op = i8 == 0 ? Path.Op.DIFFERENCE : i8 == 1 ? Path.Op.INTERSECT : i8 == 4 ? Path.Op.REVERSE_DIFFERENCE : i8 == 2 ? Path.Op.UNION : Path.Op.XOR;
        if (!(interfaceC10511T instanceof C10535k)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = ((C10535k) interfaceC10511T).f44698a;
        if (interfaceC10511T2 instanceof C10535k) {
            return this.f44698a.op(path, ((C10535k) interfaceC10511T2).f44698a, op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    /* renamed from: f */
    public final void m17048f() {
        this.f44698a.reset();
    }

    /* renamed from: g */
    public final void m17049g(int i8) {
        this.f44698a.setFillType(i8 == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }

    /* renamed from: h */
    public final void m17050h(long j8) {
        Matrix matrix = this.f44701d;
        if (matrix == null) {
            this.f44701d = new Matrix();
        } else {
            matrix.reset();
        }
        Matrix matrix2 = this.f44701d;
        AbstractC5444k.m9025e(matrix2);
        matrix2.setTranslate(C10333c.m16533f(j8), C10333c.m16534g(j8));
        Matrix matrix3 = this.f44701d;
        AbstractC5444k.m9025e(matrix3);
        this.f44698a.transform(matrix3);
    }
}

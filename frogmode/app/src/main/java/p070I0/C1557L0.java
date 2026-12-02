package p070I0;

import android.graphics.Matrix;
import java.io.Serializable;
import java.util.UUID;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5445l;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;
import p301i6.C8364s0;
import p359p0.AbstractC10513V;
import p359p0.C10506N;

/* renamed from: I0.L0 */
/* loaded from: classes3.dex */
public final class C1557L0 {

    /* renamed from: a */
    public boolean f5494a;

    /* renamed from: b */
    public boolean f5495b;

    /* renamed from: c */
    public boolean f5496c;

    /* renamed from: d */
    public Serializable f5497d;

    /* renamed from: e */
    public Object f5498e;

    /* renamed from: f */
    public Object f5499f;

    /* renamed from: g */
    public Serializable f5500g;

    /* renamed from: h */
    public Object f5501h;

    /* JADX WARN: Multi-variable type inference failed */
    public C1557L0(InterfaceC5044e interfaceC5044e) {
        this.f5497d = (AbstractC5445l) interfaceC5044e;
        this.f5494a = true;
        this.f5495b = true;
        this.f5496c = true;
    }

    /* renamed from: a */
    public float[] m3326a(Object obj) {
        float[] fArr = (float[]) this.f5501h;
        if (fArr == null) {
            fArr = C10506N.m16871a();
            this.f5501h = fArr;
        }
        if (this.f5495b) {
            this.f5496c = AbstractC1577W.m3491v(m3327b(obj), fArr);
            this.f5495b = false;
        }
        if (this.f5496c) {
            return fArr;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [float[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r2v1, types: [V6.e, W6.l] */
    /* renamed from: b */
    public float[] m3327b(Object obj) {
        float[] fArr = (float[]) this.f5500g;
        float[] fArr2 = fArr;
        if (fArr == null) {
            ?? m16871a = C10506N.m16871a();
            this.f5500g = m16871a;
            fArr2 = m16871a;
        }
        if (!this.f5494a) {
            return fArr2;
        }
        Matrix matrix = (Matrix) this.f5498e;
        if (matrix == null) {
            matrix = new Matrix();
            this.f5498e = matrix;
        }
        ((AbstractC5445l) this.f5497d).mo3i(obj, matrix);
        Matrix matrix2 = (Matrix) this.f5499f;
        if (matrix2 == null || !matrix.equals(matrix2)) {
            AbstractC10513V.m16881B(matrix, fArr2);
            this.f5498e = matrix2;
            this.f5499f = matrix;
        }
        this.f5494a = false;
        return fArr2;
    }

    /* renamed from: c */
    public void m3328c() {
        this.f5494a = true;
        this.f5495b = true;
    }

    public C1557L0(UUID uuid) {
        this();
        this.f5497d = uuid;
    }

    public C1557L0() {
        this.f5499f = C8364s0.f35999s;
        this.f5495b = true;
        C8316O c8316o = AbstractC8318Q.f35904n;
        this.f5500g = C8354n0.f35980q;
    }
}

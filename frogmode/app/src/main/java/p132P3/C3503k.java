package p132P3;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
import p384s.C10825e;

/* renamed from: P3.k */
/* loaded from: classes3.dex */
public final class C3503k extends AbstractC3504l {

    /* renamed from: a */
    public final Matrix f12712a;

    /* renamed from: b */
    public final ArrayList f12713b;

    /* renamed from: c */
    public float f12714c;

    /* renamed from: d */
    public float f12715d;

    /* renamed from: e */
    public float f12716e;

    /* renamed from: f */
    public float f12717f;

    /* renamed from: g */
    public float f12718g;

    /* renamed from: h */
    public float f12719h;

    /* renamed from: i */
    public float f12720i;

    /* renamed from: j */
    public final Matrix f12721j;

    /* renamed from: k */
    public String f12722k;

    public C3503k() {
        this.f12712a = new Matrix();
        this.f12713b = new ArrayList();
        this.f12714c = 0.0f;
        this.f12715d = 0.0f;
        this.f12716e = 0.0f;
        this.f12717f = 1.0f;
        this.f12718g = 1.0f;
        this.f12719h = 0.0f;
        this.f12720i = 0.0f;
        this.f12721j = new Matrix();
        this.f12722k = null;
    }

    @Override // p132P3.AbstractC3504l
    /* renamed from: a */
    public final boolean mo6498a() {
        int i8 = 0;
        while (true) {
            ArrayList arrayList = this.f12713b;
            if (i8 >= arrayList.size()) {
                return false;
            }
            if (((AbstractC3504l) arrayList.get(i8)).mo6498a()) {
                return true;
            }
            i8++;
        }
    }

    @Override // p132P3.AbstractC3504l
    /* renamed from: b */
    public final boolean mo6499b(int[] iArr) {
        int i8 = 0;
        boolean z8 = false;
        while (true) {
            ArrayList arrayList = this.f12713b;
            if (i8 >= arrayList.size()) {
                return z8;
            }
            z8 |= ((AbstractC3504l) arrayList.get(i8)).mo6499b(iArr);
            i8++;
        }
    }

    /* renamed from: c */
    public final void m6500c() {
        Matrix matrix = this.f12721j;
        matrix.reset();
        matrix.postTranslate(-this.f12715d, -this.f12716e);
        matrix.postScale(this.f12717f, this.f12718g);
        matrix.postRotate(this.f12714c, 0.0f, 0.0f);
        matrix.postTranslate(this.f12719h + this.f12715d, this.f12720i + this.f12716e);
    }

    public String getGroupName() {
        return this.f12722k;
    }

    public Matrix getLocalMatrix() {
        return this.f12721j;
    }

    public float getPivotX() {
        return this.f12715d;
    }

    public float getPivotY() {
        return this.f12716e;
    }

    public float getRotation() {
        return this.f12714c;
    }

    public float getScaleX() {
        return this.f12717f;
    }

    public float getScaleY() {
        return this.f12718g;
    }

    public float getTranslateX() {
        return this.f12719h;
    }

    public float getTranslateY() {
        return this.f12720i;
    }

    public void setPivotX(float f8) {
        if (f8 != this.f12715d) {
            this.f12715d = f8;
            m6500c();
        }
    }

    public void setPivotY(float f8) {
        if (f8 != this.f12716e) {
            this.f12716e = f8;
            m6500c();
        }
    }

    public void setRotation(float f8) {
        if (f8 != this.f12714c) {
            this.f12714c = f8;
            m6500c();
        }
    }

    public void setScaleX(float f8) {
        if (f8 != this.f12717f) {
            this.f12717f = f8;
            m6500c();
        }
    }

    public void setScaleY(float f8) {
        if (f8 != this.f12718g) {
            this.f12718g = f8;
            m6500c();
        }
    }

    public void setTranslateX(float f8) {
        if (f8 != this.f12719h) {
            this.f12719h = f8;
            m6500c();
        }
    }

    public void setTranslateY(float f8) {
        if (f8 != this.f12720i) {
            this.f12720i = f8;
            m6500c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3503k(C3503k c3503k, C10825e c10825e) {
        C3501i c3501i;
        this.f12712a = new Matrix();
        this.f12713b = new ArrayList();
        this.f12714c = 0.0f;
        this.f12715d = 0.0f;
        this.f12716e = 0.0f;
        this.f12717f = 1.0f;
        this.f12718g = 1.0f;
        this.f12719h = 0.0f;
        this.f12720i = 0.0f;
        Matrix matrix = new Matrix();
        this.f12721j = matrix;
        this.f12722k = null;
        this.f12714c = c3503k.f12714c;
        this.f12715d = c3503k.f12715d;
        this.f12716e = c3503k.f12716e;
        this.f12717f = c3503k.f12717f;
        this.f12718g = c3503k.f12718g;
        this.f12719h = c3503k.f12719h;
        this.f12720i = c3503k.f12720i;
        String str = c3503k.f12722k;
        this.f12722k = str;
        if (str != null) {
            c10825e.put(str, this);
        }
        matrix.set(c3503k.f12721j);
        ArrayList arrayList = c3503k.f12713b;
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            Object obj = arrayList.get(i8);
            if (obj instanceof C3503k) {
                this.f12713b.add(new C3503k((C3503k) obj, c10825e));
            } else {
                if (obj instanceof C3502j) {
                    C3502j c3502j = (C3502j) obj;
                    C3502j c3502j2 = new C3502j(c3502j);
                    c3502j2.f12702e = 0.0f;
                    c3502j2.f12704g = 1.0f;
                    c3502j2.f12705h = 1.0f;
                    c3502j2.f12706i = 0.0f;
                    c3502j2.f12707j = 1.0f;
                    c3502j2.f12708k = 0.0f;
                    c3502j2.f12709l = Paint.Cap.BUTT;
                    c3502j2.f12710m = Paint.Join.MITER;
                    c3502j2.f12711n = 4.0f;
                    c3502j2.f12701d = c3502j.f12701d;
                    c3502j2.f12702e = c3502j.f12702e;
                    c3502j2.f12704g = c3502j.f12704g;
                    c3502j2.f12703f = c3502j.f12703f;
                    c3502j2.f12725c = c3502j.f12725c;
                    c3502j2.f12705h = c3502j.f12705h;
                    c3502j2.f12706i = c3502j.f12706i;
                    c3502j2.f12707j = c3502j.f12707j;
                    c3502j2.f12708k = c3502j.f12708k;
                    c3502j2.f12709l = c3502j.f12709l;
                    c3502j2.f12710m = c3502j.f12710m;
                    c3502j2.f12711n = c3502j.f12711n;
                    c3501i = c3502j2;
                } else if (obj instanceof C3501i) {
                    c3501i = new C3501i((C3501i) obj);
                } else {
                    throw new IllegalStateException("Unknown object in the tree!");
                }
                this.f12713b.add(c3501i);
                Object obj2 = c3501i.f12724b;
                if (obj2 != null) {
                    c10825e.put(obj2, c3501i);
                }
            }
        }
    }
}

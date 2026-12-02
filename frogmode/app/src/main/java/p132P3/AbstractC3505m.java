package p132P3;

import p248c5.AbstractC6537b;
import p334m1.C10112d;

/* renamed from: P3.m */
/* loaded from: classes3.dex */
public abstract class AbstractC3505m extends AbstractC3504l {

    /* renamed from: a */
    public C10112d[] f12723a;

    /* renamed from: b */
    public String f12724b;

    /* renamed from: c */
    public int f12725c;

    public AbstractC3505m() {
        this.f12723a = null;
        this.f12725c = 0;
    }

    public C10112d[] getPathData() {
        return this.f12723a;
    }

    public String getPathName() {
        return this.f12724b;
    }

    public void setPathData(C10112d[] c10112dArr) {
        if (!AbstractC6537b.m11514s(this.f12723a, c10112dArr)) {
            this.f12723a = AbstractC6537b.m11521z(c10112dArr);
            return;
        }
        C10112d[] c10112dArr2 = this.f12723a;
        for (int i8 = 0; i8 < c10112dArr.length; i8++) {
            c10112dArr2[i8].f43295a = c10112dArr[i8].f43295a;
            int i9 = 0;
            while (true) {
                float[] fArr = c10112dArr[i8].f43296b;
                if (i9 < fArr.length) {
                    c10112dArr2[i8].f43296b[i9] = fArr[i9];
                    i9++;
                }
            }
        }
    }

    public AbstractC3505m(AbstractC3505m abstractC3505m) {
        this.f12723a = null;
        this.f12725c = 0;
        this.f12724b = abstractC3505m.f12724b;
        this.f12723a = AbstractC6537b.m11521z(abstractC3505m.f12723a);
    }
}

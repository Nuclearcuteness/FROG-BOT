package p408v0;

import java.util.ArrayList;
import p188W.AbstractC5147m;
import p213Y6.AbstractC5779a;
import p359p0.C10525d0;
import p359p0.C10548x;

/* renamed from: v0.f */
/* loaded from: classes.dex */
public final class C11427f {

    /* renamed from: a */
    public final String f48519a;

    /* renamed from: b */
    public final float f48520b;

    /* renamed from: c */
    public final float f48521c;

    /* renamed from: d */
    public final float f48522d;

    /* renamed from: e */
    public final float f48523e;

    /* renamed from: f */
    public final long f48524f;

    /* renamed from: g */
    public final int f48525g;

    /* renamed from: h */
    public final boolean f48526h;

    /* renamed from: i */
    public final ArrayList f48527i;

    /* renamed from: j */
    public final C11426e f48528j;

    /* renamed from: k */
    public boolean f48529k;

    public C11427f(String str, float f8, float f9, float f10, float f11, long j8, int i8, boolean z8, int i9) {
        str = (i9 & 1) != 0 ? "" : str;
        long j9 = (i9 & 32) != 0 ? C10548x.f44721i : j8;
        int i10 = (i9 & 64) != 0 ? 5 : i8;
        this.f48519a = str;
        this.f48520b = f8;
        this.f48521c = f9;
        this.f48522d = f10;
        this.f48523e = f11;
        this.f48524f = j9;
        this.f48525g = i10;
        this.f48526h = z8;
        ArrayList arrayList = new ArrayList();
        this.f48527i = arrayList;
        C11426e c11426e = new C11426e(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
        this.f48528j = c11426e;
        arrayList.add(c11426e);
    }

    /* renamed from: a */
    public static void m18650a(C11427f c11427f, ArrayList arrayList, int i8, C10525d0 c10525d0) {
        if (c11427f.f48529k) {
            AbstractC5779a.m9577U("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            throw null;
        }
        ((C11426e) AbstractC5147m.m8441l(1, c11427f.f48527i)).f48518j.add(new C11421K("", arrayList, i8, c10525d0, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f));
    }

    /* renamed from: b */
    public final C11428g m18651b() {
        if (this.f48529k) {
            AbstractC5779a.m9577U("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            throw null;
        }
        while (true) {
            ArrayList arrayList = this.f48527i;
            if (arrayList.size() <= 1) {
                C11426e c11426e = this.f48528j;
                C11428g c11428g = new C11428g(this.f48519a, this.f48520b, this.f48521c, this.f48522d, this.f48523e, new C11417G(c11426e.f48509a, c11426e.f48510b, c11426e.f48511c, c11426e.f48512d, c11426e.f48513e, c11426e.f48514f, c11426e.f48515g, c11426e.f48516h, c11426e.f48517i, c11426e.f48518j), this.f48524f, this.f48525g, this.f48526h);
                this.f48529k = true;
                return c11428g;
            }
            if (this.f48529k) {
                AbstractC5779a.m9577U("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                throw null;
            }
            C11426e c11426e2 = (C11426e) arrayList.remove(arrayList.size() - 1);
            ((C11426e) AbstractC5147m.m8441l(1, arrayList)).f48518j.add(new C11417G(c11426e2.f48509a, c11426e2.f48510b, c11426e2.f48511c, c11426e2.f48512d, c11426e2.f48513e, c11426e2.f48514f, c11426e2.f48515g, c11426e2.f48516h, c11426e2.f48517i, c11426e2.f48518j));
        }
    }
}

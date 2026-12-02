package p197X;

import java.util.Arrays;
import p062H0.C1373b0;
import p129P.AbstractC3488b;
import p188W.AbstractC5157r;
import p188W.C5084F0;
import p195W6.AbstractC5444k;
import p247c4.C6491A;

/* renamed from: X.E */
/* loaded from: classes.dex */
public final class C5580E extends AbstractC3488b {

    /* renamed from: f */
    public int f22378f;

    /* renamed from: h */
    public int f22380h;

    /* renamed from: j */
    public int f22382j;

    /* renamed from: k */
    public int f22383k;

    /* renamed from: l */
    public int f22384l;

    /* renamed from: e */
    public AbstractC5578C[] f22377e = new AbstractC5578C[16];

    /* renamed from: g */
    public int[] f22379g = new int[16];

    /* renamed from: i */
    public Object[] f22381i = new Object[16];

    /* renamed from: j0 */
    public static final int m9223j0(C5580E c5580e, int i8) {
        c5580e.getClass();
        if (i8 == 0) {
            return 0;
        }
        return (-1) >>> (32 - i8);
    }

    /* renamed from: k0 */
    public final void m9224k0() {
        this.f22378f = 0;
        this.f22380h = 0;
        Arrays.fill(this.f22381i, 0, this.f22382j, (Object) null);
        this.f22382j = 0;
    }

    /* renamed from: l0 */
    public final void m9225l0(C6491A c6491a, C5084F0 c5084f0, C1373b0 c1373b0) {
        C5580E c5580e;
        int i8;
        if (m9227n0()) {
            C5579D c5579d = new C5579D(this);
            do {
                c5580e = (C5580E) c5579d.f22376d;
                AbstractC5578C abstractC5578C = c5580e.f22377e[c5579d.f22373a];
                AbstractC5444k.m9025e(abstractC5578C);
                abstractC5578C.mo9192a(c5579d, c6491a, c5084f0, c1373b0);
                int i9 = c5579d.f22373a;
                if (i9 >= c5580e.f22378f) {
                    break;
                }
                AbstractC5578C abstractC5578C2 = c5580e.f22377e[i9];
                AbstractC5444k.m9025e(abstractC5578C2);
                c5579d.f22374b += abstractC5578C2.f22371a;
                c5579d.f22375c += abstractC5578C2.f22372b;
                i8 = c5579d.f22373a + 1;
                c5579d.f22373a = i8;
            } while (i8 < c5580e.f22378f);
        }
        m9224k0();
    }

    /* renamed from: m0 */
    public final boolean m9226m0() {
        return this.f22378f == 0;
    }

    /* renamed from: n0 */
    public final boolean m9227n0() {
        return this.f22378f != 0;
    }

    /* renamed from: o0 */
    public final AbstractC5578C m9228o0() {
        AbstractC5578C abstractC5578C = this.f22377e[this.f22378f - 1];
        AbstractC5444k.m9025e(abstractC5578C);
        return abstractC5578C;
    }

    /* renamed from: p0 */
    public final void m9229p0(AbstractC5578C abstractC5578C) {
        int i8 = abstractC5578C.f22371a;
        int i9 = abstractC5578C.f22372b;
        if (i8 == 0 && i9 == 0) {
            m9230q0(abstractC5578C);
            return;
        }
        AbstractC5157r.m8583f0("Cannot push " + abstractC5578C + " without arguments because it expects " + i8 + " ints and " + i9 + " objects.");
        throw null;
    }

    /* renamed from: q0 */
    public final void m9230q0(AbstractC5578C abstractC5578C) {
        this.f22383k = 0;
        this.f22384l = 0;
        int i8 = this.f22378f;
        AbstractC5578C[] abstractC5578CArr = this.f22377e;
        if (i8 == abstractC5578CArr.length) {
            Object[] copyOf = Arrays.copyOf(abstractC5578CArr, i8 + (i8 > 1024 ? 1024 : i8));
            AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            this.f22377e = (AbstractC5578C[]) copyOf;
        }
        int i9 = this.f22380h + abstractC5578C.f22371a;
        int[] iArr = this.f22379g;
        int length = iArr.length;
        if (i9 > length) {
            int i10 = length + (length > 1024 ? 1024 : length);
            if (i10 >= i9) {
                i9 = i10;
            }
            int[] copyOf2 = Arrays.copyOf(iArr, i9);
            AbstractC5444k.m9027g(copyOf2, "copyOf(this, newSize)");
            this.f22379g = copyOf2;
        }
        int i11 = this.f22382j;
        int i12 = abstractC5578C.f22372b;
        int i13 = i11 + i12;
        Object[] objArr = this.f22381i;
        int length2 = objArr.length;
        if (i13 > length2) {
            int i14 = length2 + (length2 <= 1024 ? length2 : 1024);
            if (i14 >= i13) {
                i13 = i14;
            }
            Object[] copyOf3 = Arrays.copyOf(objArr, i13);
            AbstractC5444k.m9027g(copyOf3, "copyOf(this, newSize)");
            this.f22381i = copyOf3;
        }
        AbstractC5578C[] abstractC5578CArr2 = this.f22377e;
        int i15 = this.f22378f;
        this.f22378f = i15 + 1;
        abstractC5578CArr2[i15] = abstractC5578C;
        this.f22380h += abstractC5578C.f22371a;
        this.f22382j += i12;
    }
}

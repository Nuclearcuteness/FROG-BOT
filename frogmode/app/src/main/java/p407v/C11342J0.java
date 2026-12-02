package p407v;

import com.google.android.gms.internal.cast.AbstractC6577C;
import org.chromium.net.C10375b;
import p016B7.C0385a;
import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;
import p384s.C10837q;
import p384s.C10838r;

/* renamed from: v.J0 */
/* loaded from: classes.dex */
public final class C11342J0 implements InterfaceC11334F0 {

    /* renamed from: m */
    public final C10837q f48112m;

    /* renamed from: n */
    public final C10838r f48113n;

    /* renamed from: o */
    public final int f48114o;

    /* renamed from: p */
    public final C0385a f48115p;

    /* renamed from: q */
    public int[] f48116q;

    /* renamed from: r */
    public float[] f48117r;

    /* renamed from: s */
    public AbstractC11393r f48118s;

    /* renamed from: t */
    public AbstractC11393r f48119t;

    /* renamed from: u */
    public AbstractC11393r f48120u;

    /* renamed from: v */
    public AbstractC11393r f48121v;

    /* renamed from: w */
    public float[] f48122w;

    /* renamed from: x */
    public float[] f48123x;

    /* renamed from: y */
    public C10375b f48124y;

    public C11342J0(C10837q c10837q, C10838r c10838r, int i8, C0385a c0385a) {
        this.f48112m = c10837q;
        this.f48113n = c10838r;
        this.f48114o = i8;
        this.f48115p = c0385a;
    }

    @Override // p407v.InterfaceC11334F0
    /* renamed from: A */
    public final int mo3193A() {
        return this.f48114o;
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: B */
    public final AbstractC11393r mo711B(AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        return mo716H(mo746y(abstractC11393r, abstractC11393r2, abstractC11393r3), abstractC11393r, abstractC11393r2, abstractC11393r3);
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: H */
    public final AbstractC11393r mo716H(long j8, AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        int i8 = 0;
        long m6303G = AbstractC3487a.m6303G((j8 / 1000000) - 0, 0L, this.f48114o);
        if (m6303G < 0) {
            return abstractC11393r3;
        }
        m18551d(abstractC11393r, abstractC11393r2, abstractC11393r3);
        if (this.f48124y == null) {
            AbstractC11393r mo736n = mo736n((m6303G - 1) * 1000000, abstractC11393r, abstractC11393r2, abstractC11393r3);
            AbstractC11393r mo736n2 = mo736n(m6303G * 1000000, abstractC11393r, abstractC11393r2, abstractC11393r3);
            int mo18609b = mo736n.mo18609b();
            while (i8 < mo18609b) {
                AbstractC11393r abstractC11393r4 = this.f48119t;
                if (abstractC11393r4 == null) {
                    AbstractC5444k.m9032l("velocityVector");
                    throw null;
                }
                abstractC11393r4.mo18612e(i8, (mo736n.mo18608a(i8) - mo736n2.mo18608a(i8)) * 1000.0f);
                i8++;
            }
            AbstractC11393r abstractC11393r5 = this.f48119t;
            if (abstractC11393r5 != null) {
                return abstractC11393r5;
            }
            AbstractC5444k.m9032l("velocityVector");
            throw null;
        }
        int i9 = (int) m6303G;
        float m18550c = m18550c(m18549a(i9), i9, false);
        C10375b c10375b = this.f48124y;
        if (c10375b == null) {
            AbstractC5444k.m9032l("arcSpline");
            throw null;
        }
        float[] fArr = this.f48123x;
        if (fArr == null) {
            AbstractC5444k.m9032l("slopeArray");
            throw null;
        }
        c10375b.m16616K(m18550c, fArr);
        float[] fArr2 = this.f48123x;
        if (fArr2 == null) {
            AbstractC5444k.m9032l("slopeArray");
            throw null;
        }
        int length = fArr2.length;
        while (i8 < length) {
            AbstractC11393r abstractC11393r6 = this.f48119t;
            if (abstractC11393r6 == null) {
                AbstractC5444k.m9032l("velocityVector");
                throw null;
            }
            float[] fArr3 = this.f48123x;
            if (fArr3 == null) {
                AbstractC5444k.m9032l("slopeArray");
                throw null;
            }
            abstractC11393r6.mo18612e(i8, fArr3[i8]);
            i8++;
        }
        AbstractC11393r abstractC11393r7 = this.f48119t;
        if (abstractC11393r7 != null) {
            return abstractC11393r7;
        }
        AbstractC5444k.m9032l("velocityVector");
        throw null;
    }

    /* renamed from: a */
    public final int m18549a(int i8) {
        int i9;
        C10837q c10837q = this.f48112m;
        int i10 = c10837q.f46075b;
        int i11 = 0;
        if (i10 < 0) {
            AbstractC6577C.m11700M("fromIndex(0) > toIndex(" + i10 + ')');
            throw null;
        }
        int i12 = i10 - 1;
        while (true) {
            if (i11 <= i12) {
                i9 = (i11 + i12) >>> 1;
                int m17415c = c10837q.m17415c(i9);
                if (m17415c >= i8) {
                    if (m17415c <= i8) {
                        break;
                    }
                    i12 = i9 - 1;
                } else {
                    i11 = i9 + 1;
                }
            } else {
                i9 = -(i11 + 1);
                break;
            }
        }
        return i9 < -1 ? -(i9 + 2) : i9;
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: b */
    public final /* synthetic */ boolean mo726b() {
        return false;
    }

    /* renamed from: c */
    public final float m18550c(int i8, int i9, boolean z8) {
        InterfaceC11409z interfaceC11409z;
        float f8;
        C10837q c10837q = this.f48112m;
        if (i8 >= c10837q.f46075b - 1) {
            f8 = i9;
        } else {
            int m17415c = c10837q.m17415c(i8);
            int m17415c2 = c10837q.m17415c(i8 + 1);
            if (i9 == m17415c) {
                f8 = m17415c;
            } else {
                int i10 = m17415c2 - m17415c;
                C11340I0 c11340i0 = (C11340I0) this.f48113n.m17424f(m17415c);
                if (c11340i0 == null || (interfaceC11409z = c11340i0.f48107b) == null) {
                    interfaceC11409z = this.f48115p;
                }
                float f9 = i10;
                float mo926a = interfaceC11409z.mo926a((i9 - m17415c) / f9);
                if (z8) {
                    return mo926a;
                }
                f8 = (f9 * mo926a) + m17415c;
            }
        }
        return f8 / 1000;
    }

    /* renamed from: d */
    public final void m18551d(AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        float[] fArr;
        float[] fArr2;
        boolean z8 = this.f48124y != null;
        AbstractC11393r abstractC11393r4 = this.f48118s;
        C10838r c10838r = this.f48113n;
        C10837q c10837q = this.f48112m;
        if (abstractC11393r4 == null) {
            this.f48118s = abstractC11393r.mo18610c();
            this.f48119t = abstractC11393r3.mo18610c();
            int i8 = c10837q.f46075b;
            float[] fArr3 = new float[i8];
            for (int i9 = 0; i9 < i8; i9++) {
                fArr3[i9] = c10837q.m17415c(i9) / 1000;
            }
            this.f48117r = fArr3;
            int i10 = c10837q.f46075b;
            int[] iArr = new int[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                iArr[i11] = 0;
            }
            this.f48116q = iArr;
        }
        if (z8) {
            if (this.f48124y != null) {
                AbstractC11393r abstractC11393r5 = this.f48120u;
                if (abstractC11393r5 == null) {
                    AbstractC5444k.m9032l("lastInitialValue");
                    throw null;
                }
                if (abstractC11393r5.equals(abstractC11393r)) {
                    AbstractC11393r abstractC11393r6 = this.f48121v;
                    if (abstractC11393r6 == null) {
                        AbstractC5444k.m9032l("lastTargetValue");
                        throw null;
                    }
                    if (abstractC11393r6.equals(abstractC11393r2)) {
                        return;
                    }
                }
            }
            this.f48120u = abstractC11393r;
            this.f48121v = abstractC11393r2;
            int mo18609b = abstractC11393r.mo18609b() + (abstractC11393r.mo18609b() % 2);
            this.f48122w = new float[mo18609b];
            this.f48123x = new float[mo18609b];
            int i12 = c10837q.f46075b;
            float[][] fArr4 = new float[i12][];
            for (int i13 = 0; i13 < i12; i13++) {
                int m17415c = c10837q.m17415c(i13);
                if (m17415c != 0) {
                    if (m17415c != this.f48114o) {
                        fArr = new float[mo18609b];
                        Object m17424f = c10838r.m17424f(m17415c);
                        AbstractC5444k.m9025e(m17424f);
                        C11340I0 c11340i0 = (C11340I0) m17424f;
                        for (int i14 = 0; i14 < mo18609b; i14++) {
                            fArr[i14] = c11340i0.f48106a.mo18608a(i14);
                        }
                    } else if (c10838r.m17420b(m17415c)) {
                        fArr = new float[mo18609b];
                        Object m17424f2 = c10838r.m17424f(m17415c);
                        AbstractC5444k.m9025e(m17424f2);
                        C11340I0 c11340i02 = (C11340I0) m17424f2;
                        for (int i15 = 0; i15 < mo18609b; i15++) {
                            fArr[i15] = c11340i02.f48106a.mo18608a(i15);
                        }
                    } else {
                        fArr2 = new float[mo18609b];
                        for (int i16 = 0; i16 < mo18609b; i16++) {
                            fArr2[i16] = abstractC11393r2.mo18608a(i16);
                        }
                    }
                    fArr2 = fArr;
                } else if (c10838r.m17420b(m17415c)) {
                    fArr = new float[mo18609b];
                    Object m17424f3 = c10838r.m17424f(m17415c);
                    AbstractC5444k.m9025e(m17424f3);
                    C11340I0 c11340i03 = (C11340I0) m17424f3;
                    for (int i17 = 0; i17 < mo18609b; i17++) {
                        fArr[i17] = c11340i03.f48106a.mo18608a(i17);
                    }
                    fArr2 = fArr;
                } else {
                    fArr2 = new float[mo18609b];
                    for (int i18 = 0; i18 < mo18609b; i18++) {
                        fArr2[i18] = abstractC11393r.mo18608a(i18);
                    }
                }
                fArr4[i13] = fArr2;
            }
            int[] iArr2 = this.f48116q;
            if (iArr2 == null) {
                AbstractC5444k.m9032l("modes");
                throw null;
            }
            float[] fArr5 = this.f48117r;
            if (fArr5 == null) {
                AbstractC5444k.m9032l("times");
                throw null;
            }
            this.f48124y = new C10375b(iArr2, fArr5, fArr4);
        }
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: n */
    public final AbstractC11393r mo736n(long j8, AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        int i8 = 0;
        long j9 = (j8 / 1000000) - 0;
        int i9 = this.f48114o;
        int m6303G = (int) AbstractC3487a.m6303G(j9, 0L, i9);
        C10838r c10838r = this.f48113n;
        if (c10838r.m17420b(m6303G)) {
            Object m17424f = c10838r.m17424f(m6303G);
            AbstractC5444k.m9025e(m17424f);
            return ((C11340I0) m17424f).f48106a;
        }
        if (m6303G >= i9) {
            return abstractC11393r2;
        }
        if (m6303G <= 0) {
            return abstractC11393r;
        }
        m18551d(abstractC11393r, abstractC11393r2, abstractC11393r3);
        if (this.f48124y != null) {
            float m18550c = m18550c(m18549a(m6303G), m6303G, false);
            C10375b c10375b = this.f48124y;
            if (c10375b == null) {
                AbstractC5444k.m9032l("arcSpline");
                throw null;
            }
            float[] fArr = this.f48122w;
            if (fArr == null) {
                AbstractC5444k.m9032l("posArray");
                throw null;
            }
            c10375b.m16615J(m18550c, fArr);
            float[] fArr2 = this.f48122w;
            if (fArr2 == null) {
                AbstractC5444k.m9032l("posArray");
                throw null;
            }
            int length = fArr2.length;
            while (i8 < length) {
                AbstractC11393r abstractC11393r4 = this.f48118s;
                if (abstractC11393r4 == null) {
                    AbstractC5444k.m9032l("valueVector");
                    throw null;
                }
                float[] fArr3 = this.f48122w;
                if (fArr3 == null) {
                    AbstractC5444k.m9032l("posArray");
                    throw null;
                }
                abstractC11393r4.mo18612e(i8, fArr3[i8]);
                i8++;
            }
            AbstractC11393r abstractC11393r5 = this.f48118s;
            if (abstractC11393r5 != null) {
                return abstractC11393r5;
            }
            AbstractC5444k.m9032l("valueVector");
            throw null;
        }
        int m18549a = m18549a(m6303G);
        float m18550c2 = m18550c(m18549a, m6303G, true);
        C10837q c10837q = this.f48112m;
        int m17415c = c10837q.m17415c(m18549a);
        if (c10838r.m17420b(m17415c)) {
            Object m17424f2 = c10838r.m17424f(m17415c);
            AbstractC5444k.m9025e(m17424f2);
            abstractC11393r = ((C11340I0) m17424f2).f48106a;
        }
        int m17415c2 = c10837q.m17415c(m18549a + 1);
        if (c10838r.m17420b(m17415c2)) {
            Object m17424f3 = c10838r.m17424f(m17415c2);
            AbstractC5444k.m9025e(m17424f3);
            abstractC11393r2 = ((C11340I0) m17424f3).f48106a;
        }
        AbstractC11393r abstractC11393r6 = this.f48118s;
        if (abstractC11393r6 == null) {
            AbstractC5444k.m9032l("valueVector");
            throw null;
        }
        int mo18609b = abstractC11393r6.mo18609b();
        while (i8 < mo18609b) {
            AbstractC11393r abstractC11393r7 = this.f48118s;
            if (abstractC11393r7 == null) {
                AbstractC5444k.m9032l("valueVector");
                throw null;
            }
            float mo18608a = abstractC11393r.mo18608a(i8);
            float mo18608a2 = abstractC11393r2.mo18608a(i8);
            C11328C0 c11328c0 = AbstractC11330D0.f48070a;
            abstractC11393r7.mo18612e(i8, (mo18608a2 * m18550c2) + ((1 - m18550c2) * mo18608a));
            i8++;
        }
        AbstractC11393r abstractC11393r8 = this.f48118s;
        if (abstractC11393r8 != null) {
            return abstractC11393r8;
        }
        AbstractC5444k.m9032l("valueVector");
        throw null;
    }

    @Override // p407v.InterfaceC11334F0
    /* renamed from: o */
    public final int mo3194o() {
        return 0;
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: y */
    public final long mo746y(AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        return mo3193A() * 1000000;
    }
}

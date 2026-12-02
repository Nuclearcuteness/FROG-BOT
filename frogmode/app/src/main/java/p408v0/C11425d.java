package p408v0;

import java.util.ArrayList;
import java.util.List;
import p009B0.C0307x;
import p050F6.C1157z;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p247c4.C6491A;
import p271f3.AbstractC7166j;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10543s;
import p359p0.C10506N;
import p359p0.C10525d0;
import p359p0.C10535k;
import p359p0.C10548x;
import p377r0.InterfaceC10742d;

/* renamed from: v0.d */
/* loaded from: classes.dex */
public final class C11425d extends AbstractC11414D {

    /* renamed from: b */
    public float[] f48491b;

    /* renamed from: c */
    public final ArrayList f48492c = new ArrayList();

    /* renamed from: d */
    public boolean f48493d = true;

    /* renamed from: e */
    public long f48494e = C10548x.f44721i;

    /* renamed from: f */
    public List f48495f;

    /* renamed from: g */
    public boolean f48496g;

    /* renamed from: h */
    public C10535k f48497h;

    /* renamed from: i */
    public AbstractC5445l f48498i;

    /* renamed from: j */
    public final C11424c f48499j;

    /* renamed from: k */
    public String f48500k;

    /* renamed from: l */
    public float f48501l;

    /* renamed from: m */
    public float f48502m;

    /* renamed from: n */
    public float f48503n;

    /* renamed from: o */
    public float f48504o;

    /* renamed from: p */
    public float f48505p;

    /* renamed from: q */
    public float f48506q;

    /* renamed from: r */
    public float f48507r;

    /* renamed from: s */
    public boolean f48508s;

    public C11425d() {
        int i8 = AbstractC11418H.f48460a;
        this.f48495f = C1157z.f3959m;
        this.f48496g = true;
        this.f48499j = new C11424c(0, this);
        this.f48500k = "";
        this.f48504o = 1.0f;
        this.f48505p = 1.0f;
        this.f48508s = true;
    }

    @Override // p408v0.AbstractC11414D
    /* renamed from: a */
    public final void mo18642a(InterfaceC10742d interfaceC10742d) {
        if (this.f48508s) {
            float[] fArr = this.f48491b;
            if (fArr == null) {
                fArr = C10506N.m16871a();
                this.f48491b = fArr;
            } else {
                C10506N.m16874d(fArr);
            }
            C10506N.m16878h(fArr, this.f48506q + this.f48502m, this.f48507r + this.f48503n);
            C10506N.m16875e(this.f48501l, fArr);
            C10506N.m16876f(fArr, this.f48504o, this.f48505p);
            C10506N.m16878h(fArr, -this.f48502m, -this.f48503n);
            this.f48508s = false;
        }
        if (this.f48496g) {
            if (!this.f48495f.isEmpty()) {
                C10535k c10535k = this.f48497h;
                if (c10535k == null) {
                    c10535k = AbstractC10513V.m16899i();
                    this.f48497h = c10535k;
                }
                AbstractC10102f.m16037E0(this.f48495f, c10535k);
            }
            this.f48496g = false;
        }
        C6491A mo2890C = interfaceC10742d.mo2890C();
        long m11270B = mo2890C.m11270B();
        mo2890C.m11306w().mo17011m();
        try {
            C0307x c0307x = (C0307x) mo2890C.f26214n;
            float[] fArr2 = this.f48491b;
            if (fArr2 != null) {
                ((C6491A) c0307x.f990n).m11306w().mo17014p(fArr2);
            }
            C10535k c10535k2 = this.f48497h;
            if (!this.f48495f.isEmpty() && c10535k2 != null) {
                AbstractC7166j.m12511e(c0307x, c10535k2);
            }
            ArrayList arrayList = this.f48492c;
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                ((AbstractC11414D) arrayList.get(i8)).mo18642a(interfaceC10742d);
            }
        } finally {
            AbstractC10303E.m16438B(mo2890C, m11270B);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [V6.c, W6.l] */
    @Override // p408v0.AbstractC11414D
    /* renamed from: b */
    public final InterfaceC5042c mo18643b() {
        return this.f48498i;
    }

    @Override // p408v0.AbstractC11414D
    /* renamed from: d */
    public final void mo18645d(C11424c c11424c) {
        this.f48498i = c11424c;
    }

    /* renamed from: e */
    public final void m18647e(int i8, AbstractC11414D abstractC11414D) {
        ArrayList arrayList = this.f48492c;
        if (i8 < arrayList.size()) {
            arrayList.set(i8, abstractC11414D);
        } else {
            arrayList.add(abstractC11414D);
        }
        m18649g(abstractC11414D);
        abstractC11414D.mo18645d(this.f48499j);
        m18644c();
    }

    /* renamed from: f */
    public final void m18648f(long j8) {
        if (this.f48493d && j8 != 16) {
            long j9 = this.f48494e;
            if (j9 == 16) {
                this.f48494e = j8;
                return;
            }
            int i8 = AbstractC11418H.f48460a;
            if (C10548x.m17067i(j9) == C10548x.m17067i(j8) && C10548x.m17066h(j9) == C10548x.m17066h(j8) && C10548x.m17064f(j9) == C10548x.m17064f(j8)) {
                return;
            }
            this.f48493d = false;
            this.f48494e = C10548x.f44721i;
        }
    }

    /* renamed from: g */
    public final void m18649g(AbstractC11414D abstractC11414D) {
        if (!(abstractC11414D instanceof C11430i)) {
            if (abstractC11414D instanceof C11425d) {
                C11425d c11425d = (C11425d) abstractC11414D;
                if (c11425d.f48493d && this.f48493d) {
                    m18648f(c11425d.f48494e);
                    return;
                } else {
                    this.f48493d = false;
                    this.f48494e = C10548x.f44721i;
                    return;
                }
            }
            return;
        }
        C11430i c11430i = (C11430i) abstractC11414D;
        AbstractC10543s abstractC10543s = c11430i.f48545b;
        if (this.f48493d && abstractC10543s != null) {
            if (abstractC10543s instanceof C10525d0) {
                m18648f(((C10525d0) abstractC10543s).f44680a);
            } else {
                this.f48493d = false;
                this.f48494e = C10548x.f44721i;
            }
        }
        AbstractC10543s abstractC10543s2 = c11430i.f48550g;
        if (this.f48493d && abstractC10543s2 != null) {
            if (abstractC10543s2 instanceof C10525d0) {
                m18648f(((C10525d0) abstractC10543s2).f44680a);
            } else {
                this.f48493d = false;
                this.f48494e = C10548x.f44721i;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.f48500k);
        ArrayList arrayList = this.f48492c;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            AbstractC11414D abstractC11414D = (AbstractC11414D) arrayList.get(i8);
            sb.append("\t");
            sb.append(abstractC11414D.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}

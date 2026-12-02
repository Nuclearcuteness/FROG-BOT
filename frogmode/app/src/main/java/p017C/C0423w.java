package p017C;

import java.util.List;
import java.util.Map;
import p035E.C0647D;
import p044F0.InterfaceC0998K;
import p050F6.AbstractC1147p;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5042c;
import p244c1.InterfaceC6447b;
import p340m7.C10207e;
import p432y.EnumC11999d0;

/* renamed from: C.w */
/* loaded from: classes.dex */
public final class C0423w implements InterfaceC0998K {

    /* renamed from: a */
    public final C0424x f1478a;

    /* renamed from: b */
    public int f1479b;

    /* renamed from: c */
    public boolean f1480c;

    /* renamed from: d */
    public float f1481d;

    /* renamed from: e */
    public final float f1482e;

    /* renamed from: f */
    public final boolean f1483f;

    /* renamed from: g */
    public final C10207e f1484g;

    /* renamed from: h */
    public final InterfaceC6447b f1485h;

    /* renamed from: i */
    public final long f1486i;

    /* renamed from: j */
    public final Object f1487j;

    /* renamed from: k */
    public final int f1488k;

    /* renamed from: l */
    public final int f1489l;

    /* renamed from: m */
    public final int f1490m;

    /* renamed from: n */
    public final EnumC11999d0 f1491n;

    /* renamed from: o */
    public final int f1492o;

    /* renamed from: p */
    public final int f1493p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC0998K f1494q;

    public C0423w(C0424x c0424x, int i8, boolean z8, float f8, InterfaceC0998K interfaceC0998K, float f9, boolean z9, C10207e c10207e, InterfaceC6447b interfaceC6447b, long j8, List list, int i9, int i10, int i11, EnumC11999d0 enumC11999d0, int i12, int i13) {
        this.f1478a = c0424x;
        this.f1479b = i8;
        this.f1480c = z8;
        this.f1481d = f8;
        this.f1482e = f9;
        this.f1483f = z9;
        this.f1484g = c10207e;
        this.f1485h = interfaceC6447b;
        this.f1486i = j8;
        this.f1487j = list;
        this.f1488k = i9;
        this.f1489l = i10;
        this.f1490m = i11;
        this.f1491n = enumC11999d0;
        this.f1492o = i12;
        this.f1493p = i13;
        this.f1494q = interfaceC0998K;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* renamed from: a */
    public final boolean m997a(int i8, boolean z8) {
        C0424x c0424x;
        int i9;
        boolean z9;
        if (!this.f1483f) {
            ?? r22 = this.f1487j;
            if (!r22.isEmpty() && (c0424x = this.f1478a) != null && (i9 = this.f1479b - i8) >= 0 && i9 < c0424x.f1512r) {
                C0424x c0424x2 = (C0424x) AbstractC1147p.m2299K0(r22);
                C0424x c0424x3 = (C0424x) AbstractC1147p.m2307S0(r22);
                if (!c0424x2.f1514t && !c0424x3.f1514t) {
                    int i10 = this.f1489l;
                    int i11 = this.f1488k;
                    if (i8 >= 0 ? Math.min(i11 - c0424x2.f1510p, i10 - c0424x3.f1510p) > i8 : Math.min((c0424x2.f1510p + c0424x2.f1512r) - i11, (c0424x3.f1510p + c0424x3.f1512r) - i10) > (-i8)) {
                        this.f1479b -= i8;
                        int size = r22.size();
                        for (int i12 = 0; i12 < size; i12++) {
                            C0424x c0424x4 = (C0424x) r22.get(i12);
                            if (!c0424x4.f1514t) {
                                c0424x4.f1510p += i8;
                                int[] iArr = c0424x4.f1518x;
                                int length = iArr.length;
                                int i13 = 0;
                                while (true) {
                                    z9 = c0424x4.f1497c;
                                    if (i13 >= length) {
                                        break;
                                    }
                                    if ((z9 && i13 % 2 == 1) || (!z9 && i13 % 2 == 0)) {
                                        iArr[i13] = iArr[i13] + i8;
                                    }
                                    i13++;
                                }
                                if (z8) {
                                    int size2 = c0424x4.f1496b.size();
                                    for (int i14 = 0; i14 < size2; i14++) {
                                        C0647D m10233a = c0424x4.f1508n.m10233a(i14, c0424x4.f1506l);
                                        if (m10233a != null) {
                                            long j8 = m10233a.f2301j;
                                            m10233a.f2301j = AbstractC3489c.m6465j(z9 ? (int) (j8 >> 32) : ((int) (j8 >> 32)) + i8, z9 ? ((int) (j8 & 4294967295L)) + i8 : (int) (j8 & 4294967295L));
                                        }
                                    }
                                }
                            }
                        }
                        this.f1481d = i8;
                        if (!this.f1480c && i8 > 0) {
                            this.f1480c = true;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: d */
    public final int mo969d() {
        return this.f1494q.mo969d();
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: k */
    public final int mo970k() {
        return this.f1494q.mo970k();
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: l */
    public final Map mo971l() {
        return this.f1494q.mo971l();
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: m */
    public final void mo972m() {
        this.f1494q.mo972m();
    }

    @Override // p044F0.InterfaceC0998K
    /* renamed from: n */
    public final InterfaceC5042c mo973n() {
        return this.f1494q.mo973n();
    }
}

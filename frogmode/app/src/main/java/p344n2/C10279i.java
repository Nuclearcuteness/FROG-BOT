package p344n2;

import android.net.Uri;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p003A2.C0059b;
import p011B2.InterfaceC0329m;
import p029D2.InterfaceC0583x;
import p172U1.C4708q0;
import p172U1.C4711s;
import p189W0.C5179E;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5619b;
import p225a2.C5889m;
import p225a2.InterfaceC5874I;
import p225a2.InterfaceC5883g;
import p225a2.InterfaceC5884h;
import p241b7.AbstractC6437i;
import p288h2.C7557r;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p361p2.AbstractC10569j;
import p361p2.C10562c;
import p361p2.C10566g;
import p361p2.C10568i;
import p361p2.C10571l;

/* renamed from: n2.i */
/* loaded from: classes3.dex */
public final class C10279i {

    /* renamed from: a */
    public final C10273c f43775a;

    /* renamed from: b */
    public final InterfaceC5884h f43776b;

    /* renamed from: c */
    public final InterfaceC5884h f43777c;

    /* renamed from: d */
    public final C5179E f43778d;

    /* renamed from: e */
    public final Uri[] f43779e;

    /* renamed from: f */
    public final C4711s[] f43780f;

    /* renamed from: g */
    public final C10562c f43781g;

    /* renamed from: h */
    public final C4708q0 f43782h;

    /* renamed from: i */
    public final List f43783i;

    /* renamed from: k */
    public final C7557r f43785k;

    /* renamed from: l */
    public boolean f43786l;

    /* renamed from: n */
    public C0059b f43788n;

    /* renamed from: o */
    public Uri f43789o;

    /* renamed from: p */
    public Uri f43790p;

    /* renamed from: q */
    public boolean f43791q;

    /* renamed from: r */
    public InterfaceC0583x f43792r;

    /* renamed from: j */
    public final C5179E f43784j = new C5179E(24);

    /* renamed from: m */
    public byte[] f43787m = AbstractC5617G.f22446b;

    /* renamed from: s */
    public long f43793s = -9223372036854775807L;

    public C10279i(C10273c c10273c, C10562c c10562c, Uri[] uriArr, C4711s[] c4711sArr, C5179E c5179e, InterfaceC5874I interfaceC5874I, C5179E c5179e2, List list, C7557r c7557r) {
        this.f43775a = c10273c;
        this.f43781g = c10562c;
        this.f43779e = uriArr;
        this.f43780f = c4711sArr;
        this.f43778d = c5179e2;
        this.f43783i = list;
        this.f43785k = c7557r;
        InterfaceC5884h mo254d = ((InterfaceC5883g) c5179e.f20878n).mo254d();
        this.f43776b = mo254d;
        if (interfaceC5874I != null) {
            mo254d.mo345s(interfaceC5874I);
        }
        this.f43777c = ((InterfaceC5883g) c5179e.f20878n).mo254d();
        this.f43782h = new C4708q0("", c4711sArr);
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < uriArr.length; i8++) {
            if ((c4711sArr[i8].f18556f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i8));
            }
        }
        C4708q0 c4708q0 = this.f43782h;
        int[] m11026P = AbstractC6437i.m11026P(arrayList);
        C10277g c10277g = new C10277g(c4708q0, m11026P);
        c10277g.f43770g = c10277g.mo142i(c4708q0.f18452d[m11026P[0]]);
        this.f43792r = c10277g;
    }

    /* renamed from: d */
    public static C10278h m16384d(C10571l c10571l, long j8, int i8) {
        int i9 = (int) (j8 - c10571l.f44832k);
        AbstractC8318Q abstractC8318Q = c10571l.f44839r;
        int size = abstractC8318Q.size();
        AbstractC8318Q abstractC8318Q2 = c10571l.f44840s;
        if (i9 == size) {
            if (i8 == -1) {
                i8 = 0;
            }
            if (i8 < abstractC8318Q2.size()) {
                return new C10278h((AbstractC10569j) abstractC8318Q2.get(i8), j8, i8);
            }
            return null;
        }
        C10568i c10568i = (C10568i) abstractC8318Q.get(i9);
        if (i8 == -1) {
            return new C10278h(c10568i, j8, -1);
        }
        if (i8 < c10568i.f44808y.size()) {
            return new C10278h((AbstractC10569j) c10568i.f44808y.get(i8), j8, i8);
        }
        int i10 = i9 + 1;
        if (i10 < abstractC8318Q.size()) {
            return new C10278h((AbstractC10569j) abstractC8318Q.get(i10), j8 + 1, -1);
        }
        if (abstractC8318Q2.isEmpty()) {
            return null;
        }
        return new C10278h((AbstractC10569j) abstractC8318Q2.get(0), j8 + 1, 0);
    }

    /* renamed from: a */
    public final InterfaceC0329m[] m16385a(C10280j c10280j, long j8) {
        int i8;
        List list;
        C10279i c10279i = this;
        C10280j c10280j2 = c10280j;
        int m7802b = c10280j2 == null ? -1 : c10279i.f43782h.m7802b(c10280j2.f1037p);
        int length = c10279i.f43792r.length();
        InterfaceC0329m[] interfaceC0329mArr = new InterfaceC0329m[length];
        boolean z8 = false;
        int i9 = 0;
        while (i9 < length) {
            int mo140g = c10279i.f43792r.mo140g(i9);
            Uri uri = c10279i.f43779e[mo140g];
            C10562c c10562c = c10279i.f43781g;
            if (c10562c.m17084c(uri)) {
                C10571l m17082a = c10562c.m17082a(z8, uri);
                m17082a.getClass();
                long j9 = m17082a.f44829h - c10562c.f44763z;
                Pair m16387c = c10279i.m16387c(c10280j2, mo140g != m7802b, m17082a, j9, j8);
                long longValue = ((Long) m16387c.first).longValue();
                int intValue = ((Integer) m16387c.second).intValue();
                i8 = i9;
                int i10 = (int) (longValue - m17082a.f44832k);
                if (i10 >= 0) {
                    AbstractC8318Q abstractC8318Q = m17082a.f44839r;
                    if (abstractC8318Q.size() >= i10) {
                        ArrayList arrayList = new ArrayList();
                        if (i10 < abstractC8318Q.size()) {
                            if (intValue != -1) {
                                C10568i c10568i = (C10568i) abstractC8318Q.get(i10);
                                if (intValue == 0) {
                                    arrayList.add(c10568i);
                                } else if (intValue < c10568i.f44808y.size()) {
                                    AbstractC8318Q abstractC8318Q2 = c10568i.f44808y;
                                    arrayList.addAll(abstractC8318Q2.subList(intValue, abstractC8318Q2.size()));
                                }
                                i10++;
                            }
                            arrayList.addAll(abstractC8318Q.subList(i10, abstractC8318Q.size()));
                            intValue = 0;
                        }
                        if (m17082a.f44835n != -9223372036854775807L) {
                            if (intValue == -1) {
                                intValue = 0;
                            }
                            AbstractC8318Q abstractC8318Q3 = m17082a.f44840s;
                            if (intValue < abstractC8318Q3.size()) {
                                arrayList.addAll(abstractC8318Q3.subList(intValue, abstractC8318Q3.size()));
                            }
                        }
                        list = Collections.unmodifiableList(arrayList);
                        interfaceC0329mArr[i8] = new C10276f(j9, list);
                    }
                }
                C8316O c8316o = AbstractC8318Q.f35904n;
                list = C8354n0.f35980q;
                interfaceC0329mArr[i8] = new C10276f(j9, list);
            } else {
                interfaceC0329mArr[i9] = InterfaceC0329m.f1084a;
                i8 = i9;
            }
            i9 = i8 + 1;
            c10279i = this;
            c10280j2 = c10280j;
            z8 = false;
        }
        return interfaceC0329mArr;
    }

    /* renamed from: b */
    public final int m16386b(C10280j c10280j) {
        if (c10280j.f43795A == -1) {
            return 1;
        }
        C10571l m17082a = this.f43781g.m17082a(false, this.f43779e[this.f43782h.m7802b(c10280j.f1037p)]);
        m17082a.getClass();
        int i8 = (int) (c10280j.f1083v - m17082a.f44832k);
        if (i8 < 0) {
            return 1;
        }
        AbstractC8318Q abstractC8318Q = m17082a.f44839r;
        AbstractC8318Q abstractC8318Q2 = i8 < abstractC8318Q.size() ? ((C10568i) abstractC8318Q.get(i8)).f44808y : m17082a.f44840s;
        int size = abstractC8318Q2.size();
        int i9 = c10280j.f43795A;
        if (i9 >= size) {
            return 2;
        }
        C10566g c10566g = (C10566g) abstractC8318Q2.get(i9);
        if (c10566g.f44803y) {
            return 0;
        }
        return Objects.equals(Uri.parse(AbstractC5619b.m9325E(m17082a.f44864a, c10566g.f44809m)), c10280j.f1035n.f23179a) ? 1 : 2;
    }

    /* renamed from: c */
    public final Pair m16387c(C10280j c10280j, boolean z8, C10571l c10571l, long j8, long j9) {
        boolean z9 = true;
        if (c10280j != null && !z8) {
            boolean z10 = c10280j.f43814T;
            long j10 = c10280j.f1083v;
            int i8 = c10280j.f43795A;
            if (!z10) {
                return new Pair(Long.valueOf(j10), Integer.valueOf(i8));
            }
            if (i8 == -1) {
                j10 = c10280j.mo837a();
            }
            return new Pair(Long.valueOf(j10), Integer.valueOf(i8 != -1 ? i8 + 1 : -1));
        }
        long j11 = c10571l.f44842u + j8;
        if (c10280j != null && !this.f43791q) {
            j9 = c10280j.f1040s;
        }
        boolean z11 = c10571l.f44836o;
        long j12 = c10571l.f44832k;
        AbstractC8318Q abstractC8318Q = c10571l.f44839r;
        if (!z11 && j9 >= j11) {
            return new Pair(Long.valueOf(j12 + abstractC8318Q.size()), -1);
        }
        long j13 = j9 - j8;
        Long valueOf = Long.valueOf(j13);
        int i9 = 0;
        if (this.f43781g.f44762y && c10280j != null) {
            z9 = false;
        }
        int m9286c = AbstractC5617G.m9286c(abstractC8318Q, valueOf, z9);
        long j14 = m9286c + j12;
        if (m9286c >= 0) {
            C10568i c10568i = (C10568i) abstractC8318Q.get(m9286c);
            long j15 = c10568i.f44813q + c10568i.f44811o;
            AbstractC8318Q abstractC8318Q2 = c10571l.f44840s;
            AbstractC8318Q abstractC8318Q3 = j13 < j15 ? c10568i.f44808y : abstractC8318Q2;
            while (true) {
                if (i9 >= abstractC8318Q3.size()) {
                    break;
                }
                C10566g c10566g = (C10566g) abstractC8318Q3.get(i9);
                if (j13 >= c10566g.f44813q + c10566g.f44811o) {
                    i9++;
                } else if (c10566g.f44802x) {
                    j14 += abstractC8318Q3 == abstractC8318Q2 ? 1L : 0L;
                    r1 = i9;
                }
            }
        }
        return new Pair(Long.valueOf(j14), Integer.valueOf(r1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public final C10275e m16388e(Uri uri, int i8, boolean z8) {
        if (uri == null) {
            return null;
        }
        C5179E c5179e = this.f43784j;
        byte[] bArr = (byte[]) ((C10274d) c5179e.f20878n).remove(uri);
        if (bArr != null) {
            return null;
        }
        C5889m c5889m = new C5889m(uri, 0L, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        C4711s c4711s = this.f43780f[i8];
        int mo147n = this.f43792r.mo147n();
        Object mo151r = this.f43792r.mo151r();
        byte[] bArr2 = this.f43787m;
        C10275e c10275e = new C10275e(this.f43777c, c5889m, 3, c4711s, mo147n, mo151r, -9223372036854775807L, -9223372036854775807L);
        if (bArr2 == null) {
            bArr2 = AbstractC5617G.f22446b;
        }
        c10275e.f43765v = bArr2;
        return c10275e;
    }
}

package p344n2;

import android.net.Uri;
import android.util.SparseArray;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import p003A2.C0031B0;
import p003A2.C0047P;
import p003A2.C0085o;
import p003A2.InterfaceC0036E;
import p003A2.InterfaceC0037F;
import p003A2.InterfaceC0088p0;
import p029D2.InterfaceC0583x;
import p037E2.C0723e;
import p037E2.C0727i;
import p037E2.C0734p;
import p058G5.AbstractC1302e;
import p101L5.C2967i;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4667S;
import p172U1.C4670V;
import p172U1.C4692i0;
import p172U1.C4708q0;
import p172U1.C4709r;
import p172U1.C4711s;
import p189W0.C5179E;
import p199X1.AbstractC5617G;
import p225a2.InterfaceC5874I;
import p241b7.AbstractC6437i;
import p270f2.RunnableC7125f0;
import p279g2.C7398A0;
import p279g2.C7414P;
import p279g2.C7415Q;
import p288h2.C7557r;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p320k5.C9091K6;
import p335m2.C10132m;
import p335m2.InterfaceC10135p;
import p349o.AbstractC10303E;
import p361p2.C10561b;
import p361p2.C10562c;
import p361p2.C10566g;
import p361p2.C10568i;
import p361p2.C10571l;
import p361p2.C10572m;
import p361p2.C10573n;
import p361p2.C10574o;
import p361p2.InterfaceC10579t;

/* renamed from: n2.k */
/* loaded from: classes3.dex */
public final class C10281k implements InterfaceC0037F, InterfaceC10579t {

    /* renamed from: A */
    public final C7557r f43823A;

    /* renamed from: B */
    public final C5179E f43824B = new C5179E(25, this);

    /* renamed from: C */
    public InterfaceC0036E f43825C;

    /* renamed from: D */
    public int f43826D;

    /* renamed from: E */
    public C0031B0 f43827E;

    /* renamed from: F */
    public C10287q[] f43828F;

    /* renamed from: G */
    public C10287q[] f43829G;

    /* renamed from: H */
    public int[][] f43830H;

    /* renamed from: I */
    public int f43831I;

    /* renamed from: J */
    public C0085o f43832J;

    /* renamed from: m */
    public final C10273c f43833m;

    /* renamed from: n */
    public final C10562c f43834n;

    /* renamed from: o */
    public final C5179E f43835o;

    /* renamed from: p */
    public final InterfaceC5874I f43836p;

    /* renamed from: q */
    public final InterfaceC10135p f43837q;

    /* renamed from: r */
    public final C10132m f43838r;

    /* renamed from: s */
    public final C2967i f43839s;

    /* renamed from: t */
    public final C0047P f43840t;

    /* renamed from: u */
    public final C0723e f43841u;

    /* renamed from: v */
    public final IdentityHashMap f43842v;

    /* renamed from: w */
    public final C5179E f43843w;

    /* renamed from: x */
    public final C2967i f43844x;

    /* renamed from: y */
    public final boolean f43845y;

    /* renamed from: z */
    public final int f43846z;

    public C10281k(C10273c c10273c, C10562c c10562c, C5179E c5179e, InterfaceC5874I interfaceC5874I, InterfaceC10135p interfaceC10135p, C10132m c10132m, C2967i c2967i, C0047P c0047p, C0723e c0723e, C2967i c2967i2, boolean z8, int i8, C7557r c7557r) {
        this.f43833m = c10273c;
        this.f43834n = c10562c;
        this.f43835o = c5179e;
        this.f43836p = interfaceC5874I;
        this.f43837q = interfaceC10135p;
        this.f43838r = c10132m;
        this.f43839s = c2967i;
        this.f43840t = c0047p;
        this.f43841u = c0723e;
        this.f43844x = c2967i2;
        this.f43845y = z8;
        this.f43846z = i8;
        this.f43823A = c7557r;
        c2967i2.getClass();
        C8316O c8316o = AbstractC8318Q.f35904n;
        C8354n0 c8354n0 = C8354n0.f35980q;
        this.f43832J = new C0085o(c8354n0, c8354n0);
        this.f43842v = new IdentityHashMap();
        this.f43843w = new C5179E(26);
        this.f43828F = new C10287q[0];
        this.f43829G = new C10287q[0];
        this.f43830H = new int[0][];
    }

    /* renamed from: i */
    public static C4711s m16394i(C4711s c4711s, C4711s c4711s2, boolean z8) {
        C4667S c4667s;
        int i8;
        String str;
        String str2;
        AbstractC8318Q abstractC8318Q;
        String str3;
        int i9;
        int i10;
        C8316O c8316o = AbstractC8318Q.f35904n;
        C8354n0 c8354n0 = C8354n0.f35980q;
        if (c4711s2 != null) {
            str2 = c4711s2.f18561k;
            c4667s = c4711s2.f18562l;
            i9 = c4711s2.f18540F;
            i8 = c4711s2.f18555e;
            i10 = c4711s2.f18556f;
            str = c4711s2.f18554d;
            str3 = c4711s2.f18552b;
            abstractC8318Q = c4711s2.f18553c;
        } else {
            String m9319y = AbstractC5617G.m9319y(1, c4711s.f18561k);
            c4667s = c4711s.f18562l;
            if (z8) {
                i9 = c4711s.f18540F;
                i8 = c4711s.f18555e;
                i10 = c4711s.f18556f;
                str = c4711s.f18554d;
                str3 = c4711s.f18552b;
                str2 = m9319y;
                abstractC8318Q = c4711s.f18553c;
            } else {
                i8 = 0;
                str = null;
                str2 = m9319y;
                abstractC8318Q = c8354n0;
                str3 = null;
                i9 = -1;
                i10 = 0;
            }
        }
        String m7730e = AbstractC4668T.m7730e(str2);
        int i11 = z8 ? c4711s.f18558h : -1;
        int i12 = z8 ? c4711s.f18559i : -1;
        C4709r c4709r = new C4709r();
        c4709r.f18468a = c4711s.f18551a;
        c4709r.f18469b = str3;
        c4709r.f18470c = AbstractC8318Q.m13922p(abstractC8318Q);
        c4709r.f18479l = AbstractC4668T.m7742q(c4711s.f18563m);
        c4709r.f18480m = AbstractC4668T.m7742q(m7730e);
        c4709r.f18477j = str2;
        c4709r.f18478k = c4667s;
        c4709r.f18475h = i11;
        c4709r.f18476i = i12;
        c4709r.f18458E = i9;
        c4709r.f18472e = i8;
        c4709r.f18473f = i10;
        c4709r.f18471d = str;
        return new C4711s(c4709r);
    }

    @Override // p361p2.InterfaceC10579t
    /* renamed from: a */
    public final void mo16395a() {
        long j8;
        for (C10287q c10287q : this.f43828F) {
            ArrayList arrayList = c10287q.f43923z;
            if (!arrayList.isEmpty()) {
                C10280j c10280j = (C10280j) AbstractC8367u.m13987p(arrayList);
                C10279i c10279i = c10287q.f43913p;
                int m16386b = c10279i.m16386b(c10280j);
                if (m16386b == 1) {
                    if (!c10280j.m16392g()) {
                        int i8 = c10280j.f43795A;
                        AbstractC3489c.m6426F(i8 != -1);
                        C10571l m17082a = c10279i.f43781g.m17082a(false, c10279i.f43779e[c10279i.f43782h.m7802b(c10280j.f1037p)]);
                        m17082a.getClass();
                        int i9 = (int) (c10280j.f1083v - m17082a.f44832k);
                        if (i9 < 0) {
                            j8 = 0;
                        } else {
                            AbstractC8318Q abstractC8318Q = m17082a.f44839r;
                            j8 = ((C10566g) (i9 < abstractC8318Q.size() ? ((C10568i) abstractC8318Q.get(i9)).f44808y : m17082a.f44840s).get(i8)).f44811o;
                        }
                        c10280j.f43817W = j8;
                    }
                } else if (m16386b == 0) {
                    c10287q.f43877D.post(new RunnableC7125f0(c10287q, 16, c10280j));
                } else if (m16386b == 2 && !c10287q.f43905f0) {
                    C0734p c0734p = c10287q.f43919v;
                    if (c0734p.m1597d()) {
                        c0734p.m1594a();
                    }
                }
            }
        }
        this.f43825C.mo161v(this);
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: b */
    public final long mo69b(long j8, C7398A0 c7398a0) {
        C10287q[] c10287qArr = this.f43829G;
        int length = c10287qArr.length;
        int i8 = 0;
        while (true) {
            if (i8 >= length) {
                break;
            }
            C10287q c10287q = c10287qArr[i8];
            if (c10287q.f43886M == 2) {
                C10279i c10279i = c10287q.f43913p;
                int mo148o = c10279i.f43792r.mo148o();
                Uri[] uriArr = c10279i.f43779e;
                int length2 = uriArr.length;
                C10562c c10562c = c10279i.f43781g;
                C10571l m17082a = (mo148o >= length2 || mo148o == -1) ? null : c10562c.m17082a(true, uriArr[c10279i.f43792r.mo144k()]);
                if (m17082a != null) {
                    AbstractC8318Q abstractC8318Q = m17082a.f44839r;
                    if (!abstractC8318Q.isEmpty()) {
                        long j9 = m17082a.f44829h - c10562c.f44763z;
                        long j10 = j8 - j9;
                        int m9286c = AbstractC5617G.m9286c(abstractC8318Q, Long.valueOf(j10), true);
                        long j11 = ((C10568i) abstractC8318Q.get(m9286c)).f44813q;
                        return c7398a0.m12776a(j10, j11, (!m17082a.f44866c || m9286c == abstractC8318Q.size() - 1) ? j11 : ((C10568i) abstractC8318Q.get(m9286c + 1)).f44813q) + j9;
                    }
                }
            } else {
                i8++;
            }
        }
        return j8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0086, code lost:
    
        if ((r8 == null ? p361p2.C10561b.m17076a(r8, r4) ^ r13 : false) == false) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0058 A[SYNTHETIC] */
    @Override // p361p2.InterfaceC10579t
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo16396c(Uri uri, C0047P c0047p, boolean z8) {
        boolean z9;
        long j8;
        int i8;
        boolean z10;
        int mo155v;
        boolean z11 = true;
        for (C10287q c10287q : this.f43828F) {
            C10279i c10279i = c10287q.f43913p;
            Uri[] uriArr = c10279i.f43779e;
            if (AbstractC5617G.m9304l(uriArr, uri)) {
                if (!z8) {
                    C0727i mo5260w = c10287q.f43918u.mo5260w(AbstractC1302e.m2735q(c10279i.f43792r), c0047p);
                    if (mo5260w != null && mo5260w.f2552a == 2) {
                        z9 = true;
                        j8 = mo5260w.f2553b;
                        i8 = 0;
                        while (true) {
                            if (i8 < uriArr.length) {
                                i8 = -1;
                                break;
                            }
                            if (uriArr[i8].equals(uri)) {
                                break;
                            }
                            i8++;
                        }
                        if (i8 != -1 && (mo155v = c10279i.f43792r.mo155v(i8)) != -1) {
                            c10279i.f43789o = uri;
                            if (j8 != -9223372036854775807L && c10279i.f43792r.mo149p(mo155v, j8)) {
                                C10561b c10561b = (C10561b) c10279i.f43781g.f44753p.get(uri);
                            }
                            z10 = false;
                        }
                        z10 = true;
                    }
                }
                z9 = true;
                j8 = -9223372036854775807L;
                i8 = 0;
                while (true) {
                    if (i8 < uriArr.length) {
                    }
                    i8++;
                }
                if (i8 != -1) {
                    c10279i.f43789o = uri;
                    if (j8 != -9223372036854775807L) {
                        C10561b c10561b2 = (C10561b) c10279i.f43781g.f44753p.get(uri);
                    }
                    z10 = false;
                }
                z10 = true;
            } else {
                z10 = true;
            }
            z11 &= z10;
        }
        this.f43825C.mo161v(this);
        return z11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a9, code lost:
    
        if (r5[r0] == 1) goto L37;
     */
    @Override // p003A2.InterfaceC0037F
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo70d(InterfaceC0036E interfaceC0036E, long j8) {
        boolean z8;
        List list;
        HashSet hashSet;
        int i8;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i9;
        HashSet hashSet2;
        int i10;
        int i11;
        boolean z9;
        boolean z10;
        boolean z11;
        Uri[] uriArr;
        int i12;
        int i13;
        this.f43825C = interfaceC0036E;
        C10562c c10562c = this.f43834n;
        c10562c.getClass();
        c10562c.f44754q.add(this);
        C10574o c10574o = c10562c.f44759v;
        c10574o.getClass();
        Map map = Collections.EMPTY_MAP;
        List list2 = c10574o.f44857e;
        boolean isEmpty = list2.isEmpty();
        this.f43826D = 0;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        C10273c c10273c = this.f43833m;
        boolean z12 = this.f43845y;
        List list3 = c10574o.f44858f;
        if (isEmpty) {
            z8 = z12;
            list = list3;
        } else {
            int size = list2.size();
            int[] iArr = new int[size];
            int i14 = 0;
            int i15 = 0;
            int i16 = 0;
            while (i14 < list2.size()) {
                C4711s c4711s = ((C10573n) list2.get(i14)).f44850b;
                if (c4711s.f18572v <= 0) {
                    String str = c4711s.f18561k;
                    if (AbstractC5617G.m9319y(2, str) != null) {
                        i13 = 2;
                        i12 = 1;
                    } else {
                        i12 = 1;
                        if (AbstractC5617G.m9319y(1, str) != null) {
                            iArr[i14] = 1;
                            i16++;
                        } else {
                            iArr[i14] = -1;
                        }
                        i14 += i12;
                    }
                } else {
                    i12 = 1;
                    i13 = 2;
                }
                iArr[i14] = i13;
                i15 += i12;
                i14 += i12;
            }
            if (i15 > 0) {
                i11 = i15;
                z10 = true;
                z11 = false;
                z9 = z12;
            } else if (i16 < size) {
                i11 = size - i16;
                z9 = z12;
                z10 = false;
                z11 = true;
            } else {
                i11 = size;
                z9 = z12;
                z10 = false;
                z11 = false;
            }
            Uri[] uriArr2 = new Uri[i11];
            C4711s[] c4711sArr = new C4711s[i11];
            int[] iArr2 = new int[i11];
            boolean z13 = z10;
            int i17 = 0;
            int i18 = 0;
            while (i17 < list2.size()) {
                if (z13) {
                    uriArr = uriArr2;
                    if (iArr[i17] != 2) {
                        i17++;
                        uriArr2 = uriArr;
                    }
                } else {
                    uriArr = uriArr2;
                }
                if (!z11) {
                }
                C10573n c10573n = (C10573n) list2.get(i17);
                uriArr[i18] = c10573n.f44849a;
                c4711sArr[i18] = c10573n.f44850b;
                iArr2[i18] = i17;
                i18++;
                i17++;
                uriArr2 = uriArr;
            }
            Uri[] uriArr3 = uriArr2;
            String str2 = c4711sArr[0].f18561k;
            int m9318x = AbstractC5617G.m9318x(2, str2);
            int m9318x2 = AbstractC5617G.m9318x(1, str2);
            boolean z14 = (m9318x2 == 1 || (m9318x2 == 0 && list3.isEmpty())) && m9318x <= 1 && m9318x2 + m9318x > 0;
            int i19 = (z13 || m9318x2 <= 0) ? 0 : 1;
            z8 = z9;
            list = list3;
            C10287q m16397e = m16397e("main", i19, uriArr3, c4711sArr, c10574o.f44860h, c10574o.f44861i, map, j8);
            arrayList3.add(m16397e);
            arrayList4.add(iArr2);
            if (z8 && z14) {
                ArrayList arrayList5 = new ArrayList();
                C4711s c4711s2 = c10574o.f44860h;
                if (m9318x > 0) {
                    C4711s[] c4711sArr2 = new C4711s[i11];
                    int i20 = 0;
                    while (i20 < i11) {
                        C4711s c4711s3 = c4711sArr[i20];
                        String m9319y = AbstractC5617G.m9319y(2, c4711s3.f18561k);
                        String m7730e = AbstractC4668T.m7730e(m9319y);
                        C4709r c4709r = new C4709r();
                        c4709r.f18468a = c4711s3.f18551a;
                        c4709r.f18469b = c4711s3.f18552b;
                        c4709r.f18470c = AbstractC8318Q.m13922p(c4711s3.f18553c);
                        c4709r.f18479l = AbstractC4668T.m7742q(c4711s3.f18563m);
                        c4709r.f18480m = AbstractC4668T.m7742q(m7730e);
                        c4709r.f18477j = m9319y;
                        c4709r.f18478k = c4711s3.f18562l;
                        c4709r.f18475h = c4711s3.f18558h;
                        c4709r.f18476i = c4711s3.f18559i;
                        c4709r.f18487t = c4711s3.f18571u;
                        c4709r.f18488u = c4711s3.f18572v;
                        c4709r.f18491x = c4711s3.f18575y;
                        c4709r.f18472e = c4711s3.f18555e;
                        c4709r.f18473f = c4711s3.f18556f;
                        c4711sArr2[i20] = new C4711s(c4709r);
                        i20++;
                        c4711sArr = c4711sArr;
                    }
                    C4711s[] c4711sArr3 = c4711sArr;
                    arrayList5.add(new C4708q0("main", c4711sArr2));
                    if (m9318x2 > 0 && (c4711s2 != null || list.isEmpty())) {
                        arrayList5.add(new C4708q0("main:audio", m16394i(c4711sArr3[0], c4711s2, false)));
                    }
                    List list4 = c10574o.f44861i;
                    if (list4 != null) {
                        for (int i21 = 0; i21 < list4.size(); i21++) {
                            arrayList5.add(new C4708q0(AbstractC10303E.m16467u(i21, "main:cc:"), c10273c.m16383b((C4711s) list4.get(i21))));
                        }
                    }
                } else {
                    C4711s[] c4711sArr4 = new C4711s[i11];
                    for (int i22 = 0; i22 < i11; i22++) {
                        c4711sArr4[i22] = m16394i(c4711sArr[i22], c4711s2, true);
                    }
                    arrayList5.add(new C4708q0("main", c4711sArr4));
                }
                C4709r c4709r2 = new C4709r();
                c4709r2.f18468a = "ID3";
                c4709r2.f18480m = AbstractC4668T.m7742q("application/id3");
                C4708q0 c4708q0 = new C4708q0("main:id3", new C4711s(c4709r2));
                arrayList5.add(c4708q0);
                m16397e.m16410H((C4708q0[]) arrayList5.toArray(new C4708q0[0]), arrayList5.indexOf(c4708q0));
            }
        }
        ArrayList arrayList6 = new ArrayList(list.size());
        ArrayList arrayList7 = new ArrayList(list.size());
        ArrayList arrayList8 = new ArrayList(list.size());
        HashSet hashSet3 = new HashSet();
        int i23 = 0;
        while (i23 < list.size()) {
            List list5 = list;
            String str3 = ((C10572m) list5.get(i23)).f44848d;
            if (hashSet3.add(str3)) {
                arrayList6.clear();
                arrayList7.clear();
                arrayList8.clear();
                int i24 = 0;
                boolean z15 = true;
                while (i24 < list5.size()) {
                    if (str3.equals(((C10572m) list5.get(i24)).f44848d)) {
                        C10572m c10572m = (C10572m) list5.get(i24);
                        arrayList8.add(Integer.valueOf(i24));
                        arrayList6.add(c10572m.f44845a);
                        C4711s c4711s4 = c10572m.f44846b;
                        arrayList7.add(c4711s4);
                        i10 = 1;
                        z15 &= AbstractC5617G.m9318x(1, c4711s4.f18561k) == 1;
                    } else {
                        i10 = 1;
                    }
                    i24 += i10;
                }
                String concat = "audio:".concat(str3);
                String str4 = AbstractC5617G.f22445a;
                list = list5;
                arrayList2 = arrayList8;
                i9 = i23;
                hashSet2 = hashSet3;
                C10287q m16397e2 = m16397e(concat, 1, (Uri[]) arrayList6.toArray(new Uri[0]), (C4711s[]) arrayList7.toArray(new C4711s[0]), null, Collections.EMPTY_LIST, map, j8);
                arrayList4.add(AbstractC6437i.m11026P(arrayList2));
                arrayList3.add(m16397e2);
                if (z8 && z15) {
                    m16397e2.m16410H(new C4708q0[]{new C4708q0(concat, (C4711s[]) arrayList7.toArray(new C4711s[0]))}, new int[0]);
                }
            } else {
                arrayList2 = arrayList8;
                hashSet2 = hashSet3;
                i9 = i23;
                list = list5;
            }
            i23 = i9 + 1;
            arrayList8 = arrayList2;
            hashSet3 = hashSet2;
        }
        this.f43831I = arrayList3.size();
        List list6 = c10574o.f44859g;
        ArrayList arrayList9 = new ArrayList(list6.size());
        ArrayList arrayList10 = new ArrayList(list6.size());
        ArrayList arrayList11 = new ArrayList(list6.size());
        HashSet hashSet4 = new HashSet();
        int i25 = 0;
        while (i25 < list6.size()) {
            String str5 = ((C10572m) list6.get(i25)).f44848d;
            if (hashSet4.add(str5)) {
                arrayList9.clear();
                arrayList10.clear();
                arrayList11.clear();
                for (int i26 = 0; i26 < list6.size(); i26++) {
                    if (str5.equals(((C10572m) list6.get(i26)).f44848d)) {
                        C10572m c10572m2 = (C10572m) list6.get(i26);
                        arrayList11.add(Integer.valueOf(i26));
                        arrayList9.add(c10572m2.f44845a);
                        arrayList10.add(c10572m2.f44846b);
                    }
                }
                String concat2 = "subtitle:".concat(str5);
                C4711s[] c4711sArr5 = (C4711s[]) arrayList10.toArray(new C4711s[0]);
                String str6 = AbstractC5617G.f22445a;
                Uri[] uriArr4 = (Uri[]) arrayList9.toArray(new Uri[0]);
                C8316O c8316o = AbstractC8318Q.f35904n;
                hashSet = hashSet4;
                i8 = i25;
                arrayList = arrayList11;
                C10287q m16397e3 = m16397e(concat2, 3, uriArr4, c4711sArr5, null, C8354n0.f35980q, map, j8);
                arrayList4.add(AbstractC6437i.m11026P(arrayList));
                arrayList3.add(m16397e3);
                int length = c4711sArr5.length;
                C4711s[] c4711sArr6 = new C4711s[length];
                for (int i27 = 0; i27 < length; i27++) {
                    c4711sArr6[i27] = c10273c.m16383b(c4711sArr5[i27]);
                }
                m16397e3.m16410H(new C4708q0[]{new C4708q0(concat2, c4711sArr6)}, new int[0]);
            } else {
                arrayList = arrayList11;
                hashSet = hashSet4;
                i8 = i25;
            }
            i25 = i8 + 1;
            arrayList11 = arrayList;
            hashSet4 = hashSet;
        }
        this.f43828F = (C10287q[]) arrayList3.toArray(new C10287q[0]);
        this.f43830H = (int[][]) arrayList4.toArray(new int[0][]);
        this.f43826D = this.f43828F.length;
        for (int i28 = 0; i28 < this.f43831I; i28++) {
            this.f43828F[i28].f43913p.f43786l = true;
        }
        for (C10287q c10287q : this.f43828F) {
            if (!c10287q.f43889P) {
                C7414P c7414p = new C7414P();
                c7414p.f30482a = c10287q.f43901b0;
                c10287q.mo157j(new C7415Q(c7414p));
            }
        }
        this.f43829G = this.f43828F;
    }

    /* renamed from: e */
    public final C10287q m16397e(String str, int i8, Uri[] uriArr, C4711s[] c4711sArr, C4711s c4711s, List list, Map map, long j8) {
        C10279i c10279i = new C10279i(this.f43833m, this.f43834n, uriArr, c4711sArr, this.f43835o, this.f43836p, this.f43843w, list, this.f43823A);
        C0047P c0047p = this.f43840t;
        return new C10287q(str, i8, this.f43824B, c10279i, map, this.f43841u, j8, c4711s, this.f43837q, this.f43838r, this.f43839s, c0047p, this.f43846z);
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: f */
    public final boolean mo156f() {
        return this.f43832J.mo156f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:174:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0281  */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r8v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // p003A2.InterfaceC0037F
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo71g(InterfaceC0583x[] interfaceC0583xArr, boolean[] zArr, InterfaceC0088p0[] interfaceC0088p0Arr, boolean[] zArr2, long j8) {
        IdentityHashMap identityHashMap;
        InterfaceC0088p0[] interfaceC0088p0Arr2;
        C10562c c10562c;
        int[] iArr;
        Uri[] uriArr;
        int[] iArr2;
        int i8;
        int i9;
        InterfaceC0088p0[] interfaceC0088p0Arr3;
        int i10;
        C10279i c10279i;
        C10287q[] c10287qArr;
        C10287q c10287q;
        boolean z8;
        boolean z9;
        boolean z10;
        int i11;
        ?? r9;
        int i12;
        int i13;
        int i14;
        int[] iArr3 = new int[interfaceC0583xArr.length];
        int[] iArr4 = new int[interfaceC0583xArr.length];
        int i15 = 0;
        while (true) {
            int length = interfaceC0583xArr.length;
            identityHashMap = this.f43842v;
            if (i15 >= length) {
                break;
            }
            InterfaceC0088p0 interfaceC0088p0 = interfaceC0088p0Arr[i15];
            iArr3[i15] = interfaceC0088p0 == null ? -1 : ((Integer) identityHashMap.get(interfaceC0088p0)).intValue();
            iArr4[i15] = -1;
            InterfaceC0583x interfaceC0583x = interfaceC0583xArr[i15];
            if (interfaceC0583x != null) {
                C4708q0 mo145l = interfaceC0583x.mo145l();
                int i16 = 0;
                while (true) {
                    C10287q[] c10287qArr2 = this.f43828F;
                    if (i16 < c10287qArr2.length) {
                        C10287q c10287q2 = c10287qArr2[i16];
                        c10287q2.m16413c();
                        if (c10287q2.f43894U.m44b(mo145l) != -1) {
                            iArr4[i15] = i16;
                            break;
                        }
                        i16++;
                    }
                }
            }
            i15++;
        }
        identityHashMap.clear();
        int length2 = interfaceC0583xArr.length;
        InterfaceC0088p0[] interfaceC0088p0Arr4 = new InterfaceC0088p0[length2];
        int length3 = interfaceC0583xArr.length;
        InterfaceC0088p0[] interfaceC0088p0Arr5 = new InterfaceC0088p0[length3];
        int length4 = interfaceC0583xArr.length;
        InterfaceC0583x[] interfaceC0583xArr2 = new InterfaceC0583x[length4];
        boolean z11 = false;
        C10287q[] c10287qArr3 = new C10287q[this.f43828F.length];
        int i17 = length3;
        int i18 = 0;
        int i19 = 0;
        boolean z12 = false;
        while (i18 < this.f43828F.length) {
            int i20 = length2;
            int i21 = 0;
            while (true) {
                interfaceC0088p0Arr2 = interfaceC0088p0Arr4;
                if (i21 >= interfaceC0583xArr.length) {
                    break;
                }
                interfaceC0088p0Arr5[i21] = iArr3[i21] == i18 ? interfaceC0088p0Arr[i21] : null;
                interfaceC0583xArr2[i21] = iArr4[i21] == i18 ? interfaceC0583xArr[i21] : null;
                i21++;
                interfaceC0088p0Arr4 = interfaceC0088p0Arr2;
            }
            C10287q c10287q3 = this.f43828F[i18];
            c10287q3.m16413c();
            int i22 = c10287q3.f43890Q;
            int i23 = i18;
            int i24 = 0;
            while (i24 < length4) {
                C10283m c10283m = (C10283m) interfaceC0088p0Arr5[i24];
                if (c10283m == null || (interfaceC0583xArr2[i24] != null && zArr[i24])) {
                    i13 = i24;
                    i14 = i22;
                } else {
                    i13 = i24;
                    c10287q3.f43890Q--;
                    i14 = i22;
                    if (c10283m.f43861o != -1) {
                        C10287q c10287q4 = c10283m.f43860n;
                        c10287q4.m16413c();
                        c10287q4.f43896W.getClass();
                        int i25 = c10287q4.f43896W[c10283m.f43859m];
                        AbstractC3489c.m6426F(c10287q4.f43899Z[i25]);
                        c10287q4.f43899Z[i25] = z11;
                        c10283m.f43861o = -1;
                    }
                    interfaceC0088p0Arr5[i13] = null;
                }
                i24 = i13 + 1;
                i22 = i14;
            }
            boolean z13 = true;
            boolean z14 = z12 || (!c10287q3.f43904e0 ? j8 == c10287q3.f43901b0 : i22 != 0);
            C10279i c10279i2 = c10287q3.f43913p;
            InterfaceC0583x interfaceC0583x2 = c10279i2.f43792r;
            boolean z15 = z14;
            ?? r27 = interfaceC0088p0Arr5;
            InterfaceC0583x[] interfaceC0583xArr3 = interfaceC0583xArr2;
            int i26 = 0;
            InterfaceC0583x interfaceC0583x3 = interfaceC0583x2;
            while (true) {
                c10562c = c10279i2.f43781g;
                iArr = iArr3;
                uriArr = c10279i2.f43779e;
                if (i26 >= length4) {
                    break;
                }
                int i27 = i26;
                InterfaceC0583x interfaceC0583x4 = interfaceC0583xArr3[i27];
                if (interfaceC0583x4 == null) {
                    i12 = length4;
                } else {
                    i12 = length4;
                    int m44b = c10287q3.f43894U.m44b(interfaceC0583x4.mo145l());
                    if (m44b == c10287q3.f43897X) {
                        C10561b c10561b = (C10561b) c10562c.f44753p.get(uriArr[c10279i2.f43792r.mo144k()]);
                        if (c10561b != null) {
                            c10561b.f44747w = false;
                        }
                        c10279i2.f43792r = interfaceC0583x4;
                        interfaceC0583x3 = interfaceC0583x4;
                    }
                    if (r27[i27] == 0) {
                        c10287q3.f43890Q++;
                        C10283m c10283m2 = new C10283m(c10287q3, m44b);
                        r27[i27] = c10283m2;
                        zArr2[i27] = z13;
                        if (c10287q3.f43896W != null) {
                            c10283m2.m16400a();
                            if (!z15) {
                                C10286p c10286p = c10287q3.f43881H[c10287q3.f43896W[m44b]];
                                z15 = (c10286p.m312t() == 0 || c10286p.m291H(j8, true)) ? false : true;
                            }
                        }
                    }
                }
                i26 = i27 + 1;
                iArr3 = iArr;
                length4 = i12;
                z13 = true;
            }
            int i28 = length4;
            int i29 = c10287q3.f43890Q;
            ArrayList arrayList = c10287q3.f43923z;
            if (i29 == 0) {
                C10561b c10561b2 = (C10561b) c10562c.f44753p.get(uriArr[c10279i2.f43792r.mo144k()]);
                if (c10561b2 != null) {
                    c10561b2.f44747w = false;
                }
                c10279i2.f43788n = null;
                c10287q3.f43892S = null;
                c10287q3.f43903d0 = true;
                arrayList.clear();
                C0734p c0734p = c10287q3.f43919v;
                if (c0734p.m1597d()) {
                    if (c10287q3.f43888O) {
                        for (C10286p c10286p2 : c10287q3.f43881H) {
                            c10286p2.m303k();
                        }
                    }
                    c0734p.m1594a();
                } else {
                    c10287q3.m16411I();
                }
                iArr2 = iArr4;
                i11 = i17;
                i9 = i20;
                interfaceC0088p0Arr3 = interfaceC0088p0Arr2;
                i10 = i23;
                c10279i = c10279i2;
                c10287qArr = c10287qArr3;
                c10287q = c10287q3;
            } else {
                if (arrayList.isEmpty() || Objects.equals(interfaceC0583x3, interfaceC0583x2)) {
                    iArr2 = iArr4;
                    i8 = i17;
                    i9 = i20;
                    interfaceC0088p0Arr3 = interfaceC0088p0Arr2;
                    i10 = i23;
                    c10279i = c10279i2;
                    c10287qArr = c10287qArr3;
                    c10287q = c10287q3;
                } else {
                    if (c10287q3.f43904e0) {
                        iArr2 = iArr4;
                        i8 = i17;
                        i9 = i20;
                        interfaceC0088p0Arr3 = interfaceC0088p0Arr2;
                        i10 = i23;
                        c10279i = c10279i2;
                        c10287qArr = c10287qArr3;
                        c10287q = c10287q3;
                    } else {
                        long j9 = j8 < 0 ? -j8 : 0L;
                        C10280j m16406C = c10287q3.m16406C();
                        InterfaceC0583x interfaceC0583x5 = interfaceC0583x3;
                        iArr2 = iArr4;
                        i8 = i17;
                        i9 = i20;
                        interfaceC0088p0Arr3 = interfaceC0088p0Arr2;
                        i10 = i23;
                        c10279i = c10279i2;
                        c10287qArr = c10287qArr3;
                        c10287q = c10287q3;
                        interfaceC0583x5.mo143j(j8, j9, -9223372036854775807L, c10287q3.f43874A, c10279i2.m16385a(m16406C, j8));
                        z8 = interfaceC0583x5.mo144k() == c10279i.f43782h.m7802b(m16406C.f1037p) ? true : true;
                    }
                    z8 = true;
                    c10287q.f43903d0 = true;
                    z9 = true;
                    z10 = true;
                    if (z10) {
                        i11 = i8;
                    } else {
                        c10287q.m16412J(j8, z9);
                        i11 = i8;
                        int i30 = 0;
                        while (i30 < i11) {
                            if (r27[i30] != 0) {
                                zArr2[i30] = z8;
                            }
                            i30++;
                            z8 = true;
                        }
                    }
                    z15 = z10;
                }
                z9 = z12;
                z10 = z15;
                if (z10) {
                }
                z15 = z10;
            }
            ArrayList arrayList2 = c10287q.f43878E;
            arrayList2.clear();
            for (int i31 = 0; i31 < i11; i31++) {
                ?? r8 = r27[i31];
                if (r8 != 0) {
                    arrayList2.add((C10283m) r8);
                }
            }
            c10287q.f43904e0 = true;
            int i32 = 0;
            boolean z16 = false;
            while (i32 < interfaceC0583xArr.length) {
                ?? r82 = r27[i32];
                int i33 = i10;
                if (iArr2[i32] == i33) {
                    r82.getClass();
                    r9 = interfaceC0088p0Arr3;
                    r9[i32] = r82;
                    identityHashMap.put(r82, Integer.valueOf(i33));
                    z16 = true;
                } else {
                    r9 = interfaceC0088p0Arr3;
                    if (iArr[i32] == i33) {
                        AbstractC3489c.m6426F(r82 == 0);
                    }
                }
                i32++;
                interfaceC0088p0Arr3 = r9;
                i10 = i33;
            }
            InterfaceC0088p0[] interfaceC0088p0Arr6 = interfaceC0088p0Arr3;
            int i34 = i10;
            int i35 = i19;
            if (z16) {
                c10287qArr[i35] = c10287q;
                i19 = i35 + 1;
                if (i35 == 0) {
                    c10279i.f43786l = true;
                    if (!z15) {
                        C10287q[] c10287qArr4 = this.f43829G;
                        if (c10287qArr4.length != 0 && c10287q == c10287qArr4[0]) {
                        }
                    }
                    ((SparseArray) this.f43843w.f20878n).clear();
                    z12 = true;
                } else {
                    c10279i.f43786l = i34 < this.f43831I;
                }
            }
            i18 = i34 + 1;
            c10287qArr3 = c10287qArr;
            iArr4 = iArr2;
            interfaceC0583xArr2 = interfaceC0583xArr3;
            iArr3 = iArr;
            length4 = i28;
            length2 = i9;
            z11 = false;
            i17 = i11;
            interfaceC0088p0Arr4 = interfaceC0088p0Arr6;
            interfaceC0088p0Arr5 = r27;
        }
        System.arraycopy(interfaceC0088p0Arr4, 0, interfaceC0088p0Arr, 0, length2);
        C10287q[] c10287qArr5 = (C10287q[]) AbstractC5617G.m9279X(i19, c10287qArr3);
        this.f43829G = c10287qArr5;
        C8354n0 m13923q = AbstractC8318Q.m13923q(c10287qArr5);
        AbstractList m13974F = AbstractC8367u.m13974F(new C9091K6(4), m13923q);
        this.f43844x.getClass();
        this.f43832J = new C0085o(m13923q, m13974F);
        return j8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [int] */
    @Override // p003A2.InterfaceC0037F
    /* renamed from: h */
    public final List mo72h(ArrayList arrayList) {
        int[] iArr;
        C0031B0 c0031b0;
        int i8;
        int i9;
        boolean z8;
        C10281k c10281k = this;
        C10574o c10574o = c10281k.f43834n.f44759v;
        c10574o.getClass();
        List list = c10574o.f44857e;
        boolean isEmpty = list.isEmpty();
        boolean z9 = !isEmpty;
        if (isEmpty) {
            iArr = new int[0];
            c0031b0 = C0031B0.f56d;
            i8 = 0;
        } else {
            C10287q c10287q = c10281k.f43828F[0];
            iArr = c10281k.f43830H[0];
            c10287q.m16413c();
            c0031b0 = c10287q.f43894U;
            i8 = c10287q.f43897X;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        boolean z10 = false;
        boolean z11 = false;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            InterfaceC0583x interfaceC0583x = (InterfaceC0583x) obj;
            C4708q0 mo145l = interfaceC0583x.mo145l();
            int m44b = c0031b0.m44b(mo145l);
            if (m44b == -1) {
                ?? r12 = z9;
                while (true) {
                    C10287q[] c10287qArr = c10281k.f43828F;
                    i9 = i8;
                    if (r12 >= c10287qArr.length) {
                        z8 = z9;
                        break;
                    }
                    C10287q c10287q2 = c10287qArr[r12];
                    c10287q2.m16413c();
                    C0031B0 c0031b02 = c10287q2.f43894U;
                    int m44b2 = c0031b02.m44b(mo145l);
                    z8 = z9;
                    if (m44b2 != -1) {
                        int i11 = c0031b02.m43a(m44b2).f18451c == 1 ? 1 : 2;
                        int[] iArr2 = c10281k.f43830H[r12];
                        for (int i12 = 0; i12 < interfaceC0583x.length(); i12++) {
                            arrayList2.add(new C4692i0(0, i11, iArr2[interfaceC0583x.mo140g(i12)]));
                        }
                    } else {
                        c10281k = this;
                        i8 = i9;
                        z9 = z8;
                        r12++;
                    }
                }
            } else if (m44b == i8) {
                for (int i13 = 0; i13 < interfaceC0583x.length(); i13++) {
                    arrayList2.add(new C4692i0(0, 0, iArr[interfaceC0583x.mo140g(i13)]));
                }
                i9 = i8;
                z8 = z9;
                z11 = true;
            } else {
                i9 = i8;
                z8 = z9;
                z10 = true;
            }
            c10281k = this;
            i8 = i9;
            z9 = z8;
        }
        if (z10 && !z11) {
            int i14 = iArr[0];
            int i15 = ((C10573n) list.get(i14)).f44850b.f18560j;
            for (int i16 = 1; i16 < iArr.length; i16++) {
                int i17 = ((C10573n) list.get(iArr[i16])).f44850b.f18560j;
                if (i17 < i15) {
                    i14 = iArr[i16];
                    i15 = i17;
                }
            }
            arrayList2.add(new C4692i0(0, 0, i14));
        }
        return arrayList2;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: j */
    public final boolean mo157j(C7415Q c7415q) {
        if (this.f43827E != null) {
            return this.f43832J.mo157j(c7415q);
        }
        for (C10287q c10287q : this.f43828F) {
            if (!c10287q.f43889P) {
                C7414P c7414p = new C7414P();
                c7414p.f30482a = c10287q.f43901b0;
                c10287q.mo157j(new C7415Q(c7414p));
            }
        }
        return false;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: l */
    public final long mo158l() {
        return this.f43832J.mo158l();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: m */
    public final long mo73m() {
        return -9223372036854775807L;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: o */
    public final C0031B0 mo74o() {
        C0031B0 c0031b0 = this.f43827E;
        c0031b0.getClass();
        return c0031b0;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: p */
    public final long mo159p() {
        return this.f43832J.mo159p();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: r */
    public final void mo75r() {
        for (C10287q c10287q : this.f43828F) {
            c10287q.m16409G();
            if (c10287q.f43905f0 && !c10287q.f43889P) {
                throw C4670V.m7743a(null, "Loading finished before preparation is complete.");
            }
        }
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: s */
    public final void mo76s(long j8, boolean z8) {
        for (C10287q c10287q : this.f43829G) {
            if (c10287q.f43888O && !c10287q.m16407E()) {
                int length = c10287q.f43881H.length;
                for (int i8 = 0; i8 < length; i8++) {
                    c10287q.f43881H[i8].m302j(j8, z8, c10287q.f43899Z[i8]);
                }
            }
        }
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: t */
    public final long mo77t(long j8) {
        C10287q[] c10287qArr = this.f43829G;
        if (c10287qArr.length > 0) {
            boolean m16412J = c10287qArr[0].m16412J(j8, false);
            int i8 = 1;
            while (true) {
                C10287q[] c10287qArr2 = this.f43829G;
                if (i8 >= c10287qArr2.length) {
                    break;
                }
                c10287qArr2[i8].m16412J(j8, m16412J);
                i8++;
            }
            if (m16412J) {
                ((SparseArray) this.f43843w.f20878n).clear();
            }
        }
        return j8;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: u */
    public final void mo160u(long j8) {
        this.f43832J.mo160u(j8);
    }
}

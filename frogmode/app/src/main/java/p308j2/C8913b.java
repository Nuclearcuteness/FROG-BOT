package p308j2;

import android.util.Pair;
import android.util.SparseArray;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p003A2.C0031B0;
import p003A2.C0047P;
import p003A2.C0064d0;
import p003A2.C0085o;
import p003A2.C0086o0;
import p003A2.C0099v;
import p003A2.InterfaceC0036E;
import p003A2.InterfaceC0037F;
import p003A2.InterfaceC0088p0;
import p003A2.InterfaceC0090q0;
import p003A2.InterfaceC0092r0;
import p011B2.AbstractC0317a;
import p011B2.C0320d;
import p011B2.C0323g;
import p011B2.C0324h;
import p029D2.InterfaceC0583x;
import p037E2.C0723e;
import p037E2.InterfaceC0735q;
import p101L5.C2967i;
import p129P.AbstractC3489c;
import p159S4.AbstractC4069E1;
import p172U1.AbstractC4668T;
import p172U1.C4692i0;
import p172U1.C4708q0;
import p172U1.C4709r;
import p172U1.C4711s;
import p188W.AbstractC5147m;
import p194W5.C5429g;
import p199X1.AbstractC5617G;
import p225a2.InterfaceC5874I;
import p225a2.InterfaceC5883g;
import p225a2.InterfaceC5884h;
import p241b7.AbstractC6437i;
import p279g2.C7398A0;
import p279g2.C7415Q;
import p288h2.C7546g;
import p288h2.C7557r;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p317k2.AbstractC8984m;
import p317k2.C8972a;
import p317k2.C8974c;
import p317k2.C8977f;
import p317k2.C8978g;
import p317k2.C8979h;
import p335m2.C10132m;
import p335m2.InterfaceC10135p;
import p349o.AbstractC10303E;

/* renamed from: j2.b */
/* loaded from: classes3.dex */
public final class C8913b implements InterfaceC0037F, InterfaceC0090q0 {

    /* renamed from: L */
    public static final Pattern f37268L = Pattern.compile("CC([1-4])=(.+)");

    /* renamed from: M */
    public static final Pattern f37269M = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");

    /* renamed from: A */
    public final C0047P f37270A;

    /* renamed from: B */
    public final C10132m f37271B;

    /* renamed from: C */
    public InterfaceC0036E f37272C;

    /* renamed from: F */
    public C0085o f37275F;

    /* renamed from: G */
    public C8974c f37276G;

    /* renamed from: H */
    public int f37277H;

    /* renamed from: I */
    public List f37278I;

    /* renamed from: K */
    public long f37280K;

    /* renamed from: m */
    public final int f37281m;

    /* renamed from: n */
    public final C0047P f37282n;

    /* renamed from: o */
    public final InterfaceC5874I f37283o;

    /* renamed from: p */
    public final InterfaceC10135p f37284p;

    /* renamed from: q */
    public final C2967i f37285q;

    /* renamed from: r */
    public final C0064d0 f37286r;

    /* renamed from: s */
    public final long f37287s;

    /* renamed from: t */
    public final InterfaceC0735q f37288t;

    /* renamed from: u */
    public final C0723e f37289u;

    /* renamed from: v */
    public final C0031B0 f37290v;

    /* renamed from: w */
    public final C8912a[] f37291w;

    /* renamed from: x */
    public final C2967i f37292x;

    /* renamed from: y */
    public final C8926o f37293y;

    /* renamed from: J */
    public boolean f37279J = true;

    /* renamed from: D */
    public C0324h[] f37273D = new C0324h[0];

    /* renamed from: E */
    public C8923l[] f37274E = new C8923l[0];

    /* renamed from: z */
    public final IdentityHashMap f37294z = new IdentityHashMap();

    public C8913b(int i8, C8974c c8974c, C0064d0 c0064d0, int i9, C0047P c0047p, InterfaceC5874I interfaceC5874I, InterfaceC10135p interfaceC10135p, C10132m c10132m, C2967i c2967i, C0047P c0047p2, long j8, InterfaceC0735q interfaceC0735q, C0723e c0723e, C2967i c2967i2, C8915d c8915d, C7557r c7557r) {
        int i10;
        int i11;
        int[][] iArr;
        boolean[] zArr;
        C4711s[][] c4711sArr;
        C4711s[] c4711sArr2;
        C8977f m14861c;
        Integer num;
        InterfaceC10135p interfaceC10135p2 = interfaceC10135p;
        this.f37281m = i8;
        this.f37276G = c8974c;
        this.f37286r = c0064d0;
        this.f37277H = i9;
        this.f37282n = c0047p;
        this.f37283o = interfaceC5874I;
        this.f37284p = interfaceC10135p2;
        this.f37271B = c10132m;
        this.f37285q = c2967i;
        this.f37270A = c0047p2;
        this.f37287s = j8;
        this.f37288t = interfaceC0735q;
        this.f37289u = c0723e;
        this.f37292x = c2967i2;
        this.f37293y = new C8926o(c8974c, c8915d, c0723e);
        c2967i2.getClass();
        C8316O c8316o = AbstractC8318Q.f35904n;
        C8354n0 c8354n0 = C8354n0.f35980q;
        this.f37275F = new C0085o(c8354n0, c8354n0);
        C8979h m15050b = c8974c.m15050b(i9);
        List list = m15050b.f37602d;
        this.f37278I = list;
        List list2 = m15050b.f37601c;
        int size = list2.size();
        HashMap hashMap = new HashMap(AbstractC8367u.m13975a(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i12 = 0; i12 < size; i12++) {
            hashMap.put(Long.valueOf(((C8972a) list2.get(i12)).f37557a), Integer.valueOf(i12));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i12));
            arrayList.add(arrayList2);
            sparseArray.put(i12, arrayList2);
        }
        int i13 = 0;
        while (i13 < size) {
            C8972a c8972a = (C8972a) list2.get(i13);
            C8977f m14861c2 = m14861c("http://dashif.org/guidelines/trickmode", c8972a.f37561e);
            List list3 = c8972a.f37562f;
            m14861c2 = m14861c2 == null ? m14861c("http://dashif.org/guidelines/trickmode", list3) : m14861c2;
            int intValue = (m14861c2 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(m14861c2.f37593b)))) == null || !m14860a(c8972a, (C8972a) list2.get(num.intValue()))) ? i13 : num.intValue();
            if (intValue == i13 && (m14861c = m14861c("urn:mpeg:dash:adaptation-set-switching:2016", list3)) != null) {
                String str = AbstractC5617G.f22445a;
                String[] split = m14861c.f37593b.split(",", -1);
                int length = split.length;
                int i14 = 0;
                while (i14 < length) {
                    Integer num2 = (Integer) hashMap.get(Long.valueOf(Long.parseLong(split[i14])));
                    int i15 = size;
                    if (num2 != null && m14860a(c8972a, (C8972a) list2.get(num2.intValue()))) {
                        intValue = Math.min(intValue, num2.intValue());
                    }
                    i14++;
                    size = i15;
                }
            }
            int i16 = size;
            if (intValue != i13) {
                List list4 = (List) sparseArray.get(i13);
                List list5 = (List) sparseArray.get(intValue);
                list5.addAll(list4);
                sparseArray.put(i13, list5);
                arrayList.remove(list4);
            }
            i13++;
            size = i16;
        }
        int size2 = arrayList.size();
        int[][] iArr2 = new int[size2][];
        for (int i17 = 0; i17 < size2; i17++) {
            int[] m11026P = AbstractC6437i.m11026P((Collection) arrayList.get(i17));
            iArr2[i17] = m11026P;
            Arrays.sort(m11026P);
        }
        boolean[] zArr2 = new boolean[size2];
        C4711s[][] c4711sArr3 = new C4711s[size2][];
        int i18 = 0;
        int i19 = 0;
        while (i18 < size2) {
            int[] iArr3 = iArr2[i18];
            int length2 = iArr3.length;
            int i20 = 0;
            while (true) {
                if (i20 >= length2) {
                    iArr = iArr2;
                    break;
                }
                List list6 = ((C8972a) list2.get(iArr3[i20])).f37559c;
                iArr = iArr2;
                for (int i21 = 0; i21 < list6.size(); i21++) {
                    if (!((AbstractC8984m) list6.get(i21)).f37618p.isEmpty()) {
                        zArr2[i18] = true;
                        i19++;
                        break;
                    }
                }
                i20++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr[i18];
            int length3 = iArr4.length;
            int i22 = 0;
            while (true) {
                if (i22 >= length3) {
                    zArr = zArr2;
                    c4711sArr = c4711sArr3;
                    c4711sArr2 = new C4711s[0];
                    break;
                }
                int i23 = iArr4[i22];
                C8972a c8972a2 = (C8972a) list2.get(i23);
                List list7 = ((C8972a) list2.get(i23)).f37560d;
                int[] iArr5 = iArr4;
                int i24 = 0;
                while (i24 < list7.size()) {
                    C8977f c8977f = (C8977f) list7.get(i24);
                    zArr = zArr2;
                    c4711sArr = c4711sArr3;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(c8977f.f37592a)) {
                        C4709r c4709r = new C4709r();
                        c4709r.f18480m = AbstractC4668T.m7742q("application/cea-608");
                        c4709r.f18468a = AbstractC4069E1.m7230p(c8972a2.f37557a, ":cea608", new StringBuilder());
                        c4711sArr2 = m14863n(c8977f, f37268L, new C4711s(c4709r));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(c8977f.f37592a)) {
                        C4709r c4709r2 = new C4709r();
                        c4709r2.f18480m = AbstractC4668T.m7742q("application/cea-708");
                        c4709r2.f18468a = AbstractC4069E1.m7230p(c8972a2.f37557a, ":cea708", new StringBuilder());
                        c4711sArr2 = m14863n(c8977f, f37269M, new C4711s(c4709r2));
                        break;
                    }
                    i24++;
                    c4711sArr3 = c4711sArr;
                    zArr2 = zArr;
                }
                i22++;
                iArr4 = iArr5;
            }
            c4711sArr[i18] = c4711sArr2;
            if (c4711sArr2.length != 0) {
                i19++;
            }
            i18++;
            c4711sArr3 = c4711sArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        C4711s[][] c4711sArr4 = c4711sArr3;
        int size3 = list.size() + i19 + size2;
        C4708q0[] c4708q0Arr = new C4708q0[size3];
        C8912a[] c8912aArr = new C8912a[size3];
        int i25 = 0;
        int i26 = 0;
        while (i26 < size2) {
            int[] iArr7 = iArr6[i26];
            ArrayList arrayList3 = new ArrayList();
            for (int i27 : iArr7) {
                arrayList3.addAll(((C8972a) list2.get(i27)).f37559c);
            }
            int size4 = arrayList3.size();
            C4711s[] c4711sArr5 = new C4711s[size4];
            int i28 = 0;
            while (i28 < size4) {
                int i29 = size2;
                C4711s c4711s = ((AbstractC8984m) arrayList3.get(i28)).f37615m;
                int i30 = i25;
                C4709r m7810a = c4711s.m7810a();
                m7810a.f18467N = interfaceC10135p2.mo8963F(c4711s);
                c4711sArr5[i28] = new C4711s(m7810a);
                i28++;
                size2 = i29;
                i25 = i30;
            }
            int i31 = size2;
            int i32 = i25;
            C8972a c8972a3 = (C8972a) list2.get(iArr7[0]);
            long j9 = c8972a3.f37557a;
            String l8 = j9 != -1 ? Long.toString(j9) : AbstractC10303E.m16467u(i26, "unset:");
            int i33 = i32 + 1;
            if (zArr3[i26]) {
                i10 = i32 + 2;
            } else {
                i10 = i33;
                i33 = -1;
            }
            if (c4711sArr4[i26].length != 0) {
                i11 = i10 + 1;
            } else {
                i11 = i10;
                i10 = -1;
            }
            m14862i(c0047p, c4711sArr5);
            List list8 = list2;
            c4708q0Arr[i32] = new C4708q0(l8, c4711sArr5);
            C8316O c8316o2 = AbstractC8318Q.f35904n;
            C8354n0 c8354n02 = C8354n0.f35980q;
            C8912a c8912a = new C8912a(c8972a3.f37558b, 0, iArr7, i32, i33, i10, -1, c8354n02);
            int[] iArr8 = iArr7;
            int i34 = i32;
            c8912aArr[i34] = c8912a;
            int i35 = -1;
            if (i33 != -1) {
                String m8442m = AbstractC5147m.m8442m(l8, ":emsg");
                C4709r c4709r3 = new C4709r();
                c4709r3.f18468a = m8442m;
                c4709r3.f18480m = AbstractC4668T.m7742q("application/x-emsg");
                c4708q0Arr[i33] = new C4708q0(m8442m, new C4711s(c4709r3));
                C8912a c8912a2 = new C8912a(5, 1, iArr8, i34, -1, -1, -1, c8354n02);
                iArr8 = iArr8;
                i34 = i34;
                c8912aArr[i33] = c8912a2;
                i35 = -1;
            }
            if (i10 != i35) {
                String m8442m2 = AbstractC5147m.m8442m(l8, ":cc");
                c8912aArr[i10] = new C8912a(3, 1, iArr8, i34, -1, -1, -1, AbstractC8318Q.m13923q(c4711sArr4[i26]));
                m14862i(c0047p, c4711sArr4[i26]);
                c4708q0Arr[i10] = new C4708q0(m8442m2, c4711sArr4[i26]);
            }
            i26++;
            size2 = i31;
            interfaceC10135p2 = interfaceC10135p;
            i25 = i11;
            list2 = list8;
        }
        int i36 = 0;
        while (i36 < list.size()) {
            C8978g c8978g = (C8978g) list.get(i36);
            C4709r c4709r4 = new C4709r();
            c4709r4.f18468a = c8978g.m15072a();
            c4709r4.f18480m = AbstractC4668T.m7742q("application/x-emsg");
            c4708q0Arr[i25] = new C4708q0(c8978g.m15072a() + ":" + i36, new C4711s(c4709r4));
            C8316O c8316o3 = AbstractC8318Q.f35904n;
            c8912aArr[i25] = new C8912a(5, 2, new int[0], -1, -1, -1, i36, C8354n0.f35980q);
            i36++;
            i25++;
        }
        Pair create = Pair.create(new C0031B0(c4708q0Arr), c8912aArr);
        this.f37290v = (C0031B0) create.first;
        this.f37291w = (C8912a[]) create.second;
    }

    /* renamed from: a */
    public static boolean m14860a(C8972a c8972a, C8972a c8972a2) {
        if (c8972a.f37558b == c8972a2.f37558b) {
            List list = c8972a.f37559c;
            if (list.isEmpty()) {
                return true;
            }
            List list2 = c8972a2.f37559c;
            if (list2.isEmpty()) {
                return true;
            }
            C4711s c4711s = ((AbstractC8984m) list.get(0)).f37615m;
            C4711s c4711s2 = ((AbstractC8984m) list2.get(0)).f37615m;
            int i8 = c4711s.f18556f & (-16385);
            int i9 = c4711s2.f18556f & (-16385);
            if (Objects.equals(c4711s.f18554d, c4711s2.f18554d) && i8 == i9) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public static C8977f m14861c(String str, List list) {
        for (int i8 = 0; i8 < list.size(); i8++) {
            C8977f c8977f = (C8977f) list.get(i8);
            if (str.equals(c8977f.f37592a)) {
                return c8977f;
            }
        }
        return null;
    }

    /* renamed from: i */
    public static void m14862i(C0047P c0047p, C4711s[] c4711sArr) {
        for (int i8 = 0; i8 < c4711sArr.length; i8++) {
            C4711s c4711s = c4711sArr[i8];
            C0320d c0320d = (C0320d) c0047p.f107p;
            if (c0320d.f1022n && ((C5429g) c0320d.f1023o).mo8988j(c4711s)) {
                C4709r m7810a = c4711s.m7810a();
                m7810a.f18480m = AbstractC4668T.m7742q("application/x-media3-cues");
                m7810a.f18464K = ((C5429g) c0320d.f1023o).mo8996v(c4711s);
                StringBuilder sb = new StringBuilder();
                sb.append(c4711s.f18564n);
                String str = c4711s.f18561k;
                sb.append(str != null ? " ".concat(str) : "");
                m7810a.f18477j = sb.toString();
                m7810a.f18485r = Long.MAX_VALUE;
                c4711s = new C4711s(m7810a);
            }
            c4711sArr[i8] = c4711s;
        }
    }

    /* renamed from: n */
    public static C4711s[] m14863n(C8977f c8977f, Pattern pattern, C4711s c4711s) {
        String str = c8977f.f37593b;
        if (str == null) {
            return new C4711s[]{c4711s};
        }
        String str2 = AbstractC5617G.f22445a;
        String[] split = str.split(";", -1);
        C4711s[] c4711sArr = new C4711s[split.length];
        for (int i8 = 0; i8 < split.length; i8++) {
            Matcher matcher = pattern.matcher(split[i8]);
            if (!matcher.matches()) {
                return new C4711s[]{c4711s};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            C4709r m7810a = c4711s.m7810a();
            m7810a.f18468a = c4711s.f18551a + ":" + parseInt;
            m7810a.f18463J = parseInt;
            m7810a.f18471d = matcher.group(2);
            c4711sArr[i8] = new C4711s(m7810a);
        }
        return c4711sArr;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: b */
    public final long mo69b(long j8, C7398A0 c7398a0) {
        for (C0324h c0324h : this.f37273D) {
            if (c0324h.f1059m == 2) {
                return c0324h.f1063q.mo830b(j8, c7398a0);
            }
        }
        return j8;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: d */
    public final void mo70d(InterfaceC0036E interfaceC0036E, long j8) {
        this.f37272C = interfaceC0036E;
        interfaceC0036E.mo68k(this);
    }

    /* renamed from: e */
    public final int m14864e(int[] iArr, int i8) {
        int i9 = iArr[i8];
        if (i9 != -1) {
            C8912a[] c8912aArr = this.f37291w;
            int i10 = c8912aArr[i9].f37264e;
            for (int i11 = 0; i11 < iArr.length; i11++) {
                int i12 = iArr[i11];
                if (i12 == i10 && c8912aArr[i12].f37262c == 0) {
                    return i11;
                }
            }
        }
        return -1;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: f */
    public final boolean mo156f() {
        return this.f37275F.mo156f();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: g */
    public final long mo71g(InterfaceC0583x[] interfaceC0583xArr, boolean[] zArr, InterfaceC0088p0[] interfaceC0088p0Arr, boolean[] zArr2, long j8) {
        int i8;
        int[] iArr;
        int[] iArr2;
        int i9;
        C4708q0 c4708q0;
        int i10;
        C8354n0 c8354n0;
        int i11;
        C8925n c8925n;
        boolean z8;
        InterfaceC0583x[] interfaceC0583xArr2 = interfaceC0583xArr;
        boolean z9 = true;
        int[] iArr3 = new int[interfaceC0583xArr2.length];
        char c6 = 0;
        int i12 = 0;
        while (true) {
            i8 = -1;
            if (i12 >= interfaceC0583xArr2.length) {
                break;
            }
            InterfaceC0583x interfaceC0583x = interfaceC0583xArr2[i12];
            if (interfaceC0583x != null) {
                iArr3[i12] = this.f37290v.m44b(interfaceC0583x.mo145l());
            } else {
                iArr3[i12] = -1;
            }
            i12++;
        }
        for (int i13 = 0; i13 < interfaceC0583xArr2.length; i13++) {
            if (interfaceC0583xArr2[i13] == null || !zArr[i13]) {
                InterfaceC0088p0 interfaceC0088p0 = interfaceC0088p0Arr[i13];
                if (interfaceC0088p0 instanceof C0324h) {
                    ((C0324h) interfaceC0088p0).m823D(this);
                } else if (interfaceC0088p0 instanceof C0323g) {
                    C0323g c0323g = (C0323g) interfaceC0088p0;
                    C0324h c0324h = c0323g.f1047q;
                    boolean[] zArr3 = c0324h.f1062p;
                    int i14 = c0323g.f1045o;
                    AbstractC3489c.m6426F(zArr3[i14]);
                    c0324h.f1062p[i14] = false;
                }
                interfaceC0088p0Arr[i13] = null;
            }
        }
        for (int i15 = 0; i15 < interfaceC0583xArr2.length; i15++) {
            InterfaceC0088p0 interfaceC0088p02 = interfaceC0088p0Arr[i15];
            if ((interfaceC0088p02 instanceof C0099v) || (interfaceC0088p02 instanceof C0323g)) {
                int m14864e = m14864e(iArr3, i15);
                if (m14864e == -1) {
                    z8 = interfaceC0088p0Arr[i15] instanceof C0099v;
                } else {
                    InterfaceC0088p0 interfaceC0088p03 = interfaceC0088p0Arr[i15];
                    z8 = (interfaceC0088p03 instanceof C0323g) && ((C0323g) interfaceC0088p03).f1043m == interfaceC0088p0Arr[m14864e];
                }
                if (!z8) {
                    InterfaceC0088p0 interfaceC0088p04 = interfaceC0088p0Arr[i15];
                    if (interfaceC0088p04 instanceof C0323g) {
                        C0323g c0323g2 = (C0323g) interfaceC0088p04;
                        C0324h c0324h2 = c0323g2.f1047q;
                        boolean[] zArr4 = c0324h2.f1062p;
                        int i16 = c0323g2.f1045o;
                        AbstractC3489c.m6426F(zArr4[i16]);
                        c0324h2.f1062p[i16] = false;
                    }
                    interfaceC0088p0Arr[i15] = null;
                }
            }
        }
        int i17 = 0;
        while (i17 < interfaceC0583xArr2.length) {
            InterfaceC0583x interfaceC0583x2 = interfaceC0583xArr2[i17];
            if (interfaceC0583x2 == null) {
                iArr2 = iArr3;
                i9 = i17;
            } else {
                InterfaceC0088p0 interfaceC0088p05 = interfaceC0088p0Arr[i17];
                if (interfaceC0088p05 == null) {
                    zArr2[i17] = z9;
                    C8912a c8912a = this.f37291w[iArr3[i17]];
                    int i18 = c8912a.f37262c;
                    if (i18 == 0) {
                        int i19 = c8912a.f37265f;
                        boolean z10 = i19 != i8;
                        if (z10) {
                            c4708q0 = this.f37290v.m43a(i19);
                            i10 = 1;
                        } else {
                            c4708q0 = null;
                            i10 = 0;
                        }
                        int i20 = c8912a.f37266g;
                        if (i20 != i8) {
                            c8354n0 = this.f37291w[i20].f37267h;
                        } else {
                            C8316O c8316o = AbstractC8318Q.f35904n;
                            c8354n0 = C8354n0.f35980q;
                        }
                        int i21 = c8354n0.f35982p + i10;
                        int i22 = i17;
                        C4711s[] c4711sArr = new C4711s[i21];
                        int[] iArr4 = new int[i21];
                        if (z10) {
                            c4711sArr[c6] = c4708q0.f18452d[c6];
                            iArr4[c6] = 5;
                            i11 = 1;
                        } else {
                            i11 = 0;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (int i23 = 0; i23 < c8354n0.f35982p; i23 += z9 ? 1 : 0) {
                            C4711s c4711s = (C4711s) c8354n0.get(i23);
                            c4711sArr[i11] = c4711s;
                            iArr4[i11] = 3;
                            arrayList.add(c4711s);
                            i11 += z9 ? 1 : 0;
                        }
                        if (this.f37276G.f37570d && z10) {
                            C8926o c8926o = this.f37293y;
                            c8925n = new C8925n(c8926o, c8926o.f37382m);
                        } else {
                            c8925n = null;
                        }
                        C0047P c0047p = this.f37282n;
                        InterfaceC0735q interfaceC0735q = this.f37288t;
                        C8974c c8974c = this.f37276G;
                        C0064d0 c0064d0 = this.f37286r;
                        int i24 = this.f37277H;
                        int[] iArr5 = c8912a.f37260a;
                        int i25 = c8912a.f37261b;
                        iArr2 = iArr3;
                        long j9 = this.f37287s;
                        InterfaceC5874I interfaceC5874I = this.f37283o;
                        InterfaceC5884h mo254d = ((InterfaceC5883g) c0047p.f106o).mo254d();
                        if (interfaceC5874I != null) {
                            mo254d.mo345s(interfaceC5874I);
                        }
                        C8925n c8925n2 = c8925n;
                        i9 = i22;
                        C0324h c0324h3 = new C0324h(c8912a.f37261b, iArr4, c4711sArr, new C8922k((C0320d) c0047p.f107p, interfaceC0735q, c8974c, c0064d0, i24, iArr5, interfaceC0583x2, i25, mo254d, j9, c0047p.f105n, z10, arrayList, c8925n), this, this.f37289u, j8, this.f37284p, this.f37271B, this.f37285q, this.f37270A, this.f37279J);
                        synchronized (this) {
                            this.f37294z.put(c0324h3, c8925n2);
                        }
                        interfaceC0088p0Arr[i9] = c0324h3;
                    } else {
                        iArr2 = iArr3;
                        i9 = i17;
                        if (i18 == 2) {
                            interfaceC0088p0Arr[i9] = new C8923l((C8978g) this.f37278I.get(c8912a.f37263d), interfaceC0583x2.mo145l().f18452d[0], this.f37276G.f37570d);
                        }
                    }
                } else {
                    iArr2 = iArr3;
                    i9 = i17;
                    if (interfaceC0088p05 instanceof C0324h) {
                        ((C8922k) ((C0324h) interfaceC0088p05).f1063q).f37362j = interfaceC0583x2;
                    }
                }
            }
            i17 = i9 + 1;
            interfaceC0583xArr2 = interfaceC0583xArr;
            iArr3 = iArr2;
            z9 = true;
            c6 = 0;
            i8 = -1;
        }
        int[] iArr6 = iArr3;
        int i26 = 0;
        while (i26 < interfaceC0583xArr.length) {
            if (interfaceC0088p0Arr[i26] == null && interfaceC0583xArr[i26] != null) {
                C8912a c8912a2 = this.f37291w[iArr6[i26]];
                if (c8912a2.f37262c == 1) {
                    iArr = iArr6;
                    int m14864e2 = m14864e(iArr, i26);
                    if (m14864e2 == -1) {
                        interfaceC0088p0Arr[i26] = new C0099v();
                    } else {
                        C0324h c0324h4 = (C0324h) interfaceC0088p0Arr[m14864e2];
                        int i27 = c8912a2.f37261b;
                        int i28 = 0;
                        while (true) {
                            C0086o0[] c0086o0Arr = c0324h4.f1072z;
                            if (i28 >= c0086o0Arr.length) {
                                throw new IllegalStateException();
                            }
                            if (c0324h4.f1060n[i28] == i27) {
                                boolean[] zArr5 = c0324h4.f1062p;
                                AbstractC3489c.m6426F(!zArr5[i28]);
                                zArr5[i28] = true;
                                c0086o0Arr[i28].m291H(j8, true);
                                interfaceC0088p0Arr[i26] = new C0323g(c0324h4, c0324h4, c0086o0Arr[i28], i28);
                                break;
                            }
                            i28++;
                        }
                    }
                    i26++;
                    iArr6 = iArr;
                }
            }
            iArr = iArr6;
            i26++;
            iArr6 = iArr;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (InterfaceC0088p0 interfaceC0088p06 : interfaceC0088p0Arr) {
            if (interfaceC0088p06 instanceof C0324h) {
                arrayList2.add((C0324h) interfaceC0088p06);
            } else if (interfaceC0088p06 instanceof C8923l) {
                arrayList3.add((C8923l) interfaceC0088p06);
            }
        }
        C0324h[] c0324hArr = new C0324h[arrayList2.size()];
        this.f37273D = c0324hArr;
        arrayList2.toArray(c0324hArr);
        C8923l[] c8923lArr = new C8923l[arrayList3.size()];
        this.f37274E = c8923lArr;
        arrayList3.toArray(c8923lArr);
        C2967i c2967i = this.f37292x;
        AbstractList m13974F = AbstractC8367u.m13974F(new C7546g(28), arrayList2);
        c2967i.getClass();
        this.f37275F = new C0085o(arrayList2, m13974F);
        if (this.f37279J) {
            this.f37279J = false;
            this.f37280K = j8;
        }
        return j8;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: h */
    public final List mo72h(ArrayList arrayList) {
        C8913b c8913b = this;
        List list = c8913b.f37276G.m15050b(c8913b.f37277H).f37601c;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        char c6 = 0;
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            InterfaceC0583x interfaceC0583x = (InterfaceC0583x) obj;
            C8912a c8912a = c8913b.f37291w[c8913b.f37290v.m44b(interfaceC0583x.mo145l())];
            if (c8912a.f37262c == 0) {
                int length = interfaceC0583x.length();
                int[] iArr = new int[length];
                for (int i9 = 0; i9 < interfaceC0583x.length(); i9++) {
                    iArr[i9] = interfaceC0583x.mo140g(i9);
                }
                Arrays.sort(iArr);
                int[] iArr2 = c8912a.f37260a;
                int size2 = ((C8972a) list.get(iArr2[c6])).f37559c.size();
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                while (i10 < length) {
                    int i13 = iArr[i10];
                    while (true) {
                        int i14 = i12 + size2;
                        if (i13 >= i14) {
                            i11++;
                            size2 = ((C8972a) list.get(iArr2[i11])).f37559c.size();
                            i12 = i14;
                        }
                    }
                    arrayList2.add(new C4692i0(c8913b.f37277H, iArr2[i11], i13 - i12));
                    i10++;
                    c6 = 0;
                    c8913b = this;
                }
                c8913b = this;
            }
        }
        return arrayList2;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: j */
    public final boolean mo157j(C7415Q c7415q) {
        return this.f37275F.mo157j(c7415q);
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: l */
    public final long mo158l() {
        return this.f37275F.mo158l();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: m */
    public final long mo73m() {
        C0324h[] c0324hArr = this.f37273D;
        int length = c0324hArr.length;
        for (int i8 = 0; i8 < length; i8++) {
            C0324h c0324h = c0324hArr[i8];
            c0324h.getClass();
            try {
                if (c0324h.f1057J) {
                    return this.f37280K;
                }
            } finally {
                c0324h.f1057J = false;
            }
        }
        return -9223372036854775807L;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: o */
    public final C0031B0 mo74o() {
        return this.f37290v;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: p */
    public final long mo159p() {
        return this.f37275F.mo159p();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: r */
    public final void mo75r() {
        this.f37288t.mo1596c();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: s */
    public final void mo76s(long j8, boolean z8) {
        for (C0324h c0324h : this.f37273D) {
            c0324h.m825s(j8, z8);
        }
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: t */
    public final long mo77t(long j8) {
        for (C0324h c0324h : this.f37273D) {
            c0324h.m824E(j8);
        }
        for (C8923l c8923l : this.f37274E) {
            int m9282a = AbstractC5617G.m9282a(c8923l.f37369o, j8, true);
            c8923l.f37373s = m9282a;
            c8923l.f37374t = (c8923l.f37370p && m9282a == c8923l.f37369o.length) ? j8 : -9223372036854775807L;
        }
        return j8;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: u */
    public final void mo160u(long j8) {
        int i8;
        C0324h[] c0324hArr = this.f37273D;
        int length = c0324hArr.length;
        int i9 = 0;
        while (i9 < length) {
            C0324h c0324h = c0324hArr[i9];
            if (!c0324h.f1067u.m1597d()) {
                long m15052d = this.f37276G.m15052d(this.f37277H);
                AbstractC3489c.m6426F(!c0324h.f1067u.m1597d());
                if (!c0324h.m820A() && m15052d != -9223372036854775807L && !c0324h.f1069w.isEmpty()) {
                    AbstractC0317a m827x = c0324h.m827x();
                    long j9 = m827x.f1009x;
                    if (j9 == -9223372036854775807L) {
                        j9 = m827x.f1041t;
                    }
                    if (j9 > m15052d) {
                        C0086o0 c0086o0 = c0324h.f1071y;
                        long m309q = c0086o0.m309q();
                        if (m309q > m15052d) {
                            c0086o0.m304l(Math.max(m15052d, c0086o0.m310r() + 1));
                            C0086o0[] c0086o0Arr = c0324h.f1072z;
                            int length2 = c0086o0Arr.length;
                            int i10 = 0;
                            while (i10 < length2) {
                                C0086o0 c0086o02 = c0086o0Arr[i10];
                                c0086o02.m304l(Math.max(m15052d, c0086o02.m310r() + 1));
                                i10++;
                                i9 = i9;
                            }
                            i8 = i9;
                            c0324h.f1065s.m102I(c0324h.f1059m, m15052d, m309q);
                            i9 = i8 + 1;
                        }
                    }
                }
            }
            i8 = i9;
            i9 = i8 + 1;
        }
        this.f37275F.mo160u(j8);
    }

    @Override // p003A2.InterfaceC0090q0
    /* renamed from: v */
    public final void mo161v(InterfaceC0092r0 interfaceC0092r0) {
        this.f37272C.mo161v(this);
    }
}

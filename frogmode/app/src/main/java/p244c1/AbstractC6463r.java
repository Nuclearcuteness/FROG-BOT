package p244c1;

import android.app.Service;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import androidx.compose.animation.AbstractC6063a;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.input.key.AbstractC6097a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.EnumC6223p;
import androidx.lifecycle.InterfaceC6229v;
import com.anilili.data.model.DiscoverFilters;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.HomeCollections;
import com.anilili.data.model.MediaPage;
import com.anilili.data.model.SubtitleItem;
import com.google.android.gms.internal.cast.AbstractC6577C;
import com.google.android.gms.internal.cast.AbstractC6621N;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.locks.LockSupport;
import p004A3.C0141o;
import p008B.AbstractC0200J0;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0183B;
import p008B.C0194G0;
import p008B.C0208P;
import p008B.C0222c;
import p008B.C0230g;
import p008B.C0253r0;
import p008B.C0265x0;
import p008B.C0269z0;
import p008B.InterfaceC0232h;
import p012B3.C0331a;
import p017C.AbstractC0400M;
import p017C.C0396I;
import p017C.C0414n;
import p017C.InterfaceC0425y;
import p035E.C0657N;
import p035E.C0662T;
import p039E4.C0799B;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p043F.AbstractC0959O;
import p043F.C0966e;
import p044F0.C1012Z;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1122D;
import p050F6.C1123E;
import p050F6.C1134c;
import p050F6.C1157z;
import p058G5.AbstractC1302e;
import p059G6.C1325c;
import p062H0.AbstractC1382g;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.C1410u;
import p062H0.EnumC1413v0;
import p062H0.InterfaceC1392l;
import p062H0.InterfaceC1415w0;
import p069I.AbstractC1523g;
import p070I0.AbstractC1652w0;
import p078J.C1814K;
import p091K4.C1995A1;
import p091K4.C2263T4;
import p091K4.C2294V9;
import p093K6.C2718e;
import p093K6.C2724k;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2719f;
import p093K6.InterfaceC2722i;
import p093K6.InterfaceC2723j;
import p100L4.C2792A;
import p100L4.C2804E;
import p100L4.C2880c2;
import p100L4.EnumC2938t;
import p102L6.EnumC2975a;
import p106M1.AbstractC2997b;
import p109M4.C3021Q;
import p111M6.AbstractC3097c;
import p121O0.AbstractC3225m;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p133P4.C3513d;
import p137Q0.C3617M;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p150R4.AbstractC3780G1;
import p150R4.C3797K2;
import p150R4.C3850Y0;
import p150R4.C3920m2;
import p150R4.C3964v1;
import p159S4.AbstractC4069E1;
import p159S4.C4198w1;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4283O0;
import p162T.AbstractC4358f3;
import p162T.AbstractC4380k0;
import p162T.AbstractC4425t0;
import p162T.C4272L3;
import p162T.C4286P;
import p162T.C4370i0;
import p162T.C4384l;
import p166T3.AbstractC4495K;
import p166T3.C4494J;
import p166T3.C4508i;
import p166T3.EnumC4493I;
import p170U.C4624k;
import p174U3.AbstractC4759u;
import p174U3.C4757s;
import p180V0.C4871t;
import p184V4.C4905C;
import p184V4.C4911E;
import p184V4.C4933M0;
import p184V4.C5000n1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5150n0;
import p188W.C5151o;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p189W0.C5179E;
import p193W4.C5354h1;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p199X1.AbstractC5617G;
import p199X1.C5642y;
import p199X1.InterfaceC5627j;
import p228a5.C5979d0;
import p244c1.AbstractC6463r;
import p247c4.AbstractC6513v;
import p248c5.C6550o;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p271f3.C7157a;
import p271f3.C7168l;
import p271f3.InterfaceC7160d;
import p273f5.C7267i0;
import p273f5.C7295r1;
import p277g0.C7365r;
import p278g1.C7374a;
import p278g1.C7376c;
import p278g1.C7377d;
import p278g1.C7387n;
import p278g1.C7388o;
import p278g1.DialogC7390q;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7644J0;
import p293h7.AbstractC7655P;
import p293h7.AbstractC7670a0;
import p293h7.AbstractC7719z;
import p293h7.C7679f;
import p293h7.C7691l;
import p293h7.C7707t;
import p293h7.EnumC7633E;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7729h;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC8143k2;
import p300i5.AbstractC8164m3;
import p300i5.C7850F5;
import p300i5.C7854G;
import p300i5.C7903K8;
import p300i5.C8043a2;
import p300i5.C8073d2;
import p300i5.C8123i2;
import p300i5.C8133j2;
import p300i5.C8153l2;
import p300i5.C8163m2;
import p307j1.AbstractC8900l;
import p316k1.AbstractC8970b;
import p320k5.AbstractC9037E6;
import p320k5.AbstractC9300h2;
import p320k5.C9132P2;
import p320k5.C9137P7;
import p320k5.C9162S6;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9203X2;
import p320k5.C9261d3;
import p320k5.C9321j3;
import p320k5.C9405s3;
import p320k5.C9426u6;
import p320k5.C9462y6;
import p320k5.EnumC9062H4;
import p322k7.C9497U;
import p322k7.InterfaceC9517h;
import p322k7.InterfaceC9519i;
import p324l0.C9552c;
import p329l5.AbstractC9761T2;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9820Z7;
import p329l5.AbstractC9834b2;
import p329l5.AbstractC9864e2;
import p329l5.C10012u6;
import p329l5.C10030w6;
import p329l5.C10042y0;
import p329l5.C9604B6;
import p329l5.C9718O3;
import p329l5.C9935m1;
import p329l5.C9936m2;
import p329l5.C9937m3;
import p329l5.C9969q;
import p329l5.C9973q3;
import p329l5.C9976q6;
import p331l7.C10065D;
import p331l7.C10066E;
import p331l7.C10093y;
import p333m0.AbstractC10102f;
import p340m7.AbstractC10203a;
import p340m7.C10207e;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p357o7.C10363e;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p384s.AbstractC10815F;
import p384s.C10846z;
import p399u.AbstractC11155I;
import p399u.C11176c;
import p407v.AbstractC11324A0;
import p407v.C11326B0;
import p407v.C11400u0;
import p408v0.C11428g;
import p412v4.C11536b;
import p415w.C11633D0;
import p437y4.C12173T1;
import p437y4.C12201f;
import p437y4.C12243t;
import p437y4.C12246u;
import p442z0.AbstractC12295c;

/* renamed from: c1.r */
/* loaded from: classes3.dex */
public abstract class AbstractC6463r {
    /* renamed from: A */
    public static HomeCollections m11167A(List list) {
        AbstractC5444k.m9028h(list, "entries");
        if (list.isEmpty()) {
            return new HomeCollections((List) null, (List) null, (List) null, (List) null, (List) null, (List) null, 63, (AbstractC5439f) null);
        }
        List list2 = list;
        List m2324j1 = AbstractC1147p.m2324j1(list2, new C0331a(18));
        List m2326l1 = AbstractC1147p.m2326l1(m2324j1, 10);
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2326l1, 10));
        Iterator it = m2326l1.iterator();
        while (it.hasNext()) {
            arrayList.add(((C12243t) it.next()).m19460b());
        }
        List m2326l12 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(list2, new C7903K8(28, new C0331a(16))), 30);
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m2326l12, 10));
        Iterator it2 = m2326l12.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C12243t) it2.next()).m19460b());
        }
        List m2326l13 = AbstractC1147p.m2326l1(m2324j1, 30);
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(m2326l13, 10));
        Iterator it3 = m2326l13.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((C12243t) it3.next()).m19460b());
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : m2324j1) {
            if (AbstractC7056w.m12384B0(((C12243t) obj).f51735g, "MOVIE", true)) {
                arrayList4.add(obj);
            }
        }
        List m2326l14 = AbstractC1147p.m2326l1(arrayList4, 30);
        ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(m2326l14, 10));
        Iterator it4 = m2326l14.iterator();
        while (it4.hasNext()) {
            arrayList5.add(((C12243t) it4.next()).m19460b());
        }
        List m2326l15 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(list2, new C7903K8(29, new C0331a(17))), 30);
        ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(m2326l15, 10));
        Iterator it5 = m2326l15.iterator();
        while (it5.hasNext()) {
            arrayList6.add(((C12243t) it5.next()).m19460b());
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj2 : m2324j1) {
            if (AbstractC7056w.m12384B0(((C12243t) obj2).f51734f, "NOT_YET_RELEASED", true)) {
                arrayList7.add(obj2);
            }
        }
        List m2326l16 = AbstractC1147p.m2326l1(arrayList7, 30);
        ArrayList arrayList8 = new ArrayList(AbstractC1149r.m2354q0(m2326l16, 10));
        Iterator it6 = m2326l16.iterator();
        while (it6.hasNext()) {
            arrayList8.add(((C12243t) it6.next()).m19460b());
        }
        return new HomeCollections(arrayList, arrayList2, arrayList3, arrayList5, arrayList6, arrayList8);
    }

    /* renamed from: B */
    public static void m11168B(InterfaceC7160d interfaceC7160d, int i8, InterfaceC5627j interfaceC5627j) {
        long mo434e = interfaceC7160d.mo434e(i8);
        List mo442m = interfaceC7160d.mo442m(mo434e);
        if (mo442m.isEmpty()) {
            return;
        }
        if (i8 == interfaceC7160d.mo443n() - 1) {
            throw new IllegalStateException();
        }
        long mo434e2 = interfaceC7160d.mo434e(i8 + 1) - interfaceC7160d.mo434e(i8);
        if (mo434e2 > 0) {
            interfaceC5627j.accept(new C7157a(mo434e, mo434e2, mo442m));
        }
    }

    /* renamed from: C */
    public static long m11169C(C5642y c5642y, int i8, int i9) {
        c5642y.m9408N(i8);
        if (c5642y.m9410a() < 5) {
            return -9223372036854775807L;
        }
        int m9420n = c5642y.m9420n();
        if ((8388608 & m9420n) != 0 || ((2096896 & m9420n) >> 8) != i9 || (m9420n & 32) == 0 || c5642y.m9396B() < 7 || c5642y.m9410a() < 7 || (c5642y.m9396B() & 16) != 16) {
            return -9223372036854775807L;
        }
        c5642y.m9418l(new byte[6], 0, 6);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((255 & r0[4]) >> 7);
    }

    /* renamed from: D */
    public static final Object m11170D(InterfaceC2723j interfaceC2723j, InterfaceC5044e interfaceC5044e) {
        AbstractC7670a0 abstractC7670a0;
        InterfaceC2723j m13234o;
        Thread currentThread = Thread.currentThread();
        InterfaceC2722i interfaceC2722i = C2718e.f9704m;
        InterfaceC2719f interfaceC2719f = (InterfaceC2719f) interfaceC2723j.mo3363z(interfaceC2722i);
        C2724k c2724k = C2724k.f9706m;
        if (interfaceC2719f == null) {
            abstractC7670a0 = AbstractC7644J0.m13255a();
            m13234o = AbstractC7635F.m13234o(c2724k, interfaceC2723j.mo3362t(abstractC7670a0), true);
            C10363e c10363e = AbstractC7655P.f31475a;
            if (m13234o != c10363e && m13234o.mo3363z(interfaceC2722i) == null) {
                m13234o = m13234o.mo3362t(c10363e);
            }
        } else {
            if (interfaceC2719f instanceof AbstractC7670a0) {
            }
            abstractC7670a0 = (AbstractC7670a0) AbstractC7644J0.f31461a.get();
            m13234o = AbstractC7635F.m13234o(c2724k, interfaceC2723j, true);
            C10363e c10363e2 = AbstractC7655P.f31475a;
            if (m13234o != c10363e2 && m13234o.mo3363z(interfaceC2722i) == null) {
                m13234o = m13234o.mo3362t(c10363e2);
            }
        }
        C7679f c7679f = new C7679f(m13234o, currentThread, abstractC7670a0);
        c7679f.m13284p0(EnumC7633E.f31443m, c7679f, interfaceC5044e);
        AbstractC7670a0 abstractC7670a02 = c7679f.f31510q;
        if (abstractC7670a02 != null) {
            int i8 = AbstractC7670a0.f31494r;
            abstractC7670a02.m13287X(false);
        }
        while (!Thread.interrupted()) {
            try {
                long mo13275Y = abstractC7670a02 != null ? abstractC7670a02.mo13275Y() : Long.MAX_VALUE;
                if (c7679f.m13342a0()) {
                    if (abstractC7670a02 != null) {
                        int i9 = AbstractC7670a0.f31494r;
                        abstractC7670a02.m13285U(false);
                    }
                    Object m13214F = AbstractC7635F.m13214F(c7679f.m13339V());
                    C7707t c7707t = m13214F instanceof C7707t ? (C7707t) m13214F : null;
                    if (c7707t == null) {
                        return m13214F;
                    }
                    throw c7707t.f31547a;
                }
                LockSupport.parkNanos(c7679f, mo13275Y);
            } catch (Throwable th) {
                if (abstractC7670a02 != null) {
                    int i10 = AbstractC7670a0.f31494r;
                    abstractC7670a02.m13285U(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        c7679f.m13330D(interruptedException);
        throw interruptedException;
    }

    /* renamed from: E */
    public static Object m11171E(C2263T4 c2263t4) {
        return m11170D(C2724k.f9706m, c2263t4);
    }

    /* renamed from: F */
    public static final boolean m11172F(int i8, EnumC2938t enumC2938t) {
        int i9 = enumC2938t == null ? -1 : AbstractC8143k2.f34691a[enumC2938t.ordinal()];
        if (i9 == -1) {
            return i8 > 25;
        }
        if (i9 == 1) {
            return true;
        }
        if (i9 == 2) {
            return false;
        }
        throw new C0907f();
    }

    /* renamed from: G */
    public static void m11173G(Service service) {
        if (Build.VERSION.SDK_INT >= 24) {
            AbstractC8900l.m14816i(service);
        } else {
            service.stopForeground(true);
        }
    }

    /* renamed from: H */
    public static final List m11174H(int i8, String str, List list) {
        Integer num;
        AbstractC5444k.m9028h(list, "entries");
        AbstractC5444k.m9028h(str, "query");
        String obj = AbstractC7049p.m12333E1(str).toString();
        if (obj.length() < 2 || list.isEmpty()) {
            return C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C12243t c12243t = (C12243t) it.next();
            String str2 = c12243t.f51730b;
            int m12352a1 = AbstractC7049p.m12352a1(str2, obj, 0, true, 2);
            if (m12352a1 >= 0) {
                if (m12352a1 != 0) {
                    while (true) {
                        if (m12352a1 <= 0) {
                            num = 2;
                            break;
                        }
                        if (!Character.isLetterOrDigit(str2.charAt(m12352a1 - 1))) {
                            num = 1;
                            break;
                        }
                        m12352a1 = AbstractC7049p.m12349X0(str2, obj, m12352a1 + 1, true);
                    }
                } else {
                    num = str2.length() == obj.length() ? 0 : 1;
                }
            } else {
                num = null;
            }
            C0911j c0911j = num != null ? new C0911j(num, c12243t) : null;
            if (c0911j != null) {
                arrayList.add(c0911j);
            }
        }
        List m2326l1 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(arrayList, new C12246u(0, new C0331a(19))), i8);
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m2326l1, 10));
        Iterator it2 = m2326l1.iterator();
        while (it2.hasNext()) {
            C12243t c12243t2 = (C12243t) ((C0911j) it2.next()).f3269n;
            arrayList2.add(new C12173T1(c12243t2.f51729a, c12243t2.f51730b));
        }
        return arrayList2;
    }

    /* renamed from: I */
    public static final void m11175I() {
        throw new IllegalStateException("Size is unspecified");
    }

    /* renamed from: J */
    public static String m11176J(int i8) {
        Object[] objArr = {Integer.valueOf(Color.red(i8)), Integer.valueOf(Color.green(i8)), Integer.valueOf(Color.blue(i8)), Double.valueOf(Color.alpha(i8) / 255.0d)};
        String str = AbstractC5617G.f22445a;
        return String.format(Locale.US, "rgba(%d,%d,%d,%.3f)", objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m11177K(InterfaceC7160d interfaceC7160d, C7168l c7168l, InterfaceC5627j interfaceC5627j) {
        int mo430a;
        boolean z8;
        int i8;
        long j8 = c7168l.f28846a;
        if (j8 == -9223372036854775807L) {
            mo430a = 0;
        } else {
            mo430a = interfaceC7160d.mo430a(j8);
            if (mo430a == -1) {
                mo430a = interfaceC7160d.mo443n();
            }
            if (mo430a > 0 && interfaceC7160d.mo434e(mo430a - 1) == j8) {
                mo430a--;
            }
        }
        if (j8 != -9223372036854775807L && mo430a < interfaceC7160d.mo443n()) {
            List mo442m = interfaceC7160d.mo442m(j8);
            long mo434e = interfaceC7160d.mo434e(mo430a);
            if (!mo442m.isEmpty()) {
                long j9 = c7168l.f28846a;
                if (j9 < mo434e) {
                    interfaceC5627j.accept(new C7157a(j9, mo434e - j9, mo442m));
                    z8 = true;
                    for (i8 = mo430a; i8 < interfaceC7160d.mo443n(); i8++) {
                        m11168B(interfaceC7160d, i8, interfaceC5627j);
                    }
                    if (c7168l.f28847b) {
                        return;
                    }
                    if (z8) {
                        mo430a--;
                    }
                    for (int i9 = 0; i9 < mo430a; i9++) {
                        m11168B(interfaceC7160d, i9, interfaceC5627j);
                    }
                    if (z8) {
                        interfaceC5627j.accept(new C7157a(interfaceC7160d.mo434e(mo430a), j8 - interfaceC7160d.mo434e(mo430a), interfaceC7160d.mo442m(j8)));
                        return;
                    }
                    return;
                }
            }
        }
        z8 = false;
        while (i8 < interfaceC7160d.mo443n()) {
        }
        if (c7168l.f28847b) {
        }
    }

    /* renamed from: L */
    public static final Object m11178L(InterfaceC2723j interfaceC2723j, Object obj, Object obj2, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        Object mo3i;
        Object m16311l = AbstractC10203a.m16311l(interfaceC2723j, obj2);
        try {
            C10066E c10066e = new C10066E(interfaceC2717d, interfaceC2723j);
            if (AbstractC5147m.m8426E(interfaceC5044e)) {
                AbstractC5433A.m9010d(2, interfaceC5044e);
                mo3i = interfaceC5044e.mo3i(obj, c10066e);
            } else {
                mo3i = AbstractC4759u.m7885c0(interfaceC5044e, obj, c10066e);
            }
            AbstractC10203a.m16305f(interfaceC2723j, m16311l);
            if (mo3i == EnumC2975a.f10724m) {
                AbstractC5444k.m9028h(interfaceC2717d, "frame");
            }
            return mo3i;
        } catch (Throwable th) {
            AbstractC10203a.m16305f(interfaceC2723j, m16311l);
            throw th;
        }
    }

    /* renamed from: N */
    public static int m11180N(AbstractC6621N abstractC6621N) {
        Iterator it = abstractC6621N.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i8 += next != null ? next.hashCode() : 0;
        }
        return i8;
    }

    /* renamed from: a */
    public static final void m11181a(C9137P7 c9137p7, C5155q c5155q, int i8) {
        boolean z8;
        c5155q.m8509a0(-1456833505);
        if (((i8 | (c5155q.m8520g(c9137p7) ? 4 : 2)) & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C9261d3 m15101a = C9261d3.f39033e.m15101a((Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b));
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z((C9497U) m15101a.f39038d, c5155q);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            Object[] objArr = new Object[0];
            c5155q.m8506Y(1849434622);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C9405s3(24);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr, null, (InterfaceC5040a) m8497O2, c5155q, 3072, 6);
            List list = (List) m8606z.getValue();
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((C9203X2) it.next()).f38790c.contains(c9137p7)) {
                        z8 = true;
                        break;
                    }
                }
            }
            z8 = false;
            c5155q.m8506Y(5004770);
            Object m8497O3 = c5155q.m8497O();
            if (m8497O3 == c5112u) {
                m8497O3 = new C9935m1(17, interfaceC5122Z);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC9778V1.m15941c("Add to playlist", z8, (InterfaceC5040a) m8497O3, null, 0, c5155q, 390, 24);
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                c5155q.m8506Y(5004770);
                Object m8497O4 = c5155q.m8497O();
                if (m8497O4 == c5112u) {
                    m8497O4 = new C9935m1(18, interfaceC5122Z);
                    c5155q.m8525i0(m8497O4);
                }
                c5155q.m8536q(false);
                AbstractC4283O0.m7419a((InterfaceC5040a) m8497O4, AbstractC6929b.m12224b(1055264818, new C3850Y0(m15101a, interfaceC5122Z2, c9137p7, interfaceC5122Z, 17), c5155q), null, AbstractC6929b.m12224b(-995144080, new C3021Q(13, interfaceC5122Z), c5155q), AbstractC9834b2.f41802g, AbstractC6929b.m12224b(-1923273779, new C5354h1(m8606z, m15101a, c9137p7, interfaceC5122Z2, interfaceC5122Z, 9), c5155q), null, 0L, 0L, 0L, 0L, 0.0f, null, c5155q, 1772598, 16276);
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3797K2(c9137p7, i8, 11);
        }
    }

    /* renamed from: b */
    public static final void m11182b(InterfaceC5122Z interfaceC5122Z, boolean z8) {
        interfaceC5122Z.setValue(Boolean.valueOf(z8));
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0299  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11183c(final C9132P2 c9132p2, final int i8, final C9426u6 c9426u6, final List list, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i9) {
        Object obj;
        int i10;
        InterfaceC5122Z interfaceC5122Z;
        C5112U c5112u;
        boolean z8;
        int i11;
        InterfaceC5122Z interfaceC5122Z2;
        Context context;
        String str;
        boolean z9;
        boolean z10;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(list, "pages");
        AbstractC5444k.m9028h(interfaceC5042c, "onSaved");
        c5155q2.m8509a0(-1757363324);
        int i12 = i9 | (c5155q2.m8520g(c9132p2) ? 4 : 2) | (c5155q2.m8516e(i8) ? 32 : 16) | (c5155q2.m8520g(c9426u6) ? 256 : 128) | (c5155q2.m8524i(list) ? 2048 : 1024) | (c5155q2.m8524i(interfaceC5042c) ? 16384 : 8192);
        if ((i12 & 9363) == 9362 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            Context context2 = (Context) c5155q2.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u2 = C5145l.f20694a;
            if (m8497O == c5112u2) {
                m8497O = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q2), c5155q2);
            }
            final C10207e c10207e = ((C5171y) m8497O).f20858m;
            c5155q2.m8506Y(5004770);
            boolean m8520g = c5155q2.m8520g(context2);
            Object m8497O2 = c5155q2.m8497O();
            if (m8520g || m8497O2 == c5112u2) {
                AbstractC5444k.m9028h(context2, "context");
                m8497O2 = C4757s.m7851g(context2);
                c5155q2.m8525i0(m8497O2);
            }
            AbstractC4495K abstractC4495K = (AbstractC4495K) m8497O2;
            c5155q2.m8536q(false);
            c5155q2.m8506Y(-1633490746);
            int i13 = i12 & 896;
            boolean z11 = i13 == 256;
            int i14 = c9132p2.f38350a;
            boolean m8516e = z11 | c5155q2.m8516e(i14);
            Object m8497O3 = c5155q2.m8497O();
            if (m8516e || m8497O3 == c5112u2) {
                m8497O3 = c9426u6.m15655a(i14);
                c5155q2.m8525i0(m8497O3);
            }
            String str2 = (String) m8497O3;
            c5155q2.m8536q(false);
            c5155q2.m8506Y(5004770);
            boolean m8520g2 = c5155q2.m8520g(str2);
            Object m8497O4 = c5155q2.m8497O();
            if (m8520g2 || m8497O4 == c5112u2) {
                C4757s c4757s = (C4757s) abstractC4495K;
                m8497O4 = AbstractC6513v.m11399D(c4757s.f18820c.mo10831v(), (AbstractC7719z) c4757s.f18821d.f26250b, AbstractC5147m.m8427F("offline-", str2));
                c5155q2.m8525i0(m8497O4);
            }
            c5155q2.m8536q(false);
            InterfaceC5122Z m8605y = AbstractC5157r.m8605y((InterfaceC9517h) m8497O4, C1157z.f3959m, null, c5155q2, 48, 2);
            Iterator it = ((List) m8605y.getValue()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (!((C4494J) obj).f17397b.m7548a()) {
                        break;
                    }
                }
            }
            C4494J c4494j = (C4494J) obj;
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(AbstractC9037E6.f37815c, c5155q2);
            InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(interfaceC5042c, c5155q);
            c5155q2.m8506Y(5004770);
            boolean m8520g3 = c5155q2.m8520g(str2);
            Object m8497O5 = c5155q2.m8497O();
            C5112U c5112u3 = C5112U.f20651r;
            if (m8520g3 || m8497O5 == c5112u2) {
                m8497O5 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u3);
                c5155q2.m8525i0(m8497O5);
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m8497O5;
            c5155q2.m8536q(false);
            c5155q2.m8506Y(5004770);
            boolean m8520g4 = c5155q2.m8520g(str2);
            Object m8497O6 = c5155q2.m8497O();
            if (m8520g4 || m8497O6 == c5112u2) {
                m8497O6 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u3);
                c5155q2.m8525i0(m8497O6);
            }
            InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) m8497O6;
            c5155q2.m8536q(false);
            Integer valueOf = Integer.valueOf(((Number) m8606z.getValue()).intValue());
            c5155q2.m8506Y(-1224400529);
            int i15 = i12 & 14;
            boolean m8524i = c5155q2.m8524i(context2) | (i15 == 4) | (i13 == 256) | c5155q2.m8520g(m8571Z);
            Object m8497O7 = c5155q2.m8497O();
            if (m8524i || m8497O7 == c5112u2) {
                i10 = i13;
                interfaceC5122Z = interfaceC5122Z3;
                c5112u = c5112u2;
                z8 = false;
                i11 = 32;
                interfaceC5122Z2 = interfaceC5122Z4;
                context = context2;
                m8497O7 = new C9976q6(context, c9132p2, c9426u6, m8571Z, null);
                c5155q2.m8525i0(m8497O7);
            } else {
                interfaceC5122Z2 = interfaceC5122Z4;
                context = context2;
                i10 = i13;
                c5112u = c5112u2;
                interfaceC5122Z = interfaceC5122Z3;
                z8 = false;
                i11 = 32;
            }
            c5155q2.m8536q(z8);
            AbstractC5157r.m8586h(str2, valueOf, (InterfaceC5044e) m8497O7, c5155q2);
            if (c4494j == null || (str = m11206z(c4494j, z8).f42450a) == null) {
                str = ((Boolean) interfaceC5122Z.getValue()).booleanValue() ? "Queued" : null;
            }
            if (!((Boolean) interfaceC5122Z2.getValue()).booleanValue()) {
                List list2 = (List) m8605y.getValue();
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (((C4494J) it2.next()).f17397b == EnumC4493I.f17392p) {
                        }
                    }
                }
                z9 = false;
                if (str == null) {
                    c5155q2.m8506Y(2041804025);
                    AbstractC4237E3.m7395b(str, null, ((C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a)).f38620a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41708g, c5155q2, 0, 1572864, 65530);
                    c5155q2 = c5155q2;
                    c5155q2.m8536q(false);
                } else {
                    c5155q2.m8506Y(2041901830);
                    String str3 = z9 ? "RETRY SAVE ↓" : "SAVE CHAPTER ↓";
                    C3617M c3617m = AbstractC9820Z7.f41707f;
                    long j8 = ((C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a)).f38620a;
                    C7735n c7735n = C7735n.f31624m;
                    c5155q2.m8506Y(-1224400529);
                    final InterfaceC5122Z interfaceC5122Z5 = interfaceC5122Z;
                    final InterfaceC5122Z interfaceC5122Z6 = interfaceC5122Z2;
                    boolean m8524i2 = c5155q2.m8524i(c10207e) | c5155q2.m8520g(interfaceC5122Z5) | c5155q2.m8520g(interfaceC5122Z6) | c5155q2.m8524i(context) | (i15 == 4) | ((i12 & 112) == i11) | (i10 == 256) | c5155q2.m8524i(list);
                    Object m8497O8 = c5155q2.m8497O();
                    if (m8524i2 || m8497O8 == c5112u) {
                        final Context context3 = context;
                        z10 = false;
                        InterfaceC5040a interfaceC5040a = new InterfaceC5040a() { // from class: l5.o6
                            @Override // p186V6.InterfaceC5040a
                            /* renamed from: a */
                            public final Object mo15a() {
                                AbstractC7635F.m13243x(C10207e.this, null, null, new C9985r6(context3, c9132p2, i8, c9426u6, list, interfaceC5122Z5, interfaceC5122Z6, null), 3);
                                return C0900B.f3255a;
                            }
                        };
                        c5155q2.m8525i0(interfaceC5040a);
                        m8497O8 = interfaceC5040a;
                    } else {
                        z10 = false;
                    }
                    c5155q2.m8536q(z10);
                    AbstractC4237E3.m7395b(str3, AbstractC6065a.m10179e(c7735n, false, null, null, (InterfaceC5040a) m8497O8, 7), j8, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q2, 0, 1572864, 65528);
                    c5155q2 = c5155q2;
                    c5155q2.m8536q(z10);
                }
            }
            z9 = true;
            if (str == null) {
            }
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4198w1(c9132p2, i8, c9426u6, list, interfaceC5042c, i9);
        }
    }

    /* renamed from: d */
    public static final void m11184d(C2804E c2804e, InterfaceC7738q interfaceC7738q, C11326B0 c11326b0, String str, C6928a c6928a, C5155q c5155q, int i8) {
        C11326B0 c11326b02;
        C5155q c5155q2;
        InterfaceC7738q interfaceC7738q2;
        C6928a c6928a2;
        c5155q.m8509a0(-310686752);
        int i9 = (c5155q.m8520g(c2804e) ? 4 : 2) | i8;
        if ((i9 & 9363) == 9362 && c5155q.m8487E()) {
            c5155q.m8500S();
            c11326b02 = c11326b0;
            c5155q2 = c5155q;
            interfaceC7738q2 = interfaceC7738q;
            c6928a2 = c6928a;
        } else {
            c11326b02 = c11326b0;
            c5155q2 = c5155q;
            m11185e(AbstractC11324A0.m18540d(c2804e, str, c5155q, (i9 & 14) | 48, 0), interfaceC7738q, c11326b02, null, c6928a, c5155q2, 25008);
            interfaceC7738q2 = interfaceC7738q;
            c6928a2 = c6928a;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0141o(c2804e, interfaceC7738q2, c11326b02, str, c6928a2, i8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x0196, code lost:
    
        if (((r10 & ((~r10) << 6)) & (-9187201950435737472L)) == 0) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0198, code lost:
    
        r24 = -1;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11185e(C11400u0 c11400u0, InterfaceC7738q interfaceC7738q, C11326B0 c11326b0, C11176c c11176c, C6928a c6928a, C5155q c5155q, int i8) {
        int i9;
        C5136g0 c5136g0;
        C11176c c11176c2;
        int i10;
        boolean z8;
        C11176c c11176c3;
        boolean z9;
        C11400u0 c11400u02 = c11400u0;
        InterfaceC7738q interfaceC7738q2 = interfaceC7738q;
        C11326B0 c11326b02 = c11326b0;
        C6928a c6928a2 = c6928a;
        int i11 = i8;
        c5155q.m8509a0(679005231);
        int i12 = (i11 & 6) == 0 ? (c5155q.m8520g(c11400u02) ? 4 : 2) | i11 : i11;
        if ((i11 & 48) == 0) {
            i12 |= c5155q.m8520g(interfaceC7738q2) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= c5155q.m8524i(c11326b02) ? 256 : 128;
        }
        int i13 = i12 | 3072;
        if ((i11 & 24576) == 0) {
            i13 |= c5155q.m8524i(c6928a2) ? 16384 : 8192;
        }
        if ((i13 & 9363) == 9362 && c5155q.m8487E()) {
            c5155q.m8500S();
            c11176c3 = c11176c;
        } else {
            C11176c c11176c4 = C11176c.f47538r;
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            AbstractC2997b abstractC2997b = c11400u02.f48374a;
            Object obj2 = m8497O;
            if (m8497O == obj) {
                C7365r c7365r = new C7365r();
                c7365r.add(abstractC2997b.mo5284c());
                c5155q.m8525i0(c7365r);
                obj2 = c7365r;
            }
            C7365r c7365r2 = (C7365r) obj2;
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == obj) {
                long[] jArr = AbstractC10815F.f46021a;
                m8497O2 = new C10846z();
                c5155q.m8525i0(m8497O2);
            }
            C10846z c10846z = (C10846z) m8497O2;
            Object mo5284c = abstractC2997b.mo5284c();
            C5136g0 c5136g02 = c11400u02.f48377d;
            if (AbstractC5444k.m9023c(mo5284c, c5136g02.getValue())) {
                c5155q.m8506Y(860660313);
                if (c7365r2.size() == 1 && AbstractC5444k.m9023c(c7365r2.get(0), c5136g02.getValue())) {
                    c5155q.m8506Y(860984945);
                    c5155q.m8536q(false);
                    c5155q.m8536q(false);
                }
                c5155q.m8506Y(860794667);
                boolean z10 = (i13 & 14) == 4;
                Object m8497O3 = c5155q.m8497O();
                if (z10 || m8497O3 == obj) {
                    m8497O3 = new C0208P(26, c11400u02);
                    c5155q.m8525i0(m8497O3);
                }
                AbstractC1154w.m2364y0((InterfaceC5042c) m8497O3, c7365r2);
                c10846z.m17462a();
                c5155q.m8536q(false);
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(860990897);
                c5155q.m8536q(false);
            }
            Object value = c5136g02.getValue();
            if (value != null) {
                c10846z.getClass();
                i9 = value.hashCode();
            } else {
                i9 = 0;
            }
            int i14 = i9 * (-862048943);
            int i15 = i14 ^ (i14 << 16);
            int i16 = i15 & 127;
            int i17 = c10846z.f46121d;
            int i18 = (i15 >>> 7) & i17;
            int i19 = 0;
            loop0: while (true) {
                long[] jArr2 = c10846z.f46118a;
                int i20 = i18 >> 3;
                c5136g0 = c5136g02;
                int i21 = (i18 & 7) << 3;
                long j8 = jArr2[i20] >>> i21;
                long j9 = jArr2[i20 + 1] << (64 - i21);
                int i22 = i17;
                c11176c2 = c11176c4;
                long j10 = j8 | (j9 & ((-i21) >> 63));
                int i23 = i19;
                long j11 = (i16 * 72340172838076673L) ^ j10;
                long j12 = (j11 - 72340172838076673L) & (~j11) & (-9187201950435737472L);
                while (true) {
                    if (j12 == 0) {
                        break;
                    }
                    i10 = (i18 + (Long.numberOfTrailingZeros(j12) >> 3)) & i22;
                    if (AbstractC5444k.m9023c(c10846z.f46119b[i10], value)) {
                        break loop0;
                    } else {
                        j12 &= j12 - 1;
                    }
                }
                i19 = i23 + 8;
                i18 = (i18 + i19) & i22;
                c11400u02 = c11400u0;
                interfaceC7738q2 = interfaceC7738q;
                c11326b02 = c11326b0;
                c6928a2 = c6928a;
                i11 = i8;
                i17 = i22;
                c11176c4 = c11176c2;
                c5136g02 = c5136g0;
            }
            if (i10 >= 0) {
                z8 = false;
                c5155q.m8506Y(861812273);
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(861052122);
                ListIterator listIterator = c7365r2.listIterator();
                int i24 = 0;
                while (true) {
                    C1325c c1325c = (C1325c) listIterator;
                    if (!c1325c.hasNext()) {
                        i24 = -1;
                        break;
                    } else if (AbstractC5444k.m9023c(c1325c.next(), c5136g0.getValue())) {
                        break;
                    } else {
                        i24++;
                    }
                }
                if (i24 == -1) {
                    c7365r2.add(c5136g0.getValue());
                } else {
                    c7365r2.set(i24, c5136g0.getValue());
                }
                c10846z.m17462a();
                int size = c7365r2.size();
                for (int i25 = 0; i25 < size; i25++) {
                    Object obj3 = c7365r2.get(i25);
                    c10846z.m17470i(obj3, AbstractC6929b.m12224b(-1426421288, new C0662T(c11400u02, c11326b02, obj3, c6928a2), c5155q));
                }
                z8 = false;
                c5155q.m8536q(false);
            }
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, z8);
            int i26 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, interfaceC7738q2);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i26))) {
                AbstractC10303E.m16437A(i26, c5155q, i26, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            c5155q.m8506Y(-187482432);
            int size2 = c7365r2.size();
            for (int i27 = 0; i27 < size2; i27++) {
                Object obj4 = c7365r2.get(i27);
                c5155q.m8504W(-1081873445, obj4);
                InterfaceC5044e interfaceC5044e = (InterfaceC5044e) c10846z.m17466e(obj4);
                if (interfaceC5044e == null) {
                    c5155q.m8506Y(821713034);
                    z9 = false;
                } else {
                    z9 = false;
                    c5155q.m8506Y(-1081871785);
                    interfaceC5044e.mo3i(c5155q, 0);
                }
                c5155q.m8536q(z9);
                c5155q.m8536q(z9);
            }
            c5155q.m8536q(false);
            c5155q.m8536q(true);
            c11176c3 = c11176c2;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4286P(c11400u02, interfaceC7738q2, c11326b02, c11176c3, c6928a2, i11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0066  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11186f(InterfaceC5040a interfaceC5040a, C7388o c7388o, C6928a c6928a, C5155q c5155q, int i8, int i9) {
        int i10;
        C7388o c7388o2;
        int i11;
        C7388o c7388o3;
        EnumC6458m enumC6458m;
        boolean m8520g;
        Object m8497O;
        int i12;
        C7388o c7388o4;
        EnumC6458m enumC6458m2;
        boolean m8524i;
        Object m8497O2;
        boolean m8524i2;
        Object m8497O3;
        C5154p0 m8541v;
        c5155q.m8509a0(-2032877254);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8524i(interfaceC5040a) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        int i13 = i9 & 2;
        if (i13 != 0) {
            i10 |= 48;
        } else if ((i8 & 48) == 0) {
            c7388o2 = c7388o;
            i10 |= c5155q.m8520g(c7388o2) ? 32 : 16;
            if ((i8 & 384) == 0) {
                i10 |= c5155q.m8524i(c6928a) ? 256 : 128;
            }
            i11 = i10;
            if ((i11 & 147) == 146 || !c5155q.m8487E()) {
                c7388o3 = i13 == 0 ? new C7388o(7) : c7388o2;
                View view = (View) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24552f);
                InterfaceC6447b interfaceC6447b = (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f);
                enumC6458m = (EnumC6458m) c5155q.m8530l(AbstractC1652w0.f5732l);
                C5151o m8570Y = AbstractC5157r.m8570Y(c5155q);
                InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(c6928a, c5155q);
                UUID uuid = (UUID) AbstractC3489c.m6472m0(new Object[0], null, C7376c.f30248o, c5155q, 3072, 6);
                m8520g = c5155q.m8520g(view) | c5155q.m8520g(interfaceC6447b);
                m8497O = c5155q.m8497O();
                Object obj = C5145l.f20694a;
                if (!m8520g || m8497O == obj) {
                    i12 = i11;
                    c7388o4 = c7388o3;
                    enumC6458m2 = enumC6458m;
                    DialogC7390q dialogC7390q = new DialogC7390q(interfaceC5040a, c7388o4, view, enumC6458m2, interfaceC6447b, uuid);
                    C6928a c6928a2 = new C6928a(new C4384l(3, m8571Z), true, 488261145);
                    C7387n c7387n = dialogC7390q.f30283s;
                    c7387n.setParentCompositionContext(m8570Y);
                    c7387n.f30272v.setValue(c6928a2);
                    c7387n.f30274x = true;
                    c7387n.m3501d();
                    c5155q.m8525i0(dialogC7390q);
                    m8497O = dialogC7390q;
                } else {
                    i12 = i11;
                    c7388o4 = c7388o3;
                    enumC6458m2 = enumC6458m;
                }
                DialogC7390q dialogC7390q2 = (DialogC7390q) m8497O;
                m8524i = c5155q.m8524i(dialogC7390q2);
                m8497O2 = c5155q.m8497O();
                if (!m8524i || m8497O2 == obj) {
                    m8497O2 = new C7374a(dialogC7390q2, 0);
                    c5155q.m8525i0(m8497O2);
                }
                AbstractC5157r.m8576c(dialogC7390q2, (InterfaceC5042c) m8497O2, c5155q);
                m8524i2 = c5155q.m8524i(dialogC7390q2) | ((i12 & 14) != 4) | ((i12 & 112) != 32) | c5155q.m8520g(enumC6458m2);
                m8497O3 = c5155q.m8497O();
                if (!m8524i2 || m8497O3 == obj) {
                    C7388o c7388o5 = c7388o4;
                    Object c1814k = new C1814K(dialogC7390q2, interfaceC5040a, c7388o5, enumC6458m2, 3);
                    c7388o4 = c7388o5;
                    c5155q.m8525i0(c1814k);
                    m8497O3 = c1814k;
                }
                AbstractC5157r.m8591k((InterfaceC5040a) m8497O3, c5155q);
                c7388o2 = c7388o4;
            } else {
                c5155q.m8500S();
            }
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C0657N(interfaceC5040a, c7388o2, c6928a, i8, i9);
                return;
            }
            return;
        }
        c7388o2 = c7388o;
        if ((i8 & 384) == 0) {
        }
        i11 = i10;
        if ((i11 & 147) == 146) {
        }
        if (i13 == 0) {
        }
        View view2 = (View) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24552f);
        InterfaceC6447b interfaceC6447b2 = (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f);
        enumC6458m = (EnumC6458m) c5155q.m8530l(AbstractC1652w0.f5732l);
        C5151o m8570Y2 = AbstractC5157r.m8570Y(c5155q);
        InterfaceC5122Z m8571Z2 = AbstractC5157r.m8571Z(c6928a, c5155q);
        UUID uuid2 = (UUID) AbstractC3489c.m6472m0(new Object[0], null, C7376c.f30248o, c5155q, 3072, 6);
        m8520g = c5155q.m8520g(view2) | c5155q.m8520g(interfaceC6447b2);
        m8497O = c5155q.m8497O();
        Object obj2 = C5145l.f20694a;
        if (m8520g) {
        }
        i12 = i11;
        c7388o4 = c7388o3;
        enumC6458m2 = enumC6458m;
        DialogC7390q dialogC7390q3 = new DialogC7390q(interfaceC5040a, c7388o4, view2, enumC6458m2, interfaceC6447b2, uuid2);
        C6928a c6928a22 = new C6928a(new C4384l(3, m8571Z2), true, 488261145);
        C7387n c7387n2 = dialogC7390q3.f30283s;
        c7387n2.setParentCompositionContext(m8570Y2);
        c7387n2.f30272v.setValue(c6928a22);
        c7387n2.f30274x = true;
        c7387n2.m3501d();
        c5155q.m8525i0(dialogC7390q3);
        m8497O = dialogC7390q3;
        DialogC7390q dialogC7390q22 = (DialogC7390q) m8497O;
        m8524i = c5155q.m8524i(dialogC7390q22);
        m8497O2 = c5155q.m8497O();
        if (!m8524i) {
        }
        m8497O2 = new C7374a(dialogC7390q22, 0);
        c5155q.m8525i0(m8497O2);
        AbstractC5157r.m8576c(dialogC7390q22, (InterfaceC5042c) m8497O2, c5155q);
        m8524i2 = c5155q.m8524i(dialogC7390q22) | ((i12 & 14) != 4) | ((i12 & 112) != 32) | c5155q.m8520g(enumC6458m2);
        m8497O3 = c5155q.m8497O();
        if (!m8524i2) {
        }
        C7388o c7388o52 = c7388o4;
        Object c1814k2 = new C1814K(dialogC7390q22, interfaceC5040a, c7388o52, enumC6458m2, 3);
        c7388o4 = c7388o52;
        c5155q.m8525i0(c1814k2);
        m8497O3 = c1814k2;
        AbstractC5157r.m8591k((InterfaceC5040a) m8497O3, c5155q);
        c7388o2 = c7388o4;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: g */
    public static final void m11187g(final List list, final int i8, final String str, C0799B c0799b, final InterfaceC5042c interfaceC5042c, final InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, C5155q c5155q, final int i9, final int i10) {
        int i11;
        boolean z8;
        C7735n c7735n;
        Object c8073d2;
        Integer num;
        Object obj;
        C7735n c7735n2;
        boolean z9;
        C10257p c10257p;
        InterfaceC5122Z interfaceC5122Z;
        InterfaceC5122Z interfaceC5122Z2;
        C0396I c0396i;
        C5155q c5155q2;
        final C0799B c0799b2;
        final InterfaceC7738q interfaceC7738q2;
        AbstractC5444k.m9028h(list, "episodes");
        AbstractC5444k.m9028h(interfaceC5042c, "onSelectEpisode");
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        c5155q.m8509a0(-205883601);
        int i12 = (c5155q.m8524i(list) ? 4 : 2) | i9 | (c5155q.m8516e(i8) ? 32 : 16) | (c5155q.m8520g(str) ? 256 : 128);
        int i13 = i10 & 8;
        if (i13 != 0) {
            i11 = i12 | 3072;
        } else {
            i11 = i12 | ((i9 & 4096) == 0 ? c5155q.m8520g(c0799b) : c5155q.m8524i(c0799b) ? 2048 : 1024);
        }
        int i14 = i11 | (c5155q.m8524i(interfaceC5042c) ? 16384 : 8192) | (c5155q.m8524i(interfaceC5040a) ? 131072 : 65536) | 1572864;
        if ((599187 & i14) == 599186 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q2 = interfaceC7738q;
            c0799b2 = c0799b;
            c5155q2 = c5155q;
        } else {
            C0799B c0799b3 = i13 != 0 ? null : c0799b;
            C7735n c7735n3 = C7735n.f31624m;
            AbstractC3489c.m6447a(false, interfaceC5040a, c5155q, (i14 >> 12) & 112, 1);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10145N, c5155q);
            InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(C2880c2.f10197X1, c5155q);
            c5155q.m8506Y(-1633490746);
            boolean m8520g = c5155q.m8520g(list) | ((i14 & 896) == 256);
            Object m8497O = c5155q.m8497O();
            Object obj2 = C5145l.f20694a;
            if (m8520g || m8497O == obj2) {
                m8497O = AbstractC3780G1.m7016c0(str, list);
                c5155q.m8525i0(m8497O);
            }
            String str2 = (String) m8497O;
            boolean m7239y = AbstractC4069E1.m7239y(c5155q, false, 5004770, list);
            Object m8497O2 = c5155q.m8497O();
            C5112U c5112u = C5112U.f20651r;
            if (m7239y || m8497O2 == obj2) {
                m8497O2 = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m8497O2;
            boolean m7239y2 = AbstractC4069E1.m7239y(c5155q, false, 5004770, list);
            Object m8497O3 = c5155q.m8497O();
            if (m7239y2 || m8497O3 == obj2) {
                m8497O3 = AbstractC3489c.m6435O(list);
                c5155q.m8525i0(m8497O3);
            }
            List list2 = (List) m8497O3;
            c5155q.m8536q(false);
            EpisodeItem episodeItem = (EpisodeItem) AbstractC1147p.m2302N0(i8, list);
            c5155q.m8506Y(-1633490746);
            boolean m8520g2 = c5155q.m8520g(list2) | c5155q.m8520g(episodeItem);
            Object m8497O4 = c5155q.m8497O();
            if (m8520g2 || m8497O4 == obj2) {
                int m6485v = AbstractC3489c.m6485v(episodeItem != null ? Double.valueOf(episodeItem.getNumber()) : null, list2);
                int size = list2.size() - 1;
                if (size < 0) {
                    size = 0;
                }
                z8 = false;
                m8497O4 = Integer.valueOf(AbstractC3487a.m6301E(m6485v, 0, size));
                c5155q.m8525i0(m8497O4);
            } else {
                z8 = false;
            }
            int intValue = ((Number) m8497O4).intValue();
            c5155q.m8536q(z8);
            Integer num2 = (Integer) interfaceC5122Z3.getValue();
            int intValue2 = num2 != null ? num2.intValue() : intValue;
            c5155q.m8506Y(5004770);
            boolean m8520g3 = c5155q.m8520g(list);
            Object m8497O5 = c5155q.m8497O();
            if (m8520g3 || m8497O5 == obj2) {
                C1123E m2338x1 = AbstractC1147p.m2338x1(list);
                int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m2338x1, 10));
                c7735n = c7735n3;
                if (m2224c0 < 16) {
                    m2224c0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
                Iterator it = m2338x1.iterator();
                while (true) {
                    C1134c c1134c = (C1134c) it;
                    if (!((Iterator) c1134c.f3941o).hasNext()) {
                        break;
                    }
                    C1122D c1122d = (C1122D) c1134c.next();
                    linkedHashMap.put(((EpisodeItem) c1122d.f3916b).getPipeId(), Integer.valueOf(c1122d.f3915a));
                }
                c5155q.m8525i0(linkedHashMap);
                m8497O5 = linkedHashMap;
            } else {
                c7735n = c7735n3;
            }
            Map map = (Map) m8497O5;
            c5155q.m8536q(false);
            C0396I m974a = AbstractC0400M.m974a(0, 3, c5155q);
            c5155q.m8506Y(1849434622);
            Object m8497O6 = c5155q.m8497O();
            if (m8497O6 == obj2) {
                m8497O6 = AbstractC0203L.m520u(c5155q);
            }
            C10257p c10257p2 = (C10257p) m8497O6;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == obj2) {
                m507h = AbstractC0203L.m520u(c5155q);
            }
            C10257p c10257p3 = (C10257p) m507h;
            Object m507h2 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h2 == obj2) {
                m507h2 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m507h2);
            }
            InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) m507h2;
            c5155q.m8536q(false);
            Integer valueOf = Integer.valueOf(i8);
            c5155q.m8506Y(-1224400529);
            boolean m8524i = c5155q.m8524i(list2) | c5155q.m8516e(intValue) | c5155q.m8524i(list) | c5155q.m8524i(map) | ((i14 & 112) == 32) | c5155q.m8520g(m974a) | c5155q.m8520g(m8606z2);
            Object m8497O7 = c5155q.m8497O();
            if (m8524i || m8497O7 == obj2) {
                num = valueOf;
                obj = obj2;
                c7735n2 = c7735n;
                z9 = false;
                c10257p = c10257p3;
                interfaceC5122Z = m8606z2;
                interfaceC5122Z2 = interfaceC5122Z4;
                c8073d2 = new C8073d2(list2, intValue, list, m974a, map, i8, interfaceC5122Z, c10257p2, interfaceC5122Z2, c10257p, null);
                c0396i = m974a;
                map = map;
                list2 = list2;
                c5155q.m8525i0(c8073d2);
            } else {
                c0396i = m974a;
                interfaceC5122Z2 = interfaceC5122Z4;
                obj = obj2;
                num = valueOf;
                c8073d2 = m8497O7;
                c7735n2 = c7735n;
                z9 = false;
                c10257p = c10257p3;
                interfaceC5122Z = m8606z2;
            }
            c5155q.m8536q(z9);
            AbstractC5157r.m8586h(list2, num, (InterfaceC5044e) c8073d2, c5155q);
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(AbstractC6065a.m10176b(AbstractC6079e.f24408c, C10548x.m17061c(0.55f, C10548x.f44714b), AbstractC10513V.f44630a), false, null, null, interfaceC5040a, 7);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, z9);
            int i15 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10179e);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a2 = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a2);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i15))) {
                AbstractC10303E.m16437A(i15, c5155q, i15, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            InterfaceC7738q m10225p = AbstractC6079e.m10225p(AbstractC6079e.m10212c(C6076b.f24403a.mo590a(c7735n2, C7723b.f31604r), 1.0f), 420);
            c5155q.m8506Y(1849434622);
            Object m8497O8 = c5155q.m8497O();
            if (m8497O8 == obj) {
                m8497O8 = new C2294V9(24);
                c5155q.m8525i0(m8497O8);
            }
            c5155q.m8536q(z9);
            InterfaceC7738q m10179e2 = AbstractC6065a.m10179e(m10225p, false, null, null, (InterfaceC5040a) m8497O8, 6);
            long j8 = AbstractC8164m3.f34807a;
            C0799B c0799b4 = c0799b3;
            C8123i2 c8123i2 = new C8123i2(interfaceC5122Z2, list2, intValue2, list, c10257p, interfaceC5040a, interfaceC5122Z, c0396i, str2, m8606z, map, i8, c0799b4, interfaceC5042c, interfaceC5122Z3, c10257p2);
            c5155q2 = c5155q;
            AbstractC4358f3.m7462a(m10179e2, AbstractC8164m3.f34808b, j8, 0L, 8, 0.0f, null, AbstractC6929b.m12224b(1541801872, c8123i2, c5155q2), c5155q2, 12607488, 104);
            c5155q2.m8536q(true);
            c0799b2 = c0799b4;
            interfaceC7738q2 = c7735n2;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: i5.Z1
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i9 | 1);
                    InterfaceC7738q interfaceC7738q3 = interfaceC7738q2;
                    AbstractC6463r.m11187g(list, i8, str, c0799b2, interfaceC5042c, interfaceC5040a, interfaceC7738q3, (C5155q) obj3, m8587h0, i10);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* renamed from: h */
    public static final void m11188h(final EpisodeItem episodeItem, final String str, final boolean z8, final boolean z9, final float f8, final C10257p c10257p, final InterfaceC5040a interfaceC5040a, C7735n c7735n, C5155q c5155q, final int i8) {
        long j8;
        long j9;
        C3617M c3617m;
        long m17061c;
        C1388j c1388j;
        C1386i c1386i;
        C1386i c1386i2;
        float f9;
        C1386i c1386i3;
        ?? r52;
        C5155q c5155q2;
        final C7735n c7735n2;
        C5155q c5155q3;
        C5155q c5155q4 = c5155q;
        c5155q4.m8509a0(-1036544631);
        int i9 = i8 | (c5155q4.m8520g(episodeItem) ? 4 : 2) | (c5155q4.m8520g(str) ? 32 : 16) | (c5155q4.m8522h(z8) ? 256 : 128) | (c5155q4.m8522h(z9) ? 2048 : 1024) | (c5155q4.m8514d(f8) ? 16384 : 8192) | (c5155q4.m8520g(c10257p) ? 131072 : 65536) | (c5155q4.m8524i(interfaceC5040a) ? 1048576 : 524288) | 12582912;
        if ((4793491 & i9) == 4793490 && c5155q4.m8487E()) {
            c5155q4.m8500S();
            c7735n2 = c7735n;
            c5155q3 = c5155q4;
        } else {
            C7735n c7735n3 = C7735n.f31624m;
            long m16895e = z9 ? AbstractC10513V.m16895e(4281019185L) : AbstractC10513V.m16895e(4279703322L);
            if (z9) {
                j8 = m16895e;
                j9 = C10548x.m17061c(0.55f, C10548x.f44717e);
            } else {
                j8 = m16895e;
                j9 = C10548x.f44720h;
            }
            InterfaceC7738q m10257b = AbstractC6093a.m10257b(AbstractC6079e.m10214e(c7735n3, 1.0f), c10257p);
            c5155q4.m8506Y(5004770);
            long j10 = j9;
            boolean z10 = (i9 & 3670016) == 1048576;
            Object m8497O = c5155q4.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (z10 || m8497O == c5112u) {
                m8497O = new C3513d(9, interfaceC5040a);
                c5155q4.m8525i0(m8497O);
            }
            c5155q4.m8536q(false);
            float f10 = 10;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC3682f.m6850c(AbstractC6097a.m10269b(m10257b, (InterfaceC5042c) m8497O), AbstractC1523g.m3266b(f10), 1.03f, c5155q, 384, 4), AbstractC1523g.m3266b(f10));
            C2792A c2792a = AbstractC10513V.f44630a;
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(AbstractC10102f.m16044K(AbstractC6065a.m10176b(m16047N, j8, c2792a), (float) 1.5d, j10, AbstractC1523g.m3266b(f10)), false, null, null, interfaceC5040a, 7);
            c5155q.m8506Y(5004770);
            boolean z11 = (i9 & 57344) == 16384;
            Object m8497O2 = c5155q.m8497O();
            if (z11 || m8497O2 == c5112u) {
                m8497O2 = new C8043a2(0, f8);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC3225m.m5612a(m10179e, false, (InterfaceC5042c) m8497O2), 8);
            C7729h c7729h = C7723b.f31609w;
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(f10), c7729h, c5155q, 54);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10197h);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j2);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i4 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m589b);
            C1386i c1386i5 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i5, c5155q, m8533n);
            C1386i c1386i6 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i6);
            }
            C1386i c1386i7 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i7, c5155q, m13360c);
            C0269z0 c0269z0 = C0269z0.f889a;
            String displayNumber = episodeItem.getDisplayNumber();
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            C3617M c3617m2 = ((C4272L3) c5155q.m8530l(c5115v0)).f16153n;
            C4871t c4871t = C4871t.f19475v;
            if (z9) {
                m17061c = C10548x.f44717e;
                c3617m = c3617m2;
            } else {
                c3617m = c3617m2;
                m17061c = C10548x.m17061c(0.7f, C10548x.f44717e);
            }
            AbstractC4237E3.m7395b(displayNumber, AbstractC6079e.m10225p(c7735n3, 28), m17061c, 0L, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 196656, 0, 65496);
            C4871t c4871t2 = c4871t;
            InterfaceC7738q m10193d = AbstractC6075a.m10193d(AbstractC6079e.m10225p(c7735n3, 80), 1.7777778f);
            float f11 = 6;
            InterfaceC7738q m16047N2 = AbstractC10102f.m16047N(m10193d, AbstractC1523g.m3266b(f11));
            long j11 = C10548x.f44714b;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N2, C10548x.m17061c(0.4f, j11), c2792a);
            C7730i c7730i = C7723b.f31603q;
            InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
            int i11 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10176b);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c1388j = c1388j2;
                c5155q.m8532m(c1388j);
            } else {
                c1388j = c1388j2;
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m587e);
            AbstractC5157r.m8579d0(c1386i5, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                c1386i = c1386i6;
                AbstractC10303E.m16437A(i11, c5155q, i11, c1386i);
            } else {
                c1386i = c1386i6;
            }
            AbstractC5157r.m8579d0(c1386i7, c5155q, m13360c2);
            C6076b c6076b = C6076b.f24403a;
            String image = episodeItem.getImage();
            if (image == null) {
                image = str;
            }
            FillElement fillElement = AbstractC6079e.f24408c;
            C1386i c1386i8 = c1386i;
            AbstractC3780G1.m7041u(image, z8, fillElement, null, true, c5155q, ((i9 >> 3) & 112) | 24960, 8);
            c5155q.m8506Y(1001539867);
            if (z9) {
                InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(fillElement, C10548x.m17061c(0.55f, j11), c2792a);
                InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i, false);
                int i12 = c5155q.f20740P;
                InterfaceC5142j0 m8533n3 = c5155q.m8533n();
                InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10176b2);
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q, m587e2);
                AbstractC5157r.m8579d0(c1386i5, c5155q, m8533n3);
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                    c1386i3 = c1386i8;
                    AbstractC10303E.m16437A(i12, c5155q, i12, c1386i3);
                } else {
                    c1386i3 = c1386i8;
                }
                AbstractC5157r.m8579d0(c1386i7, c5155q, m13360c3);
                f9 = f11;
                c1386i2 = c1386i4;
                AbstractC3780G1.m7043w(null, 4, ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a, (float) 3.5d, 18, c5155q, 27696, 1);
                r52 = 1;
                c5155q.m8536q(true);
            } else {
                c1386i2 = c1386i4;
                f9 = f11;
                c1386i3 = c1386i8;
                r52 = 1;
            }
            c5155q.m8536q(false);
            AbstractC3488b.m6402j(f8, (i9 >> 12) & 14, c5155q, AbstractC6079e.m10214e(c6076b.mo590a(c7735n3, C7723b.f31606t), 1.0f));
            c5155q.m8536q(r52);
            InterfaceC7738q mo536a = c0269z0.mo536a(c7735n3, 1.0f, r52);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            int i13 = c5155q.f20740P;
            InterfaceC5142j0 m8533n4 = c5155q.m8533n();
            InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q, mo536a);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q, m591a);
            AbstractC5157r.m8579d0(c1386i5, c5155q, m8533n4);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i13))) {
                AbstractC10303E.m16437A(i13, c5155q, i13, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i7, c5155q, m13360c4);
            C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f806a, c7729h, c5155q, 48);
            int i14 = c5155q.f20740P;
            InterfaceC5142j0 m8533n5 = c5155q.m8533n();
            InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q, c7735n3);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q, m589b2);
            AbstractC5157r.m8579d0(c1386i5, c5155q, m8533n5);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i14))) {
                AbstractC10303E.m16437A(i14, c5155q, i14, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i7, c5155q, m13360c5);
            String distinctTitle = episodeItem.getDistinctTitle();
            if (distinctTitle == null) {
                distinctTitle = AbstractC5147m.m8427F("Episode ", episodeItem.getDisplayNumber());
            }
            C3617M c3617m3 = ((C4272L3) c5155q.m8530l(c5115v0)).f16150k;
            if (!z9) {
                c4871t2 = C4871t.f19473t;
            }
            AbstractC4237E3.m7395b(distinctTitle, c0269z0.mo536a(c7735n3, 1.0f, false), C10548x.f44717e, 0L, c4871t2, null, 0L, null, 0L, 2, false, 1, 0, null, c3617m3, c5155q, 0, 3120, 55256);
            C5155q c5155q5 = c5155q;
            c5155q5.m8506Y(1403997979);
            if (z9) {
                AbstractC4759u.m7893n(c5155q5, AbstractC6079e.m10225p(c7735n3, f9));
                AbstractC3780G1.m7043w(null, 3, ((C4370i0) c5155q5.m8530l(AbstractC4380k0.f16860a)).f16768a, (float) 2.5d, 12, c5155q5, 27696, 1);
            }
            c5155q5.m8536q(false);
            c5155q5.m8536q(r52);
            c5155q5.m8506Y(350910681);
            if (episodeItem.getFiller()) {
                AbstractC3488b.m6392e(48, r52, c5155q5, null, r52);
            }
            c5155q5.m8536q(false);
            if (f8 >= 0.999f) {
                c5155q5.m8506Y(-2006537630);
                AbstractC4237E3.m7395b("Watched", null, ((C4370i0) c5155q5.m8530l(AbstractC4380k0.f16860a)).f16768a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q5.m8530l(c5115v0)).f16154o, c5155q, 6, 0, 65530);
                C5155q c5155q6 = c5155q;
                c5155q6.m8536q(false);
                c5155q2 = c5155q6;
            } else if (f8 > 0.01f) {
                c5155q5.m8506Y(-2006282624);
                AbstractC4237E3.m7395b(AbstractC0203L.m511l((int) (100 * f8), "% watched"), null, C10548x.m17061c(0.65f, C10548x.f44717e), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q5.m8530l(c5115v0)).f16154o, c5155q, 384, 0, 65530);
                C5155q c5155q7 = c5155q;
                c5155q7.m8536q(false);
                c5155q2 = c5155q7;
            } else {
                c5155q5.m8506Y(-2006037569);
                c5155q5.m8536q(false);
                c5155q2 = c5155q5;
            }
            c5155q2.m8536q(r52);
            c5155q2.m8536q(r52);
            c7735n2 = c7735n3;
            c5155q3 = c5155q2;
        }
        C5154p0 m8541v = c5155q3.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(str, z8, z9, f8, c10257p, interfaceC5040a, c7735n2, i8) { // from class: i5.b2

                /* renamed from: n */
                public final /* synthetic */ String f33898n;

                /* renamed from: o */
                public final /* synthetic */ boolean f33899o;

                /* renamed from: p */
                public final /* synthetic */ boolean f33900p;

                /* renamed from: q */
                public final /* synthetic */ float f33901q;

                /* renamed from: r */
                public final /* synthetic */ C10257p f33902r;

                /* renamed from: s */
                public final /* synthetic */ InterfaceC5040a f33903s;

                /* renamed from: t */
                public final /* synthetic */ C7735n f33904t;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1);
                    EpisodeItem episodeItem2 = EpisodeItem.this;
                    InterfaceC5040a interfaceC5040a2 = this.f33903s;
                    C7735n c7735n4 = this.f33904t;
                    AbstractC6463r.m11188h(episodeItem2, this.f33898n, this.f33899o, this.f33900p, this.f33901q, this.f33902r, interfaceC5040a2, c7735n4, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: i */
    public static final void m11189i(final EpisodeItem episodeItem, final boolean z8, final float f8, final C10257p c10257p, final InterfaceC5040a interfaceC5040a, final InterfaceC7738q interfaceC7738q, C5155q c5155q, final int i8) {
        C5112U c5112u;
        long j8;
        C7735n c7735n;
        boolean z9;
        boolean z10;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(431726810);
        int i9 = i8 | (c5155q2.m8520g(episodeItem) ? 4 : 2) | (c5155q2.m8522h(z8) ? 32 : 16) | (c5155q2.m8514d(f8) ? 256 : 128) | (c5155q2.m8520g(c10257p) ? 2048 : 1024) | (c5155q2.m8524i(interfaceC5040a) ? 16384 : 8192) | (c5155q2.m8520g(interfaceC7738q) ? 131072 : 65536);
        if ((74899 & i9) == 74898 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n2 = C7735n.f31624m;
            C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
            InterfaceC7738q m10257b = AbstractC6093a.m10257b(AbstractC6075a.m10193d(interfaceC7738q, 1.35f), c10257p);
            c5155q2.m8506Y(5004770);
            boolean z11 = (57344 & i9) == 16384;
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u2 = C5145l.f20694a;
            if (z11 || m8497O == c5112u2) {
                m8497O = new C3513d(10, interfaceC5040a);
                c5155q2.m8525i0(m8497O);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10269b = AbstractC6097a.m10269b(m10257b, (InterfaceC5042c) m8497O);
            float f9 = 10;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC3692p.m6856a(m10269b, m6858c, AbstractC1523g.m3266b(f9), 1.06f, c5155q, 3072, 0), AbstractC1523g.m3266b(f9)), m6858c.m6859a(AbstractC10513V.m16895e(z8 ? 4281019185L : 4279703322L)), AbstractC10513V.f44630a);
            float f10 = (float) 1.5d;
            if (z8) {
                c5112u = c5112u2;
                j8 = C10548x.m17061c(0.55f, C10548x.f44717e);
            } else {
                c5112u = c5112u2;
                j8 = C10548x.f44720h;
            }
            C5112U c5112u3 = c5112u;
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(AbstractC10102f.m16044K(m10176b, f10, j8, AbstractC1523g.m3266b(f9)), false, null, null, interfaceC5040a, 7);
            c5155q.m8506Y(-1633490746);
            boolean z12 = ((i9 & 14) == 4) | ((i9 & 896) == 256);
            Object m8497O2 = c5155q.m8497O();
            if (z12 || m8497O2 == c5112u3) {
                m8497O2 = new C6550o(f8, 1, episodeItem);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m5612a = AbstractC3225m.m5612a(m10179e, false, (InterfaceC5042c) m8497O2);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m5612a);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            C6076b c6076b = C6076b.f24403a;
            AbstractC4237E3.m7395b(episodeItem.getDisplayNumber(), null, m6858c.m6864f(C10548x.f44717e), 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16147h, c5155q, 196608, 0, 65498);
            c5155q2 = c5155q;
            c5155q2.m8506Y(685093816);
            if (episodeItem.getFiller()) {
                c7735n = c7735n2;
                z9 = false;
                z10 = true;
                AbstractC3488b.m6392e(48, 0, c5155q2, AbstractC6075a.m10197h(c6076b.mo590a(c7735n, C7723b.f31601o), 5), true);
            } else {
                c7735n = c7735n2;
                z9 = false;
                z10 = true;
            }
            c5155q2.m8536q(z9);
            c5155q2.m8506Y(685100135);
            if (f8 >= 0.999f) {
                AbstractC4239F0.m7398b(AbstractC1302e.m2744z(), null, AbstractC6079e.m10221l(AbstractC6075a.m10197h(c6076b.mo590a(c7735n, C7723b.f31599m), 5), 16), m6858c.m6864f(((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a), c5155q2, 48, 0);
            }
            c5155q2.m8536q(false);
            AbstractC3488b.m6402j(f8, (i9 >> 6) & 14, c5155q2, AbstractC6079e.m10214e(c6076b.mo590a(c7735n, C7723b.f31606t), 1.0f));
            c5155q2.m8536q(z10);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(z8, f8, c10257p, interfaceC5040a, interfaceC7738q, i8) { // from class: i5.c2

                /* renamed from: n */
                public final /* synthetic */ boolean f33972n;

                /* renamed from: o */
                public final /* synthetic */ float f33973o;

                /* renamed from: p */
                public final /* synthetic */ C10257p f33974p;

                /* renamed from: q */
                public final /* synthetic */ InterfaceC5040a f33975q;

                /* renamed from: r */
                public final /* synthetic */ InterfaceC7738q f33976r;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1);
                    EpisodeItem episodeItem2 = EpisodeItem.this;
                    InterfaceC5040a interfaceC5040a2 = this.f33975q;
                    InterfaceC7738q interfaceC7738q2 = this.f33976r;
                    AbstractC6463r.m11189i(episodeItem2, this.f33972n, this.f33973o, this.f33974p, interfaceC5040a2, interfaceC7738q2, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: j */
    public static final void m11190j(C9181U7 c9181u7, C5155q c5155q, int i8) {
        AbstractC5444k.m9028h(c9181u7, "session");
        c5155q.m8509a0(-940563677);
        int i9 = i8 | (c5155q.m8520g(c9181u7) ? 4 : 2);
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C9261d3 m15101a = C9261d3.f39033e.m15101a((Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b));
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z((C9497U) m15101a.f39038d, c5155q);
            Object[] objArr = new Object[0];
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = new C9405s3(20);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr, null, (InterfaceC5040a) m8497O, c5155q, 3072, 6);
            Object[] objArr2 = new Object[0];
            c5155q.m8506Y(1849434622);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == obj) {
                m8497O2 = new C9405s3(23);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr2, null, (InterfaceC5040a) m8497O2, c5155q, 3072, 6);
            C0230g m577h = AbstractC0240l.m577h(6);
            C7735n c7735n = C7735n.f31624m;
            C0181A m591a = AbstractC0266y.m591a(m577h, C7723b.f31611y, c5155q, 6);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, c7735n);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            float f8 = 16;
            AbstractC9778V1.m15956r("My playlists", AbstractC6075a.m10199j(c7735n, f8, 0.0f, 2), null, c5155q, 54, 12);
            C0253r0 m10190a = AbstractC6075a.m10190a(2, f8);
            C0230g m577h2 = AbstractC0240l.m577h(8);
            c5155q.m8506Y(-1746271574);
            boolean m8520g = c5155q.m8520g(interfaceC5122Z) | c5155q.m8520g(m8606z) | ((i9 & 14) == 4);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g || m8497O3 == obj) {
                m8497O3 = new C7267i0(interfaceC5122Z, m8606z, c9181u7);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19527d(null, null, m10190a, false, m577h2, null, null, false, (InterfaceC5042c) m8497O3, c5155q, 24960, 235);
            c5155q.m8536q(true);
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                c5155q.m8506Y(5004770);
                boolean m8520g2 = c5155q.m8520g(interfaceC5122Z);
                Object m8497O4 = c5155q.m8497O();
                if (m8520g2 || m8497O4 == obj) {
                    m8497O4 = new C9935m1(16, interfaceC5122Z);
                    c5155q.m8525i0(m8497O4);
                }
                c5155q.m8536q(false);
                AbstractC4283O0.m7419a((InterfaceC5040a) m8497O4, AbstractC6929b.m12224b(-1690812240, new C3920m2(m15101a, interfaceC5122Z2, interfaceC5122Z, 20), c5155q), null, AbstractC6929b.m12224b(-1202765134, new C3021Q(14, interfaceC5122Z), c5155q), AbstractC9834b2.f41798c, AbstractC6929b.m12224b(1676789173, new C3021Q(15, interfaceC5122Z2), c5155q), null, 0L, 0L, 0L, 0L, 0.0f, null, c5155q, 1772592, 16276);
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C10042y0(c9181u7, i8, 8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0337 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0382 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0273 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x019b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0121 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0145 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0222 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0244 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02bb  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11191k(final C9181U7 c9181u7, final C9132P2 c9132p2, final int i8, final String str, final List list, long j8, String str2, C5155q c5155q, final int i9, final int i10) {
        int i11;
        long j9;
        int i12;
        String str3;
        int i13;
        Object m8497O;
        Object obj;
        EnumC9062H4 enumC9062H4;
        C10207e c10207e;
        boolean z8;
        boolean m8520g;
        Object m8497O2;
        boolean m8520g2;
        Object m8497O3;
        Iterator it;
        String str4;
        Object obj2;
        C4494J c4494j;
        boolean m8524i;
        Object m8497O4;
        long j10;
        boolean z9;
        boolean m8520g3;
        Object m8497O5;
        InterfaceC5122Z interfaceC5122Z;
        boolean m8520g4;
        Object m8497O6;
        Iterator it2;
        Object obj3;
        C4494J c4494j2;
        int i14;
        String str5;
        String str6;
        boolean m8520g5;
        Object m8497O7;
        InterfaceC5122Z interfaceC5122Z2;
        boolean z10;
        C5155q c5155q2;
        final String str7;
        String str8;
        C4508i c4508i;
        C5154p0 m8541v;
        AbstractC5444k.m9028h(c9181u7, "session");
        AbstractC5444k.m9028h(c9132p2, "item");
        AbstractC5444k.m9028h(str, "label");
        AbstractC5444k.m9028h(list, "parts");
        c5155q.m8509a0(963423824);
        int i15 = (c5155q.m8520g(c9181u7) ? 4 : 2) | i9 | (c5155q.m8520g(c9132p2) ? 32 : 16);
        if ((i9 & 384) == 0) {
            i11 = i8;
            i15 |= c5155q.m8516e(i11) ? 256 : 128;
        } else {
            i11 = i8;
        }
        if ((i9 & 3072) == 0) {
            i15 |= c5155q.m8520g(str) ? 2048 : 1024;
        }
        int i16 = i15 | (c5155q.m8524i(list) ? 16384 : 8192);
        int i17 = i10 & 32;
        if (i17 != 0) {
            i16 |= 196608;
        } else if ((196608 & i9) == 0) {
            j9 = j8;
            i16 |= c5155q.m8518f(j9) ? 131072 : 65536;
            i12 = i10 & 64;
            if (i12 == 0) {
                i16 |= 1572864;
            } else if ((1572864 & i9) == 0) {
                str3 = str2;
                i16 |= c5155q.m8520g(str3) ? 1048576 : 524288;
                i13 = i16;
                if ((i13 & 599187) == 599186 || !c5155q.m8487E()) {
                    if (i17 != 0) {
                        j9 = 0;
                    }
                    String str9 = i12 != 0 ? "Download" : str3;
                    Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
                    m8497O = c5155q.m8497O();
                    obj = C5145l.f20694a;
                    if (m8497O == obj) {
                        m8497O = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
                    }
                    C10207e c10207e2 = ((C5171y) m8497O).f20858m;
                    enumC9062H4 = c9181u7.f38639a;
                    int i18 = enumC9062H4.f37946m;
                    if (enumC9062H4 == EnumC9062H4.f37943x) {
                        c10207e = c10207e2;
                        z8 = true;
                    } else {
                        c10207e = c10207e2;
                        z8 = false;
                    }
                    C10207e c10207e3 = c10207e;
                    C9462y6 c9462y6 = new C9462y6(i18, c9132p2, i11, str, list, j9, null, z8, 448);
                    c5155q.m8506Y(5004770);
                    m8520g = c5155q.m8520g(context);
                    m8497O2 = c5155q.m8497O();
                    if (!m8520g || m8497O2 == obj) {
                        AbstractC5444k.m9028h(context, "context");
                        m8497O2 = C4757s.m7851g(context);
                        c5155q.m8525i0(m8497O2);
                    }
                    AbstractC4495K abstractC4495K = (AbstractC4495K) m8497O2;
                    c5155q.m8536q(false);
                    Object m15700c = c9462y6.m15700c();
                    c5155q.m8506Y(5004770);
                    m8520g2 = c5155q.m8520g(m15700c);
                    m8497O3 = c5155q.m8497O();
                    if (!m8520g2 || m8497O3 == obj) {
                        C4757s c4757s = (C4757s) abstractC4495K;
                        m8497O3 = AbstractC6513v.m11399D(c4757s.f18820c.mo10831v(), (AbstractC7719z) c4757s.f18821d.f26250b, AbstractC5147m.m8427F("offline-", c9462y6.m15700c()));
                        c5155q.m8525i0(m8497O3);
                    }
                    c5155q.m8536q(false);
                    InterfaceC5122Z m8605y = AbstractC5157r.m8605y((InterfaceC9517h) m8497O3, C1157z.f3959m, null, c5155q, 48, 2);
                    it = ((List) m8605y.getValue()).iterator();
                    while (true) {
                        str4 = null;
                        if (!it.hasNext()) {
                            obj2 = null;
                            break;
                        } else {
                            obj2 = it.next();
                            if (!((C4494J) obj2).f17397b.m7548a()) {
                                break;
                            }
                        }
                    }
                    c4494j = (C4494J) obj2;
                    InterfaceC5122Z m8606z = AbstractC5157r.m8606z(AbstractC9037E6.f37815c, c5155q);
                    String m15700c2 = c9462y6.m15700c();
                    Integer valueOf = Integer.valueOf(((Number) m8606z.getValue()).intValue());
                    c5155q.m8506Y(-1746271574);
                    m8524i = ((i13 & 458752) == 131072) | c5155q.m8524i(context) | c5155q.m8524i(c9462y6);
                    m8497O4 = c5155q.m8497O();
                    if (!m8524i || m8497O4 == obj) {
                        long j11 = j9;
                        m8497O4 = new C10012u6(j11, context, c9462y6, null);
                        j10 = j11;
                        c5155q.m8525i0(m8497O4);
                    } else {
                        j10 = j9;
                    }
                    c5155q.m8536q(false);
                    InterfaceC5122Z m8568W = AbstractC5157r.m8568W(null, m15700c2, valueOf, (InterfaceC5044e) m8497O4, c5155q, 6);
                    z9 = ((String) m8568W.getValue()) != null;
                    Object m15700c3 = c9462y6.m15700c();
                    c5155q.m8506Y(5004770);
                    m8520g3 = c5155q.m8520g(m15700c3);
                    m8497O5 = c5155q.m8497O();
                    C5112U c5112u = C5112U.f20651r;
                    if (!m8520g3 || m8497O5 == obj) {
                        m8497O5 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                        c5155q.m8525i0(m8497O5);
                    }
                    interfaceC5122Z = (InterfaceC5122Z) m8497O5;
                    c5155q.m8536q(false);
                    Object m15700c4 = c9462y6.m15700c();
                    c5155q.m8506Y(5004770);
                    m8520g4 = c5155q.m8520g(m15700c4);
                    m8497O6 = c5155q.m8497O();
                    if (!m8520g4 || m8497O6 == obj) {
                        m8497O6 = AbstractC5157r.m8564S(null, c5112u);
                        c5155q.m8525i0(m8497O6);
                    }
                    InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m8497O6;
                    c5155q.m8536q(false);
                    it2 = ((List) m8605y.getValue()).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj3 = null;
                            break;
                        } else {
                            obj3 = it2.next();
                            if (((C4494J) obj3).f17397b == EnumC4493I.f17392p) {
                                break;
                            }
                        }
                    }
                    c4494j2 = (C4494J) obj3;
                    if (c4494j2 != null && (c4508i = c4494j2.f17399d) != null) {
                        str4 = c4508i.m7561c("reason");
                    }
                    C7735n c7735n = C7735n.f31624m;
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
                    i14 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, c7735n);
                    InterfaceC1392l.f4899d.getClass();
                    InterfaceC5040a interfaceC5040a = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(interfaceC5040a);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i14))) {
                        AbstractC10303E.m16437A(i14, c5155q, i14, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                    if (z9) {
                        str6 = "Open download";
                    } else if (c4494j != null) {
                        str6 = m11206z(c4494j, j10 > 0).f42450a;
                    } else if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                        str6 = "Queued";
                    } else if (j10 > 0) {
                        str6 = "Record 5 min";
                    } else {
                        str5 = str9;
                        C11428g m6310O = AbstractC3487a.m6310O();
                        c5155q.m8506Y(-1224400529);
                        m8520g5 = c5155q.m8520g(m8568W) | ((i13 & 14) != 4) | c5155q.m8524i(c10207e3) | c5155q.m8520g(interfaceC5122Z) | c5155q.m8520g(interfaceC5122Z3) | c5155q.m8524i(context) | c5155q.m8524i(c9462y6);
                        m8497O7 = c5155q.m8497O();
                        if (!m8520g5 || m8497O7 == obj) {
                            Object c5979d0 = new C5979d0(c9181u7, c10207e3, m8568W, context, c9462y6, interfaceC5122Z, interfaceC5122Z3);
                            interfaceC5122Z2 = interfaceC5122Z3;
                            c5155q.m8525i0(c5979d0);
                            m8497O7 = c5979d0;
                        } else {
                            interfaceC5122Z2 = interfaceC5122Z3;
                        }
                        InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O7;
                        z10 = false;
                        c5155q.m8536q(false);
                        boolean z11 = (z9 && (list.isEmpty() || c4494j != null || ((Boolean) interfaceC5122Z.getValue()).booleanValue())) ? false : true;
                        c5155q2 = c5155q;
                        AbstractC9778V1.m15952n(str5, m6310O, interfaceC5040a2, null, false, z11, c5155q2, 24576, 8);
                        c5155q2.m8506Y(1492449880);
                        if (!z9 && c4494j == null) {
                            str8 = (String) interfaceC5122Z2.getValue();
                            if (str8 == null) {
                                str8 = str4;
                            }
                            if (str8 != null) {
                                AbstractC4237E3.m7395b(str8, null, ((C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a)).f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41708g, c5155q, 0, 1572864, 65530);
                                c5155q2 = c5155q;
                            }
                            z10 = false;
                        }
                        c5155q2.m8536q(z10);
                        c5155q2.m8536q(true);
                        str7 = str9;
                    }
                    str5 = str6;
                    C11428g m6310O2 = AbstractC3487a.m6310O();
                    c5155q.m8506Y(-1224400529);
                    m8520g5 = c5155q.m8520g(m8568W) | ((i13 & 14) != 4) | c5155q.m8524i(c10207e3) | c5155q.m8520g(interfaceC5122Z) | c5155q.m8520g(interfaceC5122Z3) | c5155q.m8524i(context) | c5155q.m8524i(c9462y6);
                    m8497O7 = c5155q.m8497O();
                    if (m8520g5) {
                    }
                    Object c5979d02 = new C5979d0(c9181u7, c10207e3, m8568W, context, c9462y6, interfaceC5122Z, interfaceC5122Z3);
                    interfaceC5122Z2 = interfaceC5122Z3;
                    c5155q.m8525i0(c5979d02);
                    m8497O7 = c5979d02;
                    InterfaceC5040a interfaceC5040a22 = (InterfaceC5040a) m8497O7;
                    z10 = false;
                    c5155q.m8536q(false);
                    if (z9) {
                    }
                    c5155q2 = c5155q;
                    AbstractC9778V1.m15952n(str5, m6310O2, interfaceC5040a22, null, false, z11, c5155q2, 24576, 8);
                    c5155q2.m8506Y(1492449880);
                    if (!z9) {
                        str8 = (String) interfaceC5122Z2.getValue();
                        if (str8 == null) {
                        }
                        if (str8 != null) {
                        }
                        z10 = false;
                    }
                    c5155q2.m8536q(z10);
                    c5155q2.m8536q(true);
                    str7 = str9;
                } else {
                    c5155q.m8500S();
                    c5155q2 = c5155q;
                    j10 = j9;
                    str7 = str3;
                }
                m8541v = c5155q2.m8541v();
                if (m8541v != null) {
                    final long j12 = j10;
                    m8541v.f20721d = new InterfaceC5044e() { // from class: l5.n6
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj4, Object obj5) {
                            ((Integer) obj5).getClass();
                            int m8587h0 = AbstractC5157r.m8587h0(i9 | 1);
                            String str10 = str7;
                            AbstractC6463r.m11191k(C9181U7.this, c9132p2, i8, str, list, j12, str10, (C5155q) obj4, m8587h0, i10);
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            str3 = str2;
            i13 = i16;
            if ((i13 & 599187) == 599186) {
            }
            if (i17 != 0) {
            }
            if (i12 != 0) {
            }
            Context context2 = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            m8497O = c5155q.m8497O();
            obj = C5145l.f20694a;
            if (m8497O == obj) {
            }
            C10207e c10207e22 = ((C5171y) m8497O).f20858m;
            enumC9062H4 = c9181u7.f38639a;
            int i182 = enumC9062H4.f37946m;
            if (enumC9062H4 == EnumC9062H4.f37943x) {
            }
            C10207e c10207e32 = c10207e;
            C9462y6 c9462y62 = new C9462y6(i182, c9132p2, i11, str, list, j9, null, z8, 448);
            c5155q.m8506Y(5004770);
            m8520g = c5155q.m8520g(context2);
            m8497O2 = c5155q.m8497O();
            if (!m8520g) {
            }
            AbstractC5444k.m9028h(context2, "context");
            m8497O2 = C4757s.m7851g(context2);
            c5155q.m8525i0(m8497O2);
            AbstractC4495K abstractC4495K2 = (AbstractC4495K) m8497O2;
            c5155q.m8536q(false);
            Object m15700c5 = c9462y62.m15700c();
            c5155q.m8506Y(5004770);
            m8520g2 = c5155q.m8520g(m15700c5);
            m8497O3 = c5155q.m8497O();
            if (!m8520g2) {
            }
            C4757s c4757s2 = (C4757s) abstractC4495K2;
            m8497O3 = AbstractC6513v.m11399D(c4757s2.f18820c.mo10831v(), (AbstractC7719z) c4757s2.f18821d.f26250b, AbstractC5147m.m8427F("offline-", c9462y62.m15700c()));
            c5155q.m8525i0(m8497O3);
            c5155q.m8536q(false);
            InterfaceC5122Z m8605y2 = AbstractC5157r.m8605y((InterfaceC9517h) m8497O3, C1157z.f3959m, null, c5155q, 48, 2);
            it = ((List) m8605y2.getValue()).iterator();
            while (true) {
                str4 = null;
                if (!it.hasNext()) {
                }
            }
            c4494j = (C4494J) obj2;
            InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(AbstractC9037E6.f37815c, c5155q);
            String m15700c22 = c9462y62.m15700c();
            Integer valueOf2 = Integer.valueOf(((Number) m8606z2.getValue()).intValue());
            c5155q.m8506Y(-1746271574);
            m8524i = ((i13 & 458752) == 131072) | c5155q.m8524i(context2) | c5155q.m8524i(c9462y62);
            m8497O4 = c5155q.m8497O();
            if (m8524i) {
            }
            long j112 = j9;
            m8497O4 = new C10012u6(j112, context2, c9462y62, null);
            j10 = j112;
            c5155q.m8525i0(m8497O4);
            c5155q.m8536q(false);
            InterfaceC5122Z m8568W2 = AbstractC5157r.m8568W(null, m15700c22, valueOf2, (InterfaceC5044e) m8497O4, c5155q, 6);
            if (((String) m8568W2.getValue()) != null) {
            }
            Object m15700c32 = c9462y62.m15700c();
            c5155q.m8506Y(5004770);
            m8520g3 = c5155q.m8520g(m15700c32);
            m8497O5 = c5155q.m8497O();
            C5112U c5112u2 = C5112U.f20651r;
            if (!m8520g3) {
            }
            m8497O5 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
            c5155q.m8525i0(m8497O5);
            interfaceC5122Z = (InterfaceC5122Z) m8497O5;
            c5155q.m8536q(false);
            Object m15700c42 = c9462y62.m15700c();
            c5155q.m8506Y(5004770);
            m8520g4 = c5155q.m8520g(m15700c42);
            m8497O6 = c5155q.m8497O();
            if (!m8520g4) {
            }
            m8497O6 = AbstractC5157r.m8564S(null, c5112u2);
            c5155q.m8525i0(m8497O6);
            InterfaceC5122Z interfaceC5122Z32 = (InterfaceC5122Z) m8497O6;
            c5155q.m8536q(false);
            it2 = ((List) m8605y2.getValue()).iterator();
            while (true) {
                if (!it2.hasNext()) {
                }
            }
            c4494j2 = (C4494J) obj3;
            if (c4494j2 != null) {
                str4 = c4508i.m7561c("reason");
            }
            C7735n c7735n2 = C7735n.f31624m;
            C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            i14 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, c7735n2);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a3 = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a2);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n2);
            C1386i c1386i2 = C1390k.f4896g;
            if (!c5155q.f20739O) {
            }
            AbstractC10303E.m16437A(i14, c5155q, i14, c1386i2);
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c2);
            if (z9) {
            }
            str5 = str6;
            C11428g m6310O22 = AbstractC3487a.m6310O();
            c5155q.m8506Y(-1224400529);
            m8520g5 = c5155q.m8520g(m8568W2) | ((i13 & 14) != 4) | c5155q.m8524i(c10207e32) | c5155q.m8520g(interfaceC5122Z) | c5155q.m8520g(interfaceC5122Z32) | c5155q.m8524i(context2) | c5155q.m8524i(c9462y62);
            m8497O7 = c5155q.m8497O();
            if (m8520g5) {
            }
            Object c5979d022 = new C5979d0(c9181u7, c10207e32, m8568W2, context2, c9462y62, interfaceC5122Z, interfaceC5122Z32);
            interfaceC5122Z2 = interfaceC5122Z32;
            c5155q.m8525i0(c5979d022);
            m8497O7 = c5979d022;
            InterfaceC5040a interfaceC5040a222 = (InterfaceC5040a) m8497O7;
            z10 = false;
            c5155q.m8536q(false);
            if (z9) {
            }
            c5155q2 = c5155q;
            AbstractC9778V1.m15952n(str5, m6310O22, interfaceC5040a222, null, false, z11, c5155q2, 24576, 8);
            c5155q2.m8506Y(1492449880);
            if (!z9) {
            }
            c5155q2.m8536q(z10);
            c5155q2.m8536q(true);
            str7 = str9;
            m8541v = c5155q2.m8541v();
            if (m8541v != null) {
            }
        }
        j9 = j8;
        i12 = i10 & 64;
        if (i12 == 0) {
        }
        str3 = str2;
        i13 = i16;
        if ((i13 & 599187) == 599186) {
        }
        if (i17 != 0) {
        }
        if (i12 != 0) {
        }
        Context context22 = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
        m8497O = c5155q.m8497O();
        obj = C5145l.f20694a;
        if (m8497O == obj) {
        }
        C10207e c10207e222 = ((C5171y) m8497O).f20858m;
        enumC9062H4 = c9181u7.f38639a;
        int i1822 = enumC9062H4.f37946m;
        if (enumC9062H4 == EnumC9062H4.f37943x) {
        }
        C10207e c10207e322 = c10207e;
        C9462y6 c9462y622 = new C9462y6(i1822, c9132p2, i11, str, list, j9, null, z8, 448);
        c5155q.m8506Y(5004770);
        m8520g = c5155q.m8520g(context22);
        m8497O2 = c5155q.m8497O();
        if (!m8520g) {
        }
        AbstractC5444k.m9028h(context22, "context");
        m8497O2 = C4757s.m7851g(context22);
        c5155q.m8525i0(m8497O2);
        AbstractC4495K abstractC4495K22 = (AbstractC4495K) m8497O2;
        c5155q.m8536q(false);
        Object m15700c52 = c9462y622.m15700c();
        c5155q.m8506Y(5004770);
        m8520g2 = c5155q.m8520g(m15700c52);
        m8497O3 = c5155q.m8497O();
        if (!m8520g2) {
        }
        C4757s c4757s22 = (C4757s) abstractC4495K22;
        m8497O3 = AbstractC6513v.m11399D(c4757s22.f18820c.mo10831v(), (AbstractC7719z) c4757s22.f18821d.f26250b, AbstractC5147m.m8427F("offline-", c9462y622.m15700c()));
        c5155q.m8525i0(m8497O3);
        c5155q.m8536q(false);
        InterfaceC5122Z m8605y22 = AbstractC5157r.m8605y((InterfaceC9517h) m8497O3, C1157z.f3959m, null, c5155q, 48, 2);
        it = ((List) m8605y22.getValue()).iterator();
        while (true) {
            str4 = null;
            if (!it.hasNext()) {
            }
        }
        c4494j = (C4494J) obj2;
        InterfaceC5122Z m8606z22 = AbstractC5157r.m8606z(AbstractC9037E6.f37815c, c5155q);
        String m15700c222 = c9462y622.m15700c();
        Integer valueOf22 = Integer.valueOf(((Number) m8606z22.getValue()).intValue());
        c5155q.m8506Y(-1746271574);
        m8524i = ((i13 & 458752) == 131072) | c5155q.m8524i(context22) | c5155q.m8524i(c9462y622);
        m8497O4 = c5155q.m8497O();
        if (m8524i) {
        }
        long j1122 = j9;
        m8497O4 = new C10012u6(j1122, context22, c9462y622, null);
        j10 = j1122;
        c5155q.m8525i0(m8497O4);
        c5155q.m8536q(false);
        InterfaceC5122Z m8568W22 = AbstractC5157r.m8568W(null, m15700c222, valueOf22, (InterfaceC5044e) m8497O4, c5155q, 6);
        if (((String) m8568W22.getValue()) != null) {
        }
        Object m15700c322 = c9462y622.m15700c();
        c5155q.m8506Y(5004770);
        m8520g3 = c5155q.m8520g(m15700c322);
        m8497O5 = c5155q.m8497O();
        C5112U c5112u22 = C5112U.f20651r;
        if (!m8520g3) {
        }
        m8497O5 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u22);
        c5155q.m8525i0(m8497O5);
        interfaceC5122Z = (InterfaceC5122Z) m8497O5;
        c5155q.m8536q(false);
        Object m15700c422 = c9462y622.m15700c();
        c5155q.m8506Y(5004770);
        m8520g4 = c5155q.m8520g(m15700c422);
        m8497O6 = c5155q.m8497O();
        if (!m8520g4) {
        }
        m8497O6 = AbstractC5157r.m8564S(null, c5112u22);
        c5155q.m8525i0(m8497O6);
        InterfaceC5122Z interfaceC5122Z322 = (InterfaceC5122Z) m8497O6;
        c5155q.m8536q(false);
        it2 = ((List) m8605y22.getValue()).iterator();
        while (true) {
            if (!it2.hasNext()) {
            }
        }
        c4494j2 = (C4494J) obj3;
        if (c4494j2 != null) {
        }
        C7735n c7735n22 = C7735n.f31624m;
        C0181A m591a22 = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
        i14 = c5155q.f20740P;
        InterfaceC5142j0 m8533n22 = c5155q.m8533n();
        InterfaceC7738q m13360c22 = AbstractC7739r.m13360c(c5155q, c7735n22);
        InterfaceC1392l.f4899d.getClass();
        InterfaceC5040a interfaceC5040a32 = C1390k.f4891b;
        c5155q.m8513c0();
        if (c5155q.f20739O) {
        }
        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a22);
        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n22);
        C1386i c1386i22 = C1390k.f4896g;
        if (!c5155q.f20739O) {
        }
        AbstractC10303E.m16437A(i14, c5155q, i14, c1386i22);
        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c22);
        if (z9) {
        }
        str5 = str6;
        C11428g m6310O222 = AbstractC3487a.m6310O();
        c5155q.m8506Y(-1224400529);
        m8520g5 = c5155q.m8520g(m8568W22) | ((i13 & 14) != 4) | c5155q.m8524i(c10207e322) | c5155q.m8520g(interfaceC5122Z) | c5155q.m8520g(interfaceC5122Z322) | c5155q.m8524i(context22) | c5155q.m8524i(c9462y622);
        m8497O7 = c5155q.m8497O();
        if (m8520g5) {
        }
        Object c5979d0222 = new C5979d0(c9181u7, c10207e322, m8568W22, context22, c9462y622, interfaceC5122Z, interfaceC5122Z322);
        interfaceC5122Z2 = interfaceC5122Z322;
        c5155q.m8525i0(c5979d0222);
        m8497O7 = c5979d0222;
        InterfaceC5040a interfaceC5040a2222 = (InterfaceC5040a) m8497O7;
        z10 = false;
        c5155q.m8536q(false);
        if (z9) {
        }
        c5155q2 = c5155q;
        AbstractC9778V1.m15952n(str5, m6310O222, interfaceC5040a2222, null, false, z11, c5155q2, 24576, 8);
        c5155q2.m8506Y(1492449880);
        if (!z9) {
        }
        c5155q2.m8536q(z10);
        c5155q2.m8536q(true);
        str7 = str9;
        m8541v = c5155q2.m8541v();
        if (m8541v != null) {
        }
    }

    /* renamed from: l */
    public static final void m11192l(final C9203X2 c9203x2, final InterfaceC5040a interfaceC5040a, C5155q c5155q, final int i8) {
        C9261d3 c9261d3;
        boolean z8;
        final int i9 = 1;
        int i10 = 0;
        AbstractC5444k.m9028h(c9203x2, "list");
        AbstractC5444k.m9028h(interfaceC5040a, "onDeleted");
        c5155q.m8509a0(531604852);
        if ((((c5155q.m8524i(c9203x2) ? 4 : 2) | i8 | (c5155q.m8524i(interfaceC5040a) ? 32 : 16)) & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            String str = c9203x2.f38788a;
            if (AbstractC5444k.m9023c(str, "liked-songs")) {
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new InterfaceC5044e(c9203x2, interfaceC5040a, i8, i9) { // from class: l5.n3

                        /* renamed from: m */
                        public final /* synthetic */ int f42521m;

                        /* renamed from: n */
                        public final /* synthetic */ C9203X2 f42522n;

                        /* renamed from: o */
                        public final /* synthetic */ InterfaceC5040a f42523o;

                        {
                            this.f42521m = i9;
                        }

                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            int i11 = this.f42521m;
                            C5155q c5155q2 = (C5155q) obj;
                            ((Integer) obj2).getClass();
                            switch (i11) {
                                case 0:
                                    AbstractC6463r.m11192l(this.f42522n, this.f42523o, c5155q2, AbstractC5157r.m8587h0(1));
                                    break;
                                default:
                                    AbstractC6463r.m11192l(this.f42522n, this.f42523o, c5155q2, AbstractC5157r.m8587h0(1));
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            C9261d3 m15101a = C9261d3.f39033e.m15101a((Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b));
            Object[] objArr = {str};
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = new C9405s3(21);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr, null, (InterfaceC5040a) m8497O, c5155q, 3072, 6);
            Object[] objArr2 = {str};
            c5155q.m8506Y(1849434622);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == obj) {
                m8497O2 = new C9405s3(22);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr2, null, (InterfaceC5040a) m8497O2, c5155q, 3072, 6);
            Object[] objArr3 = {str, c9203x2.f38789b};
            c5155q.m8506Y(5004770);
            boolean m8524i = c5155q.m8524i(c9203x2);
            Object m8497O3 = c5155q.m8497O();
            if (m8524i || m8497O3 == obj) {
                m8497O3 = new C9937m3(i10, c9203x2);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr3, null, (InterfaceC5040a) m8497O3, c5155q, 0, 6);
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(interfaceC5122Z);
            Object m8497O4 = c5155q.m8497O();
            if (m8520g || m8497O4 == obj) {
                m8497O4 = new C9935m1(13, interfaceC5122Z);
                c5155q.m8525i0(m8497O4);
            }
            c5155q.m8536q(false);
            AbstractC9778V1.m15941c("Edit playlist", false, (InterfaceC5040a) m8497O4, null, 0, c5155q, 54, 24);
            C5155q c5155q2 = c5155q;
            c5155q2.m8506Y(-228828098);
            if (!((Boolean) interfaceC5122Z.getValue()).booleanValue() || ((Boolean) interfaceC5122Z2.getValue()).booleanValue()) {
                c9261d3 = m15101a;
                z8 = false;
            } else {
                c5155q2.m8506Y(5004770);
                boolean m8520g2 = c5155q2.m8520g(interfaceC5122Z);
                Object m8497O5 = c5155q2.m8497O();
                if (m8520g2 || m8497O5 == obj) {
                    m8497O5 = new C9935m1(14, interfaceC5122Z);
                    c5155q2.m8525i0(m8497O5);
                }
                c5155q2.m8536q(false);
                c9261d3 = m15101a;
                z8 = false;
                AbstractC4283O0.m7419a((InterfaceC5040a) m8497O5, AbstractC6929b.m12224b(-777779286, new C9973q3(m15101a, c9203x2, interfaceC5122Z3, interfaceC5122Z), c5155q2), null, null, AbstractC9834b2.f41805j, AbstractC6929b.m12224b(-952486545, new C9973q3(interfaceC5122Z3, c9203x2, m15101a, interfaceC5122Z2), c5155q2), null, 0L, 0L, 0L, 0L, 0.0f, null, c5155q, 1769520, 16284);
                c5155q2 = c5155q;
            }
            c5155q2.m8536q(z8);
            if (((Boolean) interfaceC5122Z2.getValue()).booleanValue()) {
                c5155q2.m8506Y(5004770);
                boolean m8520g3 = c5155q2.m8520g(interfaceC5122Z2);
                Object m8497O6 = c5155q2.m8497O();
                if (m8520g3 || m8497O6 == obj) {
                    m8497O6 = new C9935m1(15, interfaceC5122Z2);
                    c5155q2.m8525i0(m8497O6);
                }
                c5155q2.m8536q(z8);
                AbstractC4283O0.m7419a((InterfaceC5040a) m8497O6, AbstractC6929b.m12224b(304029001, new C5354h1(c9261d3, c9203x2, interfaceC5122Z2, interfaceC5122Z, interfaceC5040a), c5155q2), null, AbstractC6929b.m12224b(-1483840821, new C3021Q(16, interfaceC5122Z2), c5155q2), AbstractC6929b.m12224b(1023256653, new C3964v1(14, c9203x2), c5155q2), null, null, 0L, 0L, 0L, 0L, 0.0f, null, c5155q, 199728, 16340);
            }
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            final int i11 = 0;
            m8541v2.f20721d = new InterfaceC5044e(c9203x2, interfaceC5040a, i8, i11) { // from class: l5.n3

                /* renamed from: m */
                public final /* synthetic */ int f42521m;

                /* renamed from: n */
                public final /* synthetic */ C9203X2 f42522n;

                /* renamed from: o */
                public final /* synthetic */ InterfaceC5040a f42523o;

                {
                    this.f42521m = i11;
                }

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj2, Object obj22) {
                    int i112 = this.f42521m;
                    C5155q c5155q22 = (C5155q) obj2;
                    ((Integer) obj22).getClass();
                    switch (i112) {
                        case 0:
                            AbstractC6463r.m11192l(this.f42522n, this.f42523o, c5155q22, AbstractC5157r.m8587h0(1));
                            break;
                        default:
                            AbstractC6463r.m11192l(this.f42522n, this.f42523o, c5155q22, AbstractC5157r.m8587h0(1));
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r0v52, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v53 */
    /* renamed from: m */
    public static final void m11193m(final C9181U7 c9181u7, final String str, C5155q c5155q, final int i8) {
        InterfaceC5122Z interfaceC5122Z;
        Object c10030w6;
        Context context;
        InterfaceC5122Z interfaceC5122Z2;
        int i9;
        String str2;
        C9132P2 c9132p2;
        C0966e c0966e;
        C9462y6 c9462y6;
        Object obj;
        final C9181U7 c9181u72;
        String str3;
        C5155q c5155q2;
        final ?? r02;
        AbstractC5444k.m9028h(c9181u7, "session");
        AbstractC5444k.m9028h(str, "key");
        c5155q.m8509a0(1563542282);
        int i10 = (i8 & 6) == 0 ? i8 | (c5155q.m8520g(c9181u7) ? 4 : 2) : i8;
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(str) ? 32 : 16;
        }
        int i11 = i10;
        if ((i11 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Context context2 = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            c5155q.m8506Y(5004770);
            int i12 = i11 & 112;
            boolean z8 = i12 == 32;
            Object m8497O = c5155q.m8497O();
            Object obj2 = C5145l.f20694a;
            C5112U c5112u = C5112U.f20651r;
            if (z8 || m8497O == obj2) {
                m8497O = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean z9 = i12 == 32;
            Object m8497O2 = c5155q.m8497O();
            if (z9 || m8497O2 == obj2) {
                m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) m8497O2;
            boolean m16445I = (i12 == 32) | AbstractC10303E.m16445I(c5155q, false, -1224400529, interfaceC5122Z3) | c5155q.m8524i(context2) | c5155q.m8520g(interfaceC5122Z4);
            Object m8497O3 = c5155q.m8497O();
            if (m16445I || m8497O3 == obj2) {
                interfaceC5122Z = interfaceC5122Z4;
                context = context2;
                interfaceC5122Z2 = interfaceC5122Z3;
                i9 = 5004770;
                c10030w6 = new C10030w6(null, interfaceC5122Z2, interfaceC5122Z, context, str);
                str2 = str;
                c5155q.m8525i0(c10030w6);
            } else {
                interfaceC5122Z = interfaceC5122Z4;
                c10030w6 = m8497O3;
                context = context2;
                str2 = str;
                interfaceC5122Z2 = interfaceC5122Z3;
                i9 = 5004770;
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) c10030w6, c5155q, str2);
            C9462y6 c9462y62 = (C9462y6) interfaceC5122Z2.getValue();
            c5155q.m8506Y(-674407294);
            C7735n c7735n = C7735n.f31624m;
            if (c9462y62 == null) {
                if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    r02 = 0;
                    AbstractC4237E3.m7395b("The saved files are missing or incomplete.", AbstractC6075a.m10197h(c7735n, 20), ((C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a)).f38630k, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 54, 0, 131064);
                    c5155q2 = c5155q;
                } else {
                    c5155q2 = c5155q;
                    r02 = 0;
                }
                c5155q2.m8536q(r02);
                C5154p0 m8541v = c5155q2.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new InterfaceC5044e() { // from class: l5.m6
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj3, Object obj4) {
                            int i13 = r02;
                            C5155q c5155q3 = (C5155q) obj3;
                            ((Integer) obj4).intValue();
                            switch (i13) {
                                case 0:
                                    AbstractC6463r.m11193m(c9181u7, str, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                                    break;
                                case 1:
                                    AbstractC6463r.m11193m(c9181u7, str, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                                    break;
                                case 2:
                                    AbstractC6463r.m11193m(c9181u7, str, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                                    break;
                                case 3:
                                    AbstractC6463r.m11193m(c9181u7, str, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                                    break;
                                default:
                                    AbstractC6463r.m11193m(c9181u7, str, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            String str4 = str2;
            c5155q.m8536q(false);
            c5155q.m8506Y(i9);
            boolean m8520g = c5155q.m8520g(c9462y62);
            Object m8497O4 = c5155q.m8497O();
            List list = c9462y62.f39951e;
            Object obj3 = m8497O4;
            if (m8520g || m8497O4 == obj2) {
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : list) {
                    if (!AbstractC5444k.m9023c(((C9162S6) obj4).f38517a, "subtitle")) {
                        arrayList.add(obj4);
                    }
                }
                c5155q.m8525i0(arrayList);
                obj3 = arrayList;
            }
            List list2 = (List) obj3;
            c5155q.m8536q(false);
            c5155q.m8506Y(-674397978);
            boolean m15699b = c9462y62.m15699b();
            String str5 = c9462y62.f39950d;
            if (m15699b) {
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    Object next = it.next();
                    if (AbstractC5444k.m9023c(((C9162S6) next).f38517a, "audio")) {
                        obj = next;
                        break;
                    }
                }
                C9162S6 c9162s6 = (C9162S6) obj;
                FillElement fillElement = AbstractC6079e.f24408c;
                WeakHashMap weakHashMap = C0194G0.f664w;
                InterfaceC7738q m493a = AbstractC0200J0.m493a(fillElement, C0222c.m557f(c5155q).f675k);
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(12), C7723b.f31611y, c5155q, 6);
                int i13 = c5155q.f20740P;
                InterfaceC5142j0 m8533n = c5155q.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m493a);
                InterfaceC1392l.f4899d.getClass();
                InterfaceC5040a interfaceC5040a = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(interfaceC5040a);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                C1386i c1386i = C1390k.f4896g;
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i13))) {
                    AbstractC10303E.m16437A(i13, c5155q, i13, c1386i);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                if (c9162s6 != null && (str3 = c9162s6.f38524h) != null) {
                    if (AbstractC7049p.m12354c1(str3)) {
                        str3 = str5;
                    }
                    if (str3 != null) {
                        str5 = str3;
                    }
                }
                int i14 = i11 & 14;
                AbstractC9761T2.m15922k(c9181u7, str5, null, c5155q, i14, 4);
                float f8 = 16;
                AbstractC4237E3.m7395b("This download is a preview saved by an older version.", AbstractC6075a.m10199j(c7735n, f8, 0.0f, 2), ((C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a)).f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q, 54, 1572864, 65528);
                c5155q.m8506Y(-1746271574);
                boolean m8524i = c5155q.m8524i(c9162s6) | (i14 == 4) | c5155q.m8524i(c9462y62);
                Object m8497O5 = c5155q.m8497O();
                if (m8524i || m8497O5 == obj2) {
                    c9181u72 = c9181u7;
                    m8497O5 = new C7854G(c9181u72, c9162s6, c9462y62, 13);
                    c5155q.m8525i0(m8497O5);
                } else {
                    c9181u72 = c9181u7;
                }
                c5155q.m8536q(false);
                AbstractC9778V1.m15952n("Find full recording", null, (InterfaceC5040a) m8497O5, AbstractC6075a.m10199j(c7735n, f8, 0.0f, 2), false, false, c5155q, 3126, 48);
                final int i15 = 1;
                c5155q.m8536q(true);
                c5155q.m8536q(false);
                C5154p0 m8541v2 = c5155q.m8541v();
                if (m8541v2 != null) {
                    m8541v2.f20721d = new InterfaceC5044e() { // from class: l5.m6
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj32, Object obj42) {
                            int i132 = i15;
                            C5155q c5155q3 = (C5155q) obj32;
                            ((Integer) obj42).intValue();
                            switch (i132) {
                                case 0:
                                    AbstractC6463r.m11193m(c9181u72, str, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                                    break;
                                case 1:
                                    AbstractC6463r.m11193m(c9181u72, str, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                                    break;
                                case 2:
                                    AbstractC6463r.m11193m(c9181u72, str, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                                    break;
                                case 3:
                                    AbstractC6463r.m11193m(c9181u72, str, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                                    break;
                                default:
                                    AbstractC6463r.m11193m(c9181u72, str, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            C9181U7 c9181u73 = c9181u7;
            C9462y6 c9462y63 = c9462y62;
            c5155q.m8536q(false);
            c5155q.m8506Y(-674370647);
            EnumC9062H4 enumC9062H4 = c9181u73.f38639a;
            boolean m15199b = enumC9062H4.m15199b();
            C9132P2 c9132p22 = c9462y63.f39948b;
            if (m15199b) {
                List list3 = list2;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        Iterator it3 = it2;
                        if (AbstractC5444k.m9023c(((C9162S6) it2.next()).f38517a, "audio")) {
                            c5155q.m8506Y(5004770);
                            boolean m8520g2 = c5155q.m8520g(c9462y63);
                            Object m8497O6 = c5155q.m8497O();
                            Object obj5 = m8497O6;
                            if (m8520g2 || m8497O6 == obj2) {
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj6 : list3) {
                                    if (AbstractC5444k.m9023c(((C9162S6) obj6).f38517a, "audio")) {
                                        arrayList2.add(obj6);
                                    }
                                }
                                ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
                                int size = arrayList2.size();
                                int i16 = 0;
                                while (i16 < size) {
                                    Object obj7 = arrayList2.get(i16);
                                    i16++;
                                    C9162S6 c9162s62 = (C9162S6) obj7;
                                    String str6 = c9162s62.f38524h;
                                    String str7 = AbstractC7049p.m12354c1(str6) ? str5 : str6;
                                    String str8 = c9162s62.f38526j;
                                    if (AbstractC7049p.m12354c1(str8)) {
                                        str8 = c9132p22.f38367r;
                                    }
                                    arrayList3.add(new C9321j3(str7, str8, AbstractC9037E6.m15140i(context, c9462y63, c9162s62), null, c9162s62.f38527k, null, null, null, 232));
                                }
                                c5155q.m8525i0(arrayList3);
                                obj5 = arrayList3;
                            }
                            c5155q.m8536q(false);
                            final C9181U7 c9181u74 = c9181u73;
                            final int i17 = 2;
                            AbstractC6577C.m11715c(c9181u74, AbstractC9037E6.m15139h(context, c9462y63), (List) obj5, Integer.valueOf(c9462y63.f39949c), c9462y63.m15701d(), null, c5155q, i11 & 14, 32);
                            c5155q.m8536q(false);
                            C5154p0 m8541v3 = c5155q.m8541v();
                            if (m8541v3 != null) {
                                m8541v3.f20721d = new InterfaceC5044e() { // from class: l5.m6
                                    @Override // p186V6.InterfaceC5044e
                                    /* renamed from: i */
                                    public final Object mo3i(Object obj32, Object obj42) {
                                        int i132 = i17;
                                        C5155q c5155q3 = (C5155q) obj32;
                                        ((Integer) obj42).intValue();
                                        switch (i132) {
                                            case 0:
                                                AbstractC6463r.m11193m(c9181u74, str, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                                                break;
                                            case 1:
                                                AbstractC6463r.m11193m(c9181u74, str, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                                                break;
                                            case 2:
                                                AbstractC6463r.m11193m(c9181u74, str, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                                                break;
                                            case 3:
                                                AbstractC6463r.m11193m(c9181u74, str, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                                                break;
                                            default:
                                                AbstractC6463r.m11193m(c9181u74, str, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                                                break;
                                        }
                                        return C0900B.f3255a;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        str4 = str4;
                        enumC9062H4 = enumC9062H4;
                        it2 = it3;
                        c9181u73 = c9181u7;
                    }
                }
            }
            EnumC9062H4 enumC9062H42 = enumC9062H4;
            final String str9 = str4;
            c5155q.m8536q(false);
            c5155q.m8506Y(-674354439);
            if (AbstractC5444k.m9023c(c9132p22.f38354e, "HENTAI_MANGA")) {
                c5155q.m8506Y(5004770);
                boolean m8520g3 = c5155q.m8520g(c9462y63);
                Object m8497O7 = c5155q.m8497O();
                Object obj8 = m8497O7;
                if (m8520g3 || m8497O7 == obj2) {
                    List list4 = list2;
                    ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(list4, 10));
                    Iterator it4 = list4.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(AbstractC9037E6.m15140i(context, c9462y63, (C9162S6) it4.next()));
                    }
                    c5155q.m8525i0(arrayList4);
                    obj8 = arrayList4;
                }
                c5155q.m8536q(false);
                AbstractC6689e.m11969m(c9181u7, c9462y63.f39948b, (List) obj8, true, c5155q, (i11 & 14) | 3072, 0);
                c5155q.m8536q(false);
                C5154p0 m8541v4 = c5155q.m8541v();
                if (m8541v4 != null) {
                    final int i18 = 3;
                    m8541v4.f20721d = new InterfaceC5044e() { // from class: l5.m6
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj32, Object obj42) {
                            int i132 = i18;
                            C5155q c5155q3 = (C5155q) obj32;
                            ((Integer) obj42).intValue();
                            switch (i132) {
                                case 0:
                                    AbstractC6463r.m11193m(c9181u7, str9, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                                    break;
                                case 1:
                                    AbstractC6463r.m11193m(c9181u7, str9, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                                    break;
                                case 2:
                                    AbstractC6463r.m11193m(c9181u7, str9, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                                    break;
                                case 3:
                                    AbstractC6463r.m11193m(c9181u7, str9, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                                    break;
                                default:
                                    AbstractC6463r.m11193m(c9181u7, str9, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            c5155q.m8536q(false);
            Object m8497O8 = c5155q.m8497O();
            if (m8497O8 == obj2) {
                m8497O8 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
            }
            C10207e c10207e = ((C5171y) m8497O8).f20858m;
            c5155q.m8506Y(1849434622);
            Object m8497O9 = c5155q.m8497O();
            if (m8497O9 == obj2) {
                m8497O9 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m8497O9);
            }
            InterfaceC5122Z interfaceC5122Z5 = (InterfaceC5122Z) m8497O9;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == obj2) {
                m507h = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z6 = (InterfaceC5122Z) m507h;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            boolean z10 = (i11 & 14) == 4;
            Object m8497O10 = c5155q.m8497O();
            if (z10 || m8497O10 == obj2) {
                m8497O10 = new C9969q(c9181u7, interfaceC5122Z6, 5);
                c5155q.m8525i0(m8497O10);
            }
            c5155q.m8536q(false);
            AbstractC3489c.m6447a(false, (InterfaceC5040a) m8497O10, c5155q, 0, 1);
            c5155q.m8506Y(5004770);
            boolean m8524i2 = c5155q.m8524i(list2);
            Object m8497O11 = c5155q.m8497O();
            if (m8524i2 || m8497O11 == obj2) {
                m8497O11 = new C4911E(4, list2);
                c5155q.m8525i0(m8497O11);
            }
            c5155q.m8536q(false);
            C0966e m2060b = AbstractC0959O.m2060b(0, (InterfaceC5040a) m8497O11, c5155q, 3);
            C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            c5155q.m8506Y(5004770);
            boolean m8520g4 = c5155q.m8520g(c9462y63);
            Object m8497O12 = c5155q.m8497O();
            if (m8520g4 || m8497O12 == obj2) {
                m8497O12 = AbstractC9037E6.m15139h(context, c9462y63);
                c5155q.m8525i0(m8497O12);
            }
            C9132P2 c9132p23 = (C9132P2) m8497O12;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8520g5 = c5155q.m8520g(c9462y63);
            Object m8497O13 = c5155q.m8497O();
            if (m8520g5 || m8497O13 == obj2) {
                ArrayList arrayList5 = new ArrayList();
                for (Object obj9 : list) {
                    C9132P2 c9132p24 = c9132p23;
                    C0966e c0966e2 = m2060b;
                    if (AbstractC5444k.m9023c(((C9162S6) obj9).f38517a, "subtitle")) {
                        arrayList5.add(obj9);
                    }
                    c9132p23 = c9132p24;
                    m2060b = c0966e2;
                }
                c9132p2 = c9132p23;
                c0966e = m2060b;
                ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(arrayList5, 10));
                int size2 = arrayList5.size();
                int i19 = 0;
                while (i19 < size2) {
                    Object obj10 = arrayList5.get(i19);
                    i19++;
                    C9162S6 c9162s63 = (C9162S6) obj10;
                    String m15140i = AbstractC9037E6.m15140i(context, c9462y63, c9162s63);
                    C9462y6 c9462y64 = c9462y63;
                    String str10 = c9162s63.f38519c;
                    arrayList6.add(new SubtitleItem(m15140i, c9162s63.f38524h, c9162s63.f38523g, AbstractC7049p.m12354c1(str10) ? null : str10, (String) null, (Map) null, 48, (AbstractC5439f) null));
                    c9462y63 = c9462y64;
                }
                c9462y6 = c9462y63;
                c5155q.m8525i0(arrayList6);
                m8497O13 = arrayList6;
            } else {
                c9132p2 = c9132p23;
                c9462y6 = c9462y63;
                c0966e = m2060b;
            }
            c5155q.m8536q(false);
            C9462y6 c9462y65 = c9462y6;
            Context context3 = context;
            AbstractC5157r.m8574b(new C5150n0[]{AbstractC9300h2.f39203a.mo8381a(enumC9062H42), AbstractC3682f.f13371a.mo8381a(AbstractC3682f.m6852e(c5155q))}, AbstractC6929b.m12224b(1398838858, new C9604B6(c9462y65, c9180u6, c0966e, list2, interfaceC5122Z6, c9181u7, interfaceC5122Z5, context3, c9132p2, (List) m8497O13, c10207e), c5155q), c5155q, 56);
            if (((Boolean) interfaceC5122Z5.getValue()).booleanValue()) {
                c5155q.m8506Y(5004770);
                Object m8497O14 = c5155q.m8497O();
                if (m8497O14 == obj2) {
                    m8497O14 = new C9718O3(21, interfaceC5122Z5);
                    c5155q.m8525i0(m8497O14);
                }
                c5155q.m8536q(false);
                AbstractC4283O0.m7419a((InterfaceC5040a) m8497O14, AbstractC6929b.m12224b(-1754403811, new C3850Y0(c10207e, context3, c9462y65, c9181u7, 19), c5155q), null, AbstractC6929b.m12224b(-892570209, new C3021Q(21, interfaceC5122Z5), c5155q), AbstractC9864e2.f41992c, null, null, 0L, 0L, 0L, 0L, 0.0f, null, c5155q, 199734, 16340);
            }
        }
        C5154p0 m8541v5 = c5155q.m8541v();
        if (m8541v5 != null) {
            final int i20 = 4;
            m8541v5.f20721d = new InterfaceC5044e() { // from class: l5.m6
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj32, Object obj42) {
                    int i132 = i20;
                    C5155q c5155q3 = (C5155q) obj32;
                    ((Integer) obj42).intValue();
                    switch (i132) {
                        case 0:
                            AbstractC6463r.m11193m(c9181u7, str, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                            break;
                        case 1:
                            AbstractC6463r.m11193m(c9181u7, str, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                            break;
                        case 2:
                            AbstractC6463r.m11193m(c9181u7, str, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                            break;
                        case 3:
                            AbstractC6463r.m11193m(c9181u7, str, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                            break;
                        default:
                            AbstractC6463r.m11193m(c9181u7, str, c5155q3, AbstractC5157r.m8587h0(i8 | 1));
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: n */
    public static final boolean m11194n(InterfaceC5122Z interfaceC5122Z) {
        return ((Boolean) interfaceC5122Z.getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0070  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11195o(final long j8, final InterfaceC7738q interfaceC7738q, InterfaceC0232h interfaceC0232h, final C6928a c6928a, C5155q c5155q, final int i8, final int i9) {
        InterfaceC0232h interfaceC0232h2;
        Object m8497O;
        int i10;
        int i11;
        final InterfaceC0232h interfaceC0232h3;
        C5154p0 m8541v;
        c5155q.m8509a0(-728412260);
        int i12 = (c5155q.m8518f(j8) ? 4 : 2) | i8;
        if ((i8 & 48) == 0) {
            i12 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
        }
        int i13 = i9 & 4;
        if (i13 != 0) {
            i12 |= 384;
        } else if ((i8 & 384) == 0) {
            interfaceC0232h2 = interfaceC0232h;
            i12 |= c5155q.m8520g(interfaceC0232h2) ? 256 : 128;
            if ((i8 & 3072) == 0) {
                i12 |= c5155q.m8524i(c6928a) ? 2048 : 1024;
            }
            if ((i12 & 1171) == 1170 || !c5155q.m8487E()) {
                C7735n c7735n = C7735n.f31624m;
                InterfaceC0232h interfaceC0232h4 = i13 == 0 ? AbstractC0240l.f808c : interfaceC0232h2;
                C11633D0 m15009J = AbstractC8970b.m15009J(c5155q);
                m8497O = c5155q.m8497O();
                if (m8497O == C5145l.f20694a) {
                    m8497O = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
                }
                C10207e c10207e = ((C5171y) m8497O).f20858m;
                int i14 = i12 >> 3;
                InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                i10 = c5155q.f20740P;
                InterfaceC5142j0 m8533n = c5155q.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, interfaceC7738q);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8531l0();
                } else {
                    c5155q.m8532m(c1388j);
                }
                C1386i c1386i = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i, c5155q, m587e);
                C1386i c1386i2 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
                C1386i c1386i3 = C1390k.f4896g;
                if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                    AbstractC10303E.m16437A(i10, c5155q, i10, c1386i3);
                }
                C1386i c1386i4 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
                C6076b c6076b = C6076b.f24403a;
                InterfaceC7738q m15015T = AbstractC8970b.m15015T(c7735n, m15009J);
                int i15 = (i12 & 7168) | (i14 & 112);
                C0181A m591a = AbstractC0266y.m591a(interfaceC0232h4, C7723b.f31611y, c5155q, (i15 >> 3) & 14);
                i11 = c5155q.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m15015T);
                c5155q.m8513c0();
                InterfaceC0232h interfaceC0232h5 = interfaceC0232h4;
                if (c5155q.f20739O) {
                    c5155q.m8531l0();
                } else {
                    c5155q.m8532m(c1388j);
                }
                AbstractC5157r.m8579d0(c1386i, c5155q, m591a);
                AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
                if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                    AbstractC10303E.m16437A(i11, c5155q, i11, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
                c6928a.mo360e(C0183B.f648a, c5155q, Integer.valueOf(((i15 >> 6) & 112) | 6));
                c5155q.m8536q(true);
                AbstractC6063a.m10171d(m15009J.mo962d(), AbstractC6079e.m10214e(c6076b.mo590a(c7735n, C7723b.f31606t), 1.0f), AbstractC11155I.m18401b(null, 3), AbstractC11155I.m18402c(null, 3), null, AbstractC6929b.m12224b(386225914, new C7850F5(j8, m15009J, c10207e), c5155q), c5155q, 200064, 16);
                c5155q.m8536q(true);
                interfaceC0232h3 = interfaceC0232h5;
            } else {
                c5155q.m8500S();
                interfaceC0232h3 = interfaceC0232h2;
            }
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new InterfaceC5044e() { // from class: i5.C5
                    @Override // p186V6.InterfaceC5044e
                    /* renamed from: i */
                    public final Object mo3i(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                        C6928a c6928a2 = c6928a;
                        AbstractC6463r.m11195o(j8, interfaceC7738q, interfaceC0232h3, c6928a2, (C5155q) obj, m8587h0, i9);
                        return C0900B.f3255a;
                    }
                };
                return;
            }
            return;
        }
        interfaceC0232h2 = interfaceC0232h;
        if ((i8 & 3072) == 0) {
        }
        if ((i12 & 1171) == 1170) {
        }
        C7735n c7735n2 = C7735n.f31624m;
        if (i13 == 0) {
        }
        C11633D0 m15009J2 = AbstractC8970b.m15009J(c5155q);
        m8497O = c5155q.m8497O();
        if (m8497O == C5145l.f20694a) {
        }
        C10207e c10207e2 = ((C5171y) m8497O).f20858m;
        int i142 = i12 >> 3;
        InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31599m, false);
        i10 = c5155q.f20740P;
        InterfaceC5142j0 m8533n3 = c5155q.m8533n();
        InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, interfaceC7738q);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j2 = C1390k.f4891b;
        c5155q.m8513c0();
        if (c5155q.f20739O) {
        }
        C1386i c1386i5 = C1390k.f4895f;
        AbstractC5157r.m8579d0(c1386i5, c5155q, m587e2);
        C1386i c1386i22 = C1390k.f4894e;
        AbstractC5157r.m8579d0(c1386i22, c5155q, m8533n3);
        C1386i c1386i32 = C1390k.f4896g;
        if (!c5155q.f20739O) {
        }
        AbstractC10303E.m16437A(i10, c5155q, i10, c1386i32);
        C1386i c1386i42 = C1390k.f4893d;
        AbstractC5157r.m8579d0(c1386i42, c5155q, m13360c3);
        C6076b c6076b2 = C6076b.f24403a;
        InterfaceC7738q m15015T2 = AbstractC8970b.m15015T(c7735n2, m15009J2);
        int i152 = (i12 & 7168) | (i142 & 112);
        C0181A m591a2 = AbstractC0266y.m591a(interfaceC0232h4, C7723b.f31611y, c5155q, (i152 >> 3) & 14);
        i11 = c5155q.f20740P;
        InterfaceC5142j0 m8533n22 = c5155q.m8533n();
        InterfaceC7738q m13360c22 = AbstractC7739r.m13360c(c5155q, m15015T2);
        c5155q.m8513c0();
        InterfaceC0232h interfaceC0232h52 = interfaceC0232h4;
        if (c5155q.f20739O) {
        }
        AbstractC5157r.m8579d0(c1386i5, c5155q, m591a2);
        AbstractC5157r.m8579d0(c1386i22, c5155q, m8533n22);
        if (!c5155q.f20739O) {
        }
        AbstractC10303E.m16437A(i11, c5155q, i11, c1386i32);
        AbstractC5157r.m8579d0(c1386i42, c5155q, m13360c22);
        c6928a.mo360e(C0183B.f648a, c5155q, Integer.valueOf(((i152 >> 6) & 112) | 6));
        c5155q.m8536q(true);
        AbstractC6063a.m10171d(m15009J2.mo962d(), AbstractC6079e.m10214e(c6076b2.mo590a(c7735n2, C7723b.f31606t), 1.0f), AbstractC11155I.m18401b(null, 3), AbstractC11155I.m18402c(null, 3), null, AbstractC6929b.m12224b(386225914, new C7850F5(j8, m15009J2, c10207e2), c5155q), c5155q, 200064, 16);
        c5155q.m8536q(true);
        interfaceC0232h3 = interfaceC0232h52;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: p */
    public static final void m11196p(int i8, String str, int i9, boolean z8, InterfaceC5040a interfaceC5040a, C7735n c7735n, C5155q c5155q, int i10) {
        long j8;
        float f8;
        C7735n c7735n2;
        c5155q.m8509a0(1268262369);
        if (((i10 | (c5155q.m8516e(i8) ? 4 : 2) | (c5155q.m8520g(str) ? 32 : 16) | (c5155q.m8516e(i9) ? 256 : 128) | (c5155q.m8522h(z8) ? 2048 : 1024) | (c5155q.m8524i(interfaceC5040a) ? 16384 : 8192) | 196608) & 74899) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
            c7735n2 = c7735n;
        } else {
            C7735n c7735n3 = C7735n.f31624m;
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            float f9 = 10;
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(AbstractC10102f.m16047N(AbstractC3692p.m6856a(AbstractC6079e.m10214e(c7735n3, 1.0f), m6858c, AbstractC1523g.m3266b(f9), 0.0f, c5155q, 0, 4), AbstractC1523g.m3266b(f9)), false, null, null, interfaceC5040a, 7);
            c5155q.m8506Y(-970559404);
            if (z8) {
                j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16770c;
                f8 = 0.35f;
            } else {
                j8 = C10548x.f44717e;
                f8 = 0.07f;
            }
            long m17061c = C10548x.m17061c(f8, j8);
            c5155q.m8536q(false);
            AbstractC4358f3.m7462a(m10179e, AbstractC1523g.m3266b(f9), m6858c.m6859a(m17061c), m6858c.m6864f(((C10548x) c5155q.m8530l(AbstractC4425t0.f17068a)).f44723a), 0.0f, 0.0f, null, AbstractC6929b.m12224b(-1103671876, new C8133j2(z8, m6858c, i8, str, i9), c5155q), c5155q, 12582912, 112);
            c7735n2 = c7735n3;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4905C(i8, str, i9, z8, interfaceC5040a, c7735n2, i10);
        }
    }

    /* renamed from: q */
    public static final long m11197q(float f8, float f9) {
        return (Float.floatToRawIntBits(f9) & 4294967295L) | (Float.floatToRawIntBits(f8) << 32);
    }

    /* renamed from: r */
    public static final void m11198r(InterfaceC7738q interfaceC7738q, C6928a c6928a, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(-1177876616);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(c6928a) ? 32 : 16;
        }
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7377d c7377d = C7377d.f30252b;
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, interfaceC7738q);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            int i11 = (((((i9 << 3) & 112) | (((i9 >> 3) & 14) | 384)) << 6) & 896) | 6;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, c7377d);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            AbstractC0203L.m521v((i11 >> 6) & 14, c5155q, c6928a, true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0414n(interfaceC7738q, c6928a, i8, 8);
        }
    }

    /* renamed from: s */
    public static final boolean m11199s(C9552c c9552c, long j8) {
        if (!c9552c.f31625m.f31637y) {
            return false;
        }
        C1410u c1410u = (C1410u) AbstractC1382g.m3016q(c9552c).f4651J.f4808c;
        if (!c1410u.f4921W.f31637y) {
            return false;
        }
        long j9 = c1410u.f3640o;
        int i8 = (int) (j9 >> 32);
        int i9 = (int) (j9 & 4294967295L);
        long mo2085L = c1410u.mo2085L(0L);
        float m16533f = C10333c.m16533f(mo2085L);
        float m16534g = C10333c.m16534g(mo2085L);
        float f8 = i8 + m16533f;
        float f9 = i9 + m16534g;
        float m16533f2 = C10333c.m16533f(j8);
        if (m16533f > m16533f2 || m16533f2 > f8) {
            return false;
        }
        float m16534g2 = C10333c.m16534g(j8);
        return m16534g <= m16534g2 && m16534g2 <= f9;
    }

    /* renamed from: t */
    public static final void m11200t(C9552c c9552c, C5179E c5179e) {
        c9552c.m15831z0(c5179e);
        c9552c.m15828B0(c5179e);
    }

    /* renamed from: u */
    public static final void m11201u(InterfaceC0425y interfaceC0425y, List list, String str, String str2, boolean z8, Map map, int i8, C0799B c0799b, C10257p c10257p, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, EnumC2938t enumC2938t) {
        C7267i0 c7267i0 = new C7267i0(map, interfaceC5042c, interfaceC5040a, 7);
        if (!m11172F(list.size(), enumC2938t)) {
            interfaceC0425y.mo988c(list.size(), new C5000n1(new C1995A1(str, 18), 28, list), new C7295r1(1, list, false), new C6928a(new C8163m2(list, map, i8, c0799b, str2, z8, c10257p, c7267i0), true, -632812321));
        } else {
            ArrayList m2293E0 = AbstractC1147p.m2293E0(list, 5);
            interfaceC0425y.mo988c(m2293E0.size(), new C5000n1(new C1995A1(str, 17), 27, m2293E0), new C1012Z(16, m2293E0, false), new C6928a(new C8153l2(m2293E0, map, i8, c0799b, c10257p, c7267i0), true, -632812321));
        }
    }

    /* renamed from: v */
    public static final void m11202v(InterfaceC1415w0 interfaceC1415w0, InterfaceC5042c interfaceC5042c) {
        if (interfaceC5042c.mo350c(interfaceC1415w0) != EnumC1413v0.f4926m) {
            return;
        }
        AbstractC1382g.m3020u(interfaceC1415w0, interfaceC5042c);
    }

    /* renamed from: w */
    public static final InterfaceC9519i m11203w(InterfaceC9519i interfaceC9519i, InterfaceC2723j interfaceC2723j) {
        return interfaceC9519i instanceof C10065D ? true : interfaceC9519i instanceof C10093y ? interfaceC9519i : new C4624k(interfaceC9519i, interfaceC2723j);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m11204x(AbstractC2997b abstractC2997b, AbstractC3097c abstractC3097c) {
        C11536b c11536b;
        int i8;
        AbstractC2997b abstractC2997b2;
        C5457x c5457x;
        Throwable th;
        InterfaceC6229v interfaceC6229v;
        InterfaceC6229v interfaceC6229v2;
        if (abstractC3097c instanceof C11536b) {
            c11536b = (C11536b) abstractC3097c;
            int i9 = c11536b.f49121s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c11536b.f49121s = i9 - Integer.MIN_VALUE;
                Object obj = c11536b.f49120r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c11536b.f49121s;
                C0900B c0900b = C0900B.f3255a;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (abstractC2997b.mo5283b().compareTo(EnumC6223p.f24879p) >= 0) {
                        return c0900b;
                    }
                    C5457x c5457x2 = new C5457x();
                    try {
                        c11536b.f49118p = abstractC2997b;
                        c11536b.f49119q = c5457x2;
                        c11536b.f49121s = 1;
                        C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(c11536b));
                        c7691l.m13310u();
                        C4933M0 c4933m0 = new C4933M0(1, c7691l);
                        c5457x2.f22113m = c4933m0;
                        abstractC2997b.mo5282a(c4933m0);
                        if (c7691l.m13309t() == enumC2975a) {
                            return enumC2975a;
                        }
                        abstractC2997b2 = abstractC2997b;
                        c5457x = c5457x2;
                    } catch (Throwable th2) {
                        abstractC2997b2 = abstractC2997b;
                        c5457x = c5457x2;
                        th = th2;
                        interfaceC6229v = (InterfaceC6229v) c5457x.f22113m;
                        if (interfaceC6229v != null) {
                            abstractC2997b2.mo5286e(interfaceC6229v);
                        }
                        throw th;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5457x = c11536b.f49119q;
                    abstractC2997b2 = c11536b.f49118p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        interfaceC6229v = (InterfaceC6229v) c5457x.f22113m;
                        if (interfaceC6229v != null) {
                        }
                        throw th;
                    }
                }
                interfaceC6229v2 = (InterfaceC6229v) c5457x.f22113m;
                if (interfaceC6229v2 != null) {
                    abstractC2997b2.mo5286e(interfaceC6229v2);
                }
                return c0900b;
            }
        }
        c11536b = new C11536b(abstractC3097c);
        Object obj2 = c11536b.f49120r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c11536b.f49121s;
        C0900B c0900b2 = C0900B.f3255a;
        if (i8 != 0) {
        }
        interfaceC6229v2 = (InterfaceC6229v) c5457x.f22113m;
        if (interfaceC6229v2 != null) {
        }
        return c0900b2;
    }

    /* renamed from: y */
    public static MediaPage m11205y(List list, DiscoverFilters discoverFilters, int i8, int i9) {
        AbstractC5444k.m9028h(list, "entries");
        AbstractC5444k.m9028h(discoverFilters, "filters");
        int i10 = i8 < 1 ? 1 : i8;
        MediaPage mediaPage = new MediaPage((List) C1157z.f3959m, false, i10, 0, 8, (AbstractC5439f) null);
        if (list.isEmpty() || !discoverFilters.getTags().isEmpty() || discoverFilters.getStudioId() != null || discoverFilters.getStudioName() != null || discoverFilters.getSeason() != null) {
            return mediaPage;
        }
        String lowerCase = AbstractC7049p.m12333E1(discoverFilters.getQuery()).toString().toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C12243t c12243t = (C12243t) next;
            if (lowerCase.length() != 0) {
                String lowerCase2 = c12243t.f51730b.toLowerCase(Locale.ROOT);
                AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                if (AbstractC7049p.m12340O0(lowerCase2, lowerCase, false)) {
                }
            }
            if (!discoverFilters.getGenres().isEmpty()) {
                List list2 = c12243t.f51739k;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (discoverFilters.getGenres().contains((String) it2.next())) {
                        }
                    }
                }
            }
            if (discoverFilters.getYear() == null || AbstractC5444k.m9023c(c12243t.f51733e, discoverFilters.getYear())) {
                if (discoverFilters.getStatus() == null || AbstractC7056w.m12384B0(c12243t.f51734f, discoverFilters.getStatus(), true)) {
                    if (discoverFilters.getFormat() == null || AbstractC7056w.m12384B0(c12243t.f51735g, discoverFilters.getFormat(), true)) {
                        if (discoverFilters.getMinimumScore() != null) {
                            Integer num = c12243t.f51737i;
                            int intValue = num != null ? num.intValue() : 0;
                            Integer minimumScore = discoverFilters.getMinimumScore();
                            AbstractC5444k.m9025e(minimumScore);
                            if (intValue >= minimumScore.intValue()) {
                            }
                        }
                        if (discoverFilters.getDubbedOnly()) {
                            int i11 = c12243t.f51729a;
                            C12201f c12201f = C12201f.f51503a;
                            if (C12201f.m19383c(i11)) {
                            }
                        }
                        arrayList.add(next);
                    }
                }
            }
        }
        List m2324j1 = AbstractC7056w.m12391I0(discoverFilters.getSort(), "SCORE", false) ? AbstractC1147p.m2324j1(arrayList, new C7903K8(26, new C0331a(13))) : AbstractC7056w.m12391I0(discoverFilters.getSort(), "START_DATE", false) ? AbstractC1147p.m2324j1(arrayList, new C7903K8(27, new C0331a(14))) : AbstractC1147p.m2324j1(arrayList, new C0331a(15));
        int i12 = (i10 - 1) * i9;
        if (i12 >= m2324j1.size()) {
            return mediaPage;
        }
        int i13 = i9 + i12;
        List subList = m2324j1.subList(i12, Math.min(i13, m2324j1.size()));
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(subList, 10));
        Iterator it3 = subList.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((C12243t) it3.next()).m19460b());
        }
        return new MediaPage(arrayList2, i13 < m2324j1.size(), i10, 0, 8, (AbstractC5439f) null);
    }

    /* renamed from: z */
    public static final C9936m2 m11206z(C4494J c4494j, boolean z8) {
        int ordinal = c4494j.f17397b.ordinal();
        if (ordinal != 1) {
            if (ordinal == 3) {
                return new C9936m2("Failed", null);
            }
            if (ordinal != 5) {
                return new C9936m2(c4494j.f17401f > 0 ? "Waiting to retry" : "Queued", null);
            }
            return new C9936m2("Cancelled", null);
        }
        String str = z8 ? "Recording" : "Downloading";
        int m7560b = c4494j.f17400e.m7560b(-1, "percent");
        Integer valueOf = Integer.valueOf(m7560b);
        if (m7560b < 0) {
            valueOf = null;
        }
        if (valueOf == null) {
            return new C9936m2(str, null);
        }
        int m6301E = AbstractC3487a.m6301E(valueOf.intValue(), 0, 100);
        return new C9936m2(str + " " + m6301E + "%", Float.valueOf(m6301E / 100.0f));
    }
}

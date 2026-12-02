package p015B6;

import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p005A4.C0159g;
import p005A4.C0163k;
import p008B.AbstractC0203L;
import p009B0.C0307x;
import p012B3.C0331a;
import p041E6.C0900B;
import p041E6.EnumC0909h;
import p044F0.InterfaceC1041r;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1153v;
import p050F6.C1119A;
import p050F6.C1157z;
import p053G0.C1177b;
import p053G0.C1183h;
import p053G0.InterfaceC1180e;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1383g0;
import p062H0.C1353I;
import p062H0.InterfaceC1387i0;
import p062H0.InterfaceC1394m;
import p062H0.InterfaceC1400p;
import p062H0.InterfaceC1402q;
import p062H0.InterfaceC1416x;
import p070I0.AbstractC1652w0;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p244c1.C6450e;
import p247c4.C6491A;
import p259d7.AbstractC6904o;
import p277g0.AbstractC7354g;
import p277g0.AbstractC7366s;
import p295i0.AbstractC7737p;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10334d;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10514W;
import p359p0.C10505M;
import p359p0.C10533i;
import p359p0.C10539o;
import p359p0.C10540p;
import p359p0.C10548x;
import p359p0.InterfaceC10501I;
import p359p0.InterfaceC10545u;
import p377r0.C10740b;
import p377r0.InterfaceC10742d;
import p385s0.C10849c;
import p385s0.InterfaceC10852f;
import p442z0.AbstractC12295c;

/* renamed from: B6.f */
/* loaded from: classes3.dex */
public final class C0368f extends AbstractC7737p implements InterfaceC1394m, InterfaceC1402q, InterfaceC1416x, InterfaceC1387i0, InterfaceC1400p, InterfaceC1180e {

    /* renamed from: A */
    public InterfaceC5042c f1257A;

    /* renamed from: B */
    public final Object f1258B;

    /* renamed from: C */
    public AbstractC10514W f1259C;

    /* renamed from: D */
    public int f1260D;

    /* renamed from: E */
    public final boolean f1261E;

    /* renamed from: F */
    public InterfaceC0373k f1262F;

    /* renamed from: G */
    public C0378p f1263G;

    /* renamed from: H */
    public C0378p f1264H;

    /* renamed from: I */
    public long f1265I;

    /* renamed from: J */
    public Object f1266J;

    /* renamed from: K */
    public long f1267K;

    /* renamed from: L */
    public final float f1268L;

    /* renamed from: M */
    public final float f1269M;

    /* renamed from: N */
    public C10505M f1270N;

    /* renamed from: O */
    public final long f1271O;

    /* renamed from: P */
    public final C1157z f1272P;

    /* renamed from: Q */
    public final C0380r f1273Q;

    /* renamed from: R */
    public float f1274R;

    /* renamed from: S */
    public Object f1275S;

    /* renamed from: T */
    public InterfaceC5042c f1276T;

    /* renamed from: z */
    public C0377o f1277z;

    public C0368f(C0377o c0377o, C0378p c0378p, InterfaceC5042c interfaceC5042c) {
        AbstractC5444k.m9028h(c0377o, "state");
        AbstractC5444k.m9028h(c0378p, "style");
        this.f1277z = c0377o;
        this.f1257A = interfaceC5042c;
        this.f1258B = AbstractC12295c.m19506A(EnumC0909h.f3266o, new C0159g(6));
        this.f1260D = 0;
        float f8 = AbstractC0365c.f1251a;
        this.f1261E = Build.VERSION.SDK_INT >= 32;
        this.f1262F = C0372j.f1281a;
        this.f1263G = C0378p.f1291f;
        this.f1264H = c0378p;
        this.f1265I = 9205357640488583168L;
        this.f1266J = C1119A.f3913m;
        this.f1267K = 9205357640488583168L;
        this.f1268L = Float.NaN;
        this.f1269M = -1.0f;
        this.f1271O = C10548x.f44721i;
        C1157z c1157z = C1157z.f3959m;
        this.f1272P = c1157z;
        this.f1273Q = C0380r.f1298c;
        this.f1274R = 1.0f;
        this.f1275S = c1157z;
    }

    /* renamed from: y0 */
    public static final void m870y0(C0368f c0368f, C1353I c1353i, C0380r c0380r) {
        C10505M c10505m = c0368f.f1270N;
        if (c10505m == null) {
            AbstractC10303E.m16458l(c1353i, c0380r.f1299a, 0L, 0L, 0.0f, null, c0380r.f1300b, 62);
            return;
        }
        int i8 = Build.VERSION.SDK_INT;
        long j8 = c0380r.f1299a;
        AbstractC10303E.m16457k(c1353i, c10505m, 0L, 0L, 0.0f, null, new C10539o(j8, 5, i8 >= 29 ? C10540p.f44706a.m17056a(j8, 5) : new PorterDuffColorFilter(AbstractC10513V.m16884E(j8), AbstractC10513V.m16886G(5))), 94);
    }

    /* renamed from: A0 */
    public final void m871A0(C0378p c0378p, C0378p c0378p2) {
        if (!AbstractC5444k.m9023c(c0378p != null ? c0378p.f1293b : null, c0378p2 != null ? c0378p2.f1293b : null)) {
            this.f1260D |= Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        }
        if (!AbstractC5444k.m9023c(c0378p != null ? c0378p.f1296e : null, c0378p2 != null ? c0378p2.f1296e : null)) {
            this.f1260D |= Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        }
        if (!AbstractC5444k.m9023c(c0378p != null ? new C10548x(c0378p.f1292a) : null, c0378p2 != null ? new C10548x(c0378p2.f1292a) : null)) {
            this.f1260D |= 256;
        }
        Float valueOf = c0378p != null ? Float.valueOf(c0378p.f1295d) : null;
        Float valueOf2 = c0378p2 != null ? Float.valueOf(c0378p2.f1295d) : null;
        if (valueOf != null ? valueOf2 == null || valueOf.floatValue() != valueOf2.floatValue() : valueOf2 != null) {
            this.f1260D |= 64;
        }
        if (AbstractC5444k.m9023c(c0378p != null ? new C6450e(c0378p.f1294c) : null, c0378p2 != null ? new C6450e(c0378p2.f1294c) : null)) {
            return;
        }
        this.f1260D |= 32;
    }

    /* renamed from: B0 */
    public final void m872B0(InterfaceC5042c interfaceC5042c) {
        if (interfaceC5042c.equals(this.f1276T)) {
            return;
        }
        this.f1276T = interfaceC5042c;
    }

    /* renamed from: C0 */
    public final void m873C0(C0371i c0371i) {
        if (c0371i.equals(this.f1262F)) {
            return;
        }
        this.f1262F = c0371i;
        this.f1260D |= 2;
    }

    /* renamed from: D0 */
    public final void m874D0() {
        C0378p c0378p = (C0378p) AbstractC1382g.m3005f(this, AbstractC0379q.f1297a);
        AbstractC5444k.m9028h(c0378p, "value");
        if (!AbstractC5444k.m9023c(this.f1263G, c0378p)) {
            m871A0(this.f1263G, c0378p);
            this.f1263G = c0378p;
        }
        InterfaceC5042c interfaceC5042c = this.f1257A;
        if (interfaceC5042c != null) {
            interfaceC5042c.mo350c(this);
        }
        ArrayList m12200C0 = AbstractC6904o.m12200C0(AbstractC6904o.m12205r0(AbstractC1147p.m2292D0(this.f1277z.f1290a.m12737k().f30197c), new C0163k(this, 1, (Float) AbstractC0203L.m500a(this, AbstractC0369g.f1278a))));
        if (m12200C0.size() > 1) {
            AbstractC1153v.m2357t0(new C0331a(2), m12200C0);
        }
        if (!m12200C0.equals(this.f1275S)) {
            this.f1260D |= 8192;
            this.f1275S = m12200C0;
        }
        Iterable iterable = (Iterable) this.f1275S;
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(iterable, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        for (Object obj : iterable) {
            linkedHashMap.put(obj, new C10333c(C10333c.m16536i(this.f1265I, ((C0364b) obj).m869c())));
        }
        if (!linkedHashMap.equals(this.f1266J)) {
            this.f1260D |= 8;
            this.f1266J = linkedHashMap;
        }
        if ((this.f1260D & 14331) != 0) {
            AbstractC1382g.m3009j(this);
        }
    }

    @Override // p062H0.InterfaceC1387i0
    /* renamed from: I */
    public final void mo875I() {
        AbstractC1382g.m3013n(this, new C0367e(0, this, C0368f.class, "updateEffect", "updateEffect()V", 0, 0));
    }

    @Override // p062H0.InterfaceC1402q
    /* renamed from: K */
    public final void mo876K(AbstractC1383g0 abstractC1383g0) {
        m884z0(abstractC1383g0, "onGloballyPositioned");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00e6, code lost:
    
        if (((r25.f1260D & 5875) != 0) != false) goto L33;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [E6.g, java.lang.Object] */
    @Override // p062H0.InterfaceC1400p
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo877d(C1353I c1353i) {
        if (this.f1267K != 9205357640488583168L && AbstractC10102f.m16064l0(this.f1265I) && !((Collection) this.f1275S).isEmpty()) {
            boolean z8 = this.f1261E;
            C10740b c10740b = c1353i.f4678m;
            if (z8 && AbstractC0383u.m923a(c1353i)) {
                InterfaceC10501I interfaceC10501I = (InterfaceC10501I) AbstractC1382g.m3005f(this, AbstractC1652w0.f5725e);
                C10849c mo16869b = interfaceC10501I.mo16869b();
                final float m885a = AbstractC0369g.m885a(this);
                long m16557g = C10336f.m16557g(m885a, c1353i.mo2902c());
                long j8 = this.f1271O;
                if (j8 == 16) {
                    j8 = this.f1264H.f1292a;
                }
                if (j8 == 16) {
                    j8 = this.f1263G.f1292a;
                }
                if (j8 == 16) {
                    throw new IllegalArgumentException("backgroundColor not specified. Please provide a color.");
                }
                final C10334d m16111N = AbstractC10108l.m16111N(this.f1265I, c1353i.mo2902c());
                final long j9 = j8;
                c1353i.m2905f((Math.round(C10336f.m16552b(m16557g)) & 4294967295L) | (Math.round(C10336f.m16555e(m16557g)) << 32), new InterfaceC5042c() { // from class: B6.d
                    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object, java.util.List] */
                    /* JADX WARN: Type inference failed for: r0v55, types: [java.lang.Object, java.util.List] */
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj) {
                        long j10;
                        long j11;
                        boolean m16062j0;
                        C10334d c10334d;
                        long j12;
                        float m16533f;
                        float m16534g;
                        AbstractC7354g m12742c;
                        InterfaceC5042c mo12681f;
                        AbstractC7354g m12743d;
                        long j13;
                        float f8 = m885a;
                        C0368f c0368f = this;
                        InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                        AbstractC5444k.m9028h(interfaceC10742d, "$this$record");
                        AbstractC10303E.m16458l(interfaceC10742d, j9, 0L, 0L, 0.0f, null, 0, 126);
                        float m16555e = C10336f.m16555e(interfaceC10742d.mo2902c());
                        float m16552b = C10336f.m16552b(interfaceC10742d.mo2902c());
                        C6491A mo2890C = interfaceC10742d.mo2890C();
                        long m11270B = mo2890C.m11270B();
                        mo2890C.m11306w().mo17011m();
                        try {
                            ((C0307x) mo2890C.f26214n).m739r(0.0f, 0.0f, m16555e, m16552b, 1);
                            C6491A mo2890C2 = interfaceC10742d.mo2890C();
                            long m11270B2 = mo2890C2.m11270B();
                            mo2890C2.m11306w().mo17011m();
                            try {
                                ((C0307x) mo2890C2.f26214n).m722N(f8, f8, 0L);
                                j11 = c0368f.f1265I ^ (-9223372034707292160L);
                                m16062j0 = AbstractC10102f.m16062j0(j11);
                                c10334d = m16111N;
                            } catch (Throwable th) {
                                th = th;
                                j10 = m11270B;
                            }
                            try {
                                try {
                                    if (m16062j0) {
                                        try {
                                            if (!C10333c.m16530c(j11, 0L)) {
                                                m16533f = C10333c.m16533f(j11);
                                                m16534g = C10333c.m16534g(j11);
                                                ((C0307x) interfaceC10742d.mo2890C().f26214n).m724P(m16533f, m16534g);
                                                try {
                                                    Iterator it = c0368f.f1275S.iterator();
                                                    while (it.hasNext()) {
                                                        C0364b c0364b = (C0364b) it.next();
                                                        if (c0364b.f1250e) {
                                                            throw new IllegalArgumentException("Modifier.haze nodes can not draw Modifier.hazeChild nodes. This should not happen if you are providing correct values for zIndex on Modifier.haze. Alternatively you can use can `canDrawArea` to to filter out parent areas.");
                                                        }
                                                        m12742c = AbstractC7366s.m12742c();
                                                        mo12681f = m12742c != null ? m12742c.mo12681f() : null;
                                                        m12743d = AbstractC7366s.m12743d(m12742c);
                                                        Iterator it2 = it;
                                                        try {
                                                            C10334d m867a = c0364b.m867a();
                                                            if (m867a == null || !c10334d.m16546g(m867a)) {
                                                                j13 = m11270B;
                                                            } else {
                                                                m12742c = AbstractC7366s.m12742c();
                                                                mo12681f = m12742c != null ? m12742c.mo12681f() : null;
                                                                m12743d = AbstractC7366s.m12743d(m12742c);
                                                                try {
                                                                    long m869c = c0364b.m869c();
                                                                    if (!AbstractC10102f.m16064l0(m869c)) {
                                                                        m869c = 0;
                                                                    }
                                                                    AbstractC7366s.m12746g(m12742c, m12743d, mo12681f);
                                                                    if (AbstractC10102f.m16062j0(m869c)) {
                                                                        long j14 = m869c;
                                                                        if (!C10333c.m16530c(j14, 0L)) {
                                                                            m16533f = C10333c.m16533f(j14);
                                                                            m16534g = C10333c.m16534g(j14);
                                                                            ((C0307x) interfaceC10742d.mo2890C().f26214n).m724P(m16533f, m16534g);
                                                                            try {
                                                                                C10849c m868b = c0364b.m868b();
                                                                                try {
                                                                                    if (m868b != null) {
                                                                                        if (m868b.f46146r) {
                                                                                            m868b = null;
                                                                                        }
                                                                                        if (m868b != null) {
                                                                                            j13 = m11270B;
                                                                                            try {
                                                                                                long j15 = m868b.f46148t;
                                                                                                if (((int) (j15 >> 32)) <= 0 || ((int) (j15 & 4294967295L)) <= 0) {
                                                                                                    m868b = null;
                                                                                                }
                                                                                                if (m868b != null) {
                                                                                                    AbstractC10108l.m16121X(interfaceC10742d, m868b);
                                                                                                }
                                                                                                ((C0307x) interfaceC10742d.mo2890C().f26214n).m724P(-m16533f, -m16534g);
                                                                                            } catch (Throwable th2) {
                                                                                                th = th2;
                                                                                                throw th;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    ((C0307x) interfaceC10742d.mo2890C().f26214n).m724P(-m16533f, -m16534g);
                                                                                } catch (Throwable th3) {
                                                                                    th = th3;
                                                                                    throw th;
                                                                                }
                                                                                j13 = m11270B;
                                                                            } catch (Throwable th4) {
                                                                                th = th4;
                                                                            }
                                                                        }
                                                                    }
                                                                    j13 = m11270B;
                                                                    C10849c m868b2 = c0364b.m868b();
                                                                    if (m868b2 != null) {
                                                                        if (m868b2.f46146r) {
                                                                            m868b2 = null;
                                                                        }
                                                                        if (m868b2 != null) {
                                                                            long j16 = m868b2.f46148t;
                                                                            if (((int) (j16 >> 32)) <= 0 || ((int) (j16 & 4294967295L)) <= 0) {
                                                                                m868b2 = null;
                                                                            }
                                                                            if (m868b2 != null) {
                                                                                AbstractC10108l.m16121X(interfaceC10742d, m868b2);
                                                                            }
                                                                        }
                                                                    }
                                                                } finally {
                                                                }
                                                            }
                                                            it = it2;
                                                            m11270B = j13;
                                                        } finally {
                                                        }
                                                    }
                                                    j12 = m11270B;
                                                    ((C0307x) interfaceC10742d.mo2890C().f26214n).m724P(-m16533f, -m16534g);
                                                    mo2890C2.m11306w().mo17009k();
                                                    mo2890C2.m11287X(m11270B2);
                                                    AbstractC10303E.m16438B(mo2890C, j12);
                                                    return C0900B.f3255a;
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                }
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            j12 = m11270B;
                                            j10 = j12;
                                            try {
                                                mo2890C2.m11306w().mo17009k();
                                                mo2890C2.m11287X(m11270B2);
                                                throw th;
                                            } catch (Throwable th7) {
                                                th = th7;
                                                AbstractC10303E.m16438B(mo2890C, j10);
                                                throw th;
                                            }
                                        }
                                    }
                                    mo2890C2.m11306w().mo17009k();
                                    mo2890C2.m11287X(m11270B2);
                                    AbstractC10303E.m16438B(mo2890C, j12);
                                    return C0900B.f3255a;
                                } catch (Throwable th8) {
                                    th = th8;
                                    j10 = j12;
                                    AbstractC10303E.m16438B(mo2890C, j10);
                                    throw th;
                                }
                                j12 = m11270B;
                                for (C0364b c0364b2 : c0368f.f1275S) {
                                    if (c0364b2.f1250e) {
                                        throw new IllegalArgumentException("Modifier.haze nodes can not draw Modifier.hazeChild nodes. This should not happen if you are providing correct values for zIndex on Modifier.haze. Alternatively you can use can `canDrawArea` to to filter out parent areas.");
                                    }
                                    m12742c = AbstractC7366s.m12742c();
                                    mo12681f = m12742c != null ? m12742c.mo12681f() : null;
                                    m12743d = AbstractC7366s.m12743d(m12742c);
                                    try {
                                        C10334d m867a2 = c0364b2.m867a();
                                        if (m867a2 != null && c10334d.m16546g(m867a2)) {
                                            m12742c = AbstractC7366s.m12742c();
                                            mo12681f = m12742c != null ? m12742c.mo12681f() : null;
                                            m12743d = AbstractC7366s.m12743d(m12742c);
                                            try {
                                                long m869c2 = c0364b2.m869c();
                                                if (!AbstractC10102f.m16064l0(m869c2)) {
                                                    m869c2 = 0;
                                                }
                                                AbstractC7366s.m12746g(m12742c, m12743d, mo12681f);
                                                if (!AbstractC10102f.m16062j0(m869c2) || C10333c.m16530c(m869c2, 0L)) {
                                                    C10849c m868b3 = c0364b2.m868b();
                                                    if (m868b3 != null) {
                                                        if (m868b3.f46146r) {
                                                            m868b3 = null;
                                                        }
                                                        if (m868b3 != null) {
                                                            long j17 = m868b3.f46148t;
                                                            if (((int) (j17 >> 32)) <= 0 || ((int) (j17 & 4294967295L)) <= 0) {
                                                                m868b3 = null;
                                                            }
                                                            if (m868b3 != null) {
                                                                AbstractC10108l.m16121X(interfaceC10742d, m868b3);
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    m16533f = C10333c.m16533f(m869c2);
                                                    m16534g = C10333c.m16534g(m869c2);
                                                    ((C0307x) interfaceC10742d.mo2890C().f26214n).m724P(m16533f, m16534g);
                                                    try {
                                                        C10849c m868b4 = c0364b2.m868b();
                                                        if (m868b4 != null) {
                                                            if (m868b4.f46146r) {
                                                                m868b4 = null;
                                                            }
                                                            if (m868b4 != null) {
                                                                long j18 = m868b4.f46148t;
                                                                if (((int) (j18 >> 32)) <= 0 || ((int) (j18 & 4294967295L)) <= 0) {
                                                                    m868b4 = null;
                                                                }
                                                                if (m868b4 != null) {
                                                                    AbstractC10108l.m16121X(interfaceC10742d, m868b4);
                                                                }
                                                            }
                                                        }
                                                        ((C0307x) interfaceC10742d.mo2890C().f26214n).m724P(-m16533f, -m16534g);
                                                    } finally {
                                                        ((C0307x) interfaceC10742d.mo2890C().f26214n).m724P(-m16533f, -m16534g);
                                                    }
                                                }
                                            } finally {
                                            }
                                        }
                                    } finally {
                                    }
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                j10 = j12;
                                mo2890C2.m11306w().mo17009k();
                                mo2890C2.m11287X(m11270B2);
                                throw th;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            j10 = m11270B;
                        }
                    }
                }, mo16869b);
                float m16555e = C10336f.m16555e(c1353i.mo2902c());
                float m16552b = C10336f.m16552b(c1353i.mo2902c());
                C6491A c6491a = c10740b.f45701n;
                long m11270B = c6491a.m11270B();
                c6491a.m11306w().mo17011m();
                try {
                    ((C0307x) c6491a.f26214n).m739r(0.0f, 0.0f, m16555e, m16552b, 1);
                    float f8 = 1.0f / m885a;
                    C6491A c6491a2 = c10740b.f45701n;
                    long m11270B2 = c6491a2.m11270B();
                    c6491a2.m11306w().mo17011m();
                    try {
                        try {
                            ((C0307x) c6491a2.f26214n).m722N(f8, f8, 0L);
                            if (this.f1259C != null) {
                            }
                            this.f1259C = AbstractC0369g.m886b(this);
                            AbstractC10514W abstractC10514W = this.f1259C;
                            InterfaceC10852f interfaceC10852f = mo16869b.f46129a;
                            if (!AbstractC5444k.m9023c(interfaceC10852f.mo17511p(), abstractC10514W)) {
                                interfaceC10852f.mo17491H(abstractC10514W);
                            }
                            mo16869b.m17478h(this.f1274R);
                            AbstractC10108l.m16121X(c1353i, mo16869b);
                            try {
                                c6491a2.m11306w().mo17009k();
                                c6491a2.m11287X(m11270B2);
                                c6491a.m11306w().mo17009k();
                                c6491a.m11287X(m11270B);
                                interfaceC10501I.mo16868a(mo16869b);
                            } catch (Throwable th) {
                                th = th;
                                m11270B = m11270B;
                                AbstractC10303E.m16438B(c6491a, m11270B);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            m11270B = m11270B;
                            c6491a2.m11306w().mo17009k();
                            c6491a2.m11287X(m11270B2);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } else {
                C1183h c1183h = AbstractC0369g.f1278a;
                C0380r c0380r = this.f1273Q;
                C0380r c0380r2 = null;
                if (c0380r.f1299a == 16) {
                    c0380r = null;
                }
                if (c0380r == null) {
                    c0380r = this.f1264H.f1296e;
                    if (c0380r.f1299a == 16) {
                        c0380r = null;
                    }
                    if (c0380r == null) {
                        c0380r = this.f1263G.f1296e;
                    }
                }
                if (c0380r.f1299a == 16) {
                    c0380r = null;
                }
                if (c0380r == null) {
                    C0380r c0380r3 = (C0380r) AbstractC1147p.m2301M0(AbstractC0369g.m888d(this));
                    if (c0380r3 != null) {
                        float m887c = AbstractC0369g.m887c(this);
                        if (Float.isNaN(m887c)) {
                            m887c = 0;
                        }
                        if (Float.isNaN(m887c)) {
                            m887c = AbstractC0365c.f1251a;
                        }
                        long j10 = c0380r3.f1299a;
                        float m17063e = C10548x.m17063e(j10) * ((m887c / 72) + 1);
                        if (m17063e > 1.0f) {
                            m17063e = 1.0f;
                        }
                        c0380r2 = new C0380r(c0380r3.f1300b, C10548x.m17061c(m17063e, j10));
                    }
                    if (c0380r2 != null) {
                        c0380r = c0380r2;
                    }
                }
                if (this.f1274R == 1.0f) {
                    m870y0(this, c1353i, c0380r);
                } else {
                    ?? r12 = this.f1258B;
                    ((C10533i) r12.getValue()).m17033c(this.f1274R);
                    InterfaceC10545u m11306w = c10740b.f45701n.m11306w();
                    try {
                        m11306w.mo17017s(AbstractC10108l.m16111N(0L, c1353i.mo2902c()), (C10533i) r12.getValue());
                        m870y0(this, c1353i, c0380r);
                        m11306w.mo17009k();
                    } catch (Throwable th5) {
                        m11306w.mo17009k();
                        throw th5;
                    }
                }
            }
        }
        c1353i.m2900a();
        this.f1260D = 0;
    }

    @Override // p062H0.InterfaceC1400p
    /* renamed from: e0 */
    public final /* synthetic */ void mo878e0() {
    }

    @Override // p053G0.InterfaceC1180e
    /* renamed from: j */
    public final /* synthetic */ AbstractC5779a mo879j() {
        return C1177b.f4009g;
    }

    @Override // p053G0.InterfaceC1182g
    /* renamed from: m */
    public final /* synthetic */ Object mo880m(C1183h c1183h) {
        return AbstractC0203L.m500a(this, c1183h);
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: n0 */
    public final boolean mo881n0() {
        return false;
    }

    @Override // p295i0.AbstractC7737p
    /* renamed from: q0 */
    public final void mo20q0() {
        mo875I();
    }

    @Override // p062H0.InterfaceC1416x
    /* renamed from: r */
    public final void mo882r(InterfaceC1041r interfaceC1041r) {
        AbstractC5444k.m9028h(interfaceC1041r, "coordinates");
        if (AbstractC10102f.m16065m0(this.f1265I)) {
            m884z0(interfaceC1041r, "onPlaced");
        }
    }

    @Override // p062H0.InterfaceC1416x
    /* renamed from: s */
    public final /* synthetic */ void mo883s(long j8) {
    }

    /* renamed from: z0 */
    public final void m884z0(InterfaceC1041r interfaceC1041r, String str) {
        long j8;
        AbstractC5444k.m9028h(interfaceC1041r, "<this>");
        try {
            j8 = interfaceC1041r.mo2086a(0L);
        } catch (Throwable unused) {
            j8 = 9205357640488583168L;
        }
        if (!C10333c.m16530c(j8, this.f1265I)) {
            this.f1260D |= 4;
            this.f1265I = j8;
        }
        long m6335h0 = AbstractC3487a.m6335h0(interfaceC1041r.mo2084K());
        if (!C10336f.m16551a(m6335h0, this.f1267K)) {
            this.f1260D |= 16;
            this.f1267K = m6335h0;
        }
        m874D0();
    }
}

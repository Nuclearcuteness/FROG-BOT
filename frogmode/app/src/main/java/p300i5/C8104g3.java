package p300i5;

import android.media.AudioManager;
import android.os.SystemClock;
import java.util.Iterator;
import p008B.C0184B0;
import p009B0.AbstractC0277H;
import p009B0.C0281L;
import p009B0.C0293j;
import p009B0.C0304u;
import p009B0.C0305v;
import p009B0.EnumC0294k;
import p041E6.C0900B;
import p041E6.C0907f;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p244c1.EnumC6458m;
import p350o0.C10333c;
import p350o0.C10334d;
import p432y.AbstractC12018j1;

/* renamed from: i5.g3 */
/* loaded from: classes3.dex */
public final class C8104g3 extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C0184B0 f34302A;

    /* renamed from: B */
    public final /* synthetic */ EnumC6458m f34303B;

    /* renamed from: C */
    public final /* synthetic */ boolean f34304C;

    /* renamed from: D */
    public final /* synthetic */ boolean f34305D;

    /* renamed from: E */
    public final /* synthetic */ AudioManager f34306E;

    /* renamed from: F */
    public final /* synthetic */ boolean f34307F;

    /* renamed from: G */
    public final /* synthetic */ float f34308G;

    /* renamed from: H */
    public final /* synthetic */ boolean f34309H;

    /* renamed from: I */
    public final /* synthetic */ InterfaceC5122Z f34310I;

    /* renamed from: J */
    public final /* synthetic */ InterfaceC5122Z f34311J;

    /* renamed from: K */
    public final /* synthetic */ InterfaceC5122Z f34312K;

    /* renamed from: L */
    public final /* synthetic */ InterfaceC5122Z f34313L;

    /* renamed from: M */
    public final /* synthetic */ InterfaceC5122Z f34314M;

    /* renamed from: N */
    public final /* synthetic */ InterfaceC5122Z f34315N;

    /* renamed from: O */
    public final /* synthetic */ InterfaceC5122Z f34316O;

    /* renamed from: P */
    public final /* synthetic */ InterfaceC5122Z f34317P;

    /* renamed from: Q */
    public final /* synthetic */ C5130d0 f34318Q;

    /* renamed from: R */
    public final /* synthetic */ InterfaceC5122Z f34319R;

    /* renamed from: S */
    public final /* synthetic */ InterfaceC5122Z f34320S;

    /* renamed from: T */
    public final /* synthetic */ InterfaceC5122Z f34321T;

    /* renamed from: U */
    public final /* synthetic */ C5132e0 f34322U;

    /* renamed from: V */
    public final /* synthetic */ InterfaceC5122Z f34323V;

    /* renamed from: W */
    public final /* synthetic */ C5130d0 f34324W;

    /* renamed from: o */
    public Object f34325o;

    /* renamed from: p */
    public C10334d f34326p;

    /* renamed from: q */
    public EnumC8024Y1 f34327q;

    /* renamed from: r */
    public EnumC8006W1 f34328r;

    /* renamed from: s */
    public boolean f34329s;

    /* renamed from: t */
    public float f34330t;

    /* renamed from: u */
    public long f34331u;

    /* renamed from: v */
    public long f34332v;

    /* renamed from: w */
    public long f34333w;

    /* renamed from: x */
    public int f34334x;

    /* renamed from: y */
    public int f34335y;

    /* renamed from: z */
    public /* synthetic */ Object f34336z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8104g3(C0184B0 c0184b0, EnumC6458m enumC6458m, boolean z8, boolean z9, AudioManager audioManager, boolean z10, float f8, boolean z11, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, InterfaceC5122Z interfaceC5122Z7, InterfaceC5122Z interfaceC5122Z8, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z9, InterfaceC5122Z interfaceC5122Z10, InterfaceC5122Z interfaceC5122Z11, C5132e0 c5132e0, InterfaceC5122Z interfaceC5122Z12, C5130d0 c5130d02, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34302A = c0184b0;
        this.f34303B = enumC6458m;
        this.f34304C = z8;
        this.f34305D = z9;
        this.f34306E = audioManager;
        this.f34307F = z10;
        this.f34308G = f8;
        this.f34309H = z11;
        this.f34310I = interfaceC5122Z;
        this.f34311J = interfaceC5122Z2;
        this.f34312K = interfaceC5122Z3;
        this.f34313L = interfaceC5122Z4;
        this.f34314M = interfaceC5122Z5;
        this.f34315N = interfaceC5122Z6;
        this.f34316O = interfaceC5122Z7;
        this.f34317P = interfaceC5122Z8;
        this.f34318Q = c5130d0;
        this.f34319R = interfaceC5122Z9;
        this.f34320S = interfaceC5122Z10;
        this.f34321T = interfaceC5122Z11;
        this.f34322U = c5132e0;
        this.f34323V = interfaceC5122Z12;
        this.f34324W = c5130d02;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8104g3) mo4m((InterfaceC2717d) obj2, (C0281L) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8104g3 c8104g3 = new C8104g3(this.f34302A, this.f34303B, this.f34304C, this.f34305D, this.f34306E, this.f34307F, this.f34308G, this.f34309H, this.f34310I, this.f34311J, this.f34312K, this.f34313L, this.f34314M, this.f34315N, this.f34316O, this.f34317P, this.f34318Q, this.f34319R, this.f34320S, this.f34321T, this.f34322U, this.f34323V, this.f34324W, interfaceC2717d);
        c8104g3.f34336z = obj;
        return c8104g3;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0670  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x023e A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:100:0x027b -> B:79:0x0305). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x02f8 -> B:77:0x02fe). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC5122Z interfaceC5122Z;
        boolean z8;
        C0281L c0281l;
        Object m19206b;
        C0305v c0305v;
        AudioManager audioManager;
        InterfaceC5122Z interfaceC5122Z2;
        InterfaceC5122Z interfaceC5122Z3;
        InterfaceC5122Z interfaceC5122Z4;
        C10334d c10334d;
        InterfaceC5122Z interfaceC5122Z5;
        C0900B c0900b;
        InterfaceC5122Z interfaceC5122Z6;
        InterfaceC5122Z interfaceC5122Z7;
        EnumC8024Y1 enumC8024Y1;
        float m13769i;
        long longValue;
        long longValue2;
        boolean z9;
        C0281L c0281l2;
        int i8;
        float f8;
        long j8;
        EnumC8006W1 enumC8006W1;
        long j9;
        AudioManager audioManager2;
        EnumC2975a enumC2975a;
        Object m614a;
        int i9;
        long j10;
        C0293j c0293j;
        long j11;
        long j12;
        C0293j c0293j2;
        boolean z10;
        EnumC8024Y1 enumC8024Y12;
        Object obj2;
        int i10;
        C0281L c0281l3;
        EnumC8006W1 enumC8006W12;
        AudioManager audioManager3;
        long j13;
        long j14;
        C0281L c0281l4;
        C0305v c0305v2;
        Object m621i;
        C0281L c0281l5;
        InterfaceC5042c interfaceC5042c;
        C0305v c0305v3;
        Object m13767g;
        InterfaceC5040a interfaceC5040a;
        long j15;
        InterfaceC5042c interfaceC5042c2;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        int i11 = this.f34335y;
        InterfaceC5122Z interfaceC5122Z8 = this.f34313L;
        InterfaceC5122Z interfaceC5122Z9 = this.f34310I;
        InterfaceC5122Z interfaceC5122Z10 = this.f34312K;
        InterfaceC5122Z interfaceC5122Z11 = this.f34311J;
        InterfaceC5122Z interfaceC5122Z12 = this.f34315N;
        C0900B c0900b2 = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z13 = this.f34320S;
        InterfaceC5122Z interfaceC5122Z14 = this.f34319R;
        float f9 = this.f34308G;
        AudioManager audioManager4 = this.f34306E;
        boolean z11 = this.f34304C;
        long j16 = 0;
        float f10 = 0.0f;
        if (i11 == 0) {
            interfaceC5122Z = interfaceC5122Z8;
            z8 = z11;
            AbstractC4759u.m7881Y(obj);
            c0281l = (C0281L) this.f34336z;
            this.f34336z = c0281l;
            this.f34335y = 1;
            m19206b = AbstractC12018j1.m19206b(c0281l, (r3 & 1) != 0, EnumC0294k.f958n, this);
            if (m19206b == enumC2975a2) {
                return enumC2975a2;
            }
        } else if (i11 == 1) {
            interfaceC5122Z = interfaceC5122Z8;
            z8 = z11;
            c0281l = (C0281L) this.f34336z;
            AbstractC4759u.m7881Y(obj);
            m19206b = obj;
        } else if (i11 == 2) {
            interfaceC5122Z = interfaceC5122Z8;
            z8 = z11;
            long j17 = this.f34333w;
            i9 = this.f34334x;
            long j18 = this.f34332v;
            long j19 = this.f34331u;
            float f11 = this.f34330t;
            z9 = this.f34329s;
            EnumC8006W1 enumC8006W13 = this.f34328r;
            EnumC8024Y1 enumC8024Y13 = this.f34327q;
            C10334d c10334d2 = this.f34326p;
            C0305v c0305v4 = (C0305v) this.f34325o;
            c0281l2 = (C0281L) this.f34336z;
            AbstractC4759u.m7881Y(obj);
            audioManager2 = audioManager4;
            enumC8006W1 = enumC8006W13;
            interfaceC5122Z2 = interfaceC5122Z9;
            interfaceC5122Z3 = interfaceC5122Z10;
            interfaceC5122Z6 = interfaceC5122Z13;
            m13769i = f11;
            enumC8024Y1 = enumC8024Y13;
            c0900b = c0900b2;
            interfaceC5122Z7 = interfaceC5122Z14;
            c0305v = c0305v4;
            enumC2975a = enumC2975a2;
            interfaceC5122Z4 = interfaceC5122Z11;
            interfaceC5122Z5 = interfaceC5122Z12;
            c10334d = c10334d2;
            f8 = f9;
            c0293j = (C0293j) obj;
            j11 = j18;
            j10 = j17;
            j12 = j19;
            c0293j2 = c0293j;
            int i12 = i9;
            InterfaceC5122Z interfaceC5122Z15 = this.f34314M;
            if (c0293j2 != null) {
            }
            if (!z9) {
            }
            j9 = j8;
            audioManager2 = audioManager;
            enumC2975a = enumC2975a2;
            int i13 = i8;
            this.f34336z = c0281l2;
            this.f34325o = c0305v;
            this.f34326p = c10334d;
            this.f34327q = enumC8024Y1;
            this.f34328r = enumC8006W1;
            this.f34329s = z9;
            this.f34330t = m13769i;
            this.f34331u = longValue;
            this.f34332v = longValue2;
            this.f34334x = i13;
            long j20 = j9;
            this.f34333w = j20;
            this.f34335y = 3;
            m614a = c0281l2.m614a(EnumC0294k.f958n, this);
            if (m614a == enumC2975a) {
            }
        } else {
            if (i11 != 3) {
                if (i11 == 4) {
                    C10334d c10334d3 = (C10334d) this.f34325o;
                    C0281L c0281l6 = (C0281L) this.f34336z;
                    AbstractC4759u.m7881Y(obj);
                    interfaceC5122Z2 = interfaceC5122Z9;
                    interfaceC5122Z4 = interfaceC5122Z11;
                    interfaceC5122Z5 = interfaceC5122Z12;
                    c0900b = c0900b2;
                    interfaceC5122Z6 = interfaceC5122Z13;
                    interfaceC5122Z7 = interfaceC5122Z14;
                    f8 = f9;
                    z8 = z11;
                    enumC2975a = enumC2975a2;
                    c10334d = c10334d3;
                    c0281l5 = c0281l6;
                    m621i = obj;
                    c0305v3 = (C0305v) m621i;
                    if (c0305v3 != null) {
                        boolean z12 = c10334d.m16540a(c0305v3.f975c) && !z8;
                        this.f34336z = c0281l5;
                        this.f34325o = c0305v3;
                        this.f34335y = 5;
                        m13767g = AbstractC8134j3.m13767g(c0281l5, c0305v3, f8, z12, this);
                        if (m13767g == enumC2975a) {
                            return enumC2975a;
                        }
                        if (((Boolean) m13767g).booleanValue()) {
                        }
                    }
                    float f12 = AbstractC8134j3.f34648a;
                    interfaceC5040a = (InterfaceC5040a) interfaceC5122Z6.getValue();
                    if (interfaceC5040a != null) {
                    }
                    return c0900b;
                }
                if (i11 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0305v3 = (C0305v) this.f34325o;
                c0281l5 = (C0281L) this.f34336z;
                AbstractC4759u.m7881Y(obj);
                m13767g = obj;
                interfaceC5122Z2 = interfaceC5122Z9;
                interfaceC5122Z4 = interfaceC5122Z11;
                interfaceC5122Z5 = interfaceC5122Z12;
                c0900b = c0900b2;
                interfaceC5122Z6 = interfaceC5122Z13;
                interfaceC5122Z7 = interfaceC5122Z14;
                if (((Boolean) m13767g).booleanValue()) {
                    float m16533f = C10333c.m16533f(c0305v3.f975c);
                    float f13 = (int) (c0281l5.f916q.f927I >> 32);
                    float f14 = AbstractC8134j3.f34648a;
                    EnumC8007W2 enumC8007W2 = (f13 <= 0.0f || Math.abs(f13) > Float.MAX_VALUE || Math.abs(m16533f) > Float.MAX_VALUE) ? EnumC8007W2.f33580n : m16533f < 0.35f * f13 ? EnumC8007W2.f33579m : m16533f > f13 * 0.65f ? EnumC8007W2.f33581o : EnumC8007W2.f33580n;
                    if (enumC8007W2 != EnumC8007W2.f33580n && ((InterfaceC5042c) interfaceC5122Z5.getValue()) != null) {
                        long j21 = enumC8007W2 == EnumC8007W2.f33581o ? 10000L : -10000L;
                        InterfaceC5122Z interfaceC5122Z16 = this.f34321T;
                        C7860G5 c7860g5 = (C7860G5) interfaceC5122Z16.getValue();
                        C5132e0 c5132e0 = this.f34322U;
                        long m8391f = c7860g5 != null ? c5132e0.m8391f() : ((Number) interfaceC5122Z2.getValue()).longValue();
                        long j22 = (c7860g5 != null ? c7860g5.f32349b : 0L) + j21;
                        long longValue3 = ((Number) interfaceC5122Z4.getValue()).longValue();
                        long j23 = m8391f + j22;
                        if (longValue3 > 0) {
                            j16 = AbstractC3487a.m6303G(j23, 0L, longValue3);
                        } else if (j23 >= 0) {
                            j15 = j23;
                            c5132e0.m8392g(m8391f);
                            this.f34323V.setValue(enumC8007W2);
                            interfaceC5122Z16.setValue(new C7860G5(j15, j22, ((Number) interfaceC5122Z4.getValue()).longValue()));
                            C5130d0 c5130d0 = this.f34324W;
                            c5130d0.m8390g(c5130d0.m8389f() + 1);
                            interfaceC5042c2 = (InterfaceC5042c) interfaceC5122Z5.getValue();
                            if (interfaceC5042c2 != null) {
                                interfaceC5042c2.mo350c(new Long(j15));
                            }
                        }
                        j15 = j16;
                        c5132e0.m8392g(m8391f);
                        this.f34323V.setValue(enumC8007W2);
                        interfaceC5122Z16.setValue(new C7860G5(j15, j22, ((Number) interfaceC5122Z4.getValue()).longValue()));
                        C5130d0 c5130d02 = this.f34324W;
                        c5130d02.m8390g(c5130d02.m8389f() + 1);
                        interfaceC5042c2 = (InterfaceC5042c) interfaceC5122Z5.getValue();
                        if (interfaceC5042c2 != null) {
                        }
                    }
                    InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) interfaceC5122Z7.getValue();
                    if (interfaceC5042c3 != null) {
                        interfaceC5042c3.mo350c(enumC8007W2);
                        return c0900b;
                    }
                    return c0900b;
                }
                float f122 = AbstractC8134j3.f34648a;
                interfaceC5040a = (InterfaceC5040a) interfaceC5122Z6.getValue();
                if (interfaceC5040a != null) {
                    interfaceC5040a.mo15a();
                }
                return c0900b;
            }
            long j24 = this.f34333w;
            i9 = this.f34334x;
            z8 = z11;
            interfaceC5122Z = interfaceC5122Z8;
            long j25 = this.f34332v;
            long j26 = this.f34331u;
            float f15 = this.f34330t;
            z9 = this.f34329s;
            EnumC8006W1 enumC8006W14 = this.f34328r;
            EnumC8024Y1 enumC8024Y14 = this.f34327q;
            C10334d c10334d4 = this.f34326p;
            C0305v c0305v5 = (C0305v) this.f34325o;
            c0281l2 = (C0281L) this.f34336z;
            AbstractC4759u.m7881Y(obj);
            c0305v = c0305v5;
            j10 = j24;
            enumC2975a = enumC2975a2;
            audioManager2 = audioManager4;
            enumC8006W1 = enumC8006W14;
            m614a = obj;
            interfaceC5122Z6 = interfaceC5122Z13;
            interfaceC5122Z2 = interfaceC5122Z9;
            interfaceC5122Z3 = interfaceC5122Z10;
            m13769i = f15;
            enumC8024Y1 = enumC8024Y14;
            c0900b = c0900b2;
            interfaceC5122Z7 = interfaceC5122Z14;
            longValue2 = j25;
            interfaceC5122Z4 = interfaceC5122Z11;
            interfaceC5122Z5 = interfaceC5122Z12;
            longValue = j26;
            c10334d = c10334d4;
            f8 = f9;
            c0293j = (C0293j) m614a;
            j12 = longValue;
            j11 = longValue2;
            c0293j2 = c0293j;
            int i122 = i9;
            InterfaceC5122Z interfaceC5122Z152 = this.f34314M;
            if (c0293j2 != null) {
                Iterator it = ((Iterable) c0293j2.f953a).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z10 = z9;
                        enumC8024Y12 = enumC8024Y1;
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    z10 = z9;
                    enumC8024Y12 = enumC8024Y1;
                    if (C0304u.m692a(((C0305v) obj2).f973a, c0305v.f973a)) {
                        break;
                    }
                    z9 = z10;
                    enumC8024Y1 = enumC8024Y12;
                }
                C0305v c0305v6 = (C0305v) obj2;
                InterfaceC5122Z interfaceC5122Z17 = this.f34316O;
                if (c0305v6 == null || c0305v6.m706m()) {
                    i10 = i122;
                    c0281l4 = c0281l2;
                    c0305v2 = null;
                } else {
                    long j27 = c0305v.f975c;
                    long j28 = c0305v6.f975c;
                    long m16536i = C10333c.m16536i(j28, j27);
                    boolean z13 = C10333c.m16532e(m16536i) > f8;
                    i10 = i122;
                    if (c0305v6.f976d) {
                        if (enumC8006W1 == null && i10 == 0 && z13) {
                            if (z10) {
                                enumC8006W1 = Math.abs(C10333c.m16533f(m16536i)) >= Math.abs(C10333c.m16534g(m16536i)) ? EnumC8006W1.f33576m : EnumC8006W1.f33577n;
                            }
                            return c0900b;
                        }
                        int i14 = enumC8006W1 == null ? -1 : AbstractC8074d3.f34124a[enumC8006W1.ordinal()];
                        if (i14 == -1) {
                            c0281l3 = c0281l2;
                            enumC8006W12 = enumC8006W1;
                            audioManager3 = audioManager2;
                        } else if (i14 == 1) {
                            audioManager3 = audioManager2;
                            float f16 = AbstractC8134j3.f34648a;
                            boolean z14 = ((InterfaceC5042c) interfaceC5122Z5.getValue()) != null;
                            if (this.f34309H && z14 && j11 > 0) {
                                enumC8006W12 = enumC8006W1;
                                float m16533f2 = C10333c.m16533f(j28) - C10333c.m16533f(c0305v.f975c);
                                float f17 = (int) (c0281l2.f916q.f927I >> 32);
                                if (j11 > 0) {
                                    j14 = AbstractC3487a.m6303G(j12, 0L, j11);
                                    c0281l3 = c0281l2;
                                    j13 = j11;
                                } else {
                                    c0281l3 = c0281l2;
                                    j13 = j11;
                                    j14 = j12 < 0 ? 0L : j12;
                                }
                                if (j11 > 0 && f17 > 0.0f && Math.abs(f17) <= Float.MAX_VALUE && Math.abs(m16533f2) <= Float.MAX_VALUE) {
                                    j14 = (long) AbstractC3487a.m6299C(j14 + ((m16533f2 / f17) * 120000), 0.0d, j13);
                                }
                                long j29 = j14;
                                long j30 = j13;
                                j11 = j30;
                                interfaceC5122Z17.setValue(new C7860G5(j29, j29 - j12, j30));
                            } else {
                                c0281l3 = c0281l2;
                                enumC8006W12 = enumC8006W1;
                            }
                            c0305v6.m695a();
                        } else {
                            if (i14 != 2) {
                                throw new C0907f();
                            }
                            if (z8) {
                                z9 = z10;
                                enumC2975a2 = enumC2975a;
                                j8 = j10;
                                audioManager = audioManager2;
                                longValue = j12;
                                longValue2 = j11;
                                enumC8024Y1 = enumC8024Y12;
                                i8 = i10;
                                f10 = 0.0f;
                            } else {
                                if (enumC8024Y12 != null) {
                                    m13769i = AbstractC3487a.m6300D(((-C10333c.m16534g(AbstractC0277H.m607l(c0305v6, false))) / ((int) (c0281l2.f916q.f927I & 4294967295L))) + m13769i, 0.0f, 1.0f);
                                    audioManager3 = audioManager2;
                                    AbstractC8134j3.m13768h(audioManager3, m13769i);
                                    this.f34317P.setValue(new C8015X1(m13769i));
                                    C5130d0 c5130d03 = this.f34318Q;
                                    c5130d03.m8390g(c5130d03.m8389f() + 1);
                                } else {
                                    audioManager3 = audioManager2;
                                }
                                c0305v6.m695a();
                                c0281l3 = c0281l2;
                                enumC8006W12 = enumC8006W1;
                            }
                        }
                        if (i10 != 0) {
                            c0305v6.m695a();
                        }
                        z9 = z10;
                        enumC8006W1 = enumC8006W12;
                        enumC2975a2 = enumC2975a;
                        c0281l2 = c0281l3;
                        j8 = j10;
                        longValue2 = j11;
                        enumC8024Y1 = enumC8024Y12;
                        i8 = i10;
                        f10 = 0.0f;
                        audioManager = audioManager3;
                        longValue = j12;
                    } else {
                        if (enumC8006W1 == null && i10 == 0 && z13) {
                            c0305v6 = null;
                        }
                        c0281l4 = c0281l2;
                        c0305v2 = c0305v6;
                    }
                }
                if (i10 != 0) {
                    float f18 = AbstractC8134j3.f34648a;
                    interfaceC5122Z152.setValue(null);
                    InterfaceC5042c interfaceC5042c4 = (InterfaceC5042c) interfaceC5122Z3.getValue();
                    if (interfaceC5042c4 != null) {
                        interfaceC5042c4.mo350c(Boolean.FALSE);
                    }
                    if (c0305v2 != null) {
                        c0305v2.m695a();
                        return c0900b;
                    }
                } else if (enumC8006W1 != null) {
                    float f19 = AbstractC8134j3.f34648a;
                    C7860G5 c7860g52 = (C7860G5) interfaceC5122Z17.getValue();
                    interfaceC5122Z17.setValue(null);
                    if (enumC8006W1 == EnumC8006W1.f33576m && c0305v2 != null && c7860g52 != null && (interfaceC5042c = (InterfaceC5042c) interfaceC5122Z5.getValue()) != null) {
                        interfaceC5042c.mo350c(new Long(c7860g52.f32348a));
                    }
                    if ((enumC8006W1 != EnumC8006W1.f33577n || !z8) && c0305v2 != null) {
                        c0305v2.m695a();
                        return c0900b;
                    }
                } else if (c0305v2 != null) {
                    c0305v2.m695a();
                    float f20 = AbstractC8134j3.f34648a;
                    if (((InterfaceC5042c) interfaceC5122Z7.getValue()) == null) {
                        InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) interfaceC5122Z6.getValue();
                        if (interfaceC5040a2 != null) {
                            interfaceC5040a2.mo15a();
                            return c0900b;
                        }
                    } else {
                        long mo2831b = c0281l4.m618e().mo2831b();
                        C8094f3 c8094f3 = new C8094f3(2, null);
                        C0281L c0281l7 = c0281l4;
                        this.f34336z = c0281l7;
                        this.f34325o = c10334d;
                        this.f34326p = null;
                        this.f34327q = null;
                        this.f34328r = null;
                        this.f34335y = 4;
                        m621i = c0281l7.m621i(mo2831b, c8094f3, this);
                        if (m621i == enumC2975a) {
                            return enumC2975a;
                        }
                        c0281l5 = c0281l7;
                        c0305v3 = (C0305v) m621i;
                        if (c0305v3 != null) {
                        }
                        float f1222 = AbstractC8134j3.f34648a;
                        interfaceC5040a = (InterfaceC5040a) interfaceC5122Z6.getValue();
                        if (interfaceC5040a != null) {
                        }
                    }
                }
                return c0900b;
            }
            float f21 = AbstractC8134j3.f34648a;
            interfaceC5122Z152.setValue(new Float(((Number) interfaceC5122Z.getValue()).floatValue()));
            InterfaceC5042c interfaceC5042c5 = (InterfaceC5042c) interfaceC5122Z3.getValue();
            if (interfaceC5042c5 != null) {
                interfaceC5042c5.mo350c(Boolean.TRUE);
            }
            enumC2975a2 = enumC2975a;
            j8 = j10;
            audioManager = audioManager2;
            longValue = j12;
            longValue2 = j11;
            i8 = 1;
            if (!z9 && enumC8006W1 == null && i8 == 0) {
                float f22 = AbstractC8134j3.f34648a;
                boolean z15 = ((InterfaceC5042c) interfaceC5122Z3.getValue()) != null;
                float floatValue = ((Number) interfaceC5122Z.getValue()).floatValue();
                audioManager2 = audioManager;
                if (!this.f34307F || !z15 || Math.abs(floatValue) > Float.MAX_VALUE || floatValue <= f10) {
                    enumC2975a = enumC2975a2;
                    j9 = j8;
                } else {
                    long j31 = j8;
                    long uptimeMillis = j31 - SystemClock.uptimeMillis();
                    if (uptimeMillis <= 0) {
                        enumC2975a = enumC2975a2;
                        j11 = longValue2;
                        j10 = j31;
                        i122 = i8;
                        j12 = longValue;
                        c0293j2 = null;
                        InterfaceC5122Z interfaceC5122Z1522 = this.f34314M;
                        if (c0293j2 != null) {
                        }
                        if (!z9) {
                        }
                        j9 = j8;
                        audioManager2 = audioManager;
                        enumC2975a = enumC2975a2;
                    } else {
                        EnumC2975a enumC2975a3 = enumC2975a2;
                        C8084e3 c8084e3 = new C8084e3(2, null);
                        this.f34336z = c0281l2;
                        this.f34325o = c0305v;
                        this.f34326p = c10334d;
                        this.f34327q = enumC8024Y1;
                        this.f34328r = enumC8006W1;
                        this.f34329s = z9;
                        this.f34330t = m13769i;
                        this.f34331u = longValue;
                        this.f34332v = longValue2;
                        int i15 = i8;
                        this.f34334x = i15;
                        this.f34333w = j31;
                        this.f34335y = 2;
                        Object m621i2 = c0281l2.m621i(uptimeMillis, c8084e3, this);
                        enumC2975a = enumC2975a3;
                        if (m621i2 == enumC2975a) {
                            return enumC2975a;
                        }
                        i9 = i15;
                        c0293j = (C0293j) m621i2;
                        j11 = longValue2;
                        j10 = j31;
                        j12 = longValue;
                        c0293j2 = c0293j;
                        int i1222 = i9;
                        InterfaceC5122Z interfaceC5122Z15222 = this.f34314M;
                        if (c0293j2 != null) {
                        }
                        if (!z9) {
                        }
                        j9 = j8;
                        audioManager2 = audioManager;
                        enumC2975a = enumC2975a2;
                    }
                }
            } else {
                j9 = j8;
                audioManager2 = audioManager;
                enumC2975a = enumC2975a2;
            }
            int i132 = i8;
            this.f34336z = c0281l2;
            this.f34325o = c0305v;
            this.f34326p = c10334d;
            this.f34327q = enumC8024Y1;
            this.f34328r = enumC8006W1;
            this.f34329s = z9;
            this.f34330t = m13769i;
            this.f34331u = longValue;
            this.f34332v = longValue2;
            this.f34334x = i132;
            long j202 = j9;
            this.f34333w = j202;
            this.f34335y = 3;
            m614a = c0281l2.m614a(EnumC0294k.f958n, this);
            if (m614a == enumC2975a) {
                return enumC2975a;
            }
            i9 = i132;
            j10 = j202;
            c0293j = (C0293j) m614a;
            j12 = longValue;
            j11 = longValue2;
            c0293j2 = c0293j;
            int i12222 = i9;
            InterfaceC5122Z interfaceC5122Z152222 = this.f34314M;
            if (c0293j2 != null) {
            }
            if (!z9) {
            }
            j9 = j8;
            audioManager2 = audioManager;
            enumC2975a = enumC2975a2;
            int i1322 = i8;
            this.f34336z = c0281l2;
            this.f34325o = c0305v;
            this.f34326p = c10334d;
            this.f34327q = enumC8024Y1;
            this.f34328r = enumC8006W1;
            this.f34329s = z9;
            this.f34330t = m13769i;
            this.f34331u = longValue;
            this.f34332v = longValue2;
            this.f34334x = i1322;
            long j2022 = j9;
            this.f34333w = j2022;
            this.f34335y = 3;
            m614a = c0281l2.m614a(EnumC0294k.f958n, this);
            if (m614a == enumC2975a) {
            }
        }
        c0305v = (C0305v) m19206b;
        audioManager = audioManager4;
        long j32 = c0281l.f916q.f927I;
        float f23 = AbstractC8134j3.f34648a;
        interfaceC5122Z2 = interfaceC5122Z9;
        AbstractC5444k.m9028h(this.f34302A, "insets");
        interfaceC5122Z3 = interfaceC5122Z10;
        AbstractC5444k.m9028h(this.f34303B, "layoutDirection");
        float mo627y = c0281l.mo627y(24);
        interfaceC5122Z4 = interfaceC5122Z11;
        interfaceC5122Z5 = interfaceC5122Z12;
        c0900b = c0900b2;
        interfaceC5122Z6 = interfaceC5122Z13;
        interfaceC5122Z7 = interfaceC5122Z14;
        c10334d = new C10334d(Math.max(mo627y, r3.mo480c(c0281l, r4)), Math.max(c0281l.mo627y(36), r3.mo478a(c0281l)), ((int) (j32 >> 32)) - Math.max(mo627y, r3.mo481d(c0281l, r4)), ((int) (j32 & 4294967295L)) - Math.max(mo627y, r3.mo479b(c0281l)));
        boolean m16540a = c10334d.m16540a(c0305v.f975c);
        if (m16540a && !z8) {
            c0305v.m695a();
        }
        if (m16540a) {
            float m16533f3 = C10333c.m16533f(c0305v.f975c);
            float f24 = (int) (c0281l.f916q.f927I >> 32);
            if (this.f34305D && f24 > 0.0f && Math.abs(f24) <= Float.MAX_VALUE && Math.abs(m16533f3) <= Float.MAX_VALUE && m16533f3 >= f24 / 2.0f) {
                enumC8024Y1 = EnumC8024Y1.f33661m;
                m13769i = enumC8024Y1 != EnumC8024Y1.f33661m ? AbstractC8134j3.m13769i(audioManager) : 0.0f;
                longValue = ((Number) interfaceC5122Z2.getValue()).longValue();
                longValue2 = ((Number) interfaceC5122Z4.getValue()).longValue();
                long mo2832c = c0281l.m618e().mo2832c() + c0305v.f974b;
                z9 = m16540a;
                c0281l2 = c0281l;
                i8 = 0;
                f8 = f9;
                j8 = mo2832c;
                enumC8006W1 = null;
                if (!z9) {
                }
                j9 = j8;
                audioManager2 = audioManager;
                enumC2975a = enumC2975a2;
                int i13222 = i8;
                this.f34336z = c0281l2;
                this.f34325o = c0305v;
                this.f34326p = c10334d;
                this.f34327q = enumC8024Y1;
                this.f34328r = enumC8006W1;
                this.f34329s = z9;
                this.f34330t = m13769i;
                this.f34331u = longValue;
                this.f34332v = longValue2;
                this.f34334x = i13222;
                long j20222 = j9;
                this.f34333w = j20222;
                this.f34335y = 3;
                m614a = c0281l2.m614a(EnumC0294k.f958n, this);
                if (m614a == enumC2975a) {
                }
            }
        }
        enumC8024Y1 = null;
        if (enumC8024Y1 != EnumC8024Y1.f33661m) {
        }
        longValue = ((Number) interfaceC5122Z2.getValue()).longValue();
        longValue2 = ((Number) interfaceC5122Z4.getValue()).longValue();
        long mo2832c2 = c0281l.m618e().mo2832c() + c0305v.f974b;
        z9 = m16540a;
        c0281l2 = c0281l;
        i8 = 0;
        f8 = f9;
        j8 = mo2832c2;
        enumC8006W1 = null;
        if (!z9) {
        }
        j9 = j8;
        audioManager2 = audioManager;
        enumC2975a = enumC2975a2;
        int i132222 = i8;
        this.f34336z = c0281l2;
        this.f34325o = c0305v;
        this.f34326p = c10334d;
        this.f34327q = enumC8024Y1;
        this.f34328r = enumC8006W1;
        this.f34329s = z9;
        this.f34330t = m13769i;
        this.f34331u = longValue;
        this.f34332v = longValue2;
        this.f34334x = i132222;
        long j202222 = j9;
        this.f34333w = j202222;
        this.f34335y = 3;
        m614a = c0281l2.m614a(EnumC0294k.f958n, this);
        if (m614a == enumC2975a) {
        }
    }
}

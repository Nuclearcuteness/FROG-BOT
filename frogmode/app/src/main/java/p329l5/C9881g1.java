package p329l5;

import android.os.Bundle;
import com.frogmode.skeleton.ListeningService;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p172U1.C4662M;
import p172U1.C4665P;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p320k5.C9002A7;
import p320k5.C9074I7;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9203X2;
import p320k5.C9281f3;
import p320k5.C9301h3;
import p320k5.C9321j3;
import p320k5.EnumC9062H4;
import p349o.AbstractC10303E;
import p396t3.C11122w;

/* renamed from: l5.g1 */
/* loaded from: classes3.dex */
public final class C9881g1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ Integer f42081A;

    /* renamed from: B */
    public final /* synthetic */ boolean f42082B;

    /* renamed from: C */
    public final /* synthetic */ int f42083C;

    /* renamed from: D */
    public final /* synthetic */ C9281f3 f42084D;

    /* renamed from: E */
    public final /* synthetic */ boolean f42085E;

    /* renamed from: F */
    public final /* synthetic */ InterfaceC5122Z f42086F;

    /* renamed from: G */
    public final /* synthetic */ String f42087G;

    /* renamed from: H */
    public final /* synthetic */ InterfaceC5122Z f42088H;

    /* renamed from: I */
    public final /* synthetic */ C5130d0 f42089I;

    /* renamed from: J */
    public final /* synthetic */ InterfaceC5122Z f42090J;

    /* renamed from: K */
    public final /* synthetic */ InterfaceC5122Z f42091K;

    /* renamed from: L */
    public final /* synthetic */ InterfaceC5122Z f42092L;

    /* renamed from: M */
    public final /* synthetic */ InterfaceC5122Z f42093M;

    /* renamed from: N */
    public final /* synthetic */ C5130d0 f42094N;

    /* renamed from: O */
    public final /* synthetic */ C5132e0 f42095O;

    /* renamed from: P */
    public final /* synthetic */ C5132e0 f42096P;

    /* renamed from: Q */
    public final /* synthetic */ InterfaceC5122Z f42097Q;

    /* renamed from: R */
    public final /* synthetic */ InterfaceC5122Z f42098R;

    /* renamed from: S */
    public final /* synthetic */ C5128c0 f42099S;

    /* renamed from: q */
    public C11122w f42100q;

    /* renamed from: r */
    public long f42101r;

    /* renamed from: s */
    public int f42102s;

    /* renamed from: t */
    public int f42103t;

    /* renamed from: u */
    public int f42104u;

    /* renamed from: v */
    public final /* synthetic */ C9203X2 f42105v;

    /* renamed from: w */
    public final /* synthetic */ C9181U7 f42106w;

    /* renamed from: x */
    public final /* synthetic */ C9132P2 f42107x;

    /* renamed from: y */
    public final /* synthetic */ List f42108y;

    /* renamed from: z */
    public final /* synthetic */ List f42109z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9881g1(C9203X2 c9203x2, C9181U7 c9181u7, C9132P2 c9132p2, List list, List list2, Integer num, boolean z8, int i8, C9281f3 c9281f3, boolean z9, InterfaceC5122Z interfaceC5122Z, String str, InterfaceC5122Z interfaceC5122Z2, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, C5130d0 c5130d02, C5132e0 c5132e0, C5132e0 c5132e02, InterfaceC5122Z interfaceC5122Z7, InterfaceC5122Z interfaceC5122Z8, C5128c0 c5128c0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42105v = c9203x2;
        this.f42106w = c9181u7;
        this.f42107x = c9132p2;
        this.f42108y = list;
        this.f42109z = list2;
        this.f42081A = num;
        this.f42082B = z8;
        this.f42083C = i8;
        this.f42084D = c9281f3;
        this.f42085E = z9;
        this.f42086F = interfaceC5122Z;
        this.f42087G = str;
        this.f42088H = interfaceC5122Z2;
        this.f42089I = c5130d0;
        this.f42090J = interfaceC5122Z3;
        this.f42091K = interfaceC5122Z4;
        this.f42092L = interfaceC5122Z5;
        this.f42093M = interfaceC5122Z6;
        this.f42094N = c5130d02;
        this.f42095O = c5132e0;
        this.f42096P = c5132e02;
        this.f42097Q = interfaceC5122Z7;
        this.f42098R = interfaceC5122Z8;
        this.f42099S = c5128c0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9881g1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9881g1(this.f42105v, this.f42106w, this.f42107x, this.f42108y, this.f42109z, this.f42081A, this.f42082B, this.f42083C, this.f42084D, this.f42085E, this.f42086F, this.f42087G, this.f42088H, this.f42089I, this.f42090J, this.f42091K, this.f42092L, this.f42093M, this.f42094N, this.f42095O, this.f42096P, this.f42097Q, this.f42098R, this.f42099S, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:167:0x0135, code lost:
    
        if (r6.f39124a == r9.intValue()) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0376 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x016a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x0377 -> B:5:0x0035). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        long j8;
        C11122w c11122w;
        boolean z8;
        long j9;
        int i8;
        int i9;
        C4662M mo5676O0;
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        boolean m11717e;
        int i10;
        C4665P c4665p;
        long j10;
        C5130d0 c5130d0;
        long j11;
        String str2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i11 = this.f42104u;
        C9132P2 c9132p2 = this.f42107x;
        C0900B c0900b = C0900B.f3255a;
        boolean z9 = this.f42085E;
        Integer num = this.f42081A;
        C9181U7 c9181u7 = this.f42106w;
        List list = this.f42108y;
        String str3 = this.f42087G;
        if (i11 == 0) {
            j8 = 0;
            AbstractC4759u.m7881Y(obj);
            InterfaceC5122Z interfaceC5122Z = this.f42086F;
            c11122w = (C11122w) interfaceC5122Z.getValue();
            if (c11122w == null) {
                return c0900b;
            }
            if (this.f42105v != null && !AbstractC6577C.m11717e(str3, c11122w) && (mo5676O0 = c11122w.mo5676O0()) != null && (str = mo5676O0.f18120a) != null) {
                StringBuilder m16470x = AbstractC10303E.m16470x("audio-", c9181u7.f38639a.f37946m, "-");
                m16470x.append(c9132p2.f38350a);
                m16470x.append("-stream");
                if (AbstractC7056w.m12391I0(str, m16470x.toString(), false)) {
                    C4662M mo5676O02 = c11122w.mo5676O0();
                    C4665P c4665p2 = mo5676O02 != null ? mo5676O02.f18123d : null;
                    Iterator it = list.iterator();
                    int i12 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i12 = -1;
                            break;
                        }
                        C9321j3 c9321j3 = (C9321j3) it.next();
                        if (AbstractC5444k.m9023c(c9321j3.f39270a, (c4665p2 == null || (charSequence2 = c4665p2.f18209a) == null) ? null : charSequence2.toString())) {
                            String obj2 = (c4665p2 == null || (charSequence = c4665p2.f18210b) == null) ? null : charSequence.toString();
                            if (obj2 == null) {
                                obj2 = "";
                            }
                            if (AbstractC5444k.m9023c(c9321j3.f39271b, obj2)) {
                                break;
                            }
                        }
                        i12++;
                    }
                    C9301h3 c9301h3 = ListeningService.f26594y;
                    C9301h3.m15456e(this.f42109z, i12 < 0 ? 0 : i12, i12 >= 0 ? c11122w.mo5670L0() : 0L, c11122w.mo5653D(), false, 16);
                    j9 = -1;
                    i8 = -1;
                    i9 = 0;
                    this.f42090J.setValue(Boolean.valueOf(!AbstractC6577C.m11717e(str3, c11122w) && c11122w.m18391v()));
                    this.f42091K.setValue(Boolean.valueOf(!AbstractC6577C.m11717e(str3, c11122w) && c11122w.m18389a()));
                    m11717e = AbstractC6577C.m11717e(str3, c11122w);
                    InterfaceC5122Z interfaceC5122Z2 = this.f42092L;
                    int i13 = i9;
                    InterfaceC5122Z interfaceC5122Z3 = this.f42098R;
                    r18 = c0900b;
                    InterfaceC5122Z interfaceC5122Z4 = this.f42097Q;
                    C5132e0 c5132e0 = this.f42096P;
                    r20 = list;
                    C5132e0 c5132e02 = this.f42095O;
                    if (m11717e) {
                    }
                    if (((Boolean) interfaceC5122Z4.getValue()).booleanValue()) {
                    }
                    this.f42100q = c11122w;
                    this.f42101r = j9;
                    this.f42102s = r15;
                    this.f42103t = i10;
                    this.f42104u = 1;
                    if (AbstractC7635F.m13231l(j10, this) != enumC2975a) {
                    }
                }
            }
            if (num != null && !AbstractC6577C.m11717e(str3, c11122w)) {
                int m6302F = this.f42082B ? this.f42083C : AbstractC3487a.m6302F(num.intValue() - 1, AbstractC1148q.m2343f0(list));
                C9281f3 c9281f3 = this.f42084D;
                if (c9281f3.f39125b.equals(((C9321j3) list.get(m6302F)).f39270a)) {
                    if (z9) {
                    }
                    z8 = true;
                    AbstractC6577C.m11718f(this.f42108y, this.f42109z, interfaceC5122Z, this.f42088H, this.f42087G, this.f42089I, m6302F, !z8 ? c9281f3.f39126c : 0L, z8);
                }
                z8 = false;
                AbstractC6577C.m11718f(this.f42108y, this.f42109z, interfaceC5122Z, this.f42088H, this.f42087G, this.f42089I, m6302F, !z8 ? c9281f3.f39126c : 0L, z8);
            }
            j9 = -1;
            i8 = -1;
            i9 = 0;
            this.f42090J.setValue(Boolean.valueOf(!AbstractC6577C.m11717e(str3, c11122w) && c11122w.m18391v()));
            this.f42091K.setValue(Boolean.valueOf(!AbstractC6577C.m11717e(str3, c11122w) && c11122w.m18389a()));
            m11717e = AbstractC6577C.m11717e(str3, c11122w);
            InterfaceC5122Z interfaceC5122Z22 = this.f42092L;
            int i132 = i9;
            InterfaceC5122Z interfaceC5122Z32 = this.f42098R;
            r18 = c0900b;
            InterfaceC5122Z interfaceC5122Z42 = this.f42097Q;
            C5132e0 c5132e03 = this.f42096P;
            r20 = list;
            C5132e0 c5132e022 = this.f42095O;
            if (m11717e) {
            }
            if (((Boolean) interfaceC5122Z42.getValue()).booleanValue()) {
            }
            this.f42100q = c11122w;
            this.f42101r = j9;
            this.f42102s = r15;
            this.f42103t = i10;
            this.f42104u = 1;
            if (AbstractC7635F.m13231l(j10, this) != enumC2975a) {
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i14 = this.f42103t;
            int i15 = this.f42102s;
            j9 = this.f42101r;
            c11122w = this.f42100q;
            AbstractC4759u.m7881Y(obj);
            C0900B c0900b2 = c0900b;
            boolean z10 = z9;
            Integer num2 = num;
            List list2 = list;
            String str4 = str3;
            long j12 = 0;
            int i16 = i14;
            i8 = i15;
            i9 = i16;
            j8 = j12;
            c0900b = c0900b2;
            str3 = str4;
            list = list2;
            z9 = z10;
            num = num2;
            this.f42090J.setValue(Boolean.valueOf(!AbstractC6577C.m11717e(str3, c11122w) && c11122w.m18391v()));
            this.f42091K.setValue(Boolean.valueOf(!AbstractC6577C.m11717e(str3, c11122w) && c11122w.m18389a()));
            m11717e = AbstractC6577C.m11717e(str3, c11122w);
            InterfaceC5122Z interfaceC5122Z222 = this.f42092L;
            int i1322 = i9;
            InterfaceC5122Z interfaceC5122Z322 = this.f42098R;
            c0900b2 = c0900b;
            InterfaceC5122Z interfaceC5122Z422 = this.f42097Q;
            C5132e0 c5132e032 = this.f42096P;
            list2 = list;
            C5132e0 c5132e0222 = this.f42095O;
            if (m11717e) {
                z10 = z9;
                num2 = num;
                str4 = str3;
                long j13 = j9;
                C4662M mo5676O03 = c11122w.mo5676O0();
                Bundle bundle = (mo5676O03 == null || (c4665p = mo5676O03.f18123d) == null) ? null : c4665p.f18207I;
                if (i1322 != 0) {
                    EnumC9062H4 enumC9062H4 = c9181u7.f38639a;
                    EnumC9062H4 enumC9062H42 = EnumC9062H4.f37943x;
                    if (enumC9062H4 == enumC9062H42 && bundle != null && bundle.getInt("mode") == enumC9062H42.f37946m) {
                        String string = bundle.getString("offlineKey");
                        c9181u7.m15319p(string != null ? new C9074I7(string) : new C9002A7(bundle.getInt("item")));
                        return c0900b2;
                    }
                }
                Boolean bool = Boolean.FALSE;
                interfaceC5122Z222.setValue(bool);
                interfaceC5122Z422.setValue(bool);
                interfaceC5122Z322.setValue(bool);
                j12 = j8;
                c5132e0222.m8392g(j12);
                c5132e032.m8392g(j12);
                i15 = i8;
                j9 = j13;
                i10 = 0;
            } else {
                str4 = str3;
                long j14 = j9;
                interfaceC5122Z222.setValue(Boolean.valueOf(c11122w.mo5700b() == 4));
                this.f42093M.setValue(Boolean.valueOf(c11122w.mo5745x0()));
                this.f42094N.m8390g(c11122w.mo5704d());
                C4662M mo5676O04 = c11122w.mo5676O0();
                Integer m12394L0 = (mo5676O04 == null || (str2 = mo5676O04.f18120a) == null) ? null : AbstractC7056w.m12394L0(AbstractC7049p.m12375x1('/', str2, str2));
                C5130d0 c5130d02 = this.f42089I;
                c5130d02.m8390g(AbstractC3487a.m6302F(m12394L0 != null ? m12394L0.intValue() : c5130d02.m8389f(), AbstractC1148q.m2343f0(list2)));
                long mo5670L0 = c11122w.mo5670L0();
                if (mo5670L0 < j8) {
                    c5130d0 = c5130d02;
                    j11 = j8;
                } else {
                    c5130d0 = c5130d02;
                    j11 = mo5670L0;
                }
                c5132e0222.m8392g(j11);
                long mo5731q0 = c11122w.mo5731q0();
                if (mo5731q0 < j8) {
                    mo5731q0 = j8;
                }
                c5132e032.m8392g(mo5731q0);
                interfaceC5122Z422.setValue(Boolean.valueOf(c11122w.mo5673N()));
                interfaceC5122Z322.setValue(Boolean.valueOf(c11122w.mo5700b() == 2));
                this.f42099S.m8387g(c11122w.mo5718k().f18258a);
                if (c11122w.mo5724n() != null) {
                    this.f42088H.setValue("This track could not play. Retry or choose another track.");
                }
                int m11716d = AbstractC6577C.m11716d(c5130d0.m8389f(), num, z9);
                if (c5132e032.m8391f() <= j8 || (!(((Boolean) interfaceC5122Z422.getValue()).booleanValue() || c11122w.mo5700b() == 4) || (i8 == c5130d0.m8389f() && Math.abs(c5132e0222.m8391f() - j14) < 5000 && (c11122w.mo5700b() != 4 || j14 == c5132e0222.m8391f())))) {
                    z10 = z9;
                    num2 = num;
                    i15 = i8;
                    j12 = j8;
                    j9 = j14;
                } else {
                    z10 = z9;
                    num2 = num;
                    c9181u7.f38641c.m15212k(c9132p2, m11716d, AbstractC3487a.m6300D(c5132e0222.m8391f() / c5132e032.m8391f(), 0.0f, 1.0f), !z10 && c5130d0.m8389f() == AbstractC1148q.m2344g0(list2));
                    i15 = c5130d0.m8389f();
                    j9 = c5132e0222.m8391f();
                    j12 = j8;
                }
                i10 = 1;
            }
            j10 = (!((Boolean) interfaceC5122Z422.getValue()).booleanValue() || ((Boolean) interfaceC5122Z322.getValue()).booleanValue()) ? 300L : 650L;
            this.f42100q = c11122w;
            this.f42101r = j9;
            this.f42102s = i15;
            this.f42103t = i10;
            this.f42104u = 1;
            if (AbstractC7635F.m13231l(j10, this) != enumC2975a) {
                return enumC2975a;
            }
            i16 = i10;
            i8 = i15;
            i9 = i16;
            j8 = j12;
            c0900b = c0900b2;
            str3 = str4;
            list = list2;
            z9 = z10;
            num = num2;
            this.f42090J.setValue(Boolean.valueOf(!AbstractC6577C.m11717e(str3, c11122w) && c11122w.m18391v()));
            this.f42091K.setValue(Boolean.valueOf(!AbstractC6577C.m11717e(str3, c11122w) && c11122w.m18389a()));
            m11717e = AbstractC6577C.m11717e(str3, c11122w);
            InterfaceC5122Z interfaceC5122Z2222 = this.f42092L;
            int i13222 = i9;
            InterfaceC5122Z interfaceC5122Z3222 = this.f42098R;
            c0900b2 = c0900b;
            InterfaceC5122Z interfaceC5122Z4222 = this.f42097Q;
            C5132e0 c5132e0322 = this.f42096P;
            list2 = list;
            C5132e0 c5132e02222 = this.f42095O;
            if (m11717e) {
            }
            if (((Boolean) interfaceC5122Z4222.getValue()).booleanValue()) {
            }
            this.f42100q = c11122w;
            this.f42101r = j9;
            this.f42102s = i15;
            this.f42103t = i10;
            this.f42104u = 1;
            if (AbstractC7635F.m13231l(j10, this) != enumC2975a) {
            }
        }
    }
}

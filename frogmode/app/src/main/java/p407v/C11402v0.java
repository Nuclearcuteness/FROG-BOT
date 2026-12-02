package p407v;

import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p213Y6.AbstractC5779a;
import p244c1.C6450e;
import p244c1.C6451f;
import p244c1.C6454i;
import p244c1.C6457l;
import p277g0.C7371x;
import p333m0.AbstractC10102f;
import p350o0.C10333c;
import p350o0.C10334d;
import p350o0.C10336f;
import p442z0.AbstractC12295c;

/* renamed from: v.v0 */
/* loaded from: classes.dex */
public final class C11402v0 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f48412n;

    /* renamed from: o */
    public static final C11402v0 f48400o = new C11402v0(1, 0);

    /* renamed from: p */
    public static final C11402v0 f48401p = new C11402v0(1, 1);

    /* renamed from: q */
    public static final C11402v0 f48402q = new C11402v0(1, 2);

    /* renamed from: r */
    public static final C11402v0 f48403r = new C11402v0(1, 3);

    /* renamed from: s */
    public static final C11402v0 f48404s = new C11402v0(1, 4);

    /* renamed from: t */
    public static final C11402v0 f48405t = new C11402v0(1, 5);

    /* renamed from: u */
    public static final C11402v0 f48406u = new C11402v0(1, 6);

    /* renamed from: v */
    public static final C11402v0 f48407v = new C11402v0(1, 7);

    /* renamed from: w */
    public static final C11402v0 f48408w = new C11402v0(1, 8);

    /* renamed from: x */
    public static final C11402v0 f48409x = new C11402v0(1, 9);

    /* renamed from: y */
    public static final C11402v0 f48410y = new C11402v0(1, 10);

    /* renamed from: z */
    public static final C11402v0 f48411z = new C11402v0(1, 11);

    /* renamed from: A */
    public static final C11402v0 f48392A = new C11402v0(1, 12);

    /* renamed from: B */
    public static final C11402v0 f48393B = new C11402v0(1, 13);

    /* renamed from: C */
    public static final C11402v0 f48394C = new C11402v0(1, 14);

    /* renamed from: D */
    public static final C11402v0 f48395D = new C11402v0(1, 15);

    /* renamed from: E */
    public static final C11402v0 f48396E = new C11402v0(1, 16);

    /* renamed from: F */
    public static final C11402v0 f48397F = new C11402v0(1, 17);

    /* renamed from: G */
    public static final C11402v0 f48398G = new C11402v0(1, 18);

    /* renamed from: H */
    public static final C11402v0 f48399H = new C11402v0(1, 19);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11402v0(int i8, int i9) {
        super(i8);
        this.f48412n = i9;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [E6.g, java.lang.Object] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f48412n) {
            case 0:
                ((InterfaceC5040a) obj).mo15a();
                return C0900B.f3255a;
            case 1:
                C11362b0 c11362b0 = (C11362b0) obj;
                long j8 = c11362b0.f48206f;
                ((C7371x) AbstractC11324A0.f48062a.getValue()).m12758d(c11362b0, f48401p, c11362b0.f48207g);
                long j9 = c11362b0.f48206f;
                if (j8 != j9) {
                    C11351S c11351s = c11362b0.f48214n;
                    if (c11351s != null) {
                        c11351s.f48151g = j9;
                        if (c11351s.f48146b == null) {
                            c11351s.f48152h = AbstractC5779a.m9571N((1.0d - c11351s.f48149e.mo18608a(0)) * c11362b0.f48206f);
                        }
                    } else if (j9 != 0) {
                        c11362b0.m18562q();
                    }
                }
                return C0900B.f3255a;
            case 2:
                long j10 = ((C6451f) obj).f25986a;
                return new C11387o(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
            case 3:
                C11387o c11387o = (C11387o) obj;
                return new C6451f((Float.floatToRawIntBits(c11387o.f48318a) << 32) | (Float.floatToRawIntBits(c11387o.f48319b) & 4294967295L));
            case 4:
                return new C11385n(((C6450e) obj).f25985m);
            case 5:
                return new C6450e(((C11385n) obj).f48313a);
            case 6:
                return new C11385n(((Number) obj).floatValue());
            case 7:
                return Float.valueOf(((C11385n) obj).f48313a);
            case 8:
                long j11 = ((C6454i) obj).f25992a;
                return new C11387o((int) (j11 >> 32), (int) (j11 & 4294967295L));
            case 9:
                C11387o c11387o2 = (C11387o) obj;
                return new C6454i(AbstractC3489c.m6465j(Math.round(c11387o2.f48318a), Math.round(c11387o2.f48319b)));
            case 10:
                long j12 = ((C6457l) obj).f25998a;
                return new C11387o((int) (j12 >> 32), (int) (j12 & 4294967295L));
            case 11:
                C11387o c11387o3 = (C11387o) obj;
                int round = Math.round(c11387o3.f48318a);
                if (round < 0) {
                    round = 0;
                }
                int round2 = Math.round(c11387o3.f48319b);
                return new C6457l(AbstractC3487a.m6332g(round, round2 >= 0 ? round2 : 0));
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return new C11385n(((Number) obj).intValue());
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return Integer.valueOf((int) ((C11385n) obj).f48313a);
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                long j13 = ((C10333c) obj).f44133a;
                return new C11387o(C10333c.m16533f(j13), C10333c.m16534g(j13));
            case AbstractC12295c.f51960e /* 15 */:
                C11387o c11387o4 = (C11387o) obj;
                return new C10333c(AbstractC10102f.m16042I(c11387o4.f48318a, c11387o4.f48319b));
            case 16:
                C10334d c10334d = (C10334d) obj;
                return new C11391q(c10334d.f44135a, c10334d.f44136b, c10334d.f44137c, c10334d.f44138d);
            case 17:
                C11391q c11391q = (C11391q) obj;
                return new C10334d(c11391q.f48326a, c11391q.f48327b, c11391q.f48328c, c11391q.f48329d);
            case 18:
                long j14 = ((C10336f) obj).f44147a;
                return new C11387o(C10336f.m16555e(j14), C10336f.m16552b(j14));
            default:
                C11387o c11387o5 = (C11387o) obj;
                return new C10336f(AbstractC10102f.m16043J(c11387o5.f48318a, c11387o5.f48319b));
        }
    }
}

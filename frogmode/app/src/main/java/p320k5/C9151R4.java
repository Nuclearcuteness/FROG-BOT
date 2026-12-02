package p320k5;

import android.os.SystemClock;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5453t;
import p293h7.AbstractC7635F;
import p293h7.C7703r;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p340m7.C10207e;

/* renamed from: k5.R4 */
/* loaded from: classes3.dex */
public final class C9151R4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ boolean f38464A;

    /* renamed from: B */
    public final /* synthetic */ C9245b7 f38465B;

    /* renamed from: C */
    public final /* synthetic */ Map f38466C;

    /* renamed from: D */
    public final /* synthetic */ C5453t f38467D;

    /* renamed from: E */
    public final /* synthetic */ Long f38468E;

    /* renamed from: F */
    public final /* synthetic */ C10207e f38469F;

    /* renamed from: q */
    public long f38470q;

    /* renamed from: r */
    public int f38471r;

    /* renamed from: s */
    public /* synthetic */ Object f38472s;

    /* renamed from: t */
    public final /* synthetic */ List f38473t;

    /* renamed from: u */
    public final /* synthetic */ List f38474u;

    /* renamed from: v */
    public final /* synthetic */ Set f38475v;

    /* renamed from: w */
    public final /* synthetic */ C9196W4 f38476w;

    /* renamed from: x */
    public final /* synthetic */ C9080J4 f38477x;

    /* renamed from: y */
    public final /* synthetic */ C9528m0 f38478y;

    /* renamed from: z */
    public final /* synthetic */ C7703r f38479z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9151R4(List list, List list2, Set set, C9196W4 c9196w4, C9080J4 c9080j4, C9528m0 c9528m0, C7703r c7703r, boolean z8, C9245b7 c9245b7, Map map, C5453t c5453t, Long l8, C10207e c10207e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38473t = list;
        this.f38474u = list2;
        this.f38475v = set;
        this.f38476w = c9196w4;
        this.f38477x = c9080j4;
        this.f38478y = c9528m0;
        this.f38479z = c7703r;
        this.f38464A = z8;
        this.f38465B = c9245b7;
        this.f38466C = map;
        this.f38467D = c5453t;
        this.f38468E = l8;
        this.f38469F = c10207e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9151R4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9151R4 c9151r4 = new C9151R4(this.f38473t, this.f38474u, this.f38475v, this.f38476w, this.f38477x, this.f38478y, this.f38479z, this.f38464A, this.f38465B, this.f38466C, this.f38467D, this.f38468E, this.f38469F, interfaceC2717d);
        c9151r4.f38472s = obj;
        return c9151r4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0183, code lost:
    
        if (p320k5.C9187V4.m15328s(r2.f38464A, r2.f38465B, r3, r4, r2.f38476w, r2.f38477x, r2.f38466C, r8, r2.f38467D, r2.f38468E, r2.f38469F, r12, r13, r6, r2) == r0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0113, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(250, r2) == r0) goto L46;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a;
        C7703r c7703r;
        C9080J4 c9080j4;
        C9196W4 c9196w4;
        C9528m0 c9528m0;
        Long l8;
        Set set;
        Long l9;
        EnumC2975a enumC2975a2;
        C9151R4 c9151r4;
        long j8;
        C9080J4 c9080j42;
        C9196W4 c9196w42;
        long longValue;
        EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
        int i8 = this.f38471r;
        C9528m0 c9528m02 = this.f38478y;
        Set set2 = this.f38475v;
        C7703r c7703r2 = this.f38479z;
        C9080J4 c9080j43 = this.f38477x;
        C9196W4 c9196w43 = this.f38476w;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f38472s;
            List list = this.f38473t;
            if (list.isEmpty()) {
                enumC2975a = enumC2975a3;
                c7703r = c7703r2;
                c9080j4 = c9080j43;
                c9196w4 = c9196w43;
                c9528m0 = c9528m02;
                l8 = null;
                set = set2;
            } else {
                enumC2975a = enumC2975a3;
                c9196w4 = c9196w43;
                l8 = null;
                c9080j4 = c9080j43;
                C9143Q4 c9143q4 = new C9143Q4(c7703r2, list, this.f38464A, this.f38465B, c9528m02, this.f38476w, this.f38477x, this.f38466C, set2, this.f38467D, this.f38468E, this.f38469F, null);
                c7703r = c7703r2;
                c9528m0 = c9528m02;
                set = set2;
                AbstractC7635F.m13243x(interfaceC7631D, null, null, c9143q4, 3);
            }
            long elapsedRealtime = SystemClock.elapsedRealtime() + 14500;
            this.f38470q = elapsedRealtime;
            this.f38471r = 1;
            l9 = l8;
            enumC2975a2 = enumC2975a;
            c9151r4 = this;
            if (C9187V4.m15328s(this.f38464A, this.f38465B, c7703r, c9528m0, this.f38476w, this.f38477x, this.f38466C, set, this.f38467D, this.f38468E, this.f38469F, this.f38474u, 7000L, 14000L, this) != enumC2975a2) {
                j8 = elapsedRealtime;
            }
            return enumC2975a2;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                if (i8 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return C0900B.f3255a;
            }
            j8 = this.f38470q;
            AbstractC4759u.m7881Y(obj);
            c9151r4 = this;
            enumC2975a2 = enumC2975a3;
            c7703r = c7703r2;
            l9 = null;
            c9080j42 = c9080j43;
            c9196w42 = c9196w43;
            c9528m0 = c9528m02;
            set = set2;
            long elapsedRealtime2 = j8 - SystemClock.elapsedRealtime();
            boolean m13342a0 = c7703r.m13342a0();
            C9470z5 c9470z5 = AbstractC9090K5.f38145a;
            if (m13342a0) {
                longValue = 12500;
            } else {
                Long valueOf = Long.valueOf(elapsedRealtime2);
                if (elapsedRealtime2 > 1000) {
                    l9 = valueOf;
                }
                longValue = l9 != null ? l9.longValue() : 0L;
            }
            if (longValue > 0 && c9196w42.m15359c(c9080j42) == null && ((C9089K4) c9528m0.getValue()).f38141a.isEmpty()) {
                List m2332r1 = AbstractC1147p.m2332r1(set);
                long min = Math.min(12000L, longValue);
                c9151r4.f38471r = 3;
            }
            return C0900B.f3255a;
        }
        long j9 = this.f38470q;
        AbstractC4759u.m7881Y(obj);
        c9151r4 = this;
        enumC2975a2 = enumC2975a3;
        c7703r = c7703r2;
        l9 = null;
        c9080j4 = c9080j43;
        c9196w4 = c9196w43;
        c9528m0 = c9528m02;
        j8 = j9;
        set = set2;
        if (!set.isEmpty()) {
            c9080j42 = c9080j4;
            c9196w42 = c9196w4;
            if (c9196w42.m15359c(c9080j42) == null && ((C9089K4) c9528m0.getValue()).f38141a.isEmpty()) {
                c9151r4.f38470q = j8;
                c9151r4.f38471r = 2;
            }
        }
        return C0900B.f3255a;
    }
}

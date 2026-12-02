package p300i5;

import android.os.SystemClock;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0907f;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;
import p419w3.C11729D;

/* renamed from: i5.q5 */
/* loaded from: classes3.dex */
public final class C8206q5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C5136g0 f35136A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f35137B;

    /* renamed from: C */
    public final /* synthetic */ C5136g0 f35138C;

    /* renamed from: D */
    public final /* synthetic */ C5136g0 f35139D;

    /* renamed from: E */
    public final /* synthetic */ C5136g0 f35140E;

    /* renamed from: F */
    public final /* synthetic */ C10257p f35141F;

    /* renamed from: q */
    public long f35142q;

    /* renamed from: r */
    public int f35143r;

    /* renamed from: s */
    public /* synthetic */ Object f35144s;

    /* renamed from: t */
    public final /* synthetic */ C3679c f35145t;

    /* renamed from: u */
    public final /* synthetic */ boolean f35146u;

    /* renamed from: v */
    public final /* synthetic */ boolean f35147v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5042c f35148w;

    /* renamed from: x */
    public final /* synthetic */ C5136g0 f35149x;

    /* renamed from: y */
    public final /* synthetic */ C5136g0 f35150y;

    /* renamed from: z */
    public final /* synthetic */ C5136g0 f35151z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8206q5(InterfaceC2717d interfaceC2717d, C3679c c3679c, InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04, C5136g0 c5136g05, C5136g0 c5136g06, C5136g0 c5136g07, C10257p c10257p, boolean z8, boolean z9) {
        super(2, interfaceC2717d);
        this.f35145t = c3679c;
        this.f35146u = z8;
        this.f35147v = z9;
        this.f35148w = interfaceC5042c;
        this.f35149x = c5136g0;
        this.f35150y = c5136g02;
        this.f35151z = c5136g03;
        this.f35136A = c5136g04;
        this.f35137B = interfaceC5122Z;
        this.f35138C = c5136g05;
        this.f35139D = c5136g06;
        this.f35140E = c5136g07;
        this.f35141F = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8206q5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3679c c3679c = this.f35145t;
        C5136g0 c5136g0 = this.f35150y;
        C5136g0 c5136g02 = this.f35151z;
        C5136g0 c5136g03 = this.f35136A;
        C8206q5 c8206q5 = new C8206q5(interfaceC2717d, c3679c, this.f35148w, this.f35137B, this.f35149x, c5136g0, c5136g02, c5136g03, this.f35138C, this.f35139D, this.f35140E, this.f35141F, this.f35146u, this.f35147v);
        c8206q5.f35144s = obj;
        return c8206q5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0118, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x004f, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(32, r14) == r0) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0104 A[SYNTHETIC] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        long elapsedRealtime;
        int ordinal;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f35143r;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = (InterfaceC7631D) this.f35144s;
            List list = AbstractC8276x5.f35673a;
            if (((C11729D) this.f35149x.getValue()) != null) {
                this.f35144s = interfaceC7631D;
                this.f35143r = 1;
            }
            return c0900b;
        }
        if (i8 != 1) {
            if (i8 == 2) {
                AbstractC4759u.m7881Y(obj);
                return c0900b;
            }
            if (i8 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            elapsedRealtime = this.f35142q;
            interfaceC7631D = (InterfaceC7631D) this.f35144s;
            AbstractC4759u.m7881Y(obj);
            while (true) {
                boolean m6847i = this.f35145t.m6847i();
                C5136g0 c5136g0 = this.f35150y;
                List list2 = AbstractC8276x5.f35673a;
                ordinal = AbstractC8197p6.m13786i(m6847i, this.f35146u, this.f35147v, !((Boolean) c5136g0.getValue()).booleanValue() || ((Boolean) this.f35151z.getValue()).booleanValue() || ((Boolean) this.f35136A.getValue()).booleanValue() || ((Boolean) this.f35137B.getValue()).booleanValue() || ((Boolean) this.f35138C.getValue()).booleanValue(), ((Boolean) this.f35139D.getValue()).booleanValue(), ((Boolean) this.f35140E.getValue()).booleanValue()).ordinal();
                if (ordinal != 0) {
                    C3057n0.f11008a.m5415e("PlayerSurface TV controls refocused after stream change");
                    this.f35144s = null;
                    this.f35143r = 2;
                    if (this.f35148w.mo350c(this) == enumC2975a) {
                        break;
                    }
                } else if (ordinal == 1) {
                    try {
                        this.f35141F.m16366b();
                        return c0900b;
                    } catch (Throwable th) {
                        AbstractC4759u.m7903z(th);
                    }
                } else if (ordinal != 2) {
                    if (ordinal != 3) {
                        throw new C0907f();
                    }
                } else {
                    if (SystemClock.elapsedRealtime() >= elapsedRealtime) {
                        break;
                    }
                    this.f35144s = interfaceC7631D;
                    this.f35142q = elapsedRealtime;
                    this.f35143r = 3;
                    if (AbstractC7635F.m13231l(48L, this) == enumC2975a) {
                        break;
                    }
                }
            }
            return c0900b;
        }
        interfaceC7631D = (InterfaceC7631D) this.f35144s;
        AbstractC4759u.m7881Y(obj);
        elapsedRealtime = SystemClock.elapsedRealtime() + 1000;
        while (true) {
            boolean m6847i2 = this.f35145t.m6847i();
            C5136g0 c5136g02 = this.f35150y;
            List list22 = AbstractC8276x5.f35673a;
            if (((Boolean) c5136g02.getValue()).booleanValue()) {
            }
            ordinal = AbstractC8197p6.m13786i(m6847i2, this.f35146u, this.f35147v, !((Boolean) c5136g02.getValue()).booleanValue() || ((Boolean) this.f35151z.getValue()).booleanValue() || ((Boolean) this.f35136A.getValue()).booleanValue() || ((Boolean) this.f35137B.getValue()).booleanValue() || ((Boolean) this.f35138C.getValue()).booleanValue(), ((Boolean) this.f35139D.getValue()).booleanValue(), ((Boolean) this.f35140E.getValue()).booleanValue()).ordinal();
            if (ordinal != 0) {
            }
        }
        return c0900b;
    }
}

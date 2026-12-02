package p300i5;

import android.webkit.WebView;
import java.util.concurrent.atomic.AtomicLong;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p111M6.AbstractC3103i;
import p186V6.InterfaceC5044e;
import p188W.C5128c0;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p195W6.C5453t;
import p293h7.InterfaceC7631D;

/* renamed from: i5.G1 */
/* loaded from: classes3.dex */
public final class C7856G1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C5136g0 f32314A;

    /* renamed from: B */
    public final /* synthetic */ C5136g0 f32315B;

    /* renamed from: C */
    public final /* synthetic */ C5128c0 f32316C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC5122Z f32317D;

    /* renamed from: q */
    public WebView f32318q;

    /* renamed from: r */
    public C5453t f32319r;

    /* renamed from: s */
    public int f32320s;

    /* renamed from: t */
    public final /* synthetic */ AtomicLong f32321t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f32322u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f32323v;

    /* renamed from: w */
    public final /* synthetic */ C7935O1 f32324w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f32325x;

    /* renamed from: y */
    public final /* synthetic */ C5132e0 f32326y;

    /* renamed from: z */
    public final /* synthetic */ C5132e0 f32327z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7856G1(AtomicLong atomicLong, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C7935O1 c7935o1, InterfaceC5122Z interfaceC5122Z3, C5132e0 c5132e0, C5132e0 c5132e02, C5136g0 c5136g0, C5136g0 c5136g02, C5128c0 c5128c0, InterfaceC5122Z interfaceC5122Z4, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32321t = atomicLong;
        this.f32322u = interfaceC5122Z;
        this.f32323v = interfaceC5122Z2;
        this.f32324w = c7935o1;
        this.f32325x = interfaceC5122Z3;
        this.f32326y = c5132e0;
        this.f32327z = c5132e02;
        this.f32314A = c5136g0;
        this.f32315B = c5136g02;
        this.f32316C = c5128c0;
        this.f32317D = interfaceC5122Z4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7856G1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f32317D;
        return new C7856G1(this.f32321t, this.f32322u, this.f32323v, this.f32324w, this.f32325x, this.f32326y, this.f32327z, this.f32314A, this.f32315B, this.f32316C, interfaceC5122Z, interfaceC2717d);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0049 -> B:5:0x0010). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object mo5p(java.lang.Object r15) {
        /*
            r14 = this;
            L6.a r0 = p102L6.EnumC2975a.f10724m
            int r1 = r14.f32320s
            r2 = 1
            if (r1 == 0) goto L1a
            if (r1 != r2) goto L12
            W6.t r1 = r14.f32319r
            android.webkit.WebView r3 = r14.f32318q
            p174U3.AbstractC4759u.m7881Y(r15)
        L10:
            r5 = r1
            goto L4c
        L12:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L1a:
            p174U3.AbstractC4759u.m7881Y(r15)
            java.util.Set r15 = p300i5.AbstractC7979T1.f33363a
            W.Z r15 = r14.f32322u
            java.lang.Object r15 = r15.getValue()
            android.webkit.WebView r15 = (android.webkit.WebView) r15
            E6.B r1 = p041E6.C0900B.f3255a
            if (r15 != 0) goto L2c
            goto L36
        L2c:
            W.Z r3 = r14.f32323v
            java.lang.Object r3 = r3.getValue()
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L37
        L36:
            return r1
        L37:
            W6.t r1 = new W6.t
            r1.<init>()
            r3 = r15
        L3d:
            r14.f32318q = r3
            r14.f32319r = r1
            r14.f32320s = r2
            r4 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r15 = p293h7.AbstractC7635F.m13231l(r4, r14)
            if (r15 != r0) goto L10
            return r0
        L4c:
            long r6 = android.os.SystemClock.elapsedRealtime()
            java.util.concurrent.atomic.AtomicLong r15 = r14.f32321t
            long r8 = r15.get()
            long r6 = r6 - r8
            r8 = 2500(0x9c4, double:1.235E-320)
            int r15 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r15 < 0) goto L77
            java.lang.String r15 = p300i5.AbstractC7979T1.f33367e
            i5.F1 r4 = new i5.F1
            W.Z r7 = r14.f32325x
            W.Z r13 = r14.f32317D
            i5.O1 r6 = r14.f32324w
            W.e0 r8 = r14.f32326y
            W.e0 r9 = r14.f32327z
            W.g0 r10 = r14.f32314A
            W.g0 r11 = r14.f32315B
            W.c0 r12 = r14.f32316C
            r4.<init>()
            r3.evaluateJavascript(r15, r4)
        L77:
            r1 = r5
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: p300i5.C7856G1.mo5p(java.lang.Object):java.lang.Object");
    }
}

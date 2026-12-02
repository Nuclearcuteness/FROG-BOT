package p300i5;

import p041E6.C0900B;
import p091K4.C2254S9;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p248c5.AbstractC6537b;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;

/* renamed from: i5.A2 */
/* loaded from: classes3.dex */
public final class C7797A2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f31933A;

    /* renamed from: B */
    public final /* synthetic */ C10257p f31934B;

    /* renamed from: q */
    public int f31935q;

    /* renamed from: r */
    public final /* synthetic */ C3679c f31936r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f31937s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f31938t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f31939u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f31940v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f31941w;

    /* renamed from: x */
    public final /* synthetic */ C2254S9 f31942x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f31943y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f31944z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7797A2(C3679c c3679c, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, C2254S9 c2254s9, InterfaceC5122Z interfaceC5122Z6, InterfaceC5122Z interfaceC5122Z7, InterfaceC5122Z interfaceC5122Z8, C10257p c10257p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f31936r = c3679c;
        this.f31937s = interfaceC5122Z;
        this.f31938t = interfaceC5122Z2;
        this.f31939u = interfaceC5122Z3;
        this.f31940v = interfaceC5122Z4;
        this.f31941w = interfaceC5122Z5;
        this.f31942x = c2254s9;
        this.f31943y = interfaceC5122Z6;
        this.f31944z = interfaceC5122Z7;
        this.f31933A = interfaceC5122Z8;
        this.f31934B = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7797A2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7797A2(this.f31936r, this.f31937s, this.f31938t, this.f31939u, this.f31940v, this.f31941w, this.f31942x, this.f31943y, this.f31944z, this.f31933A, this.f31934B, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f31935q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f31935q = 1;
            if (AbstractC6537b.m11511p(this.f31936r, this.f31937s, this.f31938t, this.f31939u, this.f31940v, this.f31941w, this.f31942x, this.f31943y, this.f31944z, this.f31933A, this.f31934B, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}

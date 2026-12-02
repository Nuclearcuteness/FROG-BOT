package p300i5;

import android.media.AudioManager;
import com.google.android.gms.internal.cast.AbstractC6581D;
import p008B.C0184B0;
import p009B0.C0283N;
import p041E6.C0900B;
import p062H0.AbstractC1382g;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.InterfaceC5122Z;
import p244c1.EnumC6458m;

/* renamed from: i5.h3 */
/* loaded from: classes3.dex */
public final class C8114h3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f34419A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f34420B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5122Z f34421C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC5122Z f34422D;

    /* renamed from: E */
    public final /* synthetic */ InterfaceC5122Z f34423E;

    /* renamed from: F */
    public final /* synthetic */ InterfaceC5122Z f34424F;

    /* renamed from: G */
    public final /* synthetic */ InterfaceC5122Z f34425G;

    /* renamed from: H */
    public final /* synthetic */ C5130d0 f34426H;

    /* renamed from: I */
    public final /* synthetic */ InterfaceC5122Z f34427I;

    /* renamed from: J */
    public final /* synthetic */ InterfaceC5122Z f34428J;

    /* renamed from: K */
    public final /* synthetic */ InterfaceC5122Z f34429K;

    /* renamed from: L */
    public final /* synthetic */ C5132e0 f34430L;

    /* renamed from: M */
    public final /* synthetic */ InterfaceC5122Z f34431M;

    /* renamed from: N */
    public final /* synthetic */ C5130d0 f34432N;

    /* renamed from: q */
    public int f34433q;

    /* renamed from: r */
    public /* synthetic */ Object f34434r;

    /* renamed from: s */
    public final /* synthetic */ C0184B0 f34435s;

    /* renamed from: t */
    public final /* synthetic */ EnumC6458m f34436t;

    /* renamed from: u */
    public final /* synthetic */ boolean f34437u;

    /* renamed from: v */
    public final /* synthetic */ boolean f34438v;

    /* renamed from: w */
    public final /* synthetic */ AudioManager f34439w;

    /* renamed from: x */
    public final /* synthetic */ boolean f34440x;

    /* renamed from: y */
    public final /* synthetic */ boolean f34441y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f34442z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8114h3(C0184B0 c0184b0, EnumC6458m enumC6458m, boolean z8, boolean z9, AudioManager audioManager, boolean z10, boolean z11, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, InterfaceC5122Z interfaceC5122Z7, InterfaceC5122Z interfaceC5122Z8, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z9, InterfaceC5122Z interfaceC5122Z10, InterfaceC5122Z interfaceC5122Z11, C5132e0 c5132e0, InterfaceC5122Z interfaceC5122Z12, C5130d0 c5130d02, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34435s = c0184b0;
        this.f34436t = enumC6458m;
        this.f34437u = z8;
        this.f34438v = z9;
        this.f34439w = audioManager;
        this.f34440x = z10;
        this.f34441y = z11;
        this.f34442z = interfaceC5122Z;
        this.f34419A = interfaceC5122Z2;
        this.f34420B = interfaceC5122Z3;
        this.f34421C = interfaceC5122Z4;
        this.f34422D = interfaceC5122Z5;
        this.f34423E = interfaceC5122Z6;
        this.f34424F = interfaceC5122Z7;
        this.f34425G = interfaceC5122Z8;
        this.f34426H = c5130d0;
        this.f34427I = interfaceC5122Z9;
        this.f34428J = interfaceC5122Z10;
        this.f34429K = interfaceC5122Z11;
        this.f34430L = c5132e0;
        this.f34431M = interfaceC5122Z12;
        this.f34432N = c5130d02;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8114h3) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8114h3 c8114h3 = new C8114h3(this.f34435s, this.f34436t, this.f34437u, this.f34438v, this.f34439w, this.f34440x, this.f34441y, this.f34442z, this.f34419A, this.f34420B, this.f34421C, this.f34422D, this.f34423E, this.f34424F, this.f34425G, this.f34426H, this.f34427I, this.f34428J, this.f34429K, this.f34430L, this.f34431M, this.f34432N, interfaceC2717d);
        c8114h3.f34434r = obj;
        return c8114h3;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34433q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f34434r;
            c0283n.getClass();
            C8104g3 c8104g3 = new C8104g3(this.f34435s, this.f34436t, this.f34437u, this.f34438v, this.f34439w, this.f34440x, AbstractC1382g.m3016q(c0283n).f4648G.mo2833d() * AbstractC1382g.m3016q(c0283n).f4648G.mo2833d(), this.f34441y, this.f34442z, this.f34419A, this.f34420B, this.f34421C, this.f34422D, this.f34423E, this.f34424F, this.f34425G, this.f34426H, this.f34427I, this.f34428J, this.f34429K, this.f34430L, this.f34431M, this.f34432N, null);
            this.f34433q = 1;
            if (AbstractC6581D.m11788m(c0283n, c8104g3, this) == enumC2975a) {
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

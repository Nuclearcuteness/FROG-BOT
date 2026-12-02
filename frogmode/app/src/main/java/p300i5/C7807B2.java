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

/* renamed from: i5.B2 */
/* loaded from: classes3.dex */
public final class C7807B2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f31983A;

    /* renamed from: B */
    public final /* synthetic */ C10257p f31984B;

    /* renamed from: q */
    public int f31985q;

    /* renamed from: r */
    public final /* synthetic */ C3679c f31986r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f31987s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f31988t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f31989u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f31990v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f31991w;

    /* renamed from: x */
    public final /* synthetic */ C2254S9 f31992x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f31993y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f31994z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7807B2(C3679c c3679c, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, C2254S9 c2254s9, InterfaceC5122Z interfaceC5122Z6, InterfaceC5122Z interfaceC5122Z7, InterfaceC5122Z interfaceC5122Z8, C10257p c10257p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f31986r = c3679c;
        this.f31987s = interfaceC5122Z;
        this.f31988t = interfaceC5122Z2;
        this.f31989u = interfaceC5122Z3;
        this.f31990v = interfaceC5122Z4;
        this.f31991w = interfaceC5122Z5;
        this.f31992x = c2254s9;
        this.f31993y = interfaceC5122Z6;
        this.f31994z = interfaceC5122Z7;
        this.f31983A = interfaceC5122Z8;
        this.f31984B = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7807B2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7807B2(this.f31986r, this.f31987s, this.f31988t, this.f31989u, this.f31990v, this.f31991w, this.f31992x, this.f31993y, this.f31994z, this.f31983A, this.f31984B, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f31985q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f31985q = 1;
            if (AbstractC6537b.m11511p(this.f31986r, this.f31987s, this.f31988t, this.f31989u, this.f31990v, this.f31991w, this.f31992x, this.f31993y, this.f31994z, this.f31983A, this.f31984B, this) == enumC2975a) {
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

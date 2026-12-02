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
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;

/* renamed from: i5.y2 */
/* loaded from: classes3.dex */
public final class C8283y2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f35726A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f35727B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5122Z f35728C;

    /* renamed from: D */
    public final /* synthetic */ C10257p f35729D;

    /* renamed from: q */
    public int f35730q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f35731r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f35732s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f35733t;

    /* renamed from: u */
    public final /* synthetic */ C3679c f35734u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f35735v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f35736w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f35737x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f35738y;

    /* renamed from: z */
    public final /* synthetic */ C2254S9 f35739z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8283y2(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, C3679c c3679c, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, InterfaceC5122Z interfaceC5122Z7, C2254S9 c2254s9, InterfaceC5122Z interfaceC5122Z8, InterfaceC5122Z interfaceC5122Z9, InterfaceC5122Z interfaceC5122Z10, C10257p c10257p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35731r = interfaceC5122Z;
        this.f35732s = interfaceC5122Z2;
        this.f35733t = interfaceC5122Z3;
        this.f35734u = c3679c;
        this.f35735v = interfaceC5122Z4;
        this.f35736w = interfaceC5122Z5;
        this.f35737x = interfaceC5122Z6;
        this.f35738y = interfaceC5122Z7;
        this.f35739z = c2254s9;
        this.f35726A = interfaceC5122Z8;
        this.f35727B = interfaceC5122Z9;
        this.f35728C = interfaceC5122Z10;
        this.f35729D = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8283y2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8283y2(this.f35731r, this.f35732s, this.f35733t, this.f35734u, this.f35735v, this.f35736w, this.f35737x, this.f35738y, this.f35739z, this.f35726A, this.f35727B, this.f35728C, this.f35729D, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0077, code lost:
    
        return r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003b, code lost:
    
        if (((java.lang.Boolean) r1.getValue()).booleanValue() == false) goto L27;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f35730q;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f35732s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (((Boolean) this.f35731r.getValue()).booleanValue()) {
            }
            return c0900b;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        while (true) {
            if (((String) this.f35733t.getValue()) == null) {
                interfaceC5122Z.setValue(Boolean.TRUE);
                this.f35730q = 2;
                if (AbstractC6537b.m11511p(this.f35734u, this.f35733t, this.f35735v, this.f35736w, this.f35737x, this.f35738y, this.f35739z, this.f35726A, this.f35727B, this.f35728C, this.f35729D, this) == enumC2975a) {
                    break;
                }
            } else {
                this.f35730q = 1;
                if (AbstractC7635F.m13231l(16L, this) == enumC2975a) {
                    break;
                }
            }
        }
        return c0900b;
    }
}

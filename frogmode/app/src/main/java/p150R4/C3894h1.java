package p150R4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p141Q4.C3679c;
import p141Q4.C3699w;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;

/* renamed from: R4.h1 */
/* loaded from: classes3.dex */
public final class C3894h1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f14211q;

    /* renamed from: r */
    public /* synthetic */ Object f14212r;

    /* renamed from: s */
    public final /* synthetic */ C3679c f14213s;

    /* renamed from: t */
    public final /* synthetic */ C3699w f14214t;

    /* renamed from: u */
    public final /* synthetic */ C10257p f14215u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3894h1(C3679c c3679c, C3699w c3699w, C10257p c10257p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f14213s = c3679c;
        this.f14214t = c3699w;
        this.f14215u = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3894h1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3894h1 c3894h1 = new C3894h1(this.f14213s, this.f14214t, this.f14215u, interfaceC2717d);
        c3894h1.f14212r = obj;
        return c3894h1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x003d, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(80, r4) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0055, code lost:
    
        if (p302i7.AbstractC8384f.m14014c(r4) == r0) goto L22;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f14211q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f14212r;
            if (this.f14213s.m6847i()) {
                this.f14212r = interfaceC7631D;
                this.f14211q = 1;
            } else {
                this.f14212r = interfaceC7631D;
                this.f14211q = 2;
            }
            return enumC2975a;
        }
        if (i8 == 1) {
            AbstractC4759u.m7881Y(obj);
            try {
                this.f14214t.f13422a.m16366b();
            } catch (Throwable th) {
                AbstractC4759u.m7903z(th);
            }
            return C0900B.f3255a;
        }
        if (i8 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        try {
            this.f14215u.m16366b();
        } catch (Throwable th2) {
            AbstractC4759u.m7903z(th2);
        }
        return C0900B.f3255a;
    }
}

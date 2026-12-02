package p432y;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p244c1.C6462q;
import p293h7.InterfaceC7631D;
import p415w.InterfaceC11693s0;

/* renamed from: y.v0 */
/* loaded from: classes3.dex */
public final class C12045v0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f50811q;

    /* renamed from: r */
    public final /* synthetic */ C11943C0 f50812r;

    /* renamed from: s */
    public final /* synthetic */ long f50813s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12045v0(C11943C0 c11943c0, long j8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50812r = c11943c0;
        this.f50813s = j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12045v0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12045v0(this.f50812r, this.f50813s, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (r9 == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        r9 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
    
        if (r9 != r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0063, code lost:
    
        if (r9 == r0) goto L25;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object mo5p;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50811q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        C11959K0 c11959k0 = this.f50812r.f50457O;
        this.f50811q = 1;
        EnumC11999d0 enumC11999d0 = c11959k0.f50529d;
        EnumC11999d0 enumC11999d02 = EnumC11999d0.f50657n;
        long j8 = this.f50813s;
        long m11158b = enumC11999d0 == enumC11999d02 ? C6462q.m11158b(j8, 0.0f, 0.0f, 1) : C6462q.m11158b(j8, 0.0f, 0.0f, 2);
        C11955I0 c11955i0 = new C11955I0(c11959k0, null);
        InterfaceC11693s0 interfaceC11693s0 = c11959k0.f50527b;
        if (interfaceC11693s0 == null || !(c11959k0.f50526a.mo962d() || c11959k0.f50526a.mo959a())) {
            C11955I0 c11955i02 = new C11955I0(c11955i0.f50511t, this);
            c11955i02.f50510s = m11158b;
            mo5p = c11955i02.mo5p(c0900b);
        } else {
            mo5p = interfaceC11693s0.mo18898b(m11158b, c11955i0, this);
        }
    }
}

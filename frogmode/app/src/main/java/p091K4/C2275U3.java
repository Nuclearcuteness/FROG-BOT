package p091K4;

import java.util.concurrent.atomic.AtomicBoolean;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5457x;
import p293h7.AbstractC7635F;
import p293h7.C7643J;
import p293h7.InterfaceC7631D;
import p340m7.C10207e;
import p375q7.C10730h;

/* renamed from: K4.U3 */
/* loaded from: classes3.dex */
public final class C2275U3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f8243q;

    /* renamed from: r */
    public final /* synthetic */ C2382c4 f8244r;

    /* renamed from: s */
    public final /* synthetic */ AtomicBoolean f8245s;

    /* renamed from: t */
    public final /* synthetic */ C5457x f8246t;

    /* renamed from: u */
    public final /* synthetic */ C2339Z2 f8247u;

    /* renamed from: v */
    public final /* synthetic */ C5457x f8248v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2275U3(C2382c4 c2382c4, AtomicBoolean atomicBoolean, C5457x c5457x, C2339Z2 c2339z2, C5457x c5457x2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8244r = c2382c4;
        this.f8245s = atomicBoolean;
        this.f8246t = c5457x;
        this.f8247u = c2339z2;
        this.f8248v = c5457x2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2275U3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2275U3(this.f8244r, this.f8245s, this.f8246t, this.f8247u, this.f8248v, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0029, code lost:
    
        if (r9.m17203a(r8) == r0) goto L16;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f8243q;
        C2382c4 c2382c4 = this.f8244r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C10730h c10730h = c2382c4.f8622f;
            this.f8243q = 1;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return obj;
            }
            AbstractC4759u.m7881Y(obj);
        }
        AtomicBoolean atomicBoolean = this.f8245s;
        atomicBoolean.set(true);
        C2248S3 c2248s3 = new C2248S3(atomicBoolean, c2382c4, null);
        C10207e c10207e = c2382c4.f8623g;
        this.f8246t.f22113m = AbstractC7635F.m13243x(c10207e, null, null, c2248s3, 3);
        C7643J m13224e = AbstractC7635F.m13224e(c10207e, null, null, new C2262T3(this.f8247u, atomicBoolean, c2382c4, null), 3);
        this.f8248v.f22113m = m13224e;
        this.f8243q = 2;
        Object m13329C = m13224e.m13329C(this);
        return m13329C == enumC2975a ? enumC2975a : m13329C;
    }
}

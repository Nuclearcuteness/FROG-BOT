package p125O4;

import android.os.SystemClock;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;

/* renamed from: O4.M2 */
/* loaded from: classes3.dex */
public final class C3301M2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f11861q;

    /* renamed from: r */
    public final /* synthetic */ long f11862r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3301M2(long j8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f11862r = j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3301M2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3301M2(this.f11862r, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0080, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(1500, r13) == r0) goto L21;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f11861q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0 || i8 == 1) {
            AbstractC4759u.m7881Y(obj);
            while (true) {
                long elapsedRealtime = this.f11862r - SystemClock.elapsedRealtime();
                if (elapsedRealtime > 0) {
                    C9528m0 c9528m0 = AbstractC3305N2.f11887f;
                    Float f8 = new Float(AbstractC3487a.m6300D(elapsedRealtime / 8000, 0.0f, 1.0f));
                    c9528m0.getClass();
                    c9528m0.m15773k(null, f8);
                    long j8 = elapsedRealtime > 8000 ? elapsedRealtime - 8000 : 100L;
                    this.f11861q = 1;
                    if (AbstractC7635F.m13231l(j8, this) == enumC2975a) {
                        break;
                    }
                } else {
                    C9528m0 c9528m02 = AbstractC3305N2.f11887f;
                    Float f9 = new Float(0.0f);
                    c9528m02.getClass();
                    c9528m02.m15773k(null, f9);
                    C3057n0.f11008a.m5415e("SleepTimer expired; pausing playback");
                    C9528m0 c9528m03 = AbstractC3305N2.f11885d;
                    C3293K2 c3293k2 = C3293K2.f11843a;
                    c9528m03.getClass();
                    c9528m03.m15773k(null, c3293k2);
                    AbstractC3305N2.f11889h.m15741r(c0900b);
                    this.f11861q = 2;
                }
            }
            return enumC2975a;
        }
        if (i8 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        C9528m0 c9528m04 = AbstractC3305N2.f11887f;
        Float f10 = new Float(1.0f);
        c9528m04.getClass();
        c9528m04.m15773k(null, f10);
        return c0900b;
    }
}

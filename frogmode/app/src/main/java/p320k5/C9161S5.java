package p320k5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p449z7.C12470D;

/* renamed from: k5.S5 */
/* loaded from: classes3.dex */
public final class C9161S5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C9144Q5 f38512q;

    /* renamed from: r */
    public int f38513r;

    /* renamed from: s */
    public final /* synthetic */ C9263d5 f38514s;

    /* renamed from: t */
    public final /* synthetic */ C12470D f38515t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9161S5(C9263d5 c9263d5, C12470D c12470d, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38514s = c9263d5;
        this.f38515t = c12470d;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9161S5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9161S5(this.f38514s, this.f38515t, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(r7.f38382m, r6) != r0) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0029 A[Catch: P5 -> 0x0020, TRY_ENTER, TryCatch #0 {P5 -> 0x0020, blocks: (B:7:0x0029, B:12:0x003a, B:23:0x001c), top: B:22:0x001c }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0047 -> B:6:0x0027). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C9144Q5 c9144q5;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38513r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            c9144q5 = null;
        } else if (i8 == 1) {
            c9144q5 = this.f38512q;
            try {
                AbstractC4759u.m7881Y(obj);
            } catch (C9135P5 e3) {
                this.f38512q = c9144q5;
                this.f38513r = 2;
            }
            c9144q5 = (C9144Q5) obj;
        } else {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c9144q5 = this.f38512q;
            AbstractC4759u.m7881Y(obj);
        }
        if (c9144q5 != null) {
            C9215Y5 c9215y5 = C9215Y5.f38841a;
            C9263d5 c9263d5 = this.f38514s;
            C12470D c12470d = this.f38515t;
            this.f38512q = c9144q5;
            this.f38513r = 1;
            obj = C9215Y5.m15377o(c9263d5, c12470d, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
            c9144q5 = (C9144Q5) obj;
            if (c9144q5 != null) {
                return c9144q5;
            }
        }
    }
}

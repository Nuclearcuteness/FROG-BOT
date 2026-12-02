package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7631D;
import p320k5.C9193W1;

/* renamed from: l5.J0 */
/* loaded from: classes3.dex */
public final class C9670J0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f40812q;

    /* renamed from: r */
    public final /* synthetic */ boolean f40813r;

    /* renamed from: s */
    public final /* synthetic */ String f40814s;

    /* renamed from: t */
    public final /* synthetic */ C9193W1 f40815t;

    /* renamed from: u */
    public final /* synthetic */ String f40816u;

    /* renamed from: v */
    public final /* synthetic */ C5130d0 f40817v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9670J0(boolean z8, String str, C9193W1 c9193w1, String str2, C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40813r = z8;
        this.f40814s = str;
        this.f40815t = c9193w1;
        this.f40816u = str2;
        this.f40817v = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9670J0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9670J0(this.f40813r, this.f40814s, this.f40815t, this.f40816u, this.f40817v, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004f, code lost:
    
        if (r9.f40815t.m15354x(r3, r9.f40816u, null, null, r7, r9) != r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0033, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(260, r9) == r0) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40812q;
        String str = this.f40814s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (!this.f40813r) {
                if (!AbstractC7049p.m12354c1(str)) {
                    this.f40812q = 1;
                }
                if (this.f40817v.m8389f() <= 0) {
                }
                this.f40812q = 2;
            }
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return C0900B.f3255a;
        }
        AbstractC4759u.m7881Y(obj);
        boolean z8 = this.f40817v.m8389f() <= 0;
        this.f40812q = 2;
    }
}

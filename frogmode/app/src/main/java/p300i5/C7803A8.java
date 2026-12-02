package p300i5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: i5.A8 */
/* loaded from: classes3.dex */
public final class C7803A8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f31969q;

    /* renamed from: r */
    public final /* synthetic */ C7893J8 f31970r;

    /* renamed from: s */
    public final /* synthetic */ int f31971s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7803A8(int i8, InterfaceC2717d interfaceC2717d, C7893J8 c7893j8) {
        super(2, interfaceC2717d);
        this.f31970r = c7893j8;
        this.f31971s = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7803A8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7803A8(this.f31971s, interfaceC2717d, this.f31970r);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
    
        if (p300i5.C7893J8.m13501r(r5.f31970r, r5.f31971s, "automatic", r5) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0027, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(15000, r5) == r0) goto L15;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f31969q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f31969q = 1;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return C0900B.f3255a;
            }
            AbstractC4759u.m7881Y(obj);
        }
        this.f31969q = 2;
    }
}

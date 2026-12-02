package p329l5;

import android.content.Context;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p320k5.C9132P2;
import p320k5.C9245b7;
import p320k5.C9285f7;
import p320k5.EnumC9062H4;

/* renamed from: l5.h0 */
/* loaded from: classes3.dex */
public final class C9889h0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f42163q;

    /* renamed from: r */
    public final /* synthetic */ C9132P2 f42164r;

    /* renamed from: s */
    public final /* synthetic */ Context f42165s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f42166t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9889h0(C9132P2 c9132p2, Context context, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42164r = c9132p2;
        this.f42165s = context;
        this.f42166t = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9889h0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9889h0(this.f42164r, this.f42165s, this.f42166t, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0059, code lost:
    
        if (r1.m15445b(r7, r3.f38365p, r6) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005b, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(2000, r6) == r0) goto L17;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42163q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (((Boolean) this.f42166t.getValue()).booleanValue()) {
                this.f42163q = 1;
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
        EnumC9062H4 enumC9062H4 = EnumC9062H4.f37942w;
        C9132P2 c9132p2 = this.f42164r;
        C9245b7 c9245b7 = new C9245b7(enumC9062H4, String.valueOf(c9132p2.f38350a), "reality");
        C9285f7 m15102b = C9285f7.f39141n.m15102b(this.f42165s);
        this.f42163q = 2;
    }
}

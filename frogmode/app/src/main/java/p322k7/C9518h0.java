package p322k7;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;

/* renamed from: k7.h0 */
/* loaded from: classes.dex */
public final class C9518h0 extends AbstractC3103i implements InterfaceC5045f {

    /* renamed from: q */
    public int f40119q;

    /* renamed from: r */
    public /* synthetic */ InterfaceC9519i f40120r;

    /* renamed from: s */
    public /* synthetic */ int f40121s;

    /* renamed from: t */
    public final /* synthetic */ C9522j0 f40122t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9518h0(C9522j0 c9522j0, InterfaceC2717d interfaceC2717d) {
        super(3, interfaceC2717d);
        this.f40122t = c9522j0;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        int intValue = ((Number) obj2).intValue();
        C9518h0 c9518h0 = new C9518h0(this.f40122t, (InterfaceC2717d) obj3);
        c9518h0.f40120r = (InterfaceC9519i) obj;
        c9518h0.f40121s = intValue;
        return c9518h0.mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0088, code lost:
    
        if (r1.mo2j(r9, r8) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007a, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(Long.MAX_VALUE, r8) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
    
        if (r1.mo2j(r9, r8) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0047, code lost:
    
        if (r1.mo2j(r9, r8) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(0, r8) == r0) goto L32;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC9519i interfaceC9519i;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40119q;
        C9522j0 c9522j0 = this.f40122t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC9519i = this.f40120r;
            if (this.f40121s > 0) {
                EnumC9506b0 enumC9506b0 = EnumC9506b0.f40097m;
                this.f40119q = 1;
            } else {
                c9522j0.getClass();
                this.f40120r = interfaceC9519i;
                this.f40119q = 2;
            }
            return enumC2975a;
        }
        if (i8 != 1) {
            if (i8 == 2) {
                interfaceC9519i = this.f40120r;
                AbstractC4759u.m7881Y(obj);
                c9522j0.getClass();
                EnumC9506b0 enumC9506b02 = EnumC9506b0.f40098n;
                this.f40120r = interfaceC9519i;
                this.f40119q = 3;
            } else if (i8 == 3) {
                interfaceC9519i = this.f40120r;
                AbstractC4759u.m7881Y(obj);
                c9522j0.getClass();
                this.f40120r = interfaceC9519i;
                this.f40119q = 4;
            } else if (i8 == 4) {
                interfaceC9519i = this.f40120r;
                AbstractC4759u.m7881Y(obj);
                EnumC9506b0 enumC9506b03 = EnumC9506b0.f40099o;
                this.f40120r = null;
                this.f40119q = 5;
            } else if (i8 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        AbstractC4759u.m7881Y(obj);
        return C0900B.f3255a;
    }
}

package p193W4;

import java.util.Map;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;

/* renamed from: W4.R1 */
/* loaded from: classes3.dex */
public final class C5299R1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f21446q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f21447r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f21448s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5299R1(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21447r = interfaceC5122Z;
        this.f21448s = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5299R1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5299R1(this.f21447r, this.f21448s, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004c, code lost:
    
        if (r7 == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004e, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0038, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(2000, r6) == r0) goto L18;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f21446q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            int i9 = AbstractC5343e2.f21676c;
            if (((EnumC5375m2) this.f21447r.getValue()) == EnumC5375m2.f21811m) {
                this.f21446q = 1;
            }
            return c0900b;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            Map map = (Map) obj;
            if (!map.isEmpty()) {
                int i10 = AbstractC5343e2.f21676c;
                this.f21448s.setValue(map);
            }
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        C5257D0 c5257d0 = C5257D0.f21180a;
        this.f21446q = 2;
        obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C5393r0(false, null), this);
    }
}

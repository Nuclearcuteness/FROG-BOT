package p329l5;

import java.util.List;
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
import p320k5.C9181U7;
import p357o7.ExecutorC10362d;

/* renamed from: l5.w2 */
/* loaded from: classes3.dex */
public final class C10026w2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f42990q;

    /* renamed from: r */
    public final /* synthetic */ C9181U7 f42991r;

    /* renamed from: s */
    public final /* synthetic */ String f42992s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f42993t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f42994u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10026w2(C9181U7 c9181u7, String str, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42991r = c9181u7;
        this.f42992s = str;
        this.f42993t = interfaceC5122Z;
        this.f42994u = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10026w2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10026w2(this.f42991r, this.f42992s, this.f42993t, this.f42994u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42990q;
        InterfaceC5122Z interfaceC5122Z = this.f42993t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
            C10017v2 c10017v2 = new C10017v2(this.f42992s, interfaceC5122Z, null);
            this.f42990q = 1;
            obj = AbstractC7635F.m13216H(executorC10362d, c10017v2, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        String str = (String) obj;
        String str2 = str == null ? "Source installed and added to Live TV." : str;
        List list = AbstractC9761T2.f41287a;
        this.f42994u.setValue(str2);
        if (str == null) {
            interfaceC5122Z.setValue("");
            this.f42991r.f38640b.m15353w(false);
        }
        return C0900B.f3255a;
    }
}

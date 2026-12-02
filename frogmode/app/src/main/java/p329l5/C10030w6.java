package p329l5;

import android.content.Context;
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
import p320k5.C9462y6;
import p357o7.ExecutorC10362d;

/* renamed from: l5.w6 */
/* loaded from: classes3.dex */
public final class C10030w6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC5122Z f43011q;

    /* renamed from: r */
    public int f43012r;

    /* renamed from: s */
    public final /* synthetic */ Context f43013s;

    /* renamed from: t */
    public final /* synthetic */ String f43014t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f43015u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f43016v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10030w6(InterfaceC2717d interfaceC2717d, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, Context context, String str) {
        super(2, interfaceC2717d);
        this.f43013s = context;
        this.f43014t = str;
        this.f43015u = interfaceC5122Z;
        this.f43016v = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10030w6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10030w6(interfaceC2717d, this.f43015u, this.f43016v, this.f43013s, this.f43014t);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        InterfaceC5122Z interfaceC5122Z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f43012r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
            C10021v6 c10021v6 = new C10021v6(null, this.f43013s, this.f43014t);
            InterfaceC5122Z interfaceC5122Z2 = this.f43015u;
            this.f43011q = interfaceC5122Z2;
            this.f43012r = 1;
            obj = AbstractC7635F.m13216H(executorC10362d, c10021v6, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
            interfaceC5122Z = interfaceC5122Z2;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC5122Z = this.f43011q;
            AbstractC4759u.m7881Y(obj);
        }
        interfaceC5122Z.setValue((C9462y6) obj);
        this.f43016v.setValue(Boolean.TRUE);
        return C0900B.f3255a;
    }
}

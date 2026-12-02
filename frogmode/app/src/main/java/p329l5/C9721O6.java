package p329l5;

import android.content.Context;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5146l0;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p357o7.ExecutorC10362d;

/* renamed from: l5.O6 */
/* loaded from: classes3.dex */
public final class C9721O6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f41071q;

    /* renamed from: r */
    public /* synthetic */ Object f41072r;

    /* renamed from: s */
    public final /* synthetic */ Context f41073s;

    /* renamed from: t */
    public final /* synthetic */ String f41074t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9721O6(InterfaceC2717d interfaceC2717d, Context context, String str) {
        super(2, interfaceC2717d);
        this.f41073s = context;
        this.f41074t = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9721O6) mo4m((InterfaceC2717d) obj2, (C5146l0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9721O6 c9721o6 = new C9721O6(interfaceC2717d, this.f41073s, this.f41074t);
        c9721o6.f41072r = obj;
        return c9721o6;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C5146l0 c5146l0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41071q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C5146l0 c5146l02 = (C5146l0) this.f41072r;
            ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
            C9712N6 c9712n6 = new C9712N6(null, this.f41073s, this.f41074t);
            this.f41072r = c5146l02;
            this.f41071q = 1;
            Object m13216H = AbstractC7635F.m13216H(executorC10362d, c9712n6, this);
            if (m13216H == enumC2975a) {
                return enumC2975a;
            }
            c5146l0 = c5146l02;
            obj = m13216H;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5146l0 = (C5146l0) this.f41072r;
            AbstractC4759u.m7881Y(obj);
        }
        c5146l0.setValue(obj);
        return C0900B.f3255a;
    }
}

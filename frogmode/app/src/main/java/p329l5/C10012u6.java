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
import p320k5.C9462y6;
import p357o7.ExecutorC10362d;

/* renamed from: l5.u6 */
/* loaded from: classes3.dex */
public final class C10012u6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f42917q;

    /* renamed from: r */
    public /* synthetic */ Object f42918r;

    /* renamed from: s */
    public final /* synthetic */ long f42919s;

    /* renamed from: t */
    public final /* synthetic */ Context f42920t;

    /* renamed from: u */
    public final /* synthetic */ C9462y6 f42921u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10012u6(long j8, Context context, C9462y6 c9462y6, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42919s = j8;
        this.f42920t = context;
        this.f42921u = c9462y6;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10012u6) mo4m((InterfaceC2717d) obj2, (C5146l0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C10012u6 c10012u6 = new C10012u6(this.f42919s, this.f42920t, this.f42921u, interfaceC2717d);
        c10012u6.f42918r = obj;
        return c10012u6;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C5146l0 c5146l0;
        String str;
        C5146l0 c5146l02;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42917q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            c5146l0 = (C5146l0) this.f42918r;
            str = null;
            if (this.f42919s <= 0) {
                ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                C10003t6 c10003t6 = new C10003t6(null, this.f42920t, this.f42921u);
                this.f42918r = c5146l0;
                this.f42917q = 1;
                Object m13216H = AbstractC7635F.m13216H(executorC10362d, c10003t6, this);
                if (m13216H == enumC2975a) {
                    return enumC2975a;
                }
                c5146l02 = c5146l0;
                obj = m13216H;
            }
            c5146l0.setValue(str);
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c5146l02 = (C5146l0) this.f42918r;
        AbstractC4759u.m7881Y(obj);
        str = (String) obj;
        c5146l0 = c5146l02;
        c5146l0.setValue(str);
        return C0900B.f3255a;
    }
}

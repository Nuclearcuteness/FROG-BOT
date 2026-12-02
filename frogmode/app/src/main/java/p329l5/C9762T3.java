package p329l5;

import android.content.Context;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p193W4.C5399s2;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p320k5.C9056G7;
import p320k5.C9181U7;
import p320k5.C9256c8;
import p357o7.ExecutorC10362d;

/* renamed from: l5.T3 */
/* loaded from: classes3.dex */
public final class C9762T3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f41289q;

    /* renamed from: r */
    public final /* synthetic */ C9181U7 f41290r;

    /* renamed from: s */
    public final /* synthetic */ C9056G7 f41291s;

    /* renamed from: t */
    public final /* synthetic */ Context f41292t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f41293u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9762T3(C9181U7 c9181u7, C9056G7 c9056g7, Context context, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41290r = c9181u7;
        this.f41291s = c9056g7;
        this.f41292t = context;
        this.f41293u = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9762T3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9762T3(this.f41290r, this.f41291s, this.f41292t, this.f41293u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41289q;
        C9056G7 c9056g7 = this.f41291s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
            C9753S3 c9753s3 = new C9753S3(this.f41292t, c9056g7, null);
            this.f41289q = 1;
            obj = AbstractC7635F.m13216H(executorC10362d, c9753s3, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        C5399s2 c5399s2 = (C5399s2) obj;
        if (c5399s2 != null) {
            C9181U7 c9181u7 = this.f41290r;
            C9256c8 c9256c8 = C9256c8.f39014a;
            c9181u7.f38640b.m15341f(C9256c8.m15397d(c5399s2.f21973a, 1));
            c9181u7.f38643e.put(new Integer(c9056g7.f37908a), c5399s2.f21974b);
            c9181u7.f38647i.put(new Integer(c9056g7.f37908a), c5399s2.f21975c);
        }
        this.f41293u.setValue(Boolean.valueOf(c5399s2 != null));
        return C0900B.f3255a;
    }
}

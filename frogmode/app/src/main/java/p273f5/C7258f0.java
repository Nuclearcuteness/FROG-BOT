package p273f5;

import android.content.Context;
import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p357o7.ExecutorC10362d;

/* renamed from: f5.f0 */
/* loaded from: classes3.dex */
public final class C7258f0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C5136g0 f29506q;

    /* renamed from: r */
    public int f29507r;

    /* renamed from: s */
    public final /* synthetic */ C5136g0 f29508s;

    /* renamed from: t */
    public final /* synthetic */ Context f29509t;

    /* renamed from: u */
    public final /* synthetic */ C3679c f29510u;

    /* renamed from: v */
    public final /* synthetic */ C5136g0 f29511v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7258f0(C5136g0 c5136g0, Context context, C3679c c3679c, C5136g0 c5136g02, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29508s = c5136g0;
        this.f29509t = context;
        this.f29510u = c3679c;
        this.f29511v = c5136g02;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7258f0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7258f0(this.f29508s, this.f29509t, this.f29510u, this.f29511v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C5136g0 c5136g0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f29507r;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            List list = AbstractC7277l1.f29576a;
            if (((EnumC7314y) this.f29508s.getValue()) != EnumC7314y.f30057v) {
                return c0900b;
            }
            ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
            C7255e0 c7255e0 = new C7255e0(null, this.f29510u, this.f29509t);
            C5136g0 c5136g02 = this.f29511v;
            this.f29506q = c5136g02;
            this.f29507r = 1;
            obj = AbstractC7635F.m13216H(executorC10362d, c7255e0, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
            c5136g0 = c5136g02;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5136g0 = this.f29506q;
            AbstractC4759u.m7881Y(obj);
        }
        List list2 = AbstractC7277l1.f29576a;
        c5136g0.setValue((List) obj);
        return c0900b;
    }
}

package p273f5;

import android.content.Context;
import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p357o7.ExecutorC10362d;

/* renamed from: f5.P0 */
/* loaded from: classes3.dex */
public final class C7222P0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C5136g0 f29344q;

    /* renamed from: r */
    public int f29345r;

    /* renamed from: s */
    public final /* synthetic */ Context f29346s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f29347t;

    /* renamed from: u */
    public final /* synthetic */ C5136g0 f29348u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7222P0(InterfaceC2717d interfaceC2717d, C5136g0 c5136g0, C5136g0 c5136g02, Context context) {
        super(2, interfaceC2717d);
        this.f29346s = context;
        this.f29347t = c5136g0;
        this.f29348u = c5136g02;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7222P0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7222P0(interfaceC2717d, this.f29347t, this.f29348u, this.f29346s);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C5136g0 c5136g0;
        C5136g0 c5136g02;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f29345r;
        Context context = this.f29346s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
            C7218N0 c7218n0 = new C7218N0(context, null);
            C5136g0 c5136g03 = this.f29347t;
            this.f29344q = c5136g03;
            this.f29345r = 1;
            obj = AbstractC7635F.m13216H(executorC10362d, c7218n0, this);
            if (obj != enumC2975a) {
                c5136g0 = c5136g03;
            }
            return enumC2975a;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5136g02 = this.f29344q;
            AbstractC4759u.m7881Y(obj);
            List list = AbstractC7277l1.f29576a;
            c5136g02.setValue((Long) obj);
            return C0900B.f3255a;
        }
        c5136g0 = this.f29344q;
        AbstractC4759u.m7881Y(obj);
        List list2 = AbstractC7277l1.f29576a;
        c5136g0.setValue((Long) obj);
        ExecutorC10362d executorC10362d2 = AbstractC7655P.f31476b;
        C7220O0 c7220o0 = new C7220O0(context, null);
        C5136g0 c5136g04 = this.f29348u;
        this.f29344q = c5136g04;
        this.f29345r = 2;
        obj = AbstractC7635F.m13216H(executorC10362d2, c7220o0, this);
        if (obj != enumC2975a) {
            c5136g02 = c5136g04;
            List list3 = AbstractC7277l1.f29576a;
            c5136g02.setValue((Long) obj);
            return C0900B.f3255a;
        }
        return enumC2975a;
    }
}

package p273f5;

import java.io.File;
import java.util.List;
import p005A4.C0162j;
import p041E6.C0900B;
import p050F6.C1119A;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p167T4.EnumC4526A;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p357o7.ExecutorC10362d;

/* renamed from: f5.f1 */
/* loaded from: classes3.dex */
public final class C7259f1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C5136g0 f29512q;

    /* renamed from: r */
    public int f29513r;

    /* renamed from: s */
    public final /* synthetic */ C5136g0 f29514s;

    /* renamed from: t */
    public final /* synthetic */ File f29515t;

    /* renamed from: u */
    public final /* synthetic */ C5136g0 f29516u;

    /* renamed from: v */
    public final /* synthetic */ C5136g0 f29517v;

    /* renamed from: w */
    public final /* synthetic */ C5136g0 f29518w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7259f1(C5136g0 c5136g0, File file, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29514s = c5136g0;
        this.f29515t = file;
        this.f29516u = c5136g02;
        this.f29517v = c5136g03;
        this.f29518w = c5136g04;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7259f1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7259f1(this.f29514s, this.f29515t, this.f29516u, this.f29517v, this.f29518w, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C5136g0 c5136g0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f29513r;
        C5136g0 c5136g02 = this.f29514s;
        try {
            try {
                if (i8 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    AbstractC7277l1.m12598t(c5136g02, true);
                    C5136g0 c5136g03 = this.f29516u;
                    ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                    C7256e1 c7256e1 = new C7256e1(this.f29515t, null);
                    this.f29512q = c5136g03;
                    this.f29513r = 1;
                    Object m13216H = AbstractC7635F.m13216H(executorC10362d, c7256e1, this);
                    if (m13216H == enumC2975a) {
                        return enumC2975a;
                    }
                    c5136g0 = c5136g03;
                    obj = m13216H;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5136g0 = this.f29512q;
                    AbstractC4759u.m7881Y(obj);
                }
                List list = AbstractC7277l1.f29576a;
                c5136g0.setValue((C0162j) obj);
            } catch (Exception e3) {
                C5136g0 c5136g04 = this.f29517v;
                EnumC4526A enumC4526A = EnumC4526A.f17482o;
                List list2 = AbstractC7277l1.f29576a;
                c5136g04.setValue(enumC4526A);
                this.f29518w.setValue(AbstractC3656a.m6793R(e3, EnumC3170a.f11367E0, new Object[0], C1119A.f3913m).m5556e(null));
            }
            return C0900B.f3255a;
        } finally {
            AbstractC7277l1.m12598t(c5136g02, false);
        }
    }
}

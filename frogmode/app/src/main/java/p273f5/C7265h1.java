package p273f5;

import android.content.Context;
import android.net.Uri;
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

/* renamed from: f5.h1 */
/* loaded from: classes3.dex */
public final class C7265h1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C5136g0 f29530q;

    /* renamed from: r */
    public int f29531r;

    /* renamed from: s */
    public final /* synthetic */ Context f29532s;

    /* renamed from: t */
    public final /* synthetic */ Uri f29533t;

    /* renamed from: u */
    public final /* synthetic */ C5136g0 f29534u;

    /* renamed from: v */
    public final /* synthetic */ C5136g0 f29535v;

    /* renamed from: w */
    public final /* synthetic */ C5136g0 f29536w;

    /* renamed from: x */
    public final /* synthetic */ C5136g0 f29537x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7265h1(Context context, Uri uri, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29532s = context;
        this.f29533t = uri;
        this.f29534u = c5136g0;
        this.f29535v = c5136g02;
        this.f29536w = c5136g03;
        this.f29537x = c5136g04;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7265h1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7265h1(this.f29532s, this.f29533t, this.f29534u, this.f29535v, this.f29536w, this.f29537x, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C5136g0 c5136g0;
        Object m13216H;
        Uri uri = this.f29533t;
        Context context = this.f29532s;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f29531r;
        C5136g0 c5136g02 = this.f29537x;
        C5136g0 c5136g03 = this.f29535v;
        C5136g0 c5136g04 = this.f29534u;
        try {
            try {
                if (i8 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    AbstractC7277l1.m12598t(c5136g04, true);
                    c5136g03.setValue(null);
                    Long m12591n0 = AbstractC7277l1.m12591n0(context, uri);
                    if (m12591n0 != null && m12591n0.longValue() > 8388608) {
                        AbstractC3656a.m6785J(EnumC3170a.f11371G0, new Object[0], "The chosen file is " + (m12591n0.longValue() / 1048576) + " MB; a backup is never larger than 8 MB.", null, null, 12);
                        throw null;
                    }
                    c5136g0 = this.f29536w;
                    ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                    C7262g1 c7262g1 = new C7262g1(context, uri, null);
                    this.f29530q = c5136g0;
                    this.f29531r = 1;
                    m13216H = AbstractC7635F.m13216H(executorC10362d, c7262g1, this);
                    if (m13216H == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C5136g0 c5136g05 = this.f29530q;
                    AbstractC4759u.m7881Y(obj);
                    c5136g0 = c5136g05;
                    m13216H = obj;
                }
                List list = AbstractC7277l1.f29576a;
                c5136g0.setValue((C0162j) m13216H);
                c5136g02.setValue(EnumC4526A.f17483p);
            } catch (Exception e3) {
                EnumC4526A enumC4526A = EnumC4526A.f17482o;
                List list2 = AbstractC7277l1.f29576a;
                c5136g02.setValue(enumC4526A);
                c5136g03.setValue(AbstractC3656a.m6793R(e3, EnumC3170a.f11367E0, new Object[0], C1119A.f3913m).m5556e(null));
            }
            return C0900B.f3255a;
        } finally {
            AbstractC7277l1.m12598t(c5136g04, false);
        }
    }
}

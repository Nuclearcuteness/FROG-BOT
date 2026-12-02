package p273f5;

import android.content.Context;
import java.io.File;
import java.util.List;
import p005A4.C0154b;
import p005A4.C0162j;
import p005A4.C0170r;
import p005A4.C0171s;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.C1119A;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.C5136g0;
import p260e.C6922j;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p357o7.ExecutorC10362d;

/* renamed from: f5.V0 */
/* loaded from: classes3.dex */
public final class C7233V0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f29388q;

    /* renamed from: r */
    public /* synthetic */ Object f29389r;

    /* renamed from: s */
    public final /* synthetic */ String f29390s;

    /* renamed from: t */
    public final /* synthetic */ C0171s f29391t;

    /* renamed from: u */
    public final /* synthetic */ C5136g0 f29392u;

    /* renamed from: v */
    public final /* synthetic */ C5136g0 f29393v;

    /* renamed from: w */
    public final /* synthetic */ C5136g0 f29394w;

    /* renamed from: x */
    public final /* synthetic */ C5136g0 f29395x;

    /* renamed from: y */
    public final /* synthetic */ C6922j f29396y;

    /* renamed from: z */
    public final /* synthetic */ Context f29397z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7233V0(String str, C0171s c0171s, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04, C6922j c6922j, Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29390s = str;
        this.f29391t = c0171s;
        this.f29392u = c5136g0;
        this.f29393v = c5136g02;
        this.f29394w = c5136g03;
        this.f29395x = c5136g04;
        this.f29396y = c6922j;
        this.f29397z = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7233V0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        Context context = this.f29397z;
        C7233V0 c7233v0 = new C7233V0(this.f29390s, this.f29391t, this.f29392u, this.f29393v, this.f29394w, this.f29395x, this.f29396y, context, interfaceC2717d);
        c7233v0.f29389r = obj;
        return c7233v0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c5  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Object m7903z2;
        C0162j c0162j;
        Throwable th;
        Object m13216H;
        Object m7903z3;
        Throwable m1988a;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f29388q;
        Object obj2 = C0900B.f3255a;
        C1119A c1119a = C1119A.f3913m;
        C5136g0 c5136g0 = this.f29393v;
        C5136g0 c5136g02 = this.f29394w;
        try {
        } catch (Throwable th2) {
            m7903z = AbstractC4759u.m7903z(th2);
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f29389r;
            String str = this.f29390s;
            C0171s c0171s = this.f29391t;
            C0170r c0170r = C0170r.f609a;
            this.f29389r = interfaceC7631D;
            this.f29388q = 1;
            obj = c0170r.m417b(str, c0171s, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0162j = (C0162j) this.f29389r;
                try {
                    AbstractC4759u.m7881Y(obj);
                    m7903z3 = (File) obj;
                } catch (Throwable th3) {
                    th = th3;
                    m7903z3 = AbstractC4759u.m7903z(th);
                    if (!(m7903z3 instanceof C0913l)) {
                    }
                    m1988a = C0914m.m1988a(m7903z3);
                    if (m1988a != null) {
                    }
                    return obj2;
                }
                if (!(m7903z3 instanceof C0913l)) {
                    String m8444o = AbstractC5147m.m8444o("Saved ", c0162j.m375b(), " to ", ((File) m7903z3).getAbsolutePath());
                    List list = AbstractC7277l1.f29576a;
                    c5136g02.setValue(m8444o);
                }
                m1988a = C0914m.m1988a(m7903z3);
                if (m1988a != null) {
                    AbstractC7277l1.m12594p(c5136g0, true);
                    c5136g02.setValue(AbstractC3656a.m6793R(m1988a, EnumC3170a.f11369F0, new Object[0], c1119a).m5556e(null));
                }
                return obj2;
            }
            AbstractC4759u.m7881Y(obj);
        }
        m7903z = (C0162j) obj;
        Throwable m1988a2 = C0914m.m1988a(m7903z);
        C5136g0 c5136g03 = this.f29392u;
        if (m1988a2 == null) {
            C0162j c0162j2 = (C0162j) m7903z;
            List list2 = AbstractC7277l1.f29576a;
            C5136g0 c5136g04 = this.f29395x;
            c5136g04.setValue(c0162j2);
            try {
                this.f29396y.m12217t0(C0154b.m371b());
                m7903z2 = obj2;
            } catch (Throwable th4) {
                m7903z2 = AbstractC4759u.m7903z(th4);
            }
            if (m7903z2 instanceof C0913l) {
                c5136g04.setValue(null);
                c5136g03.setValue(Boolean.FALSE);
                Context context = this.f29397z;
                try {
                    ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                    C7231U0 c7231u0 = new C7231U0(context, c0162j2, null);
                    this.f29389r = c0162j2;
                    this.f29388q = 2;
                    m13216H = AbstractC7635F.m13216H(executorC10362d, c7231u0, this);
                } catch (Throwable th5) {
                    c0162j = c0162j2;
                    th = th5;
                    m7903z3 = AbstractC4759u.m7903z(th);
                    if (!(m7903z3 instanceof C0913l)) {
                    }
                    m1988a = C0914m.m1988a(m7903z3);
                    if (m1988a != null) {
                    }
                    return obj2;
                }
                if (m13216H != enumC2975a) {
                    c0162j = c0162j2;
                    obj = m13216H;
                    m7903z3 = (File) obj;
                    if (!(m7903z3 instanceof C0913l)) {
                    }
                    m1988a = C0914m.m1988a(m7903z3);
                    if (m1988a != null) {
                    }
                }
                return enumC2975a;
            }
        } else {
            List list3 = AbstractC7277l1.f29576a;
            c5136g03.setValue(Boolean.FALSE);
            AbstractC7277l1.m12594p(c5136g0, true);
            c5136g02.setValue(AbstractC3656a.m6793R(m1988a2, EnumC3170a.f11369F0, new Object[0], c1119a).m5556e(null));
        }
        return obj2;
    }
}

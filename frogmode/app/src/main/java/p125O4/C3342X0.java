package p125O4;

import android.content.Context;
import android.os.Looper;
import p003A2.C0097u;
import p005A4.C0158f;
import p041E6.C0900B;
import p058G5.C1300c;
import p093K6.InterfaceC2717d;
import p095L.C2770w;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p134P5.C3540c;
import p172U1.C4656H;
import p172U1.C4662M;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p199X1.AbstractC5617G;
import p199X1.C5612B;
import p199X1.C5637t;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p293h7.C7703r;
import p293h7.InterfaceC7631D;
import p411v3.C11469E;
import p411v3.C11472H;
import p411v3.C11503g0;
import p411v3.C11507i0;
import p411v3.C11522q;
import p411v3.C11534z;

/* renamed from: O4.X0 */
/* loaded from: classes3.dex */
public final class C3342X0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C7636F0 f12027q;

    /* renamed from: r */
    public int f12028r;

    /* renamed from: s */
    public /* synthetic */ Object f12029s;

    /* renamed from: t */
    public final /* synthetic */ Context f12030t;

    /* renamed from: u */
    public final /* synthetic */ C3374e0 f12031u;

    /* renamed from: v */
    public final /* synthetic */ String f12032v;

    /* renamed from: w */
    public final /* synthetic */ C3307O0 f12033w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3342X0(Context context, C3374e0 c3374e0, String str, C3307O0 c3307o0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f12030t = context;
        this.f12031u = c3374e0;
        this.f12032v = str;
        this.f12033w = c3307o0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3342X0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3342X0 c3342x0 = new C3342X0(this.f12030t, this.f12031u, this.f12032v, this.f12033w, interfaceC2717d);
        c3342x0.f12029s = obj;
        return c3342x0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C7636F0 m13243x;
        C11507i0 c11507i0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f12028r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f12029s;
            C7703r m13220a = AbstractC7635F.m13220a();
            Context context = this.f12030t;
            C11522q c11522q = new C11522q(new C11522q(context));
            C5612B c5612b = C5612B.f22435a;
            C3467y0 c3467y0 = C3467y0.f12539a;
            C3540c c3540c = new C3540c(context, c11522q, c5612b, new C0097u(c3467y0.m6272m(context)), (Object) null, (Object) null);
            C11503g0 c11503g0 = new C11503g0(context);
            c11503g0.f48892h = c3540c;
            C3374e0 c3374e0 = this.f12031u;
            c11503g0.f48896l = new C2770w(new C0158f(17, c3374e0), 1);
            Looper mainLooper = Looper.getMainLooper();
            c11503g0.f48897m = mainLooper;
            C5637t c5637t = c11503g0.f48891g;
            C5637t c5637t2 = new C5637t(c5637t.f22514d, mainLooper, c5637t.f22511a, new C11472H(), c5637t.f22519i);
            c11503g0.f48891g = c5637t2;
            c5637t2.m9382a(new C3338W0(m13220a, c3374e0));
            C11507i0 m18757a = c11503g0.m18757a();
            C1300c c1300c = new C1300c();
            String str = c3374e0.f12176b;
            c1300c.m2686g(str);
            if (c3374e0.m6064i()) {
                c1300c.f4447d = "application/x-mpegURL";
            }
            C4662M m6269e = c3467y0.m6269e(context, str, c1300c);
            C4656H c4656h = m6269e.f18121b;
            m18757a.m18769f(new C11534z(m6269e, false, false, c4656h == null ? -9223372036854775807L : AbstractC5617G.m9277V(c4656h.f18077h), -2147483647, C11469E.f48708c), this.f12032v);
            m13243x = AbstractC7635F.m13243x(interfaceC7631D, null, null, new C3334V0(m18757a, this.f12033w, null), 3);
            try {
                this.f12029s = m18757a;
                this.f12027q = m13243x;
                this.f12028r = 1;
                if (m13220a.m13329C(this) == enumC2975a) {
                    return enumC2975a;
                }
            } catch (Throwable th) {
                th = th;
                c11507i0 = m18757a;
                c11507i0.m18766c();
                throw th;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            m13243x = this.f12027q;
            c11507i0 = (C11507i0) this.f12029s;
            try {
                AbstractC4759u.m7881Y(obj);
            } catch (Throwable th2) {
                th = th2;
                try {
                    c11507i0.m18766c();
                    throw th;
                } catch (Throwable th3) {
                    m13243x.mo13203c(null);
                    throw th3;
                }
            }
        }
        m13243x.mo13203c(null);
        return C0900B.f3255a;
    }
}

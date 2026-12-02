package p320k5;

import android.content.Context;
import android.os.Looper;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import p003A2.C0087p;
import p003A2.C0097u;
import p005A4.C0158f;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p095L.C2770w;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p134P5.C3540c;
import p172U1.C4656H;
import p172U1.C4662M;
import p172U1.C4679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p199X1.AbstractC5617G;
import p199X1.C5612B;
import p199X1.C5637t;
import p247c4.C6491A;
import p293h7.AbstractC7635F;
import p293h7.C7703r;
import p293h7.C7716x0;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7701q;
import p403u3.C11272S;
import p411v3.C11469E;
import p411v3.C11472H;
import p411v3.C11503g0;
import p411v3.C11507i0;
import p411v3.C11522q;
import p411v3.C11534z;

/* renamed from: k5.M6 */
/* loaded from: classes3.dex */
public final class C9109M6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C9162S6 f38233A;

    /* renamed from: B */
    public final /* synthetic */ AtomicReference f38234B;

    /* renamed from: q */
    public Object f38235q;

    /* renamed from: r */
    public C11507i0 f38236r;

    /* renamed from: s */
    public C4679c f38237s;

    /* renamed from: t */
    public int f38238t;

    /* renamed from: u */
    public final /* synthetic */ Context f38239u;

    /* renamed from: v */
    public final /* synthetic */ C6491A f38240v;

    /* renamed from: w */
    public final /* synthetic */ C4662M f38241w;

    /* renamed from: x */
    public final /* synthetic */ File f38242x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5042c f38243y;

    /* renamed from: z */
    public final /* synthetic */ C9162S6 f38244z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9109M6(Context context, C6491A c6491a, C4662M c4662m, File file, InterfaceC5042c interfaceC5042c, C9162S6 c9162s6, C9162S6 c9162s62, AtomicReference atomicReference, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38239u = context;
        this.f38240v = c6491a;
        this.f38241w = c4662m;
        this.f38242x = file;
        this.f38243y = interfaceC5042c;
        this.f38244z = c9162s6;
        this.f38233A = c9162s62;
        this.f38234B = atomicReference;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9109M6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9109M6(this.f38239u, this.f38240v, this.f38241w, this.f38242x, this.f38243y, this.f38244z, this.f38233A, this.f38234B, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x011e, code lost:
    
        if (r15 == r0) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00dd A[Catch: all -> 0x0017, TryCatch #1 {all -> 0x0017, blocks: (B:7:0x0012, B:17:0x00ee, B:19:0x00d4, B:21:0x00dd, B:25:0x010e, B:27:0x00f4, B:29:0x00fc, B:30:0x0105, B:31:0x0103, B:38:0x00a5, B:42:0x00b9, B:43:0x00b2), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x010e A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #1 {all -> 0x0017, blocks: (B:7:0x0012, B:17:0x00ee, B:19:0x00d4, B:21:0x00dd, B:25:0x010e, B:27:0x00f4, B:29:0x00fc, B:30:0x0105, B:31:0x0103, B:38:0x00a5, B:42:0x00b9, B:43:0x00b2), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00f4 A[Catch: all -> 0x0017, TryCatch #1 {all -> 0x0017, blocks: (B:7:0x0012, B:17:0x00ee, B:19:0x00d4, B:21:0x00dd, B:25:0x010e, B:27:0x00f4, B:29:0x00fc, B:30:0x0105, B:31:0x0103, B:38:0x00a5, B:42:0x00b9, B:43:0x00b2), top: B:2:0x0007 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00eb -> B:17:0x00ee). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Throwable th;
        C11507i0 c11507i0;
        C11507i0 m18757a;
        C4679c c4679c;
        InterfaceC7701q interfaceC7701q;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38238t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C7703r m13220a = AbstractC7635F.m13220a();
                C6491A c6491a = this.f38240v;
                Context context = this.f38239u;
                C0087p c0087p = new C0087p(new C3540c(context, new C11522q(new C11522q(context)), C5612B.f22435a, new C0097u(new C11272S(context, c6491a)), new C9091K6(0), (Object) null), 12, this.f38234B);
                C11503g0 c11503g0 = new C11503g0(context);
                Looper mainLooper = Looper.getMainLooper();
                c11503g0.f48897m = mainLooper;
                C5637t c5637t = c11503g0.f48891g;
                c11503g0.f48891g = new C5637t(c5637t.f22514d, mainLooper, c5637t.f22511a, new C11472H(), c5637t.f22519i);
                c11503g0.f48892h = c0087p;
                c11503g0.f48896l = new C2770w((C0158f) null, 3);
                c11503g0.f48891g.m9382a(new C9100L6(m13220a));
                m18757a = c11503g0.m18757a();
                C4662M c4662m = this.f38241w;
                C4656H c4656h = c4662m.f18121b;
                m18757a.m18769f(new C11534z(c4662m, false, false, c4656h == null ? -9223372036854775807L : AbstractC5617G.m9277V(c4656h.f18077h), -2147483647, C11469E.f48708c), this.f38242x.getPath());
                c4679c = new C4679c();
                interfaceC7701q = m13220a;
                if (!((C7716x0) interfaceC7701q).m13342a0()) {
                }
                return enumC2975a;
            }
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                m18757a = (C11507i0) this.f38235q;
                AbstractC4759u.m7881Y(obj);
                m18757a.m18766c();
                return C0900B.f3255a;
            }
            C4679c c4679c2 = this.f38237s;
            C11507i0 c11507i02 = this.f38236r;
            interfaceC7701q = (InterfaceC7701q) this.f38235q;
            try {
                AbstractC4759u.m7881Y(obj);
                c4679c = c4679c2;
                m18757a = c11507i02;
                if (m18757a.m18767d(c4679c) == 2) {
                    this.f38243y.mo350c(new Integer(this.f38244z != this.f38233A ? (c4679c.f18300a / 5) + 80 : c4679c.f18300a));
                }
                if (!((C7716x0) interfaceC7701q).m13342a0()) {
                    this.f38235q = interfaceC7701q;
                    this.f38236r = m18757a;
                    this.f38237s = c4679c;
                    this.f38238t = 1;
                    if (AbstractC7635F.m13231l(500L, this) == enumC2975a) {
                    }
                    if (m18757a.m18767d(c4679c) == 2) {
                    }
                    if (!((C7716x0) interfaceC7701q).m13342a0()) {
                        this.f38235q = m18757a;
                        this.f38236r = null;
                        this.f38237s = null;
                        this.f38238t = 2;
                        Object m13329C = ((C7703r) interfaceC7701q).m13329C(this);
                        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                    }
                }
                return enumC2975a;
            } catch (Throwable th2) {
                th = th2;
                c11507i0 = c11507i02;
                c11507i0.m18766c();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            c11507i0 = i8;
        }
    }
}

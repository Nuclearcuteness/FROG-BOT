package p320k5;

import java.io.IOException;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p313j7.C8947e;
import p375q7.C10730h;
import p375q7.InterfaceC10727e;
import p449z7.C12470D;

/* renamed from: k5.H3 */
/* loaded from: classes3.dex */
public final class C9061H3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C12470D f37925A;

    /* renamed from: q */
    public InterfaceC10727e f37926q;

    /* renamed from: r */
    public C9186V3 f37927r;

    /* renamed from: s */
    public String f37928s;

    /* renamed from: t */
    public C12470D f37929t;

    /* renamed from: u */
    public int f37930u;

    /* renamed from: v */
    public final /* synthetic */ String f37931v;

    /* renamed from: w */
    public final /* synthetic */ C10730h f37932w;

    /* renamed from: x */
    public final /* synthetic */ C10730h f37933x;

    /* renamed from: y */
    public final /* synthetic */ C8947e f37934y;

    /* renamed from: z */
    public final /* synthetic */ C9186V3 f37935z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9061H3(String str, C10730h c10730h, C10730h c10730h2, C8947e c8947e, C9186V3 c9186v3, C12470D c12470d, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f37931v = str;
        this.f37932w = c10730h;
        this.f37933x = c10730h2;
        this.f37934y = c8947e;
        this.f37935z = c9186v3;
        this.f37925A = c12470d;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9061H3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9061H3(this.f37931v, this.f37932w, this.f37933x, this.f37934y, this.f37935z, this.f37925A, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a3, code lost:
    
        if (r2.mo14928a(r12, r13) == r0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e5, code lost:
    
        if (r2.mo14928a(r12, r13) != r0) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008c A[Catch: all -> 0x0029, CancellationException -> 0x002c, TRY_ENTER, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x002c, all -> 0x0029, blocks: (B:14:0x0024, B:20:0x008c, B:27:0x00b2, B:28:0x00b7, B:30:0x0040, B:40:0x0048, B:42:0x0051, B:43:0x0056, B:46:0x0054), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a6 A[Catch: all -> 0x0035, TRY_ENTER, TryCatch #0 {all -> 0x0035, blocks: (B:17:0x0031, B:18:0x0088, B:23:0x00a6, B:24:0x00ad), top: B:16:0x0031 }] */
    /* JADX WARN: Type inference failed for: r10v1, types: [q7.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C10730h c10730h;
        C9186V3 c9186v3;
        C12470D c12470d;
        String str;
        InterfaceC10727e interfaceC10727e;
        Throwable th;
        C9423u3 c9423u3;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f37930u;
        C8947e c8947e = this.f37934y;
        String str2 = this.f37931v;
        try {
        } catch (CancellationException e3) {
            throw e3;
        } catch (Throwable th2) {
            C9115N3.f38263d.put(str2, new Long(System.currentTimeMillis() + 30000));
            C0911j c0911j = new C0911j(str2, new C0914m(AbstractC4759u.m7903z(th2)));
            this.f37926q = null;
            this.f37927r = null;
            this.f37928s = null;
            this.f37929t = null;
            this.f37930u = 4;
        }
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                c10730h = AbstractC7049p.m12340O0(str2, "/plus/", false) ? this.f37932w : this.f37933x;
                c9186v3 = this.f37935z;
                c12470d = this.f37925A;
                this.f37926q = c10730h;
                this.f37927r = c9186v3;
                this.f37928s = str2;
                this.f37929t = c12470d;
                this.f37930u = 1;
                if (c10730h.m17203a(this) != enumC2975a) {
                    str = str2;
                }
                return enumC2975a;
            }
            if (i8 == 1) {
                c12470d = this.f37929t;
                str = this.f37928s;
                c9186v3 = this.f37927r;
                ?? r10 = this.f37926q;
                AbstractC4759u.m7881Y(obj);
                c10730h = r10;
            } else {
                if (i8 != 2) {
                    if (i8 == 3) {
                        AbstractC4759u.m7881Y(obj);
                    } else {
                        if (i8 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                    }
                    return C0900B.f3255a;
                }
                interfaceC10727e = this.f37926q;
                try {
                    AbstractC4759u.m7881Y(obj);
                    c9423u3 = (C9423u3) obj;
                    if (c9423u3 != null) {
                        throw new IOException("Live source timed out");
                    }
                    ((C10730h) interfaceC10727e).m17205c();
                    C0911j c0911j2 = new C0911j(str2, new C0914m(c9423u3));
                    this.f37926q = null;
                    this.f37930u = 3;
                } catch (Throwable th3) {
                    th = th3;
                    ((C10730h) interfaceC10727e).m17205c();
                    throw th;
                }
            }
            C9052G3 c9052g3 = new C9052G3(c9186v3, str, c12470d, null);
            this.f37926q = c10730h;
            this.f37927r = null;
            this.f37928s = null;
            this.f37929t = null;
            this.f37930u = 2;
            Object m13218J = AbstractC7635F.m13218J(28000L, c9052g3, this);
            if (m13218J != enumC2975a) {
                interfaceC10727e = c10730h;
                obj = m13218J;
                c9423u3 = (C9423u3) obj;
                if (c9423u3 != null) {
                }
            }
            return enumC2975a;
        } catch (Throwable th4) {
            interfaceC10727e = c10730h;
            th = th4;
            ((C10730h) interfaceC10727e).m17205c();
            throw th;
        }
    }
}

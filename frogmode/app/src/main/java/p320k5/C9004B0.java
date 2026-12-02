package p320k5;

import android.content.Context;
import java.io.File;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p302i7.C8383e;
import p322k7.C9528m0;
import p340m7.AbstractC10217o;
import p357o7.C10363e;
import p357o7.ExecutorC10362d;

/* renamed from: k5.B0 */
/* loaded from: classes3.dex */
public final class C9004B0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f37697q;

    /* renamed from: r */
    public final /* synthetic */ C9013C0 f37698r;

    /* renamed from: s */
    public final /* synthetic */ Context f37699s;

    /* renamed from: t */
    public final /* synthetic */ C9384q0 f37700t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9004B0(C9013C0 c9013c0, Context context, C9384q0 c9384q0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f37698r = c9013c0;
        this.f37699s = context;
        this.f37700t = c9384q0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9004B0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9004B0(this.f37698r, this.f37699s, this.f37700t, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00aa, code lost:
    
        if (p293h7.AbstractC7635F.m13216H(r2, r7, r20) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c1, code lost:
    
        if (r0 == null) goto L32;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m13216H;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f37697q;
        C9013C0 c9013c0 = this.f37698r;
        try {
        } catch (CancellationException e3) {
            throw e3;
        } catch (Throwable th) {
            C9528m0 c9528m0 = (C9528m0) c9013c0.f37735o;
            EnumC9447x0 enumC9447x0 = EnumC9447x0.f39904r;
            String message = th.getMessage();
            if (message != null) {
                if (AbstractC7049p.m12354c1(message)) {
                    message = null;
                }
            }
            message = "The update could not be installed.";
            C9456y0 c9456y0 = new C9456y0(enumC9447x0, this.f37700t, 0L, null, message, 12);
            c9528m0.getClass();
            c9528m0.m15773k(null, c9456y0);
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            Context context = this.f37699s;
            AbstractC5444k.m9025e(context);
            C9384q0 c9384q0 = this.f37700t;
            c9013c0.getClass();
            File m15104z = C9013C0.m15104z(context, c9384q0);
            C9528m0 c9528m02 = (C9528m0) c9013c0.f37735o;
            C9456y0 c9456y02 = new C9456y0(EnumC9447x0.f39900n, this.f37700t, 0L, null, null, 28);
            c9528m02.getClass();
            c9528m02.m15773k(null, c9456y02);
            ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
            C8995A0 c8995a0 = new C8995A0(null, this.f37699s, m15104z, this.f37700t, this.f37698r);
            this.f37697q = 1;
            m13216H = AbstractC7635F.m13216H(executorC10362d, c8995a0, this);
            if (m13216H == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return C0900B.f3255a;
            }
            AbstractC4759u.m7881Y(obj);
            m13216H = obj;
        }
        File file = (File) m13216H;
        C9528m0 c9528m03 = (C9528m0) c9013c0.f37735o;
        C9456y0 c9456y03 = new C9456y0(EnumC9447x0.f39902p, this.f37700t, file.length(), new Long(file.length()), "Update verified. Opening Android's installer…");
        c9528m03.getClass();
        c9528m03.m15773k(null, c9456y03);
        C10363e c10363e = AbstractC7655P.f31475a;
        C8383e c8383e = AbstractC10217o.f43607a;
        C9465z0 c9465z0 = new C9465z0(null, this.f37699s, file, this.f37700t, this.f37698r);
        this.f37697q = 2;
    }
}

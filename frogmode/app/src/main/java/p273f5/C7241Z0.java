package p273f5;

import android.content.Context;
import android.text.format.Formatter;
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

/* renamed from: f5.Z0 */
/* loaded from: classes3.dex */
public final class C7241Z0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public long f29424q;

    /* renamed from: r */
    public int f29425r;

    /* renamed from: s */
    public final /* synthetic */ Context f29426s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f29427t;

    /* renamed from: u */
    public final /* synthetic */ C5136g0 f29428u;

    /* renamed from: v */
    public final /* synthetic */ C5136g0 f29429v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7241Z0(Context context, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29426s = context;
        this.f29427t = c5136g0;
        this.f29428u = c5136g02;
        this.f29429v = c5136g03;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7241Z0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7241Z0(this.f29426s, this.f29427t, this.f29428u, this.f29429v, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
    
        if (r13 == r0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x009d  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        long longValue;
        ExecutorC10362d executorC10362d;
        C7235W0 c7235w0;
        long j8;
        long j9;
        long j10;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f29425r;
        Context context = this.f29426s;
        C5136g0 c5136g0 = this.f29429v;
        C5136g0 c5136g02 = this.f29428u;
        C5136g0 c5136g03 = this.f29427t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            List list = AbstractC7277l1.f29576a;
            c5136g03.setValue(Boolean.TRUE);
            c5136g02.setValue(null);
            Long l8 = (Long) c5136g0.getValue();
            if (l8 != null) {
                longValue = l8.longValue();
                executorC10362d = AbstractC7655P.f31476b;
                c7235w0 = new C7235W0(context, null);
                this.f29424q = longValue;
                this.f29425r = 2;
                if (AbstractC7635F.m13216H(executorC10362d, c7235w0, this) != enumC2975a) {
                    j8 = longValue;
                    ExecutorC10362d executorC10362d2 = AbstractC7655P.f31476b;
                    C7237X0 c7237x0 = new C7237X0(context, null);
                    this.f29424q = j8;
                    this.f29425r = 3;
                    obj = AbstractC7635F.m13216H(executorC10362d2, c7237x0, this);
                    if (obj != enumC2975a) {
                    }
                }
                return enumC2975a;
            }
            ExecutorC10362d executorC10362d3 = AbstractC7655P.f31476b;
            C7239Y0 c7239y0 = new C7239Y0(context, null);
            this.f29425r = 1;
            obj = AbstractC7635F.m13216H(executorC10362d3, c7239y0, this);
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j9 = this.f29424q;
                    AbstractC4759u.m7881Y(obj);
                    long longValue2 = ((Number) obj).longValue();
                    Long l9 = new Long(longValue2);
                    List list2 = AbstractC7277l1.f29576a;
                    c5136g0.setValue(l9);
                    j10 = j9 - longValue2;
                    if (j10 < 0) {
                        j10 = 0;
                    }
                    c5136g02.setValue("Freed " + Formatter.formatShortFileSize(context, j10));
                    c5136g03.setValue(Boolean.FALSE);
                    return C0900B.f3255a;
                }
                j8 = this.f29424q;
                AbstractC4759u.m7881Y(obj);
                ExecutorC10362d executorC10362d22 = AbstractC7655P.f31476b;
                C7237X0 c7237x02 = new C7237X0(context, null);
                this.f29424q = j8;
                this.f29425r = 3;
                obj = AbstractC7635F.m13216H(executorC10362d22, c7237x02, this);
                if (obj != enumC2975a) {
                    j9 = j8;
                    long longValue22 = ((Number) obj).longValue();
                    Long l92 = new Long(longValue22);
                    List list22 = AbstractC7277l1.f29576a;
                    c5136g0.setValue(l92);
                    j10 = j9 - longValue22;
                    if (j10 < 0) {
                    }
                    c5136g02.setValue("Freed " + Formatter.formatShortFileSize(context, j10));
                    c5136g03.setValue(Boolean.FALSE);
                    return C0900B.f3255a;
                }
                return enumC2975a;
            }
            AbstractC4759u.m7881Y(obj);
        }
        longValue = ((Number) obj).longValue();
        executorC10362d = AbstractC7655P.f31476b;
        c7235w0 = new C7235W0(context, null);
        this.f29424q = longValue;
        this.f29425r = 2;
        if (AbstractC7635F.m13216H(executorC10362d, c7235w0, this) != enumC2975a) {
        }
        return enumC2975a;
    }
}

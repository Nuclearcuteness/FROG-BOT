package p329l5;

import android.content.Context;
import android.net.Uri;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p320k5.C8996A1;
import p320k5.C9005B1;
import p320k5.C9071I4;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9193W1;
import p320k5.C9314i6;

/* renamed from: l5.e1 */
/* loaded from: classes3.dex */
public final class C9863e1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C9005B1 f41980q;

    /* renamed from: r */
    public Context f41981r;

    /* renamed from: s */
    public Uri f41982s;

    /* renamed from: t */
    public int f41983t;

    /* renamed from: u */
    public final /* synthetic */ Context f41984u;

    /* renamed from: v */
    public final /* synthetic */ Uri f41985v;

    /* renamed from: w */
    public final /* synthetic */ C9132P2 f41986w;

    /* renamed from: x */
    public final /* synthetic */ C9181U7 f41987x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5040a f41988y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f41989z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9863e1(Context context, Uri uri, C9132P2 c9132p2, C9181U7 c9181u7, InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41984u = context;
        this.f41985v = uri;
        this.f41986w = c9132p2;
        this.f41987x = c9181u7;
        this.f41988y = interfaceC5040a;
        this.f41989z = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9863e1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9863e1(this.f41984u, this.f41985v, this.f41986w, this.f41987x, this.f41988y, this.f41989z, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0061, code lost:
    
        if (r11 == r1) goto L22;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C9005B1 c9005b1;
        Uri uri;
        Context context;
        C9181U7 c9181u7 = this.f41987x;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41983t;
        InterfaceC5122Z interfaceC5122Z = this.f41989z;
        try {
        } catch (IllegalArgumentException unused) {
            interfaceC5122Z.setValue("Choose the full recording with this title and artist.");
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception unused2) {
            interfaceC5122Z.setValue("This audio file could not be opened.");
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            c9005b1 = C9005B1.f37701a;
            Context context2 = this.f41984u;
            uri = this.f41985v;
            C9314i6 c9314i6 = C9314i6.f39245a;
            C9132P2 c9132p2 = this.f41986w;
            this.f41980q = c9005b1;
            this.f41981r = context2;
            this.f41982s = uri;
            this.f41983t = 1;
            Object m15533i = c9314i6.m15533i(c9132p2, this);
            if (m15533i == enumC2975a) {
                return enumC2975a;
            }
            context = context2;
            obj = m15533i;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                C9132P2 c9132p22 = (C9132P2) obj;
                C9193W1 c9193w1 = c9181u7.f38640b;
                C9071I4 c9071i4 = c9181u7.f38641c;
                c9193w1.m15341f(c9132p22);
                int i9 = c9132p22.f38350a;
                if (!c9071i4.m15208g(i9)) {
                    c9071i4.m15215n(i9);
                }
                this.f41988y.mo15a();
                return C0900B.f3255a;
            }
            uri = this.f41982s;
            context = this.f41981r;
            c9005b1 = this.f41980q;
            AbstractC4759u.m7881Y(obj);
        }
        this.f41980q = null;
        this.f41981r = null;
        this.f41982s = null;
        this.f41983t = 2;
        c9005b1.getClass();
        obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C8996A1(uri, context, (C9132P2) obj, null), this);
    }
}

package p031D4;

import android.os.SystemClock;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: D4.B */
/* loaded from: classes3.dex */
public final class C0588B extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f2106q;

    /* renamed from: r */
    public /* synthetic */ Object f2107r;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0588B) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0588B c0588b = new C0588B(2, interfaceC2717d);
        c0588b.f2107r = obj;
        return c0588b;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0039  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0031 -> B:5:0x0034). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f2106q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = (InterfaceC7631D) this.f2107r;
            if (AbstractC7635F.m13242w(interfaceC7631D)) {
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7631D = (InterfaceC7631D) this.f2107r;
            AbstractC4759u.m7881Y(obj);
            C0610Y c0610y = C0598L.f2133f;
            if (c0610y != null) {
                C0598L c0598l = C0598L.f2128a;
                boolean z8 = SystemClock.elapsedRealtime() - C0598L.f2134g > 4000;
                if (z8 != c0610y.f2171i) {
                    C0598L.f2133f = C0610Y.m1462a(c0610y, z8);
                    c0598l.m1452d();
                }
            }
            if (AbstractC7635F.m13242w(interfaceC7631D)) {
                this.f2107r = interfaceC7631D;
                this.f2106q = 1;
                if (AbstractC7635F.m13231l(1000L, this) == enumC2975a) {
                    return enumC2975a;
                }
                C0610Y c0610y2 = C0598L.f2133f;
                if (c0610y2 != null) {
                }
                if (AbstractC7635F.m13242w(interfaceC7631D)) {
                    return C0900B.f3255a;
                }
            }
        }
    }
}

package p420w4;

import android.content.Context;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p082J4.AbstractC1922p;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p141Q4.C3679c;
import p166T3.C4503d;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p202X4.C5664j;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;

/* renamed from: w4.W */
/* loaded from: classes.dex */
public final class C11789W extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f49958q;

    /* renamed from: r */
    public final /* synthetic */ String f49959r;

    /* renamed from: s */
    public final /* synthetic */ C3679c f49960s;

    /* renamed from: t */
    public final /* synthetic */ Context f49961t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11789W(String str, C3679c c3679c, Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f49959r = str;
        this.f49960s = c3679c;
        this.f49961t = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11789W) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11789W(this.f49959r, this.f49960s, this.f49961t, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x004c, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(r4, r9) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004e, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0036, code lost:
    
        if (p100L4.C2880c2.m5164g(r9) == r0) goto L22;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f49958q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (AbstractC1147p.m2294F0(C5664j.f22576a, this.f49959r)) {
                C2880c2 c2880c2 = C2880c2.f10210a;
                this.f49958q = 1;
            }
            return c0900b;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            C4503d c4503d = AbstractC1922p.f6944a;
            long currentTimeMillis = System.currentTimeMillis();
            Context context = this.f49961t;
            AbstractC5444k.m9028h(context, "context");
            if (((Boolean) ((C9528m0) C2880c2.f10329v.f40064m).getValue()).booleanValue()) {
                Context applicationContext = context.getApplicationContext();
                long j8 = applicationContext.getSharedPreferences("automatic-release-sync-state", 0).getLong("last-success-utc-ms", 0L);
                if (j8 > 0 && currentTimeMillis >= j8) {
                    long j9 = currentTimeMillis - j8;
                    if (j9 < 3600000) {
                        C3057n0.m5402f(C3057n0.f11008a, "release_sync", "startup.skipped_fresh", AbstractC1125G.m2225d0(new C0911j("ageMs", Long.valueOf(j9 >= 0 ? j9 : 0L))), 8);
                        return c0900b;
                    }
                }
                AbstractC1922p.m3961a(2, applicationContext, "startup_stale");
                return c0900b;
            }
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        long j10 = this.f49960s.m6847i() ? 15000L : 8000L;
        this.f49958q = 2;
    }
}

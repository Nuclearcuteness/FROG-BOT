package p443z1;

import java.util.concurrent.atomic.AtomicInteger;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5455v;

/* renamed from: z1.K */
/* loaded from: classes.dex */
public final class C12308K extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C5455v f52011q;

    /* renamed from: r */
    public int f52012r;

    /* renamed from: s */
    public /* synthetic */ Object f52013s;

    /* renamed from: t */
    public final /* synthetic */ C5455v f52014t;

    /* renamed from: u */
    public final /* synthetic */ C12309L f52015u;

    /* renamed from: v */
    public final /* synthetic */ Object f52016v;

    /* renamed from: w */
    public final /* synthetic */ boolean f52017w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12308K(C5455v c5455v, C12309L c12309l, Object obj, boolean z8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f52014t = c5455v;
        this.f52015u = c12309l;
        this.f52016v = obj;
        this.f52017w = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12308K) mo4m((InterfaceC2717d) obj2, (C12318V) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12308K c12308k = new C12308K(this.f52014t, this.f52015u, this.f52016v, this.f52017w, interfaceC2717d);
        c12308k.f52013s = obj;
        return c12308k;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
    
        if (r6.m19562b(r3, r7) == r0) goto L16;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C12318V c12318v;
        C5455v c5455v;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f52012r;
        C5455v c5455v2 = this.f52014t;
        Object obj2 = this.f52016v;
        C12309L c12309l = this.f52015u;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C12318V c12318v2 = (C12318V) this.f52013s;
            C12332e0 m19555g = c12309l.m19555g();
            this.f52013s = c12318v2;
            this.f52011q = c5455v2;
            this.f52012r = 1;
            Integer num = new Integer(((AtomicInteger) m19555g.f52093b.f52079a).incrementAndGet());
            if (num != enumC2975a) {
                c12318v = c12318v2;
                obj = num;
                c5455v = c5455v2;
            }
            return enumC2975a;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            if (this.f52017w) {
                c12309l.f52025t.m19566c(new C12331e(obj2, obj2 != null ? obj2.hashCode() : 0, c5455v2.f22111m));
            }
            return C0900B.f3255a;
        }
        c5455v = this.f52011q;
        c12318v = (C12318V) this.f52013s;
        AbstractC4759u.m7881Y(obj);
        c5455v.f22111m = ((Number) obj).intValue();
        this.f52013s = null;
        this.f52011q = null;
        this.f52012r = 2;
    }
}

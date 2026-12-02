package p437y4;

import com.anilili.data.model.SkipTimes;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: y4.S0 */
/* loaded from: classes3.dex */
public final class C12169S0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f51339q;

    /* renamed from: r */
    public int f51340r;

    /* renamed from: s */
    public final /* synthetic */ double f51341s;

    /* renamed from: t */
    public final /* synthetic */ C12221l1 f51342t;

    /* renamed from: u */
    public final /* synthetic */ int f51343u;

    /* renamed from: v */
    public final /* synthetic */ int f51344v;

    /* renamed from: w */
    public final /* synthetic */ double f51345w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12169S0(double d8, C12221l1 c12221l1, int i8, int i9, double d9, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51341s = d8;
        this.f51342t = c12221l1;
        this.f51343u = i8;
        this.f51344v = i9;
        this.f51345w = d9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12169S0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12169S0(this.f51341s, this.f51342t, this.f51343u, this.f51344v, this.f51345w, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005a, code lost:
    
        if (r14 == r0) goto L20;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C12169S0 c12169s0;
        int i8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f51340r;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            int i10 = (int) this.f51341s;
            this.f51339q = i10;
            this.f51340r = 1;
            obj = C12221l1.m19392a(this.f51342t, this.f51343u, this.f51344v, i10, this.f51345w, this);
            c12169s0 = this;
            if (obj != enumC2975a) {
                i8 = i10;
            }
            return enumC2975a;
        }
        if (i9 != 1) {
            if (i9 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return (SkipTimes) obj;
        }
        int i11 = this.f51339q;
        AbstractC4759u.m7881Y(obj);
        c12169s0 = this;
        i8 = i11;
        SkipTimes skipTimes = (SkipTimes) obj;
        if (skipTimes != null) {
            return skipTimes;
        }
        SkipTimes m4645c = c12169s0.f51342t.f51592e.m4645c(c12169s0.f51345w, c12169s0.f51344v, i8);
        if (m4645c != null) {
            return m4645c;
        }
        c12169s0.f51340r = 2;
        obj = C12221l1.m19393b(c12169s0.f51342t, c12169s0.f51344v, i8, c12169s0.f51345w, c12169s0);
    }
}

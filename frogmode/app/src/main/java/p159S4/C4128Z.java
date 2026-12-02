package p159S4;

import p041E6.C0900B;
import p070I0.C1660z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p302i7.AbstractC8384f;
import p342n0.C10257p;
import p433y0.C12056c;
import p433y0.InterfaceC12055b;

/* renamed from: S4.Z */
/* loaded from: classes3.dex */
public final class C4128Z extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public boolean f15249q;

    /* renamed from: r */
    public int f15250r;

    /* renamed from: s */
    public /* synthetic */ Object f15251s;

    /* renamed from: t */
    public final /* synthetic */ C3679c f15252t;

    /* renamed from: u */
    public final /* synthetic */ boolean f15253u;

    /* renamed from: v */
    public final /* synthetic */ boolean f15254v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC12055b f15255w;

    /* renamed from: x */
    public final /* synthetic */ C10257p f15256x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4128Z(C3679c c3679c, boolean z8, boolean z9, InterfaceC12055b interfaceC12055b, C10257p c10257p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f15252t = c3679c;
        this.f15253u = z8;
        this.f15254v = z9;
        this.f15255w = interfaceC12055b;
        this.f15256x = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4128Z) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4128Z c4128z = new C4128Z(this.f15252t, this.f15253u, this.f15254v, this.f15255w, this.f15256x, interfaceC2717d);
        c4128z.f15251s = obj;
        return c4128z;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(1:(1:4)(2:15|16))(4:17|(4:23|(1:25)(1:30)|26|(1:28)(1:29))|9|10)|5|6|7|8|9|10) */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005a, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005b, code lost:
    
        p174U3.AbstractC4759u.m7903z(r5);
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        boolean z8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f15250r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f15251s;
            if (this.f15252t.m6847i() && this.f15253u && !this.f15254v) {
                C1660z c1660z = ((C12056c) this.f15255w).f50849a.f5684o;
                boolean requestFocusFromTouch = c1660z.isInTouchMode() ? c1660z.requestFocusFromTouch() : true;
                this.f15251s = interfaceC7631D;
                this.f15249q = requestFocusFromTouch;
                this.f15250r = 1;
                if (AbstractC8384f.m14014c(this) == enumC2975a) {
                    return enumC2975a;
                }
                z8 = requestFocusFromTouch;
            }
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        z8 = this.f15249q;
        AbstractC4759u.m7881Y(obj);
        this.f15256x.m16366b();
        C3057n0.f11008a.m5415e("Detail primary action focus requested keyboardMode=" + z8);
        return C0900B.f3255a;
    }
}

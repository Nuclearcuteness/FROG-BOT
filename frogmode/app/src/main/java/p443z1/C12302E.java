package p443z1;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: z1.E */
/* loaded from: classes.dex */
public final class C12302E extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f51990q;

    /* renamed from: r */
    public final /* synthetic */ C12309L f51991r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12302E(C12309L c12309l, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51991r = c12309l;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12302E) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12302E(this.f51991r, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        if (r6 == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003a, code lost:
    
        if (r4.m19556h(r5) == r0) goto L22;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51990q;
        C12309L c12309l = this.f51991r;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                if (c12309l.f52025t.m19565b() instanceof C12319W) {
                    return c12309l.f52025t.m19565b();
                }
                this.f51990q = 1;
            } else {
                if (i8 != 1) {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return (AbstractC12334f0) obj;
                }
                AbstractC4759u.m7881Y(obj);
            }
            this.f51990q = 2;
            obj = C12309L.m19553e(c12309l, false, this);
        } catch (Throwable th) {
            return new C12321Y(-1, th);
        }
    }
}

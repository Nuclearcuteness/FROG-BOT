package p125O4;

import java.util.Collection;
import java.util.Iterator;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: O4.x0 */
/* loaded from: classes3.dex */
public final class C3463x0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f12511q;

    /* renamed from: r */
    public /* synthetic */ Object f12512r;

    public C3463x0() {
        super(2, null);
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3463x0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3463x0 c3463x0 = new C3463x0(2, interfaceC2717d);
        c3463x0.f12512r = obj;
        return c3463x0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0031 -> B:5:0x0034). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f12511q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = (InterfaceC7631D) this.f12512r;
            if (AbstractC7635F.m13242w(interfaceC7631D)) {
            }
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC7631D = (InterfaceC7631D) this.f12512r;
        AbstractC4759u.m7881Y(obj);
        C3467y0 c3467y0 = C3467y0.f12539a;
        C3467y0.m6266u();
        Iterable iterable = (Iterable) C3467y0.f12542d.getValue();
        if ((iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((C3374e0) it.next()).f12178d == EnumC3399j0.f12288n) {
                    if (AbstractC7635F.m13242w(interfaceC7631D)) {
                        this.f12512r = interfaceC7631D;
                        this.f12511q = 1;
                        if (AbstractC7635F.m13231l(1000L, this) == enumC2975a) {
                            return enumC2975a;
                        }
                        C3467y0 c3467y02 = C3467y0.f12539a;
                        C3467y0.m6266u();
                        Iterable iterable2 = (Iterable) C3467y0.f12542d.getValue();
                        if (iterable2 instanceof Collection) {
                        }
                        Iterator it2 = iterable2.iterator();
                        while (it2.hasNext()) {
                        }
                    }
                }
            }
        }
        return C0900B.f3255a;
    }
}

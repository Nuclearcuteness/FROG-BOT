package p320k5;

import android.content.Context;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: k5.Z2 */
/* loaded from: classes3.dex */
public final class C9221Z2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f38866q;

    /* renamed from: r */
    public final /* synthetic */ Context f38867r;

    /* renamed from: s */
    public final /* synthetic */ C9132P2 f38868s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9221Z2(InterfaceC2717d interfaceC2717d, Context context, C9132P2 c9132p2) {
        super(2, interfaceC2717d);
        this.f38867r = context;
        this.f38868s = c9132p2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9221Z2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9221Z2(interfaceC2717d, this.f38867r, this.f38868s);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object obj2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38866q;
        C9132P2 c9132p2 = this.f38868s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C9466z1 c9466z1 = C9466z1.f39967a;
                Context context = this.f38867r;
                this.f38866q = 1;
                obj = c9466z1.m15722t(context, c9132p2, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            obj2 = (List) obj;
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception unused) {
            obj2 = C1157z.f3959m;
        }
        return new C0911j(new Integer(c9132p2.f38350a), obj2);
    }
}

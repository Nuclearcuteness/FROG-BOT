package p320k5;

import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: k5.d0 */
/* loaded from: classes3.dex */
public final class C9258d0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f39026q;

    /* renamed from: r */
    public final /* synthetic */ AbstractC3103i f39027r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C9258d0(InterfaceC5042c interfaceC5042c, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39027r = (AbstractC3103i) interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9258d0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [M6.i, V6.c] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9258d0(this.f39027r, interfaceC2717d);
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [M6.i, V6.c] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39026q;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                ?? r42 = this.f39027r;
                this.f39026q = 1;
                obj = r42.mo350c(this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            return (List) obj;
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception unused) {
            return C1157z.f3959m;
        }
    }
}

package p091K4;

import java.util.concurrent.atomic.AtomicBoolean;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: K4.S3 */
/* loaded from: classes3.dex */
public final class C2248S3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f8152q;

    /* renamed from: r */
    public final /* synthetic */ AtomicBoolean f8153r;

    /* renamed from: s */
    public final /* synthetic */ C2382c4 f8154s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2248S3(AtomicBoolean atomicBoolean, C2382c4 c2382c4, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8153r = atomicBoolean;
        this.f8154s = c2382c4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2248S3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2248S3(this.f8153r, this.f8154s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f8152q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f8152q = 1;
            if (AbstractC7635F.m13231l(5000L, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        C2382c4.m4536Y(this.f8153r, this.f8154s);
        return C0900B.f3255a;
    }
}

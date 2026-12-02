package p166T3;

import androidx.work.CoroutineWorker;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: T3.g */
/* loaded from: classes.dex */
public final class C4506g extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f17449q;

    /* renamed from: r */
    public final /* synthetic */ CoroutineWorker f17450r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4506g(CoroutineWorker coroutineWorker, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f17450r = coroutineWorker;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4506g) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4506g(this.f17450r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f17449q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        this.f17449q = 1;
        Object mo10806d = this.f17450r.mo10806d(this);
        return mo10806d == enumC2975a ? enumC2975a : mo10806d;
    }
}

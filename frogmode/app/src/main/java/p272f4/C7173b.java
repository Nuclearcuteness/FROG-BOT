package p272f4;

import androidx.work.impl.workers.ConstraintTrackingWorker;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: f4.b */
/* loaded from: classes3.dex */
public final class C7173b extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f28861q;

    /* renamed from: r */
    public final /* synthetic */ ConstraintTrackingWorker f28862r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7173b(ConstraintTrackingWorker constraintTrackingWorker, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f28862r = constraintTrackingWorker;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7173b) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7173b(this.f28862r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f28861q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        this.f28861q = 1;
        Object m10838h = ConstraintTrackingWorker.m10838h(this.f28862r, this);
        return m10838h == enumC2975a ? enumC2975a : m10838h;
    }
}

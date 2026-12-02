package p300i5;

import java.io.Serializable;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5146l0;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10102f;
import p437y4.C12221l1;

/* renamed from: i5.A7 */
/* loaded from: classes3.dex */
public final class C7802A7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f31966q;

    /* renamed from: r */
    public /* synthetic */ Object f31967r;

    /* renamed from: s */
    public final /* synthetic */ C7851F6 f31968s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7802A7(C7851F6 c7851f6, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f31968s = c7851f6;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7802A7) mo4m((InterfaceC2717d) obj2, (C5146l0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7802A7 c7802a7 = new C7802A7(this.f31968s, interfaceC2717d);
        c7802a7.f31967r = obj;
        return c7802a7;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C5146l0 c5146l0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f31966q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C5146l0 c5146l02 = (C5146l0) this.f31967r;
            C12221l1 c12221l1 = AbstractC10102f.f43269a;
            if (c12221l1 == null) {
                AbstractC5444k.m9032l("repository");
                throw null;
            }
            C7851F6 c7851f6 = this.f31968s;
            this.f31967r = c5146l02;
            this.f31966q = 1;
            Serializable m19417V = c12221l1.m19417V(c7851f6.f32269g, this);
            if (m19417V == enumC2975a) {
                return enumC2975a;
            }
            c5146l0 = c5146l02;
            obj = m19417V;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5146l0 = (C5146l0) this.f31967r;
            AbstractC4759u.m7881Y(obj);
        }
        c5146l0.setValue(obj);
        return C0900B.f3255a;
    }
}

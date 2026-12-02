package p437y4;

import java.util.ArrayList;
import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;

/* renamed from: y4.l */
/* loaded from: classes3.dex */
public final class C12219l extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f51579q;

    /* renamed from: r */
    public final /* synthetic */ C12234q f51580r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12219l(C12234q c12234q, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51580r = c12234q;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12219l) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12219l(this.f51580r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51579q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            Set set = C12234q.f51674g;
            InterfaceC7641I interfaceC7641I = (InterfaceC7641I) this.f51580r.f51678d.getValue();
            this.f51579q = 1;
            obj = interfaceC7641I.mo13253A(this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) obj) {
            if (!((C12243t) obj2).f51739k.contains("Hentai")) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}

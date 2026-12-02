package p248c5;

import com.anilili.data.model.MediaPage;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p437y4.C12220l0;
import p437y4.C12221l1;

/* renamed from: c5.J */
/* loaded from: classes3.dex */
public final class C6527J extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f26364q;

    /* renamed from: r */
    public /* synthetic */ int f26365r;

    /* renamed from: s */
    public final /* synthetic */ C6532O f26366s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6527J(C6532O c6532o, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f26366s = c6532o;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6527J) mo4m((InterfaceC2717d) obj2, Integer.valueOf(((Number) obj).intValue()))).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C6527J c6527j = new C6527J(this.f26366s, interfaceC2717d);
        c6527j.f26365r = ((Number) obj).intValue();
        return c6527j;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f26364q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            int i9 = this.f26365r;
            C12221l1 c12221l1 = this.f26366s.f26379c;
            this.f26364q = 1;
            c12221l1.getClass();
            obj = c12221l1.m19406D("random:v1:" + i9, 14400000L, false, new C12220l0(c12221l1, i9, null, 3), this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return ((MediaPage) obj).getItems();
    }
}

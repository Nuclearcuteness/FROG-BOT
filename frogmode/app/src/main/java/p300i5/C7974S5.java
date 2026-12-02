package p300i5;

import java.util.ArrayList;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p449z7.C12470D;

/* renamed from: i5.S5 */
/* loaded from: classes3.dex */
public final class C7974S5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f33329q;

    /* renamed from: r */
    public final /* synthetic */ ArrayList f33330r;

    /* renamed from: s */
    public final /* synthetic */ String f33331s;

    /* renamed from: t */
    public final /* synthetic */ C12470D f33332t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7974S5(ArrayList arrayList, String str, C12470D c12470d, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33330r = arrayList;
        this.f33331s = str;
        this.f33332t = c12470d;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7974S5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7974S5(this.f33330r, this.f33331s, this.f33332t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f33329q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C7965R5 c7965r5 = new C7965R5(this.f33330r, this.f33331s, this.f33332t, null);
        this.f33329q = 1;
        Object m13230k = AbstractC7635F.m13230k(c7965r5, this);
        return m13230k == enumC2975a ? enumC2975a : m13230k;
    }
}

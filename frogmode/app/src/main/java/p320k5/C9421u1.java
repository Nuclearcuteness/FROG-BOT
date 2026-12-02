package p320k5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;

/* renamed from: k5.u1 */
/* loaded from: classes3.dex */
public final class C9421u1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Iterator f39776q;

    /* renamed from: r */
    public Collection f39777r;

    /* renamed from: s */
    public int f39778s;

    /* renamed from: t */
    public /* synthetic */ Object f39779t;

    /* renamed from: u */
    public final /* synthetic */ List f39780u;

    /* renamed from: v */
    public final /* synthetic */ String f39781v;

    /* renamed from: w */
    public final /* synthetic */ List f39782w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9421u1(List list, String str, List list2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39780u = list;
        this.f39781v = str;
        this.f39782w = list2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9421u1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9421u1 c9421u1 = new C9421u1(this.f39780u, this.f39781v, this.f39782w, interfaceC2717d);
        c9421u1.f39779t = obj;
        return c9421u1;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0064  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x007c -> B:5:0x007f). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Iterator it;
        List list;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39778s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f39779t;
            List list2 = this.f39780u;
            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9412t1((C9132P2) it2.next(), this.f39781v, null), 3));
            }
            it = arrayList.iterator();
            list = this.f39782w;
            if (it.hasNext()) {
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list3 = this.f39777r;
            it = this.f39776q;
            list = (List) this.f39779t;
            AbstractC4759u.m7881Y(obj);
            AbstractC1154w.m2361v0(list3, (Iterable) obj);
            if (it.hasNext()) {
                InterfaceC7641I interfaceC7641I = (InterfaceC7641I) it.next();
                list3 = list;
                this.f39779t = list;
                this.f39776q = it;
                this.f39777r = list3;
                this.f39778s = 1;
                obj = interfaceC7641I.mo13253A(this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
                AbstractC1154w.m2361v0(list3, (Iterable) obj);
                if (it.hasNext()) {
                    return C0900B.f3255a;
                }
            }
        }
    }
}

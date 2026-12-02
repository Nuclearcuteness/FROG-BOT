package p320k5;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: k5.a3 */
/* loaded from: classes3.dex */
public final class C9231a3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f38904q;

    /* renamed from: r */
    public /* synthetic */ Object f38905r;

    /* renamed from: s */
    public final /* synthetic */ List f38906s;

    /* renamed from: t */
    public final /* synthetic */ Context f38907t;

    /* renamed from: u */
    public final /* synthetic */ Map f38908u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9231a3(List list, Context context, Map map, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38906s = list;
        this.f38907t = context;
        this.f38908u = map;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9231a3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9231a3 c9231a3 = new C9231a3(this.f38906s, this.f38907t, this.f38908u, interfaceC2717d);
        c9231a3.f38905r = obj;
        return c9231a3;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38904q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f38905r;
            List list = this.f38906s;
            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9221Z2(null, this.f38907t, (C9132P2) it.next()), 3));
            }
            this.f38904q = 1;
            obj = AbstractC7635F.m13225f(arrayList, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        for (C0911j c0911j : (Iterable) obj) {
            int intValue = ((Number) c0911j.f3268m).intValue();
            List list2 = (List) c0911j.f3269n;
            this.f38908u.put(new Integer(intValue), list2);
        }
        return C0900B.f3255a;
    }
}

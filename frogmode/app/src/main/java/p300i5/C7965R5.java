package p300i5;

import com.anilili.data.model.SubtitleItem;
import java.util.ArrayList;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p449z7.C12470D;

/* renamed from: i5.R5 */
/* loaded from: classes3.dex */
public final class C7965R5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f33281q;

    /* renamed from: r */
    public /* synthetic */ Object f33282r;

    /* renamed from: s */
    public final /* synthetic */ ArrayList f33283s;

    /* renamed from: t */
    public final /* synthetic */ String f33284t;

    /* renamed from: u */
    public final /* synthetic */ C12470D f33285u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7965R5(ArrayList arrayList, String str, C12470D c12470d, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33283s = arrayList;
        this.f33284t = str;
        this.f33285u = c12470d;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7965R5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7965R5 c7965r5 = new C7965R5(this.f33283s, this.f33284t, this.f33285u, interfaceC2717d);
        c7965r5.f33282r = obj;
        return c7965r5;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f33281q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f33282r;
            ArrayList arrayList = this.f33283s;
            ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
            int size = arrayList.size();
            int i9 = 0;
            while (i9 < size) {
                Object obj2 = arrayList.get(i9);
                i9++;
                arrayList2.add(AbstractC7635F.m13224e(interfaceC7631D, AbstractC7655P.f31476b, null, new C7957Q5((SubtitleItem) obj2, this.f33284t, this.f33285u, null), 2));
            }
            this.f33281q = 1;
            obj = AbstractC7635F.m13225f(arrayList2, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return AbstractC1147p.m2337w1(AbstractC1147p.m2297I0((Iterable) obj));
    }
}

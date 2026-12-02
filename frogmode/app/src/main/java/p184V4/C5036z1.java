package p184V4;

import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p150R4.AbstractC3780G1;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p277g0.C7368u;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10102f;
import p437y4.C12221l1;

/* renamed from: V4.z1 */
/* loaded from: classes3.dex */
public final class C5036z1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C7368u f20443q;

    /* renamed from: r */
    public Iterator f20444r;

    /* renamed from: s */
    public Integer f20445s;

    /* renamed from: t */
    public C7368u f20446t;

    /* renamed from: u */
    public int f20447u;

    /* renamed from: v */
    public final /* synthetic */ Object f20448v;

    /* renamed from: w */
    public final /* synthetic */ C7368u f20449w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5036z1(List list, C7368u c7368u, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f20448v = list;
        this.f20449w = c7368u;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5036z1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5036z1(this.f20448v, this.f20449w, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0062  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0086 -> B:5:0x0088). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C7368u c7368u;
        C7368u c7368u2;
        Iterator it;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f20447u;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            Iterable iterable = (Iterable) this.f20448v;
            ArrayList arrayList = new ArrayList();
            Iterator it2 = iterable.iterator();
            while (true) {
                boolean hasNext = it2.hasNext();
                c7368u = this.f20449w;
                if (!hasNext) {
                    break;
                }
                Object next = it2.next();
                Media media = (Media) next;
                if (AbstractC3780G1.m7030j0(media) == null && !c7368u.containsKey(new Integer(media.getId()))) {
                    arrayList.add(next);
                }
            }
            Iterator it3 = arrayList.iterator();
            c7368u2 = c7368u;
            it = it3;
            if (it.hasNext()) {
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7368u2 = this.f20446t;
            Integer num = this.f20445s;
            it = this.f20444r;
            C7368u c7368u3 = this.f20443q;
            AbstractC4759u.m7881Y(obj);
            c7368u2.put(num, obj);
            c7368u2 = c7368u3;
            if (it.hasNext()) {
                Media media2 = (Media) it.next();
                Integer num2 = new Integer(media2.getId());
                C12221l1 c12221l1 = AbstractC10102f.f43269a;
                if (c12221l1 == null) {
                    AbstractC5444k.m9032l("repository");
                    throw null;
                }
                this.f20443q = c7368u2;
                this.f20444r = it;
                this.f20445s = num2;
                this.f20446t = c7368u2;
                this.f20447u = 1;
                obj = c12221l1.m19446t(media2, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
                num = num2;
                c7368u3 = c7368u2;
                c7368u2.put(num, obj);
                c7368u2 = c7368u3;
                if (it.hasNext()) {
                    return C0900B.f3255a;
                }
            }
        }
    }
}

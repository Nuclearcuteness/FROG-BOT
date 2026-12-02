package p184V4;

import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p277g0.C7368u;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10102f;
import p359p0.C10505M;
import p437y4.C12221l1;

/* renamed from: V4.b0 */
/* loaded from: classes3.dex */
public final class C4963b0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C7368u f19953q;

    /* renamed from: r */
    public Iterator f19954r;

    /* renamed from: s */
    public Integer f19955s;

    /* renamed from: t */
    public C7368u f19956t;

    /* renamed from: u */
    public int f19957u;

    /* renamed from: v */
    public final /* synthetic */ boolean f19958v;

    /* renamed from: w */
    public final /* synthetic */ int f19959w;

    /* renamed from: x */
    public final /* synthetic */ List f19960x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f19961y;

    /* renamed from: z */
    public final /* synthetic */ C7368u f19962z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4963b0(boolean z8, int i8, List list, InterfaceC5122Z interfaceC5122Z, C7368u c7368u, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f19958v = z8;
        this.f19959w = i8;
        this.f19960x = list;
        this.f19961y = interfaceC5122Z;
        this.f19962z = c7368u;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4963b0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f19961y;
        return new C4963b0(this.f19958v, this.f19959w, this.f19960x, interfaceC5122Z, this.f19962z, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x00c9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x00ed -> B:5:0x00ee). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C7368u c7368u;
        Iterator it;
        int i8 = 0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f19957u;
        C0900B c0900b = C0900B.f3255a;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC5122Z interfaceC5122Z = this.f19961y;
            C10505M c10505m = AbstractC4912E0.f19679a;
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue() && !this.f19958v) {
                int i10 = this.f19959w;
                Integer num = new Integer(i10);
                List list = this.f19960x;
                List m2295G0 = AbstractC1147p.m2295G0(AbstractC1148q.m2345h0(num, new Integer(AbstractC4912E0.m8178o(i10, list.size()))));
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2295G0, 10));
                Iterator it2 = m2295G0.iterator();
                while (it2.hasNext()) {
                    arrayList.add(new Integer(((Media) list.get(((Number) it2.next()).intValue())).getId()));
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                while (true) {
                    c7368u = this.f19962z;
                    if (i8 >= size) {
                        break;
                    }
                    Object obj2 = arrayList.get(i8);
                    i8++;
                    if (!c7368u.containsKey(new Integer(((Number) obj2).intValue()))) {
                        arrayList2.add(obj2);
                    }
                }
                it = arrayList2.iterator();
                r0 = c7368u;
                if (it.hasNext()) {
                }
            }
            return c0900b;
        }
        if (i9 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C7368u c7368u2 = this.f19956t;
        Integer num2 = this.f19955s;
        it = this.f19954r;
        c7368u = this.f19953q;
        AbstractC4759u.m7881Y(obj);
        c7368u2.put(num2, obj);
        c7368u2 = c7368u;
        if (it.hasNext()) {
            int intValue = ((Number) it.next()).intValue();
            num2 = new Integer(intValue);
            C12221l1 c12221l1 = AbstractC10102f.f43269a;
            if (c12221l1 == null) {
                AbstractC5444k.m9032l("repository");
                throw null;
            }
            this.f19953q = c7368u2;
            this.f19954r = it;
            this.f19955s = num2;
            this.f19956t = c7368u2;
            this.f19957u = 1;
            obj = c12221l1.m19417V(intValue, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
            c7368u = c7368u2;
            c7368u2.put(num2, obj);
            c7368u2 = c7368u;
            if (it.hasNext()) {
            }
        }
        return c0900b;
    }
}

package p184V4;

import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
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
import p437y4.C12221l1;

/* renamed from: V4.B1 */
/* loaded from: classes3.dex */
public final class C4904B1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C7368u f19637q;

    /* renamed from: r */
    public Iterator f19638r;

    /* renamed from: s */
    public Integer f19639s;

    /* renamed from: t */
    public C7368u f19640t;

    /* renamed from: u */
    public int f19641u;

    /* renamed from: v */
    public final /* synthetic */ Object f19642v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f19643w;

    /* renamed from: x */
    public final /* synthetic */ C7368u f19644x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4904B1(List list, InterfaceC5122Z interfaceC5122Z, C7368u c7368u, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f19642v = list;
        this.f19643w = interfaceC5122Z;
        this.f19644x = c7368u;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4904B1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4904B1(this.f19642v, this.f19643w, this.f19644x, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0070  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0098 -> B:5:0x009a). Please report as a decompilation issue!!! */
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
        int i8 = this.f19641u;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC5122Z interfaceC5122Z = this.f19643w;
            float f8 = AbstractC4925I1.f19757a;
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                Iterable iterable = (Iterable) this.f19642v;
                ArrayList arrayList = new ArrayList();
                Iterator it2 = iterable.iterator();
                while (true) {
                    boolean hasNext = it2.hasNext();
                    c7368u = this.f19644x;
                    if (!hasNext) {
                        break;
                    }
                    Object next = it2.next();
                    if (!c7368u.containsKey(new Integer(((Media) next).getId()))) {
                        arrayList.add(next);
                    }
                }
                Iterator it3 = arrayList.iterator();
                c7368u2 = c7368u;
                it = it3;
                if (it.hasNext()) {
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c7368u2 = this.f19640t;
        Integer num = this.f19639s;
        it = this.f19638r;
        C7368u c7368u3 = this.f19637q;
        AbstractC4759u.m7881Y(obj);
        c7368u2.put(num, obj);
        c7368u2 = c7368u3;
        if (it.hasNext()) {
            Media media = (Media) it.next();
            Integer num2 = new Integer(media.getId());
            C12221l1 c12221l1 = AbstractC10102f.f43269a;
            if (c12221l1 == null) {
                AbstractC5444k.m9032l("repository");
                throw null;
            }
            int id = media.getId();
            this.f19637q = c7368u2;
            this.f19638r = it;
            this.f19639s = num2;
            this.f19640t = c7368u2;
            this.f19641u = 1;
            obj = c12221l1.m19417V(id, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
            num = num2;
            c7368u3 = c7368u2;
            c7368u2.put(num, obj);
            c7368u2 = c7368u3;
            if (it.hasNext()) {
            }
        }
        return c0900b;
    }
}

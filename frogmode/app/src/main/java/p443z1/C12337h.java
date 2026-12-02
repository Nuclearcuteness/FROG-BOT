package p443z1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p248c5.C6528K;

/* renamed from: z1.h */
/* loaded from: classes.dex */
public final class C12337h extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Iterator f52104q;

    /* renamed from: r */
    public Object f52105r;

    /* renamed from: s */
    public int f52106s;

    /* renamed from: t */
    public /* synthetic */ Object f52107t;

    /* renamed from: u */
    public final /* synthetic */ List f52108u;

    /* renamed from: v */
    public final /* synthetic */ ArrayList f52109v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12337h(List list, ArrayList arrayList, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f52108u = list;
        this.f52109v = arrayList;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12337h) mo4m((InterfaceC2717d) obj2, obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12337h c12337h = new C12337h(this.f52108u, this.f52109v, interfaceC2717d);
        c12337h.f52107t = obj;
        return c12337h;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Iterator it;
        List list;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f52106s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            obj = this.f52107t;
            it = this.f52108u.iterator();
            list = this.f52109v;
        } else if (i8 == 1) {
            Object obj2 = this.f52105r;
            Iterator it2 = this.f52104q;
            List list2 = (List) this.f52107t;
            AbstractC4759u.m7881Y(obj);
            if (((Boolean) obj).booleanValue()) {
                list2.add(new C6528K());
                this.f52107t = list2;
                this.f52104q = it2;
                this.f52105r = null;
                this.f52106s = 2;
                throw null;
            }
            obj = obj2;
            it = it2;
            list = list2;
        } else {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.f52104q;
            list = (List) this.f52107t;
            AbstractC4759u.m7881Y(obj);
        }
        if (!it.hasNext()) {
            return obj;
        }
        if (it.next() != null) {
            throw new ClassCastException();
        }
        this.f52107t = list;
        this.f52104q = it;
        this.f52105r = obj;
        this.f52106s = 1;
        throw null;
    }
}

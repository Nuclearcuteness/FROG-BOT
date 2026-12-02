package p091K4;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1154w;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: K4.v0 */
/* loaded from: classes3.dex */
public final class C2644v0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C2379c1 f9482q;

    /* renamed from: r */
    public Collection f9483r;

    /* renamed from: s */
    public Iterator f9484s;

    /* renamed from: t */
    public int f9485t;

    /* renamed from: u */
    public final /* synthetic */ ArrayList f9486u;

    /* renamed from: v */
    public final /* synthetic */ C2379c1 f9487v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2644v0(C2379c1 c2379c1, InterfaceC2717d interfaceC2717d, ArrayList arrayList) {
        super(2, interfaceC2717d);
        this.f9486u = arrayList;
        this.f9487v = c2379c1;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2644v0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2644v0(this.f9487v, interfaceC2717d, this.f9486u);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0051 -> B:5:0x0054). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C2379c1 c2379c1;
        Collection collection;
        Iterator it;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f9485t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            ArrayList m2293E0 = AbstractC1147p.m2293E0(this.f9486u, 42);
            ArrayList arrayList = new ArrayList();
            Iterator it2 = m2293E0.iterator();
            c2379c1 = this.f9487v;
            collection = arrayList;
            it = it2;
            if (it.hasNext()) {
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.f9484s;
            collection = this.f9483r;
            c2379c1 = this.f9482q;
            AbstractC4759u.m7881Y(obj);
            AbstractC1154w.m2361v0(collection, (Iterable) obj);
            if (it.hasNext()) {
                List list = (List) it.next();
                this.f9482q = c2379c1;
                this.f9483r = collection;
                this.f9484s = it;
                this.f9485t = 1;
                obj = C2379c1.m4506a(c2379c1, list, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
                AbstractC1154w.m2361v0(collection, (Iterable) obj);
                if (it.hasNext()) {
                    return (List) collection;
                }
            }
        }
    }
}

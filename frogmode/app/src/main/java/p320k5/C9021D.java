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

/* renamed from: k5.D */
/* loaded from: classes3.dex */
public final class C9021D extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Iterator f37757q;

    /* renamed from: r */
    public C9278f0 f37758r;

    /* renamed from: s */
    public int f37759s;

    /* renamed from: t */
    public /* synthetic */ Object f37760t;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9021D) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9021D c9021d = new C9021D(2, interfaceC2717d);
        c9021d.f37760t = obj;
        return c9021d;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0065  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0077 -> B:5:0x007a). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Iterator it;
        Collection collection;
        C9278f0 c9278f0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f37759s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f37760t;
            List list = C9278f0.f39118i;
            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9012C((C9365o) it2.next(), null), 3));
            }
            C9278f0 c9278f02 = C9278f0.f39110a;
            ArrayList arrayList2 = new ArrayList();
            it = arrayList.iterator();
            collection = arrayList2;
            c9278f0 = c9278f02;
            if (it.hasNext()) {
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c9278f0 = this.f37758r;
            it = this.f37757q;
            collection = (Collection) this.f37760t;
            AbstractC4759u.m7881Y(obj);
            AbstractC1154w.m2361v0(collection, (Iterable) obj);
            if (it.hasNext()) {
                InterfaceC7641I interfaceC7641I = (InterfaceC7641I) it.next();
                this.f37760t = collection;
                this.f37757q = it;
                this.f37758r = c9278f0;
                this.f37759s = 1;
                obj = interfaceC7641I.mo13253A(this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
                AbstractC1154w.m2361v0(collection, (Iterable) obj);
                if (it.hasNext()) {
                    C9278f0 c9278f03 = C9278f0.f39110a;
                    c9278f0.getClass();
                    return AbstractC9375p0.m15596g((List) collection);
                }
            }
        }
    }
}

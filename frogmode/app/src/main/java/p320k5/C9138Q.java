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
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;

/* renamed from: k5.Q */
/* loaded from: classes3.dex */
public final class C9138Q extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Iterator f38388q;

    /* renamed from: r */
    public int f38389r;

    /* renamed from: s */
    public /* synthetic */ Object f38390s;

    /* renamed from: t */
    public final /* synthetic */ List f38391t;

    /* renamed from: u */
    public final /* synthetic */ boolean f38392u;

    /* renamed from: v */
    public final /* synthetic */ String f38393v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9138Q(List list, boolean z8, String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38391t = list;
        this.f38392u = z8;
        this.f38393v = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9138Q) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9138Q c9138q = new C9138Q(this.f38391t, this.f38392u, this.f38393v, interfaceC2717d);
        c9138q.f38390s = obj;
        return c9138q;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x008a, code lost:
    
        if (r11 == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c8, code lost:
    
        if (r11 == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0093  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x008a -> B:12:0x008d). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Iterator it;
        Collection collection;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38389r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f38390s;
            List list = this.f38391t;
            if (list == null) {
                list = AbstractC4759u.m7871M(new Integer(0));
            }
            List list2 = list;
            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9129P(((Number) it2.next()).intValue(), this.f38393v, null), 3));
            }
            ArrayList arrayList2 = new ArrayList();
            it = arrayList.iterator();
            collection = arrayList2;
            if (it.hasNext()) {
            }
            return enumC2975a;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return (List) obj;
        }
        it = this.f38388q;
        collection = (Collection) this.f38390s;
        AbstractC4759u.m7881Y(obj);
        AbstractC1154w.m2361v0(collection, (Iterable) obj);
        if (it.hasNext()) {
            ArrayList m15596g = AbstractC9375p0.m15596g((List) collection);
            if (!this.f38392u || m15596g.isEmpty()) {
                return m15596g;
            }
            int size = m15596g.size();
            int i9 = 0;
            while (i9 < size) {
                Object obj2 = m15596g.get(i9);
                i9++;
                if (AbstractC7056w.m12391I0(((C9132P2) obj2).f38365p, "models-public|", false)) {
                    C9278f0 c9278f0 = C9278f0.f39110a;
                    this.f38390s = null;
                    this.f38388q = null;
                    this.f38389r = 2;
                    obj = C9278f0.m15417b(m15596g, this);
                }
            }
            return m15596g;
        }
        InterfaceC7641I interfaceC7641I = (InterfaceC7641I) it.next();
        this.f38390s = collection;
        this.f38388q = it;
        this.f38389r = 1;
        obj = interfaceC7641I.mo13253A(this);
        return enumC2975a;
    }
}

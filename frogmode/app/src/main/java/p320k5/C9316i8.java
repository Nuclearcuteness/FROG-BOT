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

/* renamed from: k5.i8 */
/* loaded from: classes3.dex */
public final class C9316i8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f39253q;

    /* renamed from: r */
    public /* synthetic */ Object f39254r;

    /* renamed from: s */
    public final /* synthetic */ List f39255s;

    /* renamed from: t */
    public final /* synthetic */ List f39256t;

    /* renamed from: u */
    public final /* synthetic */ EnumC9062H4 f39257u;

    /* renamed from: v */
    public final /* synthetic */ int f39258v;

    /* renamed from: w */
    public final /* synthetic */ String f39259w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9316i8(List list, List list2, EnumC9062H4 enumC9062H4, int i8, String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39255s = list;
        this.f39256t = list2;
        this.f39257u = enumC9062H4;
        this.f39258v = i8;
        this.f39259w = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9316i8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9316i8 c9316i8 = new C9316i8(this.f39255s, this.f39256t, this.f39257u, this.f39258v, this.f39259w, interfaceC2717d);
        c9316i8.f39254r = obj;
        return c9316i8;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Collection collection;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39253q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f39254r;
            List list = this.f39255s;
            List list2 = this.f39256t;
            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9306h8((C9099L5) it.next(), this.f39257u, this.f39258v, this.f39259w, null), 3));
            }
            this.f39254r = list;
            this.f39253q = 1;
            obj = AbstractC7635F.m13225f(arrayList, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
            collection = list;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            collection = (Collection) this.f39254r;
            AbstractC4759u.m7881Y(obj);
        }
        AbstractC1154w.m2361v0(collection, AbstractC1149r.m2355r0((Iterable) obj));
        return C0900B.f3255a;
    }
}

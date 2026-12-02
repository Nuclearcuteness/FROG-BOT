package p437y4;

import java.util.List;
import p041E6.C0900B;
import p041E6.C0914m;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p247c4.AbstractC6513v;
import p293h7.InterfaceC7631D;
import p349o.AbstractC10303E;
import p431x7.C11914c;

/* renamed from: y4.k */
/* loaded from: classes3.dex */
public final class C12216k extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f51568q;

    /* renamed from: r */
    public final /* synthetic */ C12234q f51569r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12216k(C12234q c12234q, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51569r = c12234q;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12216k) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12216k c12216k = new C12216k(this.f51569r, interfaceC2717d);
        c12216k.f51568q = obj;
        return c12216k;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        long currentTimeMillis = System.currentTimeMillis();
        C12234q c12234q = this.f51569r;
        try {
            m7903z = (List) AbstractC6513v.m11402G(c12234q.f51675a, "index.json", new C11914c(2, c12234q));
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("LocalCatalog failed to read index.json", m1988a);
            m7903z = C1157z.f3959m;
        }
        List list = (List) m7903z;
        C3057n0 c3057n0 = C3057n0.f11008a;
        int size = list.size();
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        StringBuilder sb = new StringBuilder("LocalCatalog loaded entries=");
        sb.append(size);
        sb.append(" in ");
        sb.append(currentTimeMillis2);
        AbstractC10303E.m16442F(sb, "ms", c3057n0);
        return list;
    }
}

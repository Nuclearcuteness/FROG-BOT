package p004A3;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p188W.InterfaceC5113U0;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p407v.C11400u0;
import p445z3.C12363D;
import p445z3.C12391m;

/* renamed from: A3.N */
/* loaded from: classes.dex */
public final class C0122N extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C11400u0 f471q;

    /* renamed from: r */
    public final /* synthetic */ C12363D f472r;

    /* renamed from: s */
    public final /* synthetic */ Map f473s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5113U0 f474t;

    /* renamed from: u */
    public final /* synthetic */ C0135i f475u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0122N(C11400u0 c11400u0, C12363D c12363d, Map map, InterfaceC5113U0 interfaceC5113U0, C0135i c0135i, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f471q = c11400u0;
        this.f472r = c12363d;
        this.f473s = map;
        this.f474t = interfaceC5113U0;
        this.f475u = c0135i;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0122N c0122n = (C0122N) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c0122n.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0122N(this.f471q, this.f472r, this.f473s, this.f474t, this.f475u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C11400u0 c11400u0 = this.f471q;
        Object mo5284c = c11400u0.f48374a.mo5284c();
        C5136g0 c5136g0 = c11400u0.f48377d;
        if (AbstractC5444k.m9023c(mo5284c, c5136g0.getValue())) {
            C12363D c12363d = this.f472r;
            if (((C12391m) c12363d.f52204g.m2253n()) == null || AbstractC5444k.m9023c(c5136g0.getValue(), (C12391m) c12363d.f52204g.m2253n())) {
                Iterator it = ((List) this.f474t.getValue()).iterator();
                while (it.hasNext()) {
                    this.f475u.m19616b().m19635b((C12391m) it.next());
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Map map = this.f473s;
                for (Map.Entry entry : map.entrySet()) {
                    if (!AbstractC5444k.m9023c(entry.getKey(), ((C12391m) c5136g0.getValue()).f52294r)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it2 = linkedHashMap.entrySet().iterator();
                while (it2.hasNext()) {
                    map.remove(((Map.Entry) it2.next()).getKey());
                }
            }
        }
        return C0900B.f3255a;
    }
}

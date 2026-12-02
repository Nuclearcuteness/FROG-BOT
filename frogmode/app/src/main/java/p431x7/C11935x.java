package p431x7;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p009B0.C0307x;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.C1120B;
import p141Q4.C3684h;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p304j$.util.concurrent.ConcurrentHashMap;
import p398t7.C11139c;
import p398t7.C11144h;
import p406u7.InterfaceC11321a;
import p414v7.AbstractC11572P;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11847d;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11854k;
import p423w7.C11866w;
import p423w7.C11869z;

/* renamed from: x7.x */
/* loaded from: classes3.dex */
public class C11935x extends AbstractC11913b {

    /* renamed from: f */
    public final C11869z f50408f;

    /* renamed from: g */
    public final SerialDescriptor f50409g;

    /* renamed from: h */
    public int f50410h;

    /* renamed from: i */
    public boolean f50411i;

    public /* synthetic */ C11935x(AbstractC11847d abstractC11847d, C11869z c11869z, String str, int i8) {
        this(abstractC11847d, c11869z, (i8 & 4) != 0 ? null : str, (SerialDescriptor) null);
    }

    @Override // p431x7.AbstractC11913b
    /* renamed from: F */
    public AbstractC11857n mo19114F(String str) {
        AbstractC5444k.m9028h(str, "tag");
        return (AbstractC11857n) AbstractC1125G.m2222a0(str, mo19128T());
    }

    @Override // p431x7.AbstractC11913b
    /* renamed from: R */
    public String mo19126R(SerialDescriptor serialDescriptor, int i8) {
        Object obj;
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        AbstractC11847d abstractC11847d = this.f50361c;
        AbstractC11931t.m19162o(serialDescriptor, abstractC11847d);
        String mo15779f = serialDescriptor.mo15779f(i8);
        if (this.f50363e.f50171i && !mo19128T().f50184m.keySet().contains(mo15779f)) {
            AbstractC5444k.m9028h(abstractC11847d, "<this>");
            C11932u c11932u = AbstractC11931t.f50397a;
            C3684h c3684h = new C3684h(serialDescriptor, 3, abstractC11847d);
            C0307x c0307x = abstractC11847d.f50145c;
            c0307x.getClass();
            Object m744w = c0307x.m744w(serialDescriptor, c11932u);
            if (m744w == null) {
                m744w = c3684h.mo15a();
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c0307x.f990n;
                Object obj2 = concurrentHashMap.get(serialDescriptor);
                if (obj2 == null) {
                    obj2 = new ConcurrentHashMap(2);
                    concurrentHashMap.put(serialDescriptor, obj2);
                }
                ((Map) obj2).put(c11932u, m744w);
            }
            Map map = (Map) m744w;
            Iterator it = mo19128T().f50184m.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                Integer num = (Integer) map.get((String) obj);
                if (num != null && num.intValue() == i8) {
                    break;
                }
            }
            String str = (String) obj;
            if (str != null) {
                return str;
            }
        }
        return mo15779f;
    }

    @Override // p431x7.AbstractC11913b
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public C11869z mo19128T() {
        return this.f50408f;
    }

    @Override // p431x7.AbstractC11913b, kotlinx.serialization.encoding.Decoder
    /* renamed from: a */
    public final InterfaceC11321a mo15789a(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        SerialDescriptor serialDescriptor2 = this.f50409g;
        if (serialDescriptor != serialDescriptor2) {
            return super.mo15789a(serialDescriptor);
        }
        AbstractC11857n m19115G = m19115G();
        String mo15775b = serialDescriptor2.mo15775b();
        if (m19115G instanceof C11869z) {
            return new C11935x(this.f50361c, (C11869z) m19115G, this.f50362d, serialDescriptor2);
        }
        throw AbstractC11931t.m19151d("Expected " + AbstractC5458y.m9035a(C11869z.class).m9017c() + ", but had " + AbstractC5458y.m9035a(m19115G.getClass()).m9017c() + " as the serialized body of " + mo15775b + " at element: " + m19130V(), m19115G.toString(), -1);
    }

    @Override // p431x7.AbstractC11913b, p406u7.InterfaceC11321a
    /* renamed from: b */
    public void mo16087b(SerialDescriptor serialDescriptor) {
        Set m2242U;
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        C11854k c11854k = this.f50363e;
        if (c11854k.f50164b || (serialDescriptor.mo15776c() instanceof C11139c)) {
            return;
        }
        AbstractC11847d abstractC11847d = this.f50361c;
        AbstractC11931t.m19162o(serialDescriptor, abstractC11847d);
        if (c11854k.f50171i) {
            Set m18851b = AbstractC11572P.m18851b(serialDescriptor);
            AbstractC5444k.m9028h(abstractC11847d, "<this>");
            Map map = (Map) abstractC11847d.f50145c.m744w(serialDescriptor, AbstractC11931t.f50397a);
            Set keySet = map != null ? map.keySet() : null;
            if (keySet == null) {
                keySet = C1120B.f3914m;
            }
            m2242U = AbstractC1130L.m2242U(m18851b, keySet);
        } else {
            m2242U = AbstractC11572P.m18851b(serialDescriptor);
        }
        for (String str : mo19128T().f50184m.keySet()) {
            if (!m2242U.contains(str) && !AbstractC5444k.m9023c(str, this.f50362d)) {
                String c11869z = mo19128T().toString();
                AbstractC5444k.m9028h(str, "key");
                AbstractC5444k.m9028h(c11869z, "input");
                StringBuilder m8452w = AbstractC5147m.m8452w("Encountered an unknown key '", str, "'.\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.\nCurrent input: ");
                m8452w.append((Object) AbstractC11931t.m19161n(c11869z, -1));
                throw AbstractC11931t.m19150c(-1, m8452w.toString());
            }
        }
    }

    @Override // p431x7.AbstractC11913b, kotlinx.serialization.encoding.Decoder
    /* renamed from: j */
    public final boolean mo15793j() {
        return !this.f50411i && super.mo15793j();
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: n */
    public int mo18536n(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        while (this.f50410h < serialDescriptor.mo15778e()) {
            int i8 = this.f50410h;
            this.f50410h = i8 + 1;
            String m19127S = m19127S(serialDescriptor, i8);
            int i9 = this.f50410h - 1;
            this.f50411i = false;
            boolean containsKey = mo19128T().containsKey(m19127S);
            AbstractC11847d abstractC11847d = this.f50361c;
            if (!containsKey) {
                boolean z8 = (abstractC11847d.f50143a.f50167e || serialDescriptor.mo15784l(i9) || !serialDescriptor.mo15783k(i9).mo15781i()) ? false : true;
                this.f50411i = z8;
                if (!z8) {
                    continue;
                }
            }
            if (this.f50363e.f50169g) {
                boolean mo15784l = serialDescriptor.mo15784l(i9);
                SerialDescriptor mo15783k = serialDescriptor.mo15783k(i9);
                if (!mo15784l || mo15783k.mo15781i() || !(mo19114F(m19127S) instanceof C11866w)) {
                    if (AbstractC5444k.m9023c(mo15783k.mo15776c(), C11144h.f47444f) && (!mo15783k.mo15781i() || !(mo19114F(m19127S) instanceof C11866w))) {
                        AbstractC11857n mo19114F = mo19114F(m19127S);
                        AbstractC11841E abstractC11841E = mo19114F instanceof AbstractC11841E ? (AbstractC11841E) mo19114F : null;
                        String m19048e = abstractC11841E != null ? AbstractC11858o.m19048e(abstractC11841E) : null;
                        if (m19048e != null) {
                            int m19158k = AbstractC11931t.m19158k(mo15783k, abstractC11847d, m19048e);
                            boolean z9 = !abstractC11847d.f50143a.f50167e && mo15783k.mo15781i();
                            if (m19158k == -3) {
                                if (!mo15784l && !z9) {
                                }
                            }
                        }
                    }
                }
            }
            return i9;
        }
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11935x(AbstractC11847d abstractC11847d, C11869z c11869z, String str, SerialDescriptor serialDescriptor) {
        super(abstractC11847d, str);
        AbstractC5444k.m9028h(abstractC11847d, "json");
        AbstractC5444k.m9028h(c11869z, "value");
        this.f50408f = c11869z;
        this.f50409g = serialDescriptor;
    }
}

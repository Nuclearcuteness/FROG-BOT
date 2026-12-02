package p414v7;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import p008B.AbstractC0203L;
import p050F6.AbstractC1125G;
import p195W6.AbstractC5444k;
import p398t7.AbstractC11141e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;

/* renamed from: v7.G */
/* loaded from: classes.dex */
public final class C11563G extends AbstractC11582a {

    /* renamed from: a */
    public final KSerializer f49177a;

    /* renamed from: b */
    public final KSerializer f49178b;

    /* renamed from: c */
    public final C11562F f49179c;

    public C11563G(KSerializer kSerializer, KSerializer kSerializer2) {
        AbstractC5444k.m9028h(kSerializer2, "vSerializer");
        this.f49177a = kSerializer;
        this.f49178b = kSerializer2;
        this.f49179c = new C11562F(kSerializer.getDescriptor(), kSerializer2.getDescriptor());
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: a */
    public final Object mo18845a() {
        return new LinkedHashMap();
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: b */
    public final int mo18846b(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        AbstractC5444k.m9028h(linkedHashMap, "<this>");
        return linkedHashMap.size() * 2;
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: c */
    public final Iterator mo18847c(Object obj) {
        Map map = (Map) obj;
        AbstractC5444k.m9028h(map, "<this>");
        return map.entrySet().iterator();
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: d */
    public final int mo18840d(Object obj) {
        Map map = (Map) obj;
        AbstractC5444k.m9028h(map, "<this>");
        return map.size();
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: f */
    public final void mo18841f(InterfaceC11321a interfaceC11321a, int i8, Object obj) {
        Map map = (Map) obj;
        AbstractC5444k.m9028h(map, "builder");
        KSerializer kSerializer = this.f49177a;
        C11562F c11562f = this.f49179c;
        Object mo16095u = interfaceC11321a.mo16095u(c11562f, i8, kSerializer, null);
        int mo18536n = interfaceC11321a.mo18536n(c11562f);
        if (mo18536n != i8 + 1) {
            throw new IllegalArgumentException(AbstractC0203L.m509j(i8, mo18536n, "Value must follow key in a map, index for key: ", ", returned index for value: ").toString());
        }
        boolean containsKey = map.containsKey(mo16095u);
        KSerializer kSerializer2 = this.f49178b;
        map.put(mo16095u, (!containsKey || (kSerializer2.getDescriptor().mo15776c() instanceof AbstractC11141e)) ? interfaceC11321a.mo16095u(c11562f, mo18536n, kSerializer2, null) : interfaceC11321a.mo16095u(c11562f, mo18536n, kSerializer2, AbstractC1125G.m2222a0(mo16095u, map)));
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: g */
    public final Object mo18842g(Object obj) {
        AbstractC5444k.m9028h(null, "<this>");
        return new LinkedHashMap((Map) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return this.f49179c;
    }

    @Override // p414v7.AbstractC11582a
    /* renamed from: h */
    public final Object mo18848h(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        AbstractC5444k.m9028h(linkedHashMap, "<this>");
        return linkedHashMap;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        int mo18840d = mo18840d(obj);
        C11562F c11562f = this.f49179c;
        InterfaceC11322b mo15805h = encoder.mo15805h(c11562f, mo18840d);
        Iterator mo18847c = mo18847c(obj);
        int i8 = 0;
        while (mo18847c.hasNext()) {
            Map.Entry entry = (Map.Entry) mo18847c.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i9 = i8 + 1;
            mo15805h.mo16154i(c11562f, i8, this.f49177a, key);
            i8 += 2;
            mo15805h.mo16154i(c11562f, i9, this.f49178b, value);
        }
        mo15805h.mo16153b(c11562f);
    }
}

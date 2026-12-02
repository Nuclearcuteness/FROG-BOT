package p383r7;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import p041E6.C0911j;
import p041E6.EnumC0909h;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p195W6.C5438e;
import p249c7.InterfaceC6563b;
import p329l5.C9804Y0;
import p406u7.InterfaceC11321a;
import p414v7.AbstractC11584b;
import p442z0.AbstractC12295c;

/* renamed from: r7.c */
/* loaded from: classes3.dex */
public final class C10807c extends AbstractC11584b {

    /* renamed from: a */
    public final C5438e f45995a;

    /* renamed from: b */
    public final List f45996b;

    /* renamed from: c */
    public final Object f45997c;

    /* renamed from: d */
    public final Map f45998d;

    /* renamed from: e */
    public final LinkedHashMap f45999e;

    public C10807c(String str, C5438e c5438e, InterfaceC6563b[] interfaceC6563bArr, KSerializer[] kSerializerArr, Annotation[] annotationArr) {
        this.f45995a = c5438e;
        this.f45996b = C1157z.f3959m;
        this.f45997c = AbstractC12295c.m19506A(EnumC0909h.f3265n, new C9804Y0(str, 17, this));
        if (interfaceC6563bArr.length != kSerializerArr.length) {
            throw new IllegalArgumentException("All subclasses of sealed class " + c5438e.m9017c() + " should be marked @Serializable");
        }
        int min = Math.min(interfaceC6563bArr.length, kSerializerArr.length);
        ArrayList arrayList = new ArrayList(min);
        for (int i8 = 0; i8 < min; i8++) {
            arrayList.add(new C0911j(interfaceC6563bArr[i8], kSerializerArr[i8]));
        }
        Map m2232k0 = AbstractC1125G.m2232k0(arrayList);
        this.f45998d = m2232k0;
        Set<Map.Entry> entrySet = m2232k0.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : entrySet) {
            String mo15775b = ((KSerializer) entry.getValue()).getDescriptor().mo15775b();
            Object obj = linkedHashMap.get(mo15775b);
            if (obj == null) {
                linkedHashMap.containsKey(mo15775b);
            }
            Map.Entry entry2 = (Map.Entry) obj;
            if (entry2 != null) {
                throw new IllegalStateException(("Multiple sealed subclasses of '" + this.f45995a + "' have the same serial name '" + mo15775b + "': '" + entry2.getKey() + "', '" + entry.getKey() + '\'').toString());
            }
            linkedHashMap.put(mo15775b, entry);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC1125G.m2224c0(linkedHashMap.size()));
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), (KSerializer) ((Map.Entry) entry3.getValue()).getValue());
        }
        this.f45999e = linkedHashMap2;
        this.f45996b = AbstractC1145n.m2259S(annotationArr);
    }

    @Override // p414v7.AbstractC11584b
    /* renamed from: a */
    public final KSerializer mo17348a(Encoder encoder, Object obj) {
        KSerializer kSerializer;
        AbstractC5444k.m9028h(obj, "value");
        KSerializer kSerializer2 = (KSerializer) this.f45998d.get(AbstractC5458y.m9035a(obj.getClass()));
        if (kSerializer2 != null) {
            kSerializer = kSerializer2;
        } else {
            super.mo17348a(encoder, obj);
            kSerializer = null;
        }
        if (kSerializer != null) {
            return kSerializer;
        }
        return null;
    }

    @Override // p414v7.AbstractC11584b
    /* renamed from: b */
    public final KSerializer mo17349b(InterfaceC11321a interfaceC11321a, String str) {
        KSerializer kSerializer = (KSerializer) this.f45999e.get(str);
        if (kSerializer != null) {
            return kSerializer;
        }
        super.mo17349b(interfaceC11321a, str);
        return null;
    }

    @Override // p414v7.AbstractC11584b
    /* renamed from: c */
    public final InterfaceC6563b mo17350c() {
        return this.f45995a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [E6.g, java.lang.Object] */
    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return (SerialDescriptor) this.f45997c.getValue();
    }
}

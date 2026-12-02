package p091K4;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p221Z6.AbstractC5851d;
import p221Z6.C5850c;

/* renamed from: K4.m7 */
/* loaded from: classes3.dex */
public final class C2525m7 {

    /* renamed from: d */
    public static final List f9113d;

    /* renamed from: a */
    public final InterfaceC5040a f9114a;

    /* renamed from: b */
    public final LinkedHashMap f9115b;

    /* renamed from: c */
    public volatile String f9116c;

    static {
        Long valueOf = Long.valueOf(TimeUnit.MINUTES.toMillis(10L));
        TimeUnit timeUnit = TimeUnit.HOURS;
        f9113d = AbstractC1148q.m2345h0(valueOf, Long.valueOf(timeUnit.toMillis(1L)), Long.valueOf(timeUnit.toMillis(6L)), Long.valueOf(timeUnit.toMillis(48L)));
    }

    public C2525m7(List list) {
        C2497k7 c2497k7 = C2497k7.f9022u;
        C5850c c5850c = AbstractC5851d.f23061m;
        this.f9114a = c2497k7;
        this.f9115b = new LinkedHashMap();
        Iterator it = AbstractC1148q.m2351n0(AbstractC1147p.m2295G0(list), c5850c).iterator();
        while (it.hasNext()) {
            this.f9115b.put((String) it.next(), new C2511l7());
        }
    }

    /* renamed from: a */
    public final synchronized String m4752a() {
        Object obj;
        String str;
        C2511l7 c2511l7;
        String str2 = this.f9116c;
        if (str2 != null && (c2511l7 = (C2511l7) this.f9115b.get(str2)) != null && !c2511l7.f9069c && ((Number) this.f9114a.mo15a()).longValue() >= c2511l7.f9068b) {
            return str2;
        }
        Set entrySet = this.f9115b.entrySet();
        AbstractC5444k.m9027g(entrySet, "<get-entries>(...)");
        Iterator it = entrySet.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            Map.Entry entry = (Map.Entry) obj;
            AbstractC5444k.m9025e(entry);
            Object value = entry.getValue();
            AbstractC5444k.m9027g(value, "component2(...)");
            C2511l7 c2511l72 = (C2511l7) value;
            if (!c2511l72.f9069c && ((Number) this.f9114a.mo15a()).longValue() >= c2511l72.f9068b) {
                break;
            }
        }
        Map.Entry entry2 = (Map.Entry) obj;
        if (entry2 == null || (str = (String) entry2.getKey()) == null) {
            return null;
        }
        this.f9116c = str;
        return str;
    }
}

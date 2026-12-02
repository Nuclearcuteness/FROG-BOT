package p125O4;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import p050F6.C1127I;
import p117N4.C3173d;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p259d7.C6892c;
import p259d7.C6901l;
import p259d7.C6911v;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;

/* renamed from: O4.E1 */
/* loaded from: classes3.dex */
public abstract class AbstractC3268E1 {

    /* renamed from: a */
    public static final C7047n f11794a = new C7047n("([A-Z0-9-]+)=(\"[^\"]*\"|[^,]*)");

    /* renamed from: a */
    public static final boolean m5839a(InterfaceC5042c interfaceC5042c, String str) {
        String str2;
        AbstractC5444k.m9028h(str, "manifest");
        if (AbstractC7056w.m12391I0(AbstractC7049p.m12337I1(str).toString(), "#EXTM3U", false)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            C6911v m12210w0 = AbstractC6904o.m12210w0(AbstractC7049p.m12358g1(str), new C3173d(17));
            Iterator it = m12210w0.f27721a.iterator();
            while (it.hasNext()) {
                String str3 = (String) m12210w0.f27722b.mo350c(it.next());
                if (AbstractC7056w.m12391I0(str3, "#EXT-X-MEDIA:", false) || AbstractC7056w.m12391I0(str3, "#EXT-X-STREAM-INF:", false)) {
                    C6892c m12321c = C7047n.m12321c(f11794a, AbstractC7049p.m12373v1(':', str3, str3));
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C6901l c6901l = new C6901l(m12321c);
                    while (c6901l.hasNext()) {
                        C7045l c7045l = (C7045l) c6901l.next();
                        linkedHashMap.put(((C1127I) c7045l.m12317a()).get(1), AbstractC7049p.m12334F1((String) ((C1127I) c7045l.m12317a()).get(2), '\"'));
                    }
                    if (AbstractC7056w.m12391I0(str3, "#EXT-X-STREAM-INF:", false)) {
                        String str4 = (String) linkedHashMap.get("AUDIO");
                        if (str4 != null) {
                            linkedHashSet2.add(str4);
                        }
                    } else if (AbstractC5444k.m9023c(linkedHashMap.get("TYPE"), "AUDIO") && ((Boolean) interfaceC5042c.mo350c(linkedHashMap.get("LANGUAGE"))).booleanValue() && (str2 = (String) linkedHashMap.get("GROUP-ID")) != null) {
                        linkedHashSet.add(str2);
                    }
                }
            }
            if (!linkedHashSet.isEmpty()) {
                Iterator it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    if (linkedHashSet2.contains((String) it2.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}

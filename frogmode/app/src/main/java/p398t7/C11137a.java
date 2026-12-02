package p398t7;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p050F6.C1157z;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: t7.a */
/* loaded from: classes.dex */
public final class C11137a {

    /* renamed from: a */
    public final String f47414a;

    /* renamed from: b */
    public List f47415b;

    /* renamed from: c */
    public final ArrayList f47416c;

    /* renamed from: d */
    public final HashSet f47417d;

    /* renamed from: e */
    public final ArrayList f47418e;

    /* renamed from: f */
    public final ArrayList f47419f;

    /* renamed from: g */
    public final ArrayList f47420g;

    public C11137a(String str) {
        AbstractC5444k.m9028h(str, "serialName");
        this.f47414a = str;
        this.f47415b = C1157z.f3959m;
        this.f47416c = new ArrayList();
        this.f47417d = new HashSet();
        this.f47418e = new ArrayList();
        this.f47419f = new ArrayList();
        this.f47420g = new ArrayList();
    }

    /* renamed from: a */
    public static void m18398a(C11137a c11137a, String str, SerialDescriptor serialDescriptor) {
        C1157z c1157z = C1157z.f3959m;
        c11137a.getClass();
        AbstractC5444k.m9028h(str, "elementName");
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        if (!c11137a.f47417d.add(str)) {
            StringBuilder m8452w = AbstractC5147m.m8452w("Element with name '", str, "' is already registered in ");
            m8452w.append(c11137a.f47414a);
            throw new IllegalArgumentException(m8452w.toString().toString());
        }
        c11137a.f47416c.add(str);
        c11137a.f47418e.add(serialDescriptor);
        c11137a.f47419f.add(c1157z);
        c11137a.f47420g.add(false);
    }
}

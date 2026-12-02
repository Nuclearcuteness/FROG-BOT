package p431x7;

import p041E6.C0913l;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;

/* renamed from: x7.f */
/* loaded from: classes.dex */
public abstract class AbstractC11917f {

    /* renamed from: a */
    public static final int f50372a;

    static {
        Object m7903z;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            AbstractC5444k.m9027g(property, "getProperty(...)");
            m7903z = AbstractC7056w.m12394L0(property);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        Integer num = (Integer) m7903z;
        f50372a = num != null ? num.intValue() : 2097152;
    }
}

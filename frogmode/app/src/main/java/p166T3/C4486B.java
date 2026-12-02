package p166T3;

import androidx.lifecycle.C6180C;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import p129P.AbstractC3488b;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p195W6.C5438e;
import p287h1.C7537k;

/* renamed from: T3.B */
/* loaded from: classes.dex */
public final class C4486B {

    /* renamed from: b */
    public static final C4485A f17372b = new C4485A();

    /* renamed from: c */
    public static final C4525z f17373c = new C4525z();

    /* renamed from: a */
    public final Object f17374a;

    public C4486B(C6180C c6180c, C7537k c7537k) {
        this.f17374a = c7537k;
    }

    /* renamed from: a */
    public C4508i m7542a() {
        C4508i c4508i = new C4508i((LinkedHashMap) this.f17374a);
        AbstractC3488b.m6395f0(c4508i);
        return c4508i;
    }

    /* renamed from: b */
    public void m7543b(Object obj, String str) {
        AbstractC5444k.m9028h(str, "key");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f17374a;
        if (obj == null) {
            obj = null;
        } else {
            C5438e m9035a = AbstractC5458y.m9035a(obj.getClass());
            if (!(m9035a.equals(AbstractC5458y.m9035a(Boolean.TYPE)) ? true : m9035a.equals(AbstractC5458y.m9035a(Byte.TYPE)) ? true : m9035a.equals(AbstractC5458y.m9035a(Integer.TYPE)) ? true : m9035a.equals(AbstractC5458y.m9035a(Long.TYPE)) ? true : m9035a.equals(AbstractC5458y.m9035a(Float.TYPE)) ? true : m9035a.equals(AbstractC5458y.m9035a(Double.TYPE)) ? true : m9035a.equals(AbstractC5458y.m9035a(String.class)) ? true : m9035a.equals(AbstractC5458y.m9035a(Boolean[].class)) ? true : m9035a.equals(AbstractC5458y.m9035a(Byte[].class)) ? true : m9035a.equals(AbstractC5458y.m9035a(Integer[].class)) ? true : m9035a.equals(AbstractC5458y.m9035a(Long[].class)) ? true : m9035a.equals(AbstractC5458y.m9035a(Float[].class)) ? true : m9035a.equals(AbstractC5458y.m9035a(Double[].class)) ? true : m9035a.equals(AbstractC5458y.m9035a(String[].class)))) {
                if (m9035a.equals(AbstractC5458y.m9035a(boolean[].class))) {
                    obj = AbstractC4509j.m7563a((boolean[]) obj);
                } else if (m9035a.equals(AbstractC5458y.m9035a(byte[].class))) {
                    obj = AbstractC4509j.m7564b((byte[]) obj);
                } else if (m9035a.equals(AbstractC5458y.m9035a(int[].class))) {
                    obj = AbstractC4509j.m7567e((int[]) obj);
                } else if (m9035a.equals(AbstractC5458y.m9035a(long[].class))) {
                    obj = AbstractC4509j.m7568f((long[]) obj);
                } else if (m9035a.equals(AbstractC5458y.m9035a(float[].class))) {
                    obj = AbstractC4509j.m7566d((float[]) obj);
                } else {
                    if (!m9035a.equals(AbstractC5458y.m9035a(double[].class))) {
                        throw new IllegalArgumentException("Key " + str + " has invalid type " + m9035a);
                    }
                    obj = AbstractC4509j.m7565c((double[]) obj);
                }
            }
        }
        linkedHashMap.put(str, obj);
    }

    /* renamed from: c */
    public void m7544c(HashMap hashMap) {
        AbstractC5444k.m9028h(hashMap, "values");
        for (Map.Entry entry : hashMap.entrySet()) {
            m7543b(entry.getValue(), (String) entry.getKey());
        }
    }

    public C4486B() {
        this.f17374a = new LinkedHashMap();
    }
}

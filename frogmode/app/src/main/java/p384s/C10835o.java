package p384s;

import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.Map;
import java.util.Set;
import p047F3.C1077p;
import p050F6.AbstractC1147p;
import p100L4.C2792A;
import p195W6.AbstractC5444k;

/* renamed from: s.o */
/* loaded from: classes.dex */
public class C10835o {

    /* renamed from: a */
    public final int f46062a;

    /* renamed from: b */
    public final C1077p f46063b;

    /* renamed from: c */
    public final C2792A f46064c;

    /* renamed from: d */
    public int f46065d;

    /* renamed from: e */
    public int f46066e;

    /* renamed from: f */
    public int f46067f;

    public C10835o(int i8) {
        this.f46062a = i8;
        if (i8 <= 0) {
            AbstractC6577C.m11699L("maxSize <= 0");
            throw null;
        }
        this.f46063b = new C1077p(3);
        this.f46064c = new C2792A(26);
    }

    /* renamed from: a */
    public void mo17134a(Object obj, Object obj2, Object obj3) {
        AbstractC5444k.m9028h(obj, "key");
        AbstractC5444k.m9028h(obj2, "oldValue");
    }

    /* renamed from: b */
    public final Object m17402b(Object obj) {
        AbstractC5444k.m9028h(obj, "key");
        synchronized (this.f46064c) {
            C1077p c1077p = this.f46063b;
            c1077p.getClass();
            Object obj2 = c1077p.f3818a.get(obj);
            if (obj2 != null) {
                this.f46066e++;
                return obj2;
            }
            this.f46067f++;
            return null;
        }
    }

    /* renamed from: c */
    public final Object m17403c(Object obj, Object obj2) {
        Object put;
        AbstractC5444k.m9028h(obj, "key");
        AbstractC5444k.m9028h(obj2, "value");
        synchronized (this.f46064c) {
            this.f46065d += m17404d(obj, obj2);
            C1077p c1077p = this.f46063b;
            c1077p.getClass();
            put = c1077p.f3818a.put(obj, obj2);
            if (put != null) {
                this.f46065d -= m17404d(obj, put);
            }
        }
        if (put != null) {
            mo17134a(obj, put, obj2);
        }
        m17405f(this.f46062a);
        return put;
    }

    /* renamed from: d */
    public final int m17404d(Object obj, Object obj2) {
        int mo17135e = mo17135e(obj, obj2);
        if (mo17135e >= 0) {
            return mo17135e;
        }
        AbstractC6577C.m11701N("Negative size: " + obj + '=' + obj2);
        throw null;
    }

    /* renamed from: e */
    public int mo17135e(Object obj, Object obj2) {
        AbstractC5444k.m9028h(obj, "key");
        AbstractC5444k.m9028h(obj2, "value");
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001e A[Catch: all -> 0x0016, TryCatch #0 {all -> 0x0016, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x0011, B:14:0x001e, B:16:0x0022, B:18:0x002d, B:20:0x0046, B:33:0x006d, B:34:0x0072), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006d A[SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m17405f(int i8) {
        boolean z8;
        Object key;
        Object value;
        while (true) {
            synchronized (this.f46064c) {
                try {
                    if (this.f46065d < 0 || (this.f46063b.f3818a.isEmpty() && this.f46065d != 0)) {
                        z8 = false;
                        if (!z8) {
                            if (this.f46065d <= i8 || this.f46063b.f3818a.isEmpty()) {
                                break;
                            }
                            Set entrySet = this.f46063b.f3818a.entrySet();
                            AbstractC5444k.m9027g(entrySet, "map.entries");
                            Map.Entry entry = (Map.Entry) AbstractC1147p.m2300L0(entrySet);
                            if (entry == null) {
                                return;
                            }
                            key = entry.getKey();
                            value = entry.getValue();
                            C1077p c1077p = this.f46063b;
                            c1077p.getClass();
                            AbstractC5444k.m9028h(key, "key");
                            c1077p.f3818a.remove(key);
                            this.f46065d -= m17404d(key, value);
                        } else {
                            AbstractC6577C.m11701N("LruCache.sizeOf() is reporting inconsistent results!");
                            throw null;
                        }
                    }
                    z8 = true;
                    if (!z8) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            mo17134a(key, value, null);
        }
    }

    public final String toString() {
        String str;
        synchronized (this.f46064c) {
            try {
                int i8 = this.f46066e;
                int i9 = this.f46067f + i8;
                str = "LruCache[maxSize=" + this.f46062a + ",hits=" + this.f46066e + ",misses=" + this.f46067f + ",hitRate=" + (i9 != 0 ? (i8 * 100) / i9 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}

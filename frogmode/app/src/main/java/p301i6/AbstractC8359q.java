package p301i6;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: i6.q */
/* loaded from: classes3.dex */
public abstract class AbstractC8359q {

    /* renamed from: m */
    public transient Set f35990m;

    /* renamed from: n */
    public transient Collection f35991n;

    /* renamed from: o */
    public transient Map f35992o;

    /* renamed from: a */
    public abstract Map mo13896a();

    /* renamed from: b */
    public boolean mo13929b(Object obj) {
        Iterator it = mo13896a().values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC8359q) {
            return mo13896a().equals(((AbstractC8359q) obj).mo13896a());
        }
        return false;
    }

    public final int hashCode() {
        return mo13896a().hashCode();
    }

    public final String toString() {
        return mo13896a().toString();
    }
}

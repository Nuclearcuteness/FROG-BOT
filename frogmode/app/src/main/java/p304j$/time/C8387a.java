package p304j$.time;

import java.io.ObjectInputStream;
import java.io.Serializable;
import p304j$.com.android.tools.p305r8.AbstractC8385a;

/* renamed from: j$.time.a */
/* loaded from: classes2.dex */
public final class C8387a extends AbstractC8385a implements Serializable {

    /* renamed from: b */
    public static final C8387a f36095b;
    private static final long serialVersionUID = 6740630888130243051L;

    /* renamed from: a */
    public final ZoneId f36096a;

    public C8387a(ZoneId zoneId) {
        this.f36096a = zoneId;
    }

    static {
        System.currentTimeMillis();
        f36095b = new C8387a(ZoneOffset.UTC);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8387a)) {
            return false;
        }
        return this.f36096a.equals(((C8387a) obj).f36096a);
    }

    public final int hashCode() {
        return this.f36096a.hashCode() + 1;
    }

    public final String toString() {
        return "SystemClock[" + this.f36096a + "]";
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
    }
}

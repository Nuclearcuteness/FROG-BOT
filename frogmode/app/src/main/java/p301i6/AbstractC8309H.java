package p301i6;

import java.util.Iterator;

/* renamed from: i6.H */
/* loaded from: classes3.dex */
public abstract class AbstractC8309H implements Iterable {
    public final String toString() {
        Iterator it = iterator();
        StringBuilder sb = new StringBuilder("[");
        boolean z8 = true;
        while (it.hasNext()) {
            if (!z8) {
                sb.append(", ");
            }
            sb.append(it.next());
            z8 = false;
        }
        sb.append(']');
        return sb.toString();
    }
}

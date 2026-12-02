package p301i6;

import java.util.Map;
import p241b7.AbstractC6437i;

/* renamed from: i6.o */
/* loaded from: classes3.dex */
public abstract class AbstractC8355o implements Map.Entry {
    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (AbstractC6437i.m11012B(getKey(), entry.getKey()) && AbstractC6437i.m11012B(getValue(), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        Object value = getValue();
        return (key == null ? 0 : key.hashCode()) ^ (value != null ? value.hashCode() : 0);
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}

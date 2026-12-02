package p304j$.time.zone;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.LocalDateTime;
import p304j$.time.ZoneOffset;

/* renamed from: j$.time.zone.b */
/* loaded from: classes2.dex */
public final class C8498b implements Comparable, Serializable {
    private static final long serialVersionUID = -6946044323557704546L;

    /* renamed from: a */
    public final long f36355a;

    /* renamed from: b */
    public final LocalDateTime f36356b;

    /* renamed from: c */
    public final ZoneOffset f36357c;

    /* renamed from: d */
    public final ZoneOffset f36358d;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f36355a, ((C8498b) obj).f36355a);
    }

    public C8498b(LocalDateTime localDateTime, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
        localDateTime.getClass();
        this.f36355a = AbstractC8385a.m14064y(localDateTime, zoneOffset);
        this.f36356b = localDateTime;
        this.f36357c = zoneOffset;
        this.f36358d = zoneOffset2;
    }

    public C8498b(long j8, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
        this.f36355a = j8;
        this.f36356b = LocalDateTime.m14124W(j8, 0, zoneOffset);
        this.f36357c = zoneOffset;
        this.f36358d = zoneOffset2;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C8497a((byte) 2, this);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8498b) {
            C8498b c8498b = (C8498b) obj;
            if (this.f36355a == c8498b.f36355a && this.f36357c.equals(c8498b.f36357c) && this.f36358d.equals(c8498b.f36358d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f36356b.hashCode() ^ this.f36357c.f36090b) ^ Integer.rotateLeft(this.f36358d.f36090b, 16);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Transition[");
        sb.append(m14385o() ? "Gap" : "Overlap");
        sb.append(" at ");
        sb.append(this.f36356b);
        sb.append(this.f36357c);
        sb.append(" to ");
        sb.append(this.f36358d);
        sb.append(']');
        return sb.toString();
    }

    /* renamed from: o */
    public final boolean m14385o() {
        return this.f36358d.f36090b > this.f36357c.f36090b;
    }
}

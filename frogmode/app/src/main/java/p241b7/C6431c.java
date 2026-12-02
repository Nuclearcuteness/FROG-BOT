package p241b7;

import p195W6.AbstractC5444k;
import p304j$.time.LocalDate;
import p304j$.time.chrono.ChronoLocalDate;

/* renamed from: b7.c */
/* loaded from: classes3.dex */
public final class C6431c {

    /* renamed from: a */
    public final LocalDate f25933a;

    /* renamed from: b */
    public final LocalDate f25934b;

    public C6431c(LocalDate localDate, LocalDate localDate2) {
        this.f25933a = localDate;
        this.f25934b = localDate2;
    }

    /* renamed from: a */
    public final boolean m11005a(Comparable comparable) {
        AbstractC5444k.m9028h(comparable, "value");
        return comparable.compareTo(this.f25933a) >= 0 && comparable.compareTo(this.f25934b) <= 0;
    }

    /* renamed from: b */
    public final boolean m11006b() {
        return this.f25933a.compareTo((ChronoLocalDate) this.f25934b) > 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6431c)) {
            return false;
        }
        if (m11006b() && ((C6431c) obj).m11006b()) {
            return true;
        }
        C6431c c6431c = (C6431c) obj;
        if (this.f25933a.equals(c6431c.f25933a)) {
            return this.f25934b.equals(c6431c.f25934b);
        }
        return false;
    }

    public final int hashCode() {
        if (m11006b()) {
            return -1;
        }
        return this.f25934b.hashCode() + (this.f25933a.hashCode() * 31);
    }

    public final String toString() {
        return this.f25933a + ".." + this.f25934b;
    }
}

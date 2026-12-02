package p320k5;

import java.util.List;

/* renamed from: k5.c */
/* loaded from: classes3.dex */
public final class C9247c {

    /* renamed from: a */
    public final Object f38985a;

    public C9247c(List list) {
        this.f38985a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9247c) && this.f38985a.equals(((C9247c) obj).f38985a);
    }

    public final int hashCode() {
        return this.f38985a.hashCode();
    }

    public final String toString() {
        return "AdultGallery(pages=" + this.f38985a + ")";
    }
}

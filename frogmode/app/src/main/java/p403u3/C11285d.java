package p403u3;

import android.media.AudioAttributes;
import android.os.Build;
import android.util.SparseIntArray;

/* renamed from: u3.d */
/* loaded from: classes3.dex */
public final class C11285d {

    /* renamed from: a */
    public final C11280a f47966a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
    }

    public C11285d(C11280a c11280a) {
        this.f47966a = c11280a;
    }

    /* renamed from: a */
    public static C11285d m18531a(AudioAttributes audioAttributes) {
        return Build.VERSION.SDK_INT >= 26 ? new C11285d(new C11284c(audioAttributes)) : new C11285d(new C11280a(audioAttributes));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C11285d) {
            return this.f47966a.equals(((C11285d) obj).f47966a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f47966a.hashCode();
    }

    public final String toString() {
        return this.f47966a.toString();
    }
}

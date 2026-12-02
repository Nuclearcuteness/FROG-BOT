package androidx.media;

import android.util.SparseIntArray;
import p140Q3.InterfaceC3659d;

/* loaded from: classes3.dex */
public class AudioAttributesCompat implements InterfaceC3659d {

    /* renamed from: b */
    public static final /* synthetic */ int f24899b = 0;

    /* renamed from: a */
    public AudioAttributesImpl f24900a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesCompat audioAttributesCompat = (AudioAttributesCompat) obj;
        AudioAttributesImpl audioAttributesImpl = this.f24900a;
        return audioAttributesImpl == null ? audioAttributesCompat.f24900a == null : audioAttributesImpl.equals(audioAttributesCompat.f24900a);
    }

    public final int hashCode() {
        return this.f24900a.hashCode();
    }

    public final String toString() {
        return this.f24900a.toString();
    }
}

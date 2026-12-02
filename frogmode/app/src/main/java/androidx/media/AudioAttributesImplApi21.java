package androidx.media;

import android.media.AudioAttributes;

/* loaded from: classes3.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* renamed from: a */
    public AudioAttributes f24901a;

    /* renamed from: b */
    public int f24902b = -1;

    public final boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f24901a.equals(((AudioAttributesImplApi21) obj).f24901a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f24901a.hashCode();
    }

    public final String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f24901a;
    }
}

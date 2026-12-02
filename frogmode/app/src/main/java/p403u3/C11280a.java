package p403u3;

import android.media.AudioAttributes;
import p304j$.util.Objects;

/* renamed from: u3.a */
/* loaded from: classes3.dex */
public class C11280a {

    /* renamed from: a */
    public final AudioAttributes f47949a;

    /* renamed from: b */
    public final int f47950b = -1;

    public C11280a(AudioAttributes audioAttributes) {
        this.f47949a = audioAttributes;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C11280a) {
            return Objects.equals(this.f47949a, ((C11280a) obj).f47949a);
        }
        return false;
    }

    public final int hashCode() {
        AudioAttributes audioAttributes = this.f47949a;
        audioAttributes.getClass();
        return audioAttributes.hashCode();
    }

    public final String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f47949a;
    }
}

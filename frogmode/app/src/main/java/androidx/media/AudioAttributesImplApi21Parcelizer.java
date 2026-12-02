package androidx.media;

import android.media.AudioAttributes;
import p140Q3.AbstractC3657b;

/* loaded from: classes3.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(AbstractC3657b abstractC3657b) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f24901a = (AudioAttributes) abstractC3657b.m6826g(audioAttributesImplApi21.f24901a, 1);
        audioAttributesImplApi21.f24902b = abstractC3657b.m6825f(audioAttributesImplApi21.f24902b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, AbstractC3657b abstractC3657b) {
        abstractC3657b.getClass();
        abstractC3657b.m6830k(audioAttributesImplApi21.f24901a, 1);
        abstractC3657b.m6829j(audioAttributesImplApi21.f24902b, 2);
    }
}

package androidx.media;

import android.media.AudioAttributes;
import p140Q3.AbstractC3657b;

/* loaded from: classes3.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(AbstractC3657b abstractC3657b) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.f24901a = (AudioAttributes) abstractC3657b.m6826g(audioAttributesImplApi26.f24901a, 1);
        audioAttributesImplApi26.f24902b = abstractC3657b.m6825f(audioAttributesImplApi26.f24902b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, AbstractC3657b abstractC3657b) {
        abstractC3657b.getClass();
        abstractC3657b.m6830k(audioAttributesImplApi26.f24901a, 1);
        abstractC3657b.m6829j(audioAttributesImplApi26.f24902b, 2);
    }
}

package androidx.media;

import p140Q3.AbstractC3657b;

/* loaded from: classes3.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(AbstractC3657b abstractC3657b) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f24903a = abstractC3657b.m6825f(audioAttributesImplBase.f24903a, 1);
        audioAttributesImplBase.f24904b = abstractC3657b.m6825f(audioAttributesImplBase.f24904b, 2);
        audioAttributesImplBase.f24905c = abstractC3657b.m6825f(audioAttributesImplBase.f24905c, 3);
        audioAttributesImplBase.f24906d = abstractC3657b.m6825f(audioAttributesImplBase.f24906d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, AbstractC3657b abstractC3657b) {
        abstractC3657b.getClass();
        abstractC3657b.m6829j(audioAttributesImplBase.f24903a, 1);
        abstractC3657b.m6829j(audioAttributesImplBase.f24904b, 2);
        abstractC3657b.m6829j(audioAttributesImplBase.f24905c, 3);
        abstractC3657b.m6829j(audioAttributesImplBase.f24906d, 4);
    }
}

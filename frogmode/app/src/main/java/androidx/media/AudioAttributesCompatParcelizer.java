package androidx.media;

import p140Q3.AbstractC3657b;
import p140Q3.InterfaceC3659d;

/* loaded from: classes3.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(AbstractC3657b abstractC3657b) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        InterfaceC3659d interfaceC3659d = audioAttributesCompat.f24900a;
        if (abstractC3657b.mo6824e(1)) {
            interfaceC3659d = abstractC3657b.m6827h();
        }
        audioAttributesCompat.f24900a = (AudioAttributesImpl) interfaceC3659d;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, AbstractC3657b abstractC3657b) {
        abstractC3657b.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.f24900a;
        abstractC3657b.mo6828i(1);
        abstractC3657b.m6831l(audioAttributesImpl);
    }
}

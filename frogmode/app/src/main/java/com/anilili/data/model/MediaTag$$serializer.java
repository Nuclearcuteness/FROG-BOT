package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p041E6.InterfaceC0904c;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.AbstractC11581Z;
import p414v7.C11561E;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.C11594g;
import p414v7.InterfaceC11625z;

@InterfaceC0904c
/* loaded from: classes.dex */
public /* synthetic */ class MediaTag$$serializer implements InterfaceC11625z {
    public static final int $stable;
    public static final MediaTag$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        MediaTag$$serializer mediaTag$$serializer = new MediaTag$$serializer();
        INSTANCE = mediaTag$$serializer;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.model.MediaTag", mediaTag$$serializer, 7);
        c11574s.m18855m("name", false);
        c11574s.m18855m("description", true);
        c11574s.m18855m("category", true);
        c11574s.m18855m("isAdult", true);
        c11574s.m18855m("rank", true);
        c11574s.m18855m("isMediaSpoiler", true);
        c11574s.m18855m("isGeneralSpoiler", true);
        descriptor = c11574s;
    }

    private MediaTag$$serializer() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11589d0 c11589d0 = C11589d0.f49223a;
        KSerializer m16126e0 = AbstractC10108l.m16126e0(c11589d0);
        KSerializer m16126e02 = AbstractC10108l.m16126e0(c11589d0);
        KSerializer m16126e03 = AbstractC10108l.m16126e0(C11561E.f49173a);
        C11594g c11594g = C11594g.f49231a;
        return new KSerializer[]{c11589d0, m16126e0, m16126e02, c11594g, m16126e03, c11594g, c11594g};
    }

    @Override // kotlinx.serialization.KSerializer
    public final MediaTag deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        String str2 = null;
        String str3 = null;
        Integer num = null;
        boolean z8 = true;
        int i8 = 0;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            switch (mo18536n) {
                case -1:
                    z8 = false;
                    break;
                case 0:
                    str = mo15789a.mo16089i(serialDescriptor, 0);
                    i8 |= 1;
                    break;
                case 1:
                    str2 = (String) mo15789a.mo16093q(serialDescriptor, 1, C11589d0.f49223a, str2);
                    i8 |= 2;
                    break;
                case 2:
                    str3 = (String) mo15789a.mo16093q(serialDescriptor, 2, C11589d0.f49223a, str3);
                    i8 |= 4;
                    break;
                case 3:
                    z9 = mo15789a.mo16088f(serialDescriptor, 3);
                    i8 |= 8;
                    break;
                case 4:
                    num = (Integer) mo15789a.mo16093q(serialDescriptor, 4, C11561E.f49173a, num);
                    i8 |= 16;
                    break;
                case 5:
                    z10 = mo15789a.mo16088f(serialDescriptor, 5);
                    i8 |= 32;
                    break;
                case 6:
                    z11 = mo15789a.mo16088f(serialDescriptor, 6);
                    i8 |= 64;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new MediaTag(i8, str, str2, str3, z9, num, z10, z11, (AbstractC11581Z) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, MediaTag mediaTag) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(mediaTag, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        MediaTag.write$Self$app_mobileRelease(mediaTag, mo15800a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}

package com.anilili.data.model;

import fr.acinq.secp256k1.Secp256k1CFunctions;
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
import p414v7.C11567K;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.C11594g;
import p414v7.C11616r;
import p414v7.InterfaceC11625z;

@InterfaceC0904c
/* loaded from: classes3.dex */
public /* synthetic */ class EpisodeItem$$serializer implements InterfaceC11625z {
    public static final int $stable;
    public static final EpisodeItem$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        EpisodeItem$$serializer episodeItem$$serializer = new EpisodeItem$$serializer();
        INSTANCE = episodeItem$$serializer;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.model.EpisodeItem", episodeItem$$serializer, 11);
        c11574s.m18855m("pipeId", false);
        c11574s.m18855m("number", false);
        c11574s.m18855m("title", false);
        c11574s.m18855m("image", false);
        c11574s.m18855m("filler", false);
        c11574s.m18855m("airDate", true);
        c11574s.m18855m("overview", true);
        c11574s.m18855m("runtime", true);
        c11574s.m18855m("rating", true);
        c11574s.m18855m("dubbed", true);
        c11574s.m18855m("airingAt", true);
        descriptor = c11574s;
    }

    private EpisodeItem$$serializer() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11589d0 c11589d0 = C11589d0.f49223a;
        C11616r c11616r = C11616r.f49266a;
        KSerializer m16126e0 = AbstractC10108l.m16126e0(c11589d0);
        KSerializer m16126e02 = AbstractC10108l.m16126e0(c11589d0);
        KSerializer m16126e03 = AbstractC10108l.m16126e0(c11589d0);
        KSerializer m16126e04 = AbstractC10108l.m16126e0(c11589d0);
        KSerializer m16126e05 = AbstractC10108l.m16126e0(C11561E.f49173a);
        KSerializer m16126e06 = AbstractC10108l.m16126e0(c11616r);
        KSerializer m16126e07 = AbstractC10108l.m16126e0(C11567K.f49184a);
        C11594g c11594g = C11594g.f49231a;
        return new KSerializer[]{c11589d0, c11616r, m16126e0, m16126e02, c11594g, m16126e03, m16126e04, m16126e05, m16126e06, c11594g, m16126e07};
    }

    @Override // kotlinx.serialization.KSerializer
    public final EpisodeItem deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        Long l8 = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        double d8 = 0.0d;
        boolean z8 = true;
        int i8 = 0;
        boolean z9 = false;
        boolean z10 = false;
        Integer num = null;
        Double d9 = null;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            switch (mo18536n) {
                case -1:
                    z8 = false;
                    break;
                case 0:
                    str2 = mo15789a.mo16089i(serialDescriptor, 0);
                    i8 |= 1;
                    break;
                case 1:
                    d8 = mo15789a.mo16094s(serialDescriptor, 1);
                    i8 |= 2;
                    break;
                case 2:
                    str3 = (String) mo15789a.mo16093q(serialDescriptor, 2, C11589d0.f49223a, str3);
                    i8 |= 4;
                    break;
                case 3:
                    str4 = (String) mo15789a.mo16093q(serialDescriptor, 3, C11589d0.f49223a, str4);
                    i8 |= 8;
                    break;
                case 4:
                    z9 = mo15789a.mo16088f(serialDescriptor, 4);
                    i8 |= 16;
                    break;
                case 5:
                    str5 = (String) mo15789a.mo16093q(serialDescriptor, 5, C11589d0.f49223a, str5);
                    i8 |= 32;
                    break;
                case 6:
                    str = (String) mo15789a.mo16093q(serialDescriptor, 6, C11589d0.f49223a, str);
                    i8 |= 64;
                    break;
                case 7:
                    num = (Integer) mo15789a.mo16093q(serialDescriptor, 7, C11561E.f49173a, num);
                    i8 |= 128;
                    break;
                case 8:
                    d9 = (Double) mo15789a.mo16093q(serialDescriptor, 8, C11616r.f49266a, d9);
                    i8 |= 256;
                    break;
                case 9:
                    z10 = mo15789a.mo16088f(serialDescriptor, 9);
                    i8 |= Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                    break;
                case 10:
                    l8 = (Long) mo15789a.mo16093q(serialDescriptor, 10, C11567K.f49184a, l8);
                    i8 |= 1024;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new EpisodeItem(i8, str2, d8, str3, str4, z9, str5, str, num, d9, z10, l8, (AbstractC11581Z) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, EpisodeItem episodeItem) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(episodeItem, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        EpisodeItem.write$Self$app_mobileRelease(episodeItem, mo15800a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}

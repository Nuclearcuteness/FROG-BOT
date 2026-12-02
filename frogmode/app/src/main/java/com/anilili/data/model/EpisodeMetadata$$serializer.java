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
import p414v7.C11616r;
import p414v7.InterfaceC11625z;

@InterfaceC0904c
/* loaded from: classes.dex */
public /* synthetic */ class EpisodeMetadata$$serializer implements InterfaceC11625z {
    public static final int $stable;
    public static final EpisodeMetadata$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        EpisodeMetadata$$serializer episodeMetadata$$serializer = new EpisodeMetadata$$serializer();
        INSTANCE = episodeMetadata$$serializer;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.model.EpisodeMetadata", episodeMetadata$$serializer, 7);
        c11574s.m18855m("number", false);
        c11574s.m18855m("title", true);
        c11574s.m18855m("still", true);
        c11574s.m18855m("airDate", true);
        c11574s.m18855m("overview", true);
        c11574s.m18855m("runtime", true);
        c11574s.m18855m("rating", true);
        descriptor = c11574s;
    }

    private EpisodeMetadata$$serializer() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11616r c11616r = C11616r.f49266a;
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{c11616r, AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(C11561E.f49173a), AbstractC10108l.m16126e0(c11616r)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final EpisodeMetadata deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        Double d8 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Integer num = null;
        double d9 = 0.0d;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            switch (mo18536n) {
                case -1:
                    z8 = false;
                    break;
                case 0:
                    d9 = mo15789a.mo16094s(serialDescriptor, 0);
                    i8 |= 1;
                    break;
                case 1:
                    str = (String) mo15789a.mo16093q(serialDescriptor, 1, C11589d0.f49223a, str);
                    i8 |= 2;
                    break;
                case 2:
                    str2 = (String) mo15789a.mo16093q(serialDescriptor, 2, C11589d0.f49223a, str2);
                    i8 |= 4;
                    break;
                case 3:
                    str3 = (String) mo15789a.mo16093q(serialDescriptor, 3, C11589d0.f49223a, str3);
                    i8 |= 8;
                    break;
                case 4:
                    str4 = (String) mo15789a.mo16093q(serialDescriptor, 4, C11589d0.f49223a, str4);
                    i8 |= 16;
                    break;
                case 5:
                    num = (Integer) mo15789a.mo16093q(serialDescriptor, 5, C11561E.f49173a, num);
                    i8 |= 32;
                    break;
                case 6:
                    d8 = (Double) mo15789a.mo16093q(serialDescriptor, 6, C11616r.f49266a, d8);
                    i8 |= 64;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new EpisodeMetadata(i8, d9, str, str2, str3, str4, num, d8, (AbstractC11581Z) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, EpisodeMetadata episodeMetadata) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(episodeMetadata, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        EpisodeMetadata.write$Self$app_mobileRelease(episodeMetadata, mo15800a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}

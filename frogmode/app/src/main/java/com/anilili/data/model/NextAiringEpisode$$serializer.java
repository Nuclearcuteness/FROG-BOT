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
import p414v7.C11567K;
import p414v7.C11574S;
import p414v7.InterfaceC11625z;

@InterfaceC0904c
/* loaded from: classes.dex */
public /* synthetic */ class NextAiringEpisode$$serializer implements InterfaceC11625z {
    public static final int $stable;
    public static final NextAiringEpisode$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        NextAiringEpisode$$serializer nextAiringEpisode$$serializer = new NextAiringEpisode$$serializer();
        INSTANCE = nextAiringEpisode$$serializer;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.model.NextAiringEpisode", nextAiringEpisode$$serializer, 3);
        c11574s.m18855m("episode", true);
        c11574s.m18855m("airingAt", true);
        c11574s.m18855m("timeUntilAiring", true);
        descriptor = c11574s;
    }

    private NextAiringEpisode$$serializer() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        KSerializer m16126e0 = AbstractC10108l.m16126e0(C11561E.f49173a);
        C11567K c11567k = C11567K.f49184a;
        return new KSerializer[]{m16126e0, AbstractC10108l.m16126e0(c11567k), AbstractC10108l.m16126e0(c11567k)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final NextAiringEpisode deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        Integer num = null;
        Long l8 = null;
        Long l9 = null;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                num = (Integer) mo15789a.mo16093q(serialDescriptor, 0, C11561E.f49173a, num);
                i8 |= 1;
            } else if (mo18536n == 1) {
                l8 = (Long) mo15789a.mo16093q(serialDescriptor, 1, C11567K.f49184a, l8);
                i8 |= 2;
            } else {
                if (mo18536n != 2) {
                    throw new C10809e(mo18536n);
                }
                l9 = (Long) mo15789a.mo16093q(serialDescriptor, 2, C11567K.f49184a, l9);
                i8 |= 4;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new NextAiringEpisode(i8, num, l8, l9, (AbstractC11581Z) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, NextAiringEpisode nextAiringEpisode) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(nextAiringEpisode, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        NextAiringEpisode.write$Self$app_mobileRelease(nextAiringEpisode, mo15800a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}

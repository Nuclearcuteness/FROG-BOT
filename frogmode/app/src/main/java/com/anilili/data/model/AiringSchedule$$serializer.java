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
public /* synthetic */ class AiringSchedule$$serializer implements InterfaceC11625z {
    public static final int $stable;
    public static final AiringSchedule$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        AiringSchedule$$serializer airingSchedule$$serializer = new AiringSchedule$$serializer();
        INSTANCE = airingSchedule$$serializer;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.model.AiringSchedule", airingSchedule$$serializer, 3);
        c11574s.m18855m("episode", true);
        c11574s.m18855m("airingAt", true);
        c11574s.m18855m("media", true);
        descriptor = c11574s;
    }

    private AiringSchedule$$serializer() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{C11561E.f49173a, C11567K.f49184a, AbstractC10108l.m16126e0(Media$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final AiringSchedule deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        Media media = null;
        long j8 = 0;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                i9 = mo15789a.mo16096w(serialDescriptor, 0);
                i8 |= 1;
            } else if (mo18536n == 1) {
                j8 = mo15789a.mo16091o(serialDescriptor, 1);
                i8 |= 2;
            } else {
                if (mo18536n != 2) {
                    throw new C10809e(mo18536n);
                }
                media = (Media) mo15789a.mo16093q(serialDescriptor, 2, Media$$serializer.INSTANCE, media);
                i8 |= 4;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new AiringSchedule(i8, i9, j8, media, (AbstractC11581Z) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, AiringSchedule airingSchedule) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(airingSchedule, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        AiringSchedule.write$Self$app_mobileRelease(airingSchedule, mo15800a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}

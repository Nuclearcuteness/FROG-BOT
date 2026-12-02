package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p041E6.InterfaceC0904c;
import p195W6.AbstractC5444k;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.AbstractC11581Z;
import p414v7.C11561E;
import p414v7.C11574S;
import p414v7.C11594g;
import p414v7.InterfaceC11625z;

@InterfaceC0904c
/* loaded from: classes3.dex */
public /* synthetic */ class AiringCountMedia$$serializer implements InterfaceC11625z {
    public static final int $stable;
    public static final AiringCountMedia$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        AiringCountMedia$$serializer airingCountMedia$$serializer = new AiringCountMedia$$serializer();
        INSTANCE = airingCountMedia$$serializer;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.model.AiringCountMedia", airingCountMedia$$serializer, 2);
        c11574s.m18855m("id", true);
        c11574s.m18855m("isAdult", true);
        descriptor = c11574s;
    }

    private AiringCountMedia$$serializer() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{C11561E.f49173a, C11594g.f49231a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final AiringCountMedia deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        boolean z9 = false;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                i9 = mo15789a.mo16096w(serialDescriptor, 0);
                i8 |= 1;
            } else {
                if (mo18536n != 1) {
                    throw new C10809e(mo18536n);
                }
                z9 = mo15789a.mo16088f(serialDescriptor, 1);
                i8 |= 2;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new AiringCountMedia(i8, i9, z9, (AbstractC11581Z) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, AiringCountMedia airingCountMedia) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(airingCountMedia, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        AiringCountMedia.write$Self$app_mobileRelease(airingCountMedia, mo15800a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}

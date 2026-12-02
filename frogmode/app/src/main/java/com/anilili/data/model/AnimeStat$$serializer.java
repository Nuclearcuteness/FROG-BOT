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
import p414v7.C11567K;
import p414v7.C11574S;
import p414v7.C11616r;
import p414v7.InterfaceC11625z;

@InterfaceC0904c
/* loaded from: classes3.dex */
public /* synthetic */ class AnimeStat$$serializer implements InterfaceC11625z {
    public static final int $stable;
    public static final AnimeStat$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        AnimeStat$$serializer animeStat$$serializer = new AnimeStat$$serializer();
        INSTANCE = animeStat$$serializer;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.model.AnimeStat", animeStat$$serializer, 4);
        c11574s.m18855m("count", true);
        c11574s.m18855m("episodesWatched", true);
        c11574s.m18855m("minutesWatched", true);
        c11574s.m18855m("meanScore", true);
        descriptor = c11574s;
    }

    private AnimeStat$$serializer() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11561E c11561e = C11561E.f49173a;
        return new KSerializer[]{c11561e, c11561e, C11567K.f49184a, C11616r.f49266a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final AnimeStat deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        long j8 = 0;
        double d8 = 0.0d;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                i9 = mo15789a.mo16096w(serialDescriptor, 0);
                i8 |= 1;
            } else if (mo18536n == 1) {
                i10 = mo15789a.mo16096w(serialDescriptor, 1);
                i8 |= 2;
            } else if (mo18536n == 2) {
                j8 = mo15789a.mo16091o(serialDescriptor, 2);
                i8 |= 4;
            } else {
                if (mo18536n != 3) {
                    throw new C10809e(mo18536n);
                }
                d8 = mo15789a.mo16094s(serialDescriptor, 3);
                i8 |= 8;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new AnimeStat(i8, i9, i10, j8, d8, (AbstractC11581Z) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, AnimeStat animeStat) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(animeStat, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        AnimeStat.write$Self$app_mobileRelease(animeStat, mo15800a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}

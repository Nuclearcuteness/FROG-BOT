package com.anilili.data.model;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p041E6.InterfaceC0904c;
import p041E6.InterfaceC0908g;
import p195W6.AbstractC5444k;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.AbstractC11581Z;
import p414v7.C11574S;
import p414v7.InterfaceC11625z;

@InterfaceC0904c
/* loaded from: classes.dex */
public /* synthetic */ class MediaRecommendationConnection$$serializer implements InterfaceC11625z {
    public static final int $stable;
    public static final MediaRecommendationConnection$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        MediaRecommendationConnection$$serializer mediaRecommendationConnection$$serializer = new MediaRecommendationConnection$$serializer();
        INSTANCE = mediaRecommendationConnection$$serializer;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.model.MediaRecommendationConnection", mediaRecommendationConnection$$serializer, 1);
        c11574s.m18855m("nodes", true);
        descriptor = c11574s;
    }

    private MediaRecommendationConnection$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr;
        interfaceC0908gArr = MediaRecommendationConnection.$childSerializers;
        return new KSerializer[]{interfaceC0908gArr[0].getValue()};
    }

    @Override // kotlinx.serialization.KSerializer
    public final MediaRecommendationConnection deserialize(Decoder decoder) {
        InterfaceC0908g[] interfaceC0908gArr;
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        interfaceC0908gArr = MediaRecommendationConnection.$childSerializers;
        List list = null;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else {
                if (mo18536n != 0) {
                    throw new C10809e(mo18536n);
                }
                list = (List) mo15789a.mo16095u(serialDescriptor, 0, (KSerializer) interfaceC0908gArr[0].getValue(), list);
                i8 = 1;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new MediaRecommendationConnection(i8, list, (AbstractC11581Z) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, MediaRecommendationConnection mediaRecommendationConnection) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(mediaRecommendationConnection, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        MediaRecommendationConnection.write$Self$app_mobileRelease(mediaRecommendationConnection, mo15800a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}

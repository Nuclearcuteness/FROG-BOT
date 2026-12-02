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
import p414v7.C11574S;
import p414v7.InterfaceC11625z;

@InterfaceC0904c
/* loaded from: classes3.dex */
public /* synthetic */ class MediaListCollectionData$$serializer implements InterfaceC11625z {
    public static final int $stable;
    public static final MediaListCollectionData$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        MediaListCollectionData$$serializer mediaListCollectionData$$serializer = new MediaListCollectionData$$serializer();
        INSTANCE = mediaListCollectionData$$serializer;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.model.MediaListCollectionData", mediaListCollectionData$$serializer, 1);
        c11574s.m18855m("MediaListCollection", true);
        descriptor = c11574s;
    }

    private MediaListCollectionData$$serializer() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{AbstractC10108l.m16126e0(MediaListCollection$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final MediaListCollectionData deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        MediaListCollection mediaListCollection = null;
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
                mediaListCollection = (MediaListCollection) mo15789a.mo16093q(serialDescriptor, 0, MediaListCollection$$serializer.INSTANCE, mediaListCollection);
                i8 = 1;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new MediaListCollectionData(i8, mediaListCollection, (AbstractC11581Z) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, MediaListCollectionData mediaListCollectionData) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(mediaListCollectionData, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        MediaListCollectionData.write$Self$app_mobileRelease(mediaListCollectionData, mo15800a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}

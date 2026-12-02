package com.anilili.data.model;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p041E6.InterfaceC0904c;
import p041E6.InterfaceC0908g;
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
public /* synthetic */ class MediaListCollection$$serializer implements InterfaceC11625z {
    public static final int $stable;
    public static final MediaListCollection$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        MediaListCollection$$serializer mediaListCollection$$serializer = new MediaListCollection$$serializer();
        INSTANCE = mediaListCollection$$serializer;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.model.MediaListCollection", mediaListCollection$$serializer, 2);
        c11574s.m18855m("lists", true);
        c11574s.m18855m("user", true);
        descriptor = c11574s;
    }

    private MediaListCollection$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr;
        interfaceC0908gArr = MediaListCollection.$childSerializers;
        return new KSerializer[]{interfaceC0908gArr[0].getValue(), AbstractC10108l.m16126e0(MediaListCollectionUser$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final MediaListCollection deserialize(Decoder decoder) {
        InterfaceC0908g[] interfaceC0908gArr;
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        interfaceC0908gArr = MediaListCollection.$childSerializers;
        AbstractC11581Z abstractC11581Z = null;
        List list = null;
        MediaListCollectionUser mediaListCollectionUser = null;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                list = (List) mo15789a.mo16095u(serialDescriptor, 0, (KSerializer) interfaceC0908gArr[0].getValue(), list);
                i8 |= 1;
            } else {
                if (mo18536n != 1) {
                    throw new C10809e(mo18536n);
                }
                mediaListCollectionUser = (MediaListCollectionUser) mo15789a.mo16093q(serialDescriptor, 1, MediaListCollectionUser$$serializer.INSTANCE, mediaListCollectionUser);
                i8 |= 2;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new MediaListCollection(i8, list, mediaListCollectionUser, abstractC11581Z);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, MediaListCollection mediaListCollection) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(mediaListCollection, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        MediaListCollection.write$Self$app_mobileRelease(mediaListCollection, mo15800a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}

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
import p414v7.C11561E;
import p414v7.C11574S;
import p414v7.C11594g;
import p414v7.InterfaceC11625z;

@InterfaceC0904c
/* loaded from: classes3.dex */
public /* synthetic */ class MediaPage$$serializer implements InterfaceC11625z {
    public static final int $stable;
    public static final MediaPage$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        MediaPage$$serializer mediaPage$$serializer = new MediaPage$$serializer();
        INSTANCE = mediaPage$$serializer;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.model.MediaPage", mediaPage$$serializer, 4);
        c11574s.m18855m("items", false);
        c11574s.m18855m("hasNextPage", false);
        c11574s.m18855m("page", false);
        c11574s.m18855m("total", true);
        descriptor = c11574s;
    }

    private MediaPage$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr;
        interfaceC0908gArr = MediaPage.$childSerializers;
        C11561E c11561e = C11561E.f49173a;
        return new KSerializer[]{interfaceC0908gArr[0].getValue(), C11594g.f49231a, c11561e, c11561e};
    }

    @Override // kotlinx.serialization.KSerializer
    public final MediaPage deserialize(Decoder decoder) {
        InterfaceC0908g[] interfaceC0908gArr;
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        interfaceC0908gArr = MediaPage.$childSerializers;
        List list = null;
        boolean z8 = true;
        int i8 = 0;
        boolean z9 = false;
        int i9 = 0;
        int i10 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                list = (List) mo15789a.mo16095u(serialDescriptor, 0, (KSerializer) interfaceC0908gArr[0].getValue(), list);
                i8 |= 1;
            } else if (mo18536n == 1) {
                z9 = mo15789a.mo16088f(serialDescriptor, 1);
                i8 |= 2;
            } else if (mo18536n == 2) {
                i9 = mo15789a.mo16096w(serialDescriptor, 2);
                i8 |= 4;
            } else {
                if (mo18536n != 3) {
                    throw new C10809e(mo18536n);
                }
                i10 = mo15789a.mo16096w(serialDescriptor, 3);
                i8 |= 8;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new MediaPage(i8, list, z9, i9, i10, (AbstractC11581Z) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, MediaPage mediaPage) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(mediaPage, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        MediaPage.write$Self$app_mobileRelease(mediaPage, mo15800a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}

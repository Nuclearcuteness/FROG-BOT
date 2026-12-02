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
/* loaded from: classes3.dex */
public /* synthetic */ class DiscoverOptionsData$$serializer implements InterfaceC11625z {
    public static final int $stable;
    public static final DiscoverOptionsData$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        DiscoverOptionsData$$serializer discoverOptionsData$$serializer = new DiscoverOptionsData$$serializer();
        INSTANCE = discoverOptionsData$$serializer;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.model.DiscoverOptionsData", discoverOptionsData$$serializer, 2);
        c11574s.m18855m("GenreCollection", true);
        c11574s.m18855m("MediaTagCollection", true);
        descriptor = c11574s;
    }

    private DiscoverOptionsData$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr;
        interfaceC0908gArr = DiscoverOptionsData.$childSerializers;
        return new KSerializer[]{interfaceC0908gArr[0].getValue(), interfaceC0908gArr[1].getValue()};
    }

    @Override // kotlinx.serialization.KSerializer
    public final DiscoverOptionsData deserialize(Decoder decoder) {
        InterfaceC0908g[] interfaceC0908gArr;
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        interfaceC0908gArr = DiscoverOptionsData.$childSerializers;
        AbstractC11581Z abstractC11581Z = null;
        List list = null;
        List list2 = null;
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
                list2 = (List) mo15789a.mo16095u(serialDescriptor, 1, (KSerializer) interfaceC0908gArr[1].getValue(), list2);
                i8 |= 2;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new DiscoverOptionsData(i8, list, list2, abstractC11581Z);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, DiscoverOptionsData discoverOptionsData) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(discoverOptionsData, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        DiscoverOptionsData.write$Self$app_mobileRelease(discoverOptionsData, mo15800a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}

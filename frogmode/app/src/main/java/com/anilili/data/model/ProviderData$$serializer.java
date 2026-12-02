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
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

@InterfaceC0904c
/* loaded from: classes3.dex */
public /* synthetic */ class ProviderData$$serializer implements InterfaceC11625z {
    public static final int $stable;
    public static final ProviderData$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        ProviderData$$serializer providerData$$serializer = new ProviderData$$serializer();
        INSTANCE = providerData$$serializer;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.model.ProviderData", providerData$$serializer, 3);
        c11574s.m18855m("name", false);
        c11574s.m18855m("sub", false);
        c11574s.m18855m("dub", false);
        descriptor = c11574s;
    }

    private ProviderData$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr;
        interfaceC0908gArr = ProviderData.$childSerializers;
        return new KSerializer[]{C11589d0.f49223a, interfaceC0908gArr[1].getValue(), interfaceC0908gArr[2].getValue()};
    }

    @Override // kotlinx.serialization.KSerializer
    public final ProviderData deserialize(Decoder decoder) {
        InterfaceC0908g[] interfaceC0908gArr;
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        interfaceC0908gArr = ProviderData.$childSerializers;
        String str = null;
        List list = null;
        List list2 = null;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                str = mo15789a.mo16089i(serialDescriptor, 0);
                i8 |= 1;
            } else if (mo18536n == 1) {
                list = (List) mo15789a.mo16095u(serialDescriptor, 1, (KSerializer) interfaceC0908gArr[1].getValue(), list);
                i8 |= 2;
            } else {
                if (mo18536n != 2) {
                    throw new C10809e(mo18536n);
                }
                list2 = (List) mo15789a.mo16095u(serialDescriptor, 2, (KSerializer) interfaceC0908gArr[2].getValue(), list2);
                i8 |= 4;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new ProviderData(i8, str, list, list2, null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, ProviderData providerData) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(providerData, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        ProviderData.write$Self$app_mobileRelease(providerData, mo15800a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}

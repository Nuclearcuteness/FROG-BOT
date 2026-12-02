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
import p414v7.C11589d0;
import p414v7.C11594g;
import p414v7.InterfaceC11625z;

@InterfaceC0904c
/* loaded from: classes3.dex */
public /* synthetic */ class MediaListGroup$$serializer implements InterfaceC11625z {
    public static final int $stable;
    public static final MediaListGroup$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        MediaListGroup$$serializer mediaListGroup$$serializer = new MediaListGroup$$serializer();
        INSTANCE = mediaListGroup$$serializer;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.model.MediaListGroup", mediaListGroup$$serializer, 4);
        c11574s.m18855m("name", true);
        c11574s.m18855m("status", true);
        c11574s.m18855m("isCustomList", true);
        c11574s.m18855m("entries", true);
        descriptor = c11574s;
    }

    private MediaListGroup$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr;
        interfaceC0908gArr = MediaListGroup.$childSerializers;
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), C11594g.f49231a, interfaceC0908gArr[3].getValue()};
    }

    @Override // kotlinx.serialization.KSerializer
    public final MediaListGroup deserialize(Decoder decoder) {
        InterfaceC0908g[] interfaceC0908gArr;
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        interfaceC0908gArr = MediaListGroup.$childSerializers;
        String str = null;
        String str2 = null;
        List list = null;
        boolean z8 = true;
        int i8 = 0;
        boolean z9 = false;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                str = (String) mo15789a.mo16093q(serialDescriptor, 0, C11589d0.f49223a, str);
                i8 |= 1;
            } else if (mo18536n == 1) {
                str2 = (String) mo15789a.mo16093q(serialDescriptor, 1, C11589d0.f49223a, str2);
                i8 |= 2;
            } else if (mo18536n == 2) {
                z9 = mo15789a.mo16088f(serialDescriptor, 2);
                i8 |= 4;
            } else {
                if (mo18536n != 3) {
                    throw new C10809e(mo18536n);
                }
                list = (List) mo15789a.mo16095u(serialDescriptor, 3, (KSerializer) interfaceC0908gArr[3].getValue(), list);
                i8 |= 8;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new MediaListGroup(i8, str, str2, z9, list, (AbstractC11581Z) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, MediaListGroup mediaListGroup) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(mediaListGroup, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        MediaListGroup.write$Self$app_mobileRelease(mediaListGroup, mo15800a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}

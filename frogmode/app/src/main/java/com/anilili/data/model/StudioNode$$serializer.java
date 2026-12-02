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
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.C11594g;
import p414v7.InterfaceC11625z;

@InterfaceC0904c
/* loaded from: classes.dex */
public /* synthetic */ class StudioNode$$serializer implements InterfaceC11625z {
    public static final int $stable;
    public static final StudioNode$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        StudioNode$$serializer studioNode$$serializer = new StudioNode$$serializer();
        INSTANCE = studioNode$$serializer;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.model.StudioNode", studioNode$$serializer, 3);
        c11574s.m18855m("id", true);
        c11574s.m18855m("name", true);
        c11574s.m18855m("isAnimationStudio", true);
        descriptor = c11574s;
    }

    private StudioNode$$serializer() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{C11561E.f49173a, AbstractC10108l.m16126e0(C11589d0.f49223a), C11594g.f49231a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final StudioNode deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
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
            } else if (mo18536n == 1) {
                str = (String) mo15789a.mo16093q(serialDescriptor, 1, C11589d0.f49223a, str);
                i8 |= 2;
            } else {
                if (mo18536n != 2) {
                    throw new C10809e(mo18536n);
                }
                z9 = mo15789a.mo16088f(serialDescriptor, 2);
                i8 |= 4;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new StudioNode(i8, i9, str, z9, (AbstractC11581Z) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, StudioNode studioNode) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(studioNode, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        StudioNode.write$Self$app_mobileRelease(studioNode, mo15800a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}

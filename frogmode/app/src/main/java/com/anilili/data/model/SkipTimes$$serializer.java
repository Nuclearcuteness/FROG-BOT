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
import p414v7.C11589d0;
import p414v7.C11616r;
import p414v7.InterfaceC11625z;

@InterfaceC0904c
/* loaded from: classes3.dex */
public /* synthetic */ class SkipTimes$$serializer implements InterfaceC11625z {
    public static final int $stable;
    public static final SkipTimes$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        SkipTimes$$serializer skipTimes$$serializer = new SkipTimes$$serializer();
        INSTANCE = skipTimes$$serializer;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.model.SkipTimes", skipTimes$$serializer, 9);
        c11574s.m18855m("introStart", false);
        c11574s.m18855m("introEnd", false);
        c11574s.m18855m("outroStart", false);
        c11574s.m18855m("outroEnd", false);
        c11574s.m18855m("recapStart", true);
        c11574s.m18855m("recapEnd", true);
        c11574s.m18855m("introSkipId", true);
        c11574s.m18855m("outroSkipId", true);
        c11574s.m18855m("recapSkipId", true);
        descriptor = c11574s;
    }

    private SkipTimes$$serializer() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11616r c11616r = C11616r.f49266a;
        KSerializer m16126e0 = AbstractC10108l.m16126e0(c11616r);
        KSerializer m16126e02 = AbstractC10108l.m16126e0(c11616r);
        KSerializer m16126e03 = AbstractC10108l.m16126e0(c11616r);
        KSerializer m16126e04 = AbstractC10108l.m16126e0(c11616r);
        KSerializer m16126e05 = AbstractC10108l.m16126e0(c11616r);
        KSerializer m16126e06 = AbstractC10108l.m16126e0(c11616r);
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{m16126e0, m16126e02, m16126e03, m16126e04, m16126e05, m16126e06, AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final SkipTimes deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        Double d8 = null;
        Double d9 = null;
        Double d10 = null;
        Double d11 = null;
        Double d12 = null;
        Double d13 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            switch (mo18536n) {
                case -1:
                    z8 = false;
                    break;
                case 0:
                    d8 = (Double) mo15789a.mo16093q(serialDescriptor, 0, C11616r.f49266a, d8);
                    i8 |= 1;
                    break;
                case 1:
                    d9 = (Double) mo15789a.mo16093q(serialDescriptor, 1, C11616r.f49266a, d9);
                    i8 |= 2;
                    break;
                case 2:
                    d10 = (Double) mo15789a.mo16093q(serialDescriptor, 2, C11616r.f49266a, d10);
                    i8 |= 4;
                    break;
                case 3:
                    d11 = (Double) mo15789a.mo16093q(serialDescriptor, 3, C11616r.f49266a, d11);
                    i8 |= 8;
                    break;
                case 4:
                    d12 = (Double) mo15789a.mo16093q(serialDescriptor, 4, C11616r.f49266a, d12);
                    i8 |= 16;
                    break;
                case 5:
                    d13 = (Double) mo15789a.mo16093q(serialDescriptor, 5, C11616r.f49266a, d13);
                    i8 |= 32;
                    break;
                case 6:
                    str = (String) mo15789a.mo16093q(serialDescriptor, 6, C11589d0.f49223a, str);
                    i8 |= 64;
                    break;
                case 7:
                    str2 = (String) mo15789a.mo16093q(serialDescriptor, 7, C11589d0.f49223a, str2);
                    i8 |= 128;
                    break;
                case 8:
                    str3 = (String) mo15789a.mo16093q(serialDescriptor, 8, C11589d0.f49223a, str3);
                    i8 |= 256;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new SkipTimes(i8, d8, d9, d10, d11, d12, d13, str, str2, str3, (AbstractC11581Z) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, SkipTimes skipTimes) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(skipTimes, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        SkipTimes.write$Self$app_mobileRelease(skipTimes, mo15800a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}

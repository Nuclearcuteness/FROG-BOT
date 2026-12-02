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
import p414v7.InterfaceC11625z;

@InterfaceC0904c
/* loaded from: classes.dex */
public /* synthetic */ class FuzzyDate$$serializer implements InterfaceC11625z {
    public static final int $stable;
    public static final FuzzyDate$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        FuzzyDate$$serializer fuzzyDate$$serializer = new FuzzyDate$$serializer();
        INSTANCE = fuzzyDate$$serializer;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.model.FuzzyDate", fuzzyDate$$serializer, 3);
        c11574s.m18855m("year", true);
        c11574s.m18855m("month", true);
        c11574s.m18855m("day", true);
        descriptor = c11574s;
    }

    private FuzzyDate$$serializer() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11561E c11561e = C11561E.f49173a;
        return new KSerializer[]{AbstractC10108l.m16126e0(c11561e), AbstractC10108l.m16126e0(c11561e), AbstractC10108l.m16126e0(c11561e)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final FuzzyDate deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        Integer num = null;
        Integer num2 = null;
        Integer num3 = null;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                num = (Integer) mo15789a.mo16093q(serialDescriptor, 0, C11561E.f49173a, num);
                i8 |= 1;
            } else if (mo18536n == 1) {
                num2 = (Integer) mo15789a.mo16093q(serialDescriptor, 1, C11561E.f49173a, num2);
                i8 |= 2;
            } else {
                if (mo18536n != 2) {
                    throw new C10809e(mo18536n);
                }
                num3 = (Integer) mo15789a.mo16093q(serialDescriptor, 2, C11561E.f49173a, num3);
                i8 |= 4;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new FuzzyDate(i8, num, num2, num3, (AbstractC11581Z) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, FuzzyDate fuzzyDate) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(fuzzyDate, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        FuzzyDate.write$Self$app_mobileRelease(fuzzyDate, mo15800a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}

package com.anilili.data.model;

import java.util.Map;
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
import p414v7.InterfaceC11625z;

@InterfaceC0904c
/* loaded from: classes3.dex */
public /* synthetic */ class SubtitleItem$$serializer implements InterfaceC11625z {
    public static final int $stable;
    public static final SubtitleItem$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        SubtitleItem$$serializer subtitleItem$$serializer = new SubtitleItem$$serializer();
        INSTANCE = subtitleItem$$serializer;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.model.SubtitleItem", subtitleItem$$serializer, 6);
        c11574s.m18855m("url", false);
        c11574s.m18855m("label", false);
        c11574s.m18855m("language", false);
        c11574s.m18855m("mimeType", true);
        c11574s.m18855m("referer", true);
        c11574s.m18855m("headers", true);
        descriptor = c11574s;
    }

    private SubtitleItem$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr;
        interfaceC0908gArr = SubtitleItem.$childSerializers;
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{c11589d0, c11589d0, c11589d0, AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), interfaceC0908gArr[5].getValue()};
    }

    @Override // kotlinx.serialization.KSerializer
    public final SubtitleItem deserialize(Decoder decoder) {
        InterfaceC0908g[] interfaceC0908gArr;
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        interfaceC0908gArr = SubtitleItem.$childSerializers;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        Map map = null;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            switch (mo18536n) {
                case -1:
                    z8 = false;
                    break;
                case 0:
                    str = mo15789a.mo16089i(serialDescriptor, 0);
                    i8 |= 1;
                    break;
                case 1:
                    str2 = mo15789a.mo16089i(serialDescriptor, 1);
                    i8 |= 2;
                    break;
                case 2:
                    str3 = mo15789a.mo16089i(serialDescriptor, 2);
                    i8 |= 4;
                    break;
                case 3:
                    str4 = (String) mo15789a.mo16093q(serialDescriptor, 3, C11589d0.f49223a, str4);
                    i8 |= 8;
                    break;
                case 4:
                    str5 = (String) mo15789a.mo16093q(serialDescriptor, 4, C11589d0.f49223a, str5);
                    i8 |= 16;
                    break;
                case 5:
                    map = (Map) mo15789a.mo16095u(serialDescriptor, 5, (KSerializer) interfaceC0908gArr[5].getValue(), map);
                    i8 |= 32;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new SubtitleItem(i8, str, str2, str3, str4, str5, map, (AbstractC11581Z) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, SubtitleItem subtitleItem) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(subtitleItem, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        SubtitleItem.write$Self$app_mobileRelease(subtitleItem, mo15800a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
